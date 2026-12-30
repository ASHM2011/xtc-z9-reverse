package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Handler;
import android.widget.TextView;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.NetworkUtils;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisableNetworkingWithoutVpn extends ActivityLifecycleListener {
    private static final String KEY = "disable_networking_without_vpn";
    private static final String TAG = DisableNetworkingWithoutVpn.class.getSimpleName();
    private ConnectivityManager mConnectivityManager;
    private Handler mHandler = new Handler();
    private BroadcastReceiver mNetworkChangeReceiver = new BroadcastReceiver() { // from class: com.applisto.appcloner.classes.secondary.DisableNetworkingWithoutVpn.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String str = DisableNetworkingWithoutVpn.TAG;
            Log.i(str, "onReceive; intent: " + intent);
            DisableNetworkingWithoutVpn.this.checkVpn(context);
        }
    };
    private Properties mStringsProperties;
    private Boolean mVpnActive;

    public void install(Context context, Properties stringsProperties) {
        Log.i(TAG, "install; ");
        this.mStringsProperties = stringsProperties;
        this.mConnectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(this.mNetworkChangeReceiver, intentFilter);
        init();
        checkVpn(context);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected int getActivityTimerDelayMillis() {
        return 10000;
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected void onActivityTimer(Activity activity) {
        checkVpn(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void checkVpn(Context context) {
        Log.i(TAG, "checkVpn; ");
        try {
            boolean vpnActive = isVpnActive();
            String str = TAG;
            Log.i(str, "checkVpn; vpnActive: " + vpnActive + ", mVpnActive: " + this.mVpnActive);
            if (this.mVpnActive == null || !this.mVpnActive.equals(Boolean.valueOf(vpnActive))) {
                if (vpnActive) {
                    Log.i(TAG, "checkVpn; enabling networking");
                    NetworkUtils.enableNetworking(KEY, this.mConnectivityManager);
                    showToast(context, this.mStringsProperties.getProperty("disable_networking_without_vpn_enabled_message").replace("%s", Utils.getAppName(context)));
                } else {
                    Log.i(TAG, "checkVpn; disabling networking");
                    NetworkUtils.disableNetworking(KEY, this.mConnectivityManager);
                    showToast(context, this.mStringsProperties.getProperty("disable_networking_without_vpn_disabled_message").replace("%s", Utils.getAppName(context)));
                }
                this.mVpnActive = Boolean.valueOf(vpnActive);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void showToast(Context context, String text) {
        Toast toast = Toast.makeText(context, text, 1);
        TextView textView = (TextView) toast.getView().findViewById(16908299);
        if (textView != null) {
            textView.setGravity(17);
        }
        toast.show();
    }

    private boolean isVpnActive() {
        List<NetworkInfo> connectedNetworks = new ArrayList<>();
        Network[] networks = this.mConnectivityManager.getAllNetworks();
        for (Network network : networks) {
            try {
                NetworkInfo networkInfo = this.mConnectivityManager.getNetworkInfo(network);
                if (networkInfo.isConnected()) {
                    connectedNetworks.add(networkInfo);
                }
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
        boolean vpnActive = false;
        for (NetworkInfo networkInfo2 : connectedNetworks) {
            vpnActive |= networkInfo2.getType() == 17;
        }
        return vpnActive;
    }
}
