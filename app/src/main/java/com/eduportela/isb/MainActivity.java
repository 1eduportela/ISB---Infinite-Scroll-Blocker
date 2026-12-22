package com.eduportela.isb;

import android.app.Activity;
import android.content.Intent;
import android.net.VpnService;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import android.widget.TextView;

/** Activación y estado. No ofrece pausas ni excepciones (RF-10). */
public class MainActivity extends Activity {

    private static final int REQUEST_VPN = 1;
    private static final long REFRESH_MS = 1000;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable refresh = new Runnable() {
        @Override
        public void run() {
            showStatus();
            handler.postDelayed(this, REFRESH_MS);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.button_web).setOnClickListener(v -> activateWeb());
        findViewById(R.id.button_apps).setOnClickListener(v ->
                startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));

        TextView device = findViewById(R.id.device_info);
        device.setText(getString(R.string.device_info,
                AppInfo.versionName(this), Build.VERSION.RELEASE, Build.VERSION.SDK_INT));
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!DnsVpnService.isRunning() && VpnService.prepare(this) == null) {
            DnsVpnService.start(this);
        }
        refresh.run();
    }

    @Override
    protected void onPause() {
        handler.removeCallbacks(refresh);
        super.onPause();
    }

    private void activateWeb() {
        Intent consent = VpnService.prepare(this);
        if (consent == null) {
            DnsVpnService.start(this);
        } else {
            startActivityForResult(consent, REQUEST_VPN);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_VPN && resultCode == RESULT_OK) {
            DnsVpnService.start(this);
        }
    }

    private void showStatus() {
        boolean web = DnsVpnService.isRunning();
        boolean apps = AppBlockerService.isRunning();
        showLayer(web, R.id.status_web, R.id.button_web);
        showLayer(apps, R.id.status_apps, R.id.button_apps);

        boolean restricted = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU;
        findViewById(R.id.restricted_help)
                .setVisibility(!apps && restricted ? View.VISIBLE : View.GONE);
        findViewById(R.id.private_dns_warning)
                .setVisibility(isPrivateDnsForced() ? View.VISIBLE : View.GONE);
    }

    private void showLayer(boolean active, int statusId, int buttonId) {
        TextView status = findViewById(statusId);
        status.setText(active ? R.string.status_active : R.string.status_inactive);
        findViewById(buttonId).setVisibility(active ? View.GONE : View.VISIBLE);
    }

    /** Un DNS privado elegido a mano se salta el filtro. */
    private boolean isPrivateDnsForced() {
        return "hostname".equals(
                Settings.Global.getString(getContentResolver(), "private_dns_mode"));
    }
}
