package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.telephony.SubscriptionInfo;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class HideSubscriptionInfo {
    private static final String TAG = HideSubscriptionInfo.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookClass(SubscriptionInfo.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethod("getSubscriptionId")
        public static int getSubscriptionIdHook(SubscriptionInfo thiz) {
            Log.i(HideSubscriptionInfo.TAG, "getSubscriptionIdHook; ");
            return 0;
        }

        @HookMethod("getIccId")
        public static int getIccIdHook(SubscriptionInfo thiz) {
            Log.i(HideSubscriptionInfo.TAG, "getIccIdHook; ");
            return 0;
        }

        @HookMethod("getDisplayName")
        public static CharSequence getDisplayNameHook(SubscriptionInfo thiz) {
            Log.i(HideSubscriptionInfo.TAG, "getDisplayNameHook; ");
            return "";
        }

        @HookMethod("getCarrierName")
        public static CharSequence getCarrierNameHook(SubscriptionInfo thiz) {
            Log.i(HideSubscriptionInfo.TAG, "getCarrierNameHook; ");
            return "";
        }

        @HookMethod("getNumber")
        public static String getNumberHook(SubscriptionInfo thiz) {
            Log.i(HideSubscriptionInfo.TAG, "getNumberHook; ");
            return "";
        }

        @HookMethod("getMcc")
        public static int getMccHook(SubscriptionInfo thiz) {
            Log.i(HideSubscriptionInfo.TAG, "getMccHook; ");
            return 0;
        }

        @HookMethod("getMnc")
        public static int getMncHook(SubscriptionInfo thiz) {
            Log.i(HideSubscriptionInfo.TAG, "getMncHook; ");
            return 0;
        }

        @HookMethod("getCountryIso")
        public static String getCountryIsoHook(SubscriptionInfo thiz) {
            Log.i(HideSubscriptionInfo.TAG, "getCountryIsoHook; ");
            return "";
        }

        @HookMethod("toString")
        public static String toStringoHook(SubscriptionInfo thiz) {
            Log.i(HideSubscriptionInfo.TAG, "toStringHook; ");
            return "";
        }
    }
}
