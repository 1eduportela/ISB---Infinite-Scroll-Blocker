package com.eduportela.isb;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Toast;

/**
 * Cierra las redes bloqueadas al abrirse y propone desinstalarlas si se instalan.
 * Solo recibe avisos de esas apps y no puede leer el contenido de la pantalla.
 */
public class AppBlockerService extends AccessibilityService {

    private static volatile boolean running;

    private final BroadcastReceiver installReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            Uri data = intent.getData();
            boolean update = intent.getBooleanExtra(Intent.EXTRA_REPLACING, false);
            if (data != null && !update
                    && BlockList.PACKAGES.contains(data.getSchemeSpecificPart())) {
                startActivity(new Intent(Intent.ACTION_DELETE, data)
                        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
            }
        }
    };
    private boolean registered;

    static boolean isRunning() {
        return running;
    }

    @Override
    protected void onServiceConnected() {
        AccessibilityServiceInfo info = getServiceInfo();
        info.packageNames = BlockList.PACKAGES.toArray(new String[0]);
        setServiceInfo(info);
        if (!registered) {
            IntentFilter filter = new IntentFilter(Intent.ACTION_PACKAGE_ADDED);
            filter.addDataScheme("package");
            registerReceiver(installReceiver, filter);
            registered = true;
        }
        running = true;
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        CharSequence name = event.getPackageName();
        if (name != null && BlockList.PACKAGES.contains(name.toString())) {
            performGlobalAction(GLOBAL_ACTION_HOME);
            Toast.makeText(this, R.string.app_blocked, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onInterrupt() {
        // No hay nada que interrumpir.
    }

    @Override
    public void onDestroy() {
        running = false;
        if (registered) {
            unregisterReceiver(installReceiver);
            registered = false;
        }
        super.onDestroy();
    }
}
