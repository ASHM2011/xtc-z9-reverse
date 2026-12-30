package com.applisto.appcloner.classes.secondary;

import android.app.Application;
import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.PathClassScanner;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class TokopediaSupport {
    private static final String TAG = TokopediaSupport.class.getSimpleName();
    private static Class sTimberWrapperClass;

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        final String packageName = context.getPackageName();
        sTimberWrapperClass = new PathClassScanner() { // from class: com.applisto.appcloner.classes.secondary.TokopediaSupport.1
            @Override // com.applisto.appcloner.classes.secondary.util.PathClassScanner
            protected boolean acceptClassName(String className) {
                return className.startsWith(packageName + ".");
            }

            @Override // com.applisto.appcloner.classes.secondary.util.PathClassScanner
            protected boolean acceptClass(Class<?> clazz) {
                try {
                    clazz.getMethod("init", Application.class);
                    return true;
                } catch (Exception e) {
                    return false;
                }
            }
        }.findClass();
        String str = TAG;
        Log.i(str, "install; sTimberWrapperClass: " + sTimberWrapperClass);
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        public static Class getHookClass() {
            return TokopediaSupport.sTimberWrapperClass;
        }

        @MethodParams({Application.class})
        @HookMethod("init")
        public static void init(Application application) {
            String str = TokopediaSupport.TAG;
            Log.i(str, "init; application: " + application);
        }
    }
}
