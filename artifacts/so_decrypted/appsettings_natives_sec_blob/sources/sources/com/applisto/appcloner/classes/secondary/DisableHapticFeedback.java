package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.os.Vibrator;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.SystemServiceHook;
import com.applisto.appcloner.classes.secondary.util.WindowManagerGlobalHook;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisableHapticFeedback {
    private static final String TAG = DisableHapticFeedback.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        try {
            new WindowManagerGlobalHook() { // from class: com.applisto.appcloner.classes.secondary.DisableHapticFeedback.1
                @Override // com.applisto.appcloner.classes.secondary.util.WindowManagerGlobalHook, com.applisto.appcloner.classes.secondary.util.GenericProxy, java.lang.reflect.InvocationHandler
                public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                    String name = method.getName();
                    if ("performHapticFeedback".equals(name)) {
                        return true;
                    }
                    return method.invoke(this.mOriginalInstance, args);
                }
            }.install();
            Vibrator v = (Vibrator) context.getSystemService("vibrator");
            Field serviceField = v.getClass().getDeclaredField("mService");
            serviceField.setAccessible(true);
            serviceField.set(v, null);
            SystemServiceHook.install(context, "vibrator", Vibrator.class, v);
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }
}
