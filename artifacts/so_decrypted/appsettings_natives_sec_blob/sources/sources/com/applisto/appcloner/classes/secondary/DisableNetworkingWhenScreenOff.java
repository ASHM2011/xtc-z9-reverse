package com.applisto.appcloner.classes.secondary;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.PowerManager;
import android.widget.TextView;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.NetworkUtils;
import com.applisto.appcloner.classes.secondary.util.Utils;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisableNetworkingWhenScreenOff {
    private static final String KEY = "disable_networking_when_screen_off";
    private static final String TAG = DisableNetworkingWhenScreenOff.class.getSimpleName();
    private ConnectivityManager mConnectivityManager;
    private Handler mHandler = new Handler();
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.applisto.appcloner.classes.secondary.DisableNetworkingWhenScreenOff.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String str = DisableNetworkingWhenScreenOff.TAG;
            Log.i(str, "onReceive; intent: " + intent);
            if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                DisableNetworkingWhenScreenOff.this.disableNetworking(context);
            } else if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                DisableNetworkingWhenScreenOff.this.enableNetworking(context);
            }
        }
    };
    private Properties mStringsProperties;
    private Boolean mVpnActive;

    public void install(Context context, Properties stringsProperties) {
        Log.i(TAG, "install; ");
        this.mStringsProperties = stringsProperties;
        this.mConnectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        context.registerReceiver(this.mReceiver, intentFilter);
        try {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            if (powerManager != null && !powerManager.isScreenOn()) {
                disableNetworking(context);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disableNetworking(Context context) {
        Log.i(TAG, "disableNetworking; ");
        NetworkUtils.disableNetworking(KEY, this.mConnectivityManager);
        showToast(context, this.mStringsProperties.getProperty("disable_all_networking_disabled_message").replace("%s", Utils.getAppName(context)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableNetworking(Context context) {
        Log.i(TAG, "enableNetworking; ");
        NetworkUtils.enableNetworking(KEY, this.mConnectivityManager);
        showToast(context, this.mStringsProperties.getProperty("disable_all_networking_enabled_message").replace("%s", Utils.getAppName(context)));
    }

    private void showToast(Context context, String text) {
        Toast toast = Toast.makeText(context, text, 1);
        TextView textView = (TextView) toast.getView().findViewById(16908299);
        if (textView != null) {
            textView.setGravity(17);
        }
        toast.show();
    }
}
