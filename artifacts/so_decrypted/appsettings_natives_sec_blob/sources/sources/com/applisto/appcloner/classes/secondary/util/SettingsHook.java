package com.applisto.appcloner.classes.secondary.util;

import android.content.ContentResolver;
import android.content.Context;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
abstract class SettingsHook {
    private static boolean sInstalled;
    private static final String TAG = SettingsHook.class.getSimpleName();
    private static final Map<String, Object> sMap = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public SettingsHook(Context context, Class<?> clazz) {
        String str = TAG;
        Log.i(str, "SettingsHook; clazz: " + clazz);
        try {
            if (!sInstalled) {
                Hooking.initHooking(context);
                Hooking.addHookClass(Hook.class);
                sInstalled = true;
            }
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    public void setValue(String key, Object value) {
        sMap.put(key, value);
    }

    @HookReflectClass("android.provider.Settings$NameValueCache")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("getStringForUser")
        @MethodParams({ContentResolver.class, String.class, int.class})
        static Method getStringForUserBackup;

        @MethodParams({ContentResolver.class, String.class, int.class})
        @HookMethod("getStringForUser")
        public static String getStringForUserHook(Object thiz, ContentResolver cr, String name, int userHandle) throws Throwable {
            Log.i(SettingsHook.TAG, "getStringForUserHook; name: " + name);
            synchronized (SettingsHook.sMap) {
                if (SettingsHook.sMap.containsKey(name)) {
                    String res = "" + SettingsHook.sMap.get(name);
                    Log.i(SettingsHook.TAG, "getStringForUserHook; res: " + res);
                    return res;
                }
                return (String) Hooking.callInstanceOrigin(getStringForUserBackup, thiz, new Object[]{cr, name, Integer.valueOf(userHandle)});
            }
        }
    }
}
