package com.applisto.appcloner.classes.secondary.util;

import android.app.Activity;
import android.content.Context;
import android.view.ContextThemeWrapper;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class SystemServiceHook {
    private static boolean sInstalled;
    private static final String TAG = SystemServiceHook.class.getSimpleName();
    private static Map<String, Object> sServiceNames = new HashMap();
    private static Map<Class<?>, Object> sServiceClasses = new HashMap();

    public static void install(Context context, String name, Class<?> serviceClass, Object service) {
        Log.i(TAG, "install; ");
        if (!sInstalled) {
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook1.class);
            Hooking.addHookClass(Hook2.class);
            Hooking.addHookClass(Hook3.class);
            Log.i(TAG, "install; hooks installed");
            sInstalled = true;
        }
        sServiceNames.put(name, service);
        sServiceClasses.put(serviceClass, service);
        String str = TAG;
        Log.i(str, "install; name: " + name + ", serviceClass: " + serviceClass + ", service: " + service);
    }

    @HookReflectClass("android.app.ContextImpl")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @HookMethodBackup("getSystemService")
        @MethodParams({String.class})
        static Method getSystemServiceBackup1;
        @HookMethodBackup("getSystemService")
        @MethodParams({Class.class})
        static Method getSystemServiceBackup2;

        @MethodParams({String.class})
        @HookMethod("getSystemService")
        public static Object getSystemServiceHook(Object thiz, String name) throws Throwable {
            String str = SystemServiceHook.TAG;
            Log.i(str, "getSystemServiceHook; name: " + name);
            return SystemServiceHook.sServiceNames.containsKey(name) ? SystemServiceHook.sServiceNames.get(name) : Hooking.callInstanceOrigin(getSystemServiceBackup1, thiz, new Object[]{name});
        }

        @MethodParams({Class.class})
        @HookMethod("getSystemService")
        public static Object getSystemServiceHook(Object thiz, Class<?> serviceClass) throws Throwable {
            String str = SystemServiceHook.TAG;
            Log.i(str, "getSystemServiceHook; serviceClass: " + serviceClass);
            return SystemServiceHook.sServiceClasses.containsKey(serviceClass) ? SystemServiceHook.sServiceClasses.get(serviceClass) : Hooking.callInstanceOrigin(getSystemServiceBackup2, thiz, new Object[]{serviceClass});
        }
    }

    @HookClass(Activity.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @HookMethodBackup("getSystemService")
        @MethodParams({String.class})
        static Method getSystemServiceBackup;

        @MethodParams({String.class})
        @HookMethod("getSystemService")
        public static Object getSystemServiceHook(Object thiz, String name) throws Throwable {
            String str = SystemServiceHook.TAG;
            Log.i(str, "getSystemServiceHook; name: " + name);
            return SystemServiceHook.sServiceNames.containsKey(name) ? SystemServiceHook.sServiceNames.get(name) : Hooking.callInstanceOrigin(getSystemServiceBackup, thiz, new Object[]{name});
        }
    }

    @HookClass(ContextThemeWrapper.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook3 {
        @HookMethodBackup("getSystemService")
        @MethodParams({String.class})
        static Method getSystemServiceBackup;

        @MethodParams({String.class})
        @HookMethod("getSystemService")
        public static Object getSystemServiceHook(Object thiz, String name) throws Throwable {
            String str = SystemServiceHook.TAG;
            Log.i(str, "getSystemServiceHook; name: " + name);
            return SystemServiceHook.sServiceNames.containsKey(name) ? SystemServiceHook.sServiceNames.get(name) : Hooking.callInstanceOrigin(getSystemServiceBackup, thiz, new Object[]{name});
        }
    }
}
