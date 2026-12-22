package com.eduportela.isb;

import android.app.Activity;
import android.app.admin.DevicePolicyManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.TextView;

/** Pantalla de estado. No ofrece pausas ni excepciones (RF-10). */
public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView device = findViewById(R.id.device_info);
        device.setText(getString(R.string.device_info,
                AppInfo.versionName(this), Build.VERSION.RELEASE, Build.VERSION.SDK_INT));
    }

    @Override
    protected void onResume() {
        super.onResume();
        TextView owner = findViewById(R.id.status_owner);
        owner.setText(isDeviceOwner() ? R.string.status_active : R.string.status_inactive);
    }

    private boolean isDeviceOwner() {
        DevicePolicyManager policy = getSystemService(DevicePolicyManager.class);
        return policy != null && policy.isDeviceOwnerApp(getPackageName());
    }
}
