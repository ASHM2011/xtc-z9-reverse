package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisableLogcatLogging {
    private static final String TAG = DisableLogcatLogging.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        try {
            Class<?> clazz = Class.forName("com.applisto.appcloner.classes.AppClonerNative");
            Method m = clazz.getMethod("disableLogcatLogging", new Class[0]);
            m.invoke(null, new Object[0]);
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookReflectClass("android.util.Log")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @MethodParams({String.class, String.class})
        @HookMethod("v")
        public static int vHook1(String tag, String msg) {
            return 0;
        }

        @MethodParams({String.class, String.class, Throwable.class})
        @HookMethod("v")
        public static int vHook2(String tag, String msg, Throwable tr) {
            return 0;
        }

        @MethodParams({String.class, String.class})
        @HookMethod("d")
        public static int dHook1(String tag, String msg) {
            return 0;
        }

        @MethodParams({String.class, String.class, Throwable.class})
        @HookMethod("d")
        public static int dHook2(String tag, String msg, Throwable tr) {
            return 0;
        }

        @MethodParams({String.class, String.class})
        @HookMethod("i")
        public static int iHook1(String tag, String msg) {
            return 0;
        }

        @MethodParams({String.class, String.class, Throwable.class})
        @HookMethod("i")
        public static int iHook2(String tag, String msg, Throwable tr) {
            return 0;
        }

        @MethodParams({String.class, String.class})
        @HookMethod("w")
        public static int wHook1(String tag, String msg) {
            return 0;
        }

        @MethodParams({String.class, String.class, Throwable.class})
        @HookMethod("w")
        public static int wHook2(String tag, String msg, Throwable tr) {
            return 0;
        }

        @MethodParams({String.class, Throwable.class})
        @HookMethod("w")
        public static int wHook3(String tag, Throwable tr) {
            return 0;
        }

        @MethodParams({String.class, String.class})
        @HookMethod("e")
        public static int eHook1(String tag, String msg) {
            return 0;
        }

        @MethodParams({String.class, String.class, Throwable.class})
        @HookMethod("e")
        public static int eHook2(String tag, String msg, Throwable tr) {
            return 0;
        }

        @MethodParams({int.class, String.class, String.class, Throwable.class, boolean.class, boolean.class})
        @HookMethod("wtf")
        public static int wtfHook(int logId, String tag, String msg, Throwable tr, boolean localStack, boolean system) {
            return 0;
        }

        @MethodParams({int.class, String.class, String.class, boolean.class})
        @HookMethod("wtfQuiet")
        public static void wtfQuietHook(int logId, String tag, String msg, boolean system) {
        }

        @MethodParams({int.class, String.class, String.class})
        @HookMethod("println")
        public static int printlnHook(int priority, String tag, String msg) {
            return 0;
        }
    }
}
