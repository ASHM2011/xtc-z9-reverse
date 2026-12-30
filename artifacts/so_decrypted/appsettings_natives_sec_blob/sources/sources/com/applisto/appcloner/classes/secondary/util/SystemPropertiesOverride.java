package com.applisto.appcloner.classes.secondary.util;

import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class SystemPropertiesOverride {
    private static boolean sInstalled;
    private static final String TAG = SystemPropertiesOverride.class.getSimpleName();
    private static final Map<String, Object> sOverrides = new HashMap();

    public static void overrideSystemProperty(String key, String value) {
        String str = TAG;
        Log.i(str, "overrideSystemProperty; key: " + key + ", value: " + value);
        if (!sInstalled) {
            Hooking.initHooking(Utils.getApplication());
            Hooking.addHookClass(Hook.class);
            Log.i(TAG, "install; hooks installed");
            sInstalled = true;
        }
        sOverrides.put(key, value);
    }

    @HookReflectClass("android.os.SystemProperties")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("get")
        @MethodParams({String.class})
        static Method getBackup1;
        @HookMethodBackup("get")
        @MethodParams({String.class, String.class})
        static Method getBackup2;

        @MethodParams({String.class})
        @HookMethod("get")
        public static String getHook1(String key) throws Throwable {
            if (SystemPropertiesOverride.sOverrides.containsKey(key)) {
                String str = SystemPropertiesOverride.TAG;
                Log.i(str, "getHook1; returning overridden value for key: " + key);
                return (String) SystemPropertiesOverride.sOverrides.get(key);
            }
            return (String) Hooking.callStaticOrigin(getBackup1, new Object[]{key});
        }

        public static String getHook1(Class clazz, String key) throws Throwable {
            return getHook1(key);
        }

        @MethodParams({String.class, String.class})
        @HookMethod("get")
        public static String getHook2(String key, String def) throws Throwable {
            if (SystemPropertiesOverride.sOverrides.containsKey(key)) {
                String str = SystemPropertiesOverride.TAG;
                Log.i(str, "getHook2; returning overridden value for key: " + key);
                return (String) SystemPropertiesOverride.sOverrides.get(key);
            }
            return (String) Hooking.callStaticOrigin(getBackup2, new Object[]{key, def});
        }

        public static String getHook2(Class clazz, String key, String def) throws Throwable {
            return getHook2(key, def);
        }
    }
}
