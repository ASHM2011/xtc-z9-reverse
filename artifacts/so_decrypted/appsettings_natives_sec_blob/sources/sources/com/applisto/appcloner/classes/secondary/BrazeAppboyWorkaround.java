package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookReflectClass;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class BrazeAppboyWorkaround {
    private static final String TAG = BrazeAppboyWorkaround.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookReflectClass("com.appboy.configuration.AppboyConfigurationProvider")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethod("getAppboyApiKey")
        public static Object getAppboyApiKeyHook(Object thiz) {
            Log.i(BrazeAppboyWorkaround.TAG, "getAppboyApiKeyHook; ");
            return "";
        }
    }
}
