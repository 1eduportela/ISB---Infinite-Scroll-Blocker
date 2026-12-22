package com.eduportela.isb;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.VpnService;

/** Recupera el filtro tras reiniciar el móvil o actualizar ISB. */
public class BootReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        boolean expected = Intent.ACTION_BOOT_COMPLETED.equals(action)
                || Intent.ACTION_MY_PACKAGE_REPLACED.equals(action);
        if (expected && VpnService.prepare(context) == null) {
            DnsVpnService.start(context);
        }
    }
}
