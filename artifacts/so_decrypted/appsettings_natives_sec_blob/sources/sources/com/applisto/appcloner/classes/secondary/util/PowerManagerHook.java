package com.applisto.appcloner.classes.secondary.util;

import android.content.Context;
import android.os.PowerManager;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class PowerManagerHook extends GenericProxy {
    private static final String TAG = PowerManagerHook.class.getSimpleName();

    public void install(Context context) {
        try {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            String str = TAG;
            Log.i(str, "install; powerManager: " + powerManager);
            installMemberField(powerManager, "mService");
            SystemServiceHook.install(context, "power", PowerManager.class, powerManager);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
