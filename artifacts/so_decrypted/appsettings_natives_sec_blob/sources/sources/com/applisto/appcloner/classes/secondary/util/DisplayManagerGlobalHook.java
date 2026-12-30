package com.applisto.appcloner.classes.secondary.util;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisplayManagerGlobalHook extends GenericProxy {
    private static final String TAG = DisplayManagerGlobalHook.class.getSimpleName();

    public void install() {
        try {
            Object o = Class.forName("android.hardware.display.DisplayManagerGlobal").getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            installMemberField(o, "mDm");
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
