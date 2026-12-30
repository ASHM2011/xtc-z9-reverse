package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.applisto.appcloner.classes.secondary.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisableAccessibilityAccess {
    private static final String TAG = DisableAccessibilityAccess.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        try {
            Method m = AccessibilityManager.class.getMethod("getInstance", Context.class);
            AccessibilityManager am = (AccessibilityManager) m.invoke(null, context);
            Field f = AccessibilityManager.class.getDeclaredField("mIsEnabled");
            f.setAccessible(true);
            f.set(am, false);
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }
}
