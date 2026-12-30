package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class OverrideBindAddress {
    private static final String TAG = OverrideBindAddress.class.getSimpleName();

    public static void install(Context context, String address) {
        String str = TAG;
        Log.i(str, "install; address: " + address);
        try {
            Class<?> clazz = Class.forName("com.applisto.appcloner.classes.AppClonerNative");
            Method m = clazz.getMethod("overrideBindAddress", String.class);
            m.invoke(null, address);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
