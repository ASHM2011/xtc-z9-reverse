package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.NetworkUtils;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisableAllNetworking {
    private static final String TAG = DisableAllNetworking.class.getSimpleName();
    private static final Handler sHandler = new Handler();
    private static Properties sStringsProperties;

    public static void install(final Context context, int disableDelay, int enableDelay, Properties stringsProperties) {
        String str = TAG;
        Log.i(str, "install; disableDelay: " + disableDelay + ", enableDelay: " + enableDelay);
        sStringsProperties = stringsProperties;
        if (disableDelay > 0) {
            sHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$DisableAllNetworking$EVpL3DBimiXrQYbFbR7FY2SD_lU
                @Override // java.lang.Runnable
                public final void run() {
                    DisableAllNetworking.disableNetworking(context);
                }
            }, disableDelay * 1000);
        } else {
            disableNetworking(context);
        }
        if (enableDelay > 0) {
            sHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$DisableAllNetworking$AaHdYMFljReTnkoGOl1PRhy74Vs
                @Override // java.lang.Runnable
                public final void run() {
                    DisableAllNetworking.enableNetworking(context);
                }
            }, (disableDelay + enableDelay) * 1000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void disableNetworking(Context context) {
        Log.i(TAG, "disableNetworking; ");
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkUtils.disableNetworking("disable_all_networking", connectivityManager);
            Toast.makeText(context, sStringsProperties.getProperty("disable_all_networking_disabled_message"), 0).show();
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void enableNetworking(Context context) {
        Log.i(TAG, "enableNetworking; ");
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkUtils.enableNetworking("disable_all_networking", connectivityManager);
            Toast.makeText(context, sStringsProperties.getProperty("disable_all_networking_enabled_message"), 0).show();
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }
}
