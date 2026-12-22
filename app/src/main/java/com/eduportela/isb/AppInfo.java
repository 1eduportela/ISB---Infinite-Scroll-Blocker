package com.eduportela.isb;

import android.content.Context;
import android.content.pm.PackageManager;

/** Datos de la versión instalada. */
final class AppInfo {

    private AppInfo() {
    }

    static String versionName(Context context) {
        try {
            return context.getPackageManager()
                    .getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalStateException("ISB no encuentra su propio paquete", e);
        }
    }
}
