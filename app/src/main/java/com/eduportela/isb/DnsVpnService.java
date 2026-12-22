package com.eduportela.isb;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.DnsResolver;
import android.net.LinkProperties;
import android.net.Network;
import android.net.VpnService;
import android.os.Build;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.system.OsConstants;
import android.util.Log;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * VPN local que solo recibe las consultas DNS. El resto del tráfico no pasa por ISB.
 * No guarda ni registra los dominios consultados (RNF-04).
 */
public class DnsVpnService extends VpnService {

    private static final String TAG = "ISB";
    private static final String CHANNEL = "status";
    private static final String LOCAL_ADDRESS = "10.111.222.1";
    private static final String LOCAL_DNS = "10.111.222.2";
    private static final int MAX_PACKET = 8300;
    private static final int TIMEOUT_MS = 3000;

    private static volatile boolean running;

    private ParcelFileDescriptor tunnel;
    private ExecutorService forwarders;

    static boolean isRunning() {
        return running;
    }

    /** Requiere que la persona ya haya aceptado la VPN. */
    static void start(Context context) {
        context.startForegroundService(new Intent(context, DnsVpnService.class));
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        startForeground(1, buildNotification());
        if (tunnel == null && !openTunnel()) {
            stopSelf();
            return START_NOT_STICKY;
        }
        return START_STICKY;
    }

    private boolean openTunnel() {
        Builder builder = new Builder()
                .setSession(getString(R.string.app_name))
                .addAddress(LOCAL_ADDRESS, 32)
                .addDnsServer(LOCAL_DNS)
                .addRoute(LOCAL_DNS, 32)
                // Sin esto, Android cortaría todo el tráfico IPv6.
                .allowFamily(OsConstants.AF_INET6)
                .setMtu(MAX_PACKET)
                .setBlocking(true);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            builder.setMetered(false);
        }
        try {
            // ISB sale por la red real para poder consultar el DNS de siempre.
            builder.addDisallowedApplication(getPackageName());
            tunnel = builder.establish();
        } catch (PackageManager.NameNotFoundException | RuntimeException e) {
            Log.e(TAG, "No se pudo abrir la VPN", e);
        }
        if (tunnel == null) {
            return false;
        }
        forwarders = new ThreadPoolExecutor(4, 16, 30, TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(256), new ThreadPoolExecutor.DiscardPolicy());
        ParcelFileDescriptor current = tunnel;
        ExecutorService pool = forwarders;
        Thread reader = new Thread(() -> readLoop(current, pool), "isb-dns");
        reader.setDaemon(true);
        reader.start();
        running = true;
        return true;
    }

    private void readLoop(ParcelFileDescriptor current, ExecutorService pool) {
        FileInputStream in = new FileInputStream(current.getFileDescriptor());
        FileOutputStream out = new FileOutputStream(current.getFileDescriptor());
        byte[] buffer = new byte[MAX_PACKET];
        try {
            while (true) {
                int length = in.read(buffer);
                if (length < 0) {
                    break;
                }
                DnsPacket packet = DnsPacket.parse(buffer, length);
                if (packet == null) {
                    continue;
                }
                if (BlockList.isDomainBlocked(packet.host)) {
                    write(out, packet.blockedResponse());
                } else {
                    pool.execute(() -> forward(packet, out));
                }
            }
        } catch (IOException e) {
            Log.i(TAG, "VPN cerrada");
        }
        runOnMain(() -> {
            if (tunnel == current) {
                stopSelf();
            }
        });
    }

    private void runOnMain(Runnable task) {
        new Handler(getMainLooper()).post(task);
    }

    private void forward(DnsPacket packet, FileOutputStream out) {
        Network network = getSystemService(ConnectivityManager.class).getActiveNetwork();
        if (network == null) {
            reply(out, packet.failureResponse());
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            forwardToAndroid(packet, network, out);
        } else {
            byte[] response = resolveDirectly(packet, network);
            reply(out, response != null ? response : packet.failureResponse());
        }
    }

    /**
     * Devuelve la consulta a Android, que la resuelve en la red real como si ISB no estuviera
     * y decide si la cifra.
     */
    @TargetApi(Build.VERSION_CODES.Q)
    private void forwardToAndroid(DnsPacket packet, Network network, FileOutputStream out) {
        DnsResolver.getInstance().rawQuery(network, packet.query, DnsResolver.FLAG_EMPTY,
                Runnable::run, null, new DnsResolver.Callback<byte[]>() {
                    @Override
                    public void onAnswer(byte[] answer, int code) {
                        if (answer.length < 12 || answer.length > MAX_PACKET - 28) {
                            reply(out, packet.failureResponse());
                            return;
                        }
                        // La respuesta debe llevar el identificador de la pregunta original.
                        answer[0] = packet.query[0];
                        answer[1] = packet.query[1];
                        reply(out, packet.wrap(answer, answer.length));
                    }

                    @Override
                    public void onError(DnsResolver.DnsException error) {
                        reply(out, packet.failureResponse());
                    }
                });
    }

    private void reply(FileOutputStream out, byte[] response) {
        try {
            write(out, response);
        } catch (IOException e) {
            Log.i(TAG, "Respuesta descartada: VPN cerrada");
        }
    }

    /** Android 8 y 9: pregunta sin cifrar a los DNS de la red actual, en orden. */
    private byte[] resolveDirectly(DnsPacket packet, Network network) {
        LinkProperties link = getSystemService(ConnectivityManager.class)
                .getLinkProperties(network);
        if (link == null) {
            return null;
        }
        for (InetAddress server : link.getDnsServers()) {
            try (DatagramSocket socket = new DatagramSocket()) {
                network.bindSocket(socket);
                socket.setSoTimeout(TIMEOUT_MS);
                socket.connect(server, 53);
                socket.send(new DatagramPacket(packet.query, packet.query.length));
                byte[] buffer = new byte[MAX_PACKET - 28];
                DatagramPacket reply = new DatagramPacket(buffer, buffer.length);
                socket.receive(reply);
                boolean sameId = reply.getLength() >= 12
                        && DnsPacket.u16(buffer, 0) == DnsPacket.u16(packet.query, 0);
                if (sameId) {
                    return packet.wrap(buffer, reply.getLength());
                }
            } catch (IOException | RuntimeException e) {
                Log.i(TAG, "Un DNS de la red no responde; se prueba el siguiente");
            }
        }
        return null;
    }

    private static void write(FileOutputStream out, byte[] packet) throws IOException {
        synchronized (out) {
            out.write(packet);
        }
    }

    /** Se llama cuando se desconecta ISB o se activa otra VPN. */
    @Override
    public void onRevoke() {
        stopSelf();
    }

    @Override
    public void onDestroy() {
        running = false;
        if (tunnel != null) {
            try {
                tunnel.close();
            } catch (IOException e) {
                Log.i(TAG, "La VPN ya estaba cerrada");
            }
            tunnel = null;
            forwarders.shutdownNow();
        }
        super.onDestroy();
    }

    private Notification buildNotification() {
        getSystemService(NotificationManager.class).createNotificationChannel(
                new NotificationChannel(CHANNEL, getString(R.string.channel_status),
                        NotificationManager.IMPORTANCE_LOW));
        PendingIntent open = PendingIntent.getActivity(this, 0,
                new Intent(this, MainActivity.class), PendingIntent.FLAG_IMMUTABLE);
        return new Notification.Builder(this, CHANNEL)
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle(getString(R.string.notification_title))
                .setContentIntent(open)
                .setOngoing(true)
                .build();
    }
}
