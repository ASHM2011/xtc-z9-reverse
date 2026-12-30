package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.content.res.Configuration;
import android.telephony.TelephonyManager;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class EnableTvVersion {
    private static final String TAG = EnableTvVersion.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook1.class);
        Hooking.addHookClass(Hook2.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookReflectClass("android.telephony.TelephonyManager")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @HookMethod("isVoiceCapable")
        public static boolean isVoiceCapableHook(TelephonyManager thiz) {
            return false;
        }
    }

    @HookReflectClass("android.content.res.ResourcesImpl")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @HookMethodBackup("getConfiguration")
        static Method getConfigurationBackup;

        @HookMethod("getConfiguration")
        public static Configuration getConfigurationHook(Object thiz) throws Throwable {
            Configuration configuration = (Configuration) Hooking.callInstanceOrigin(getConfigurationBackup, thiz, new Object[0]);
            if (configuration != null) {
                configuration.navigation = 2;
            }
            return configuration;
        }
    }
}
