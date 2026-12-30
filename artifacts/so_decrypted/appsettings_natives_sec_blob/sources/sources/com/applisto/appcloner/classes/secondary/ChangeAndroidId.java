package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.SecureSettingsHook;
import com.applisto.appcloner.classes.secondary.util.SystemPropertiesOverride;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookReflectClass;
import java.lang.reflect.Field;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ChangeAndroidId {
    private static final String TAG = ChangeAndroidId.class.getSimpleName();
    private static String sAndroidId;
    private static String sBaseHashString;
    private static String sSerial;

    public static void install(Context context, int changeAndroidIdSeed, boolean randomAndroidId, String customAndroidId) {
        String str = TAG;
        Log.i(str, "install; changeAndroidIdSeed: " + changeAndroidIdSeed + ", randomAndroidId: " + randomAndroidId + ", customAndroidId: " + customAndroidId);
        try {
            Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception e) {
            Log.w(TAG, e);
        }
        if (TextUtils.isEmpty(customAndroidId)) {
            String s = changeAndroidIdSeed == 0 ? getBaseHashString(context) : Integer.toString(changeAndroidIdSeed);
            if (randomAndroidId) {
                try {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                    Bundle metaData = applicationInfo.metaData;
                    String cloneTimestamp = metaData.getString("com.applisto.appcloner.cloneTimestamp");
                    if (cloneTimestamp != null) {
                        s = cloneTimestamp;
                    }
                } catch (Exception e2) {
                    Log.w(TAG, e2);
                }
            }
            long hash = longHash(s);
            String str2 = TAG;
            Log.i(str2, "install; s: " + s + ", hash: " + hash);
            sAndroidId = String.format("%08x", Long.valueOf(hash));
            sSerial = Long.toString(Math.abs(hash) % 9999999999L);
        } else {
            String customAndroidId2 = Utils.substituteCloneNumber(context, customAndroidId);
            sAndroidId = customAndroidId2;
            sSerial = customAndroidId2;
        }
        String str3 = TAG;
        Log.i(str3, "install; sAndroidId: " + sAndroidId);
        String str4 = TAG;
        Log.i(str4, "install; sSerial: " + sSerial);
        SecureSettingsHook.getInstance(context).setValue("android_id", sAndroidId);
        try {
            Field f = Build.class.getDeclaredField("SERIAL");
            f.setAccessible(true);
            f.set(null, sSerial);
        } catch (Exception e3) {
            Log.w(TAG, e3);
        }
        SystemPropertiesOverride.overrideSystemProperty("ro.serialno", sSerial);
        if (Build.VERSION.SDK_INT >= 26) {
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook.class);
            Log.i(TAG, "install; hooks installed");
        }
    }

    @HookReflectClass("android.os.Build")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethod("getSerial")
        public static String getSerialHook() {
            Log.i(ChangeAndroidId.TAG, "getSerialHook; ");
            return ChangeAndroidId.sSerial;
        }

        public static String getSerialHook(Class clazz) {
            return getSerialHook();
        }
    }

    private static long longHash(String string) {
        long hash = 1125899906842597L;
        int l = string.length();
        for (int i = 0; i < l; i++) {
            hash = (31 * hash) + string.charAt(i);
        }
        return hash;
    }

    public static synchronized String getBaseHashString(Context context) {
        String str;
        synchronized (ChangeAndroidId.class) {
            if (sBaseHashString == null) {
                sBaseHashString = context.getPackageName();
                try {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                    long firstInstallTime = packageInfo.firstInstallTime;
                    if (firstInstallTime > 1571270400000L) {
                        sBaseHashString += firstInstallTime;
                    }
                } catch (Exception e) {
                    Log.w(TAG, e);
                }
                Log.i(TAG, "getBaseHashString; sBaseHashString: " + sBaseHashString);
            }
            str = sBaseHashString;
        }
        return str;
    }
}
