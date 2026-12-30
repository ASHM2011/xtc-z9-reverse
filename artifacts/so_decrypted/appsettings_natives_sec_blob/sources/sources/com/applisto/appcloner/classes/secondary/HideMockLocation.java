package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.SecureSettingsHook;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class HideMockLocation {
    private static final String TAG = HideMockLocation.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        SecureSettingsHook.getInstance(context).setValue("mock_location", "0");
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookClass(Location.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("getExtras")
        static Method getExtrasBackup;

        @HookMethod("isFromMockProvider")
        public static boolean isFromMockProviderHook(Location thiz) {
            Log.i(HideMockLocation.TAG, "isFromMockProviderHook; ");
            return false;
        }

        @HookMethod("getExtras")
        public static Bundle getExtrasHook(Location thiz) throws Throwable {
            Log.i(HideMockLocation.TAG, "getExtrasHook; ");
            Bundle bundle = (Bundle) Hooking.callInstanceOrigin(getExtrasBackup, thiz, new Object[0]);
            if (bundle != null) {
                bundle.remove("mockLocation");
            }
            return bundle;
        }
    }
}
