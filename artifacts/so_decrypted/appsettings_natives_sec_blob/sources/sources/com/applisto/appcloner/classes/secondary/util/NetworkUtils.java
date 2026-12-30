package com.applisto.appcloner.classes.secondary.util;

import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Build;
import java.lang.reflect.Constructor;
import java.util.HashSet;
import java.util.Set;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class NetworkUtils {
    private static final int DUMMY_NET_ID = 51;
    private static final int LOCAL_NET_ID = 99;
    private static final String TAG = NetworkUtils.class.getSimpleName();
    private static Set<String> sDisabledKeys = new HashSet();

    private static Network newNetwork(int netId) {
        try {
            Constructor<Network> constructor = Network.class.getConstructor(Integer.TYPE);
            return constructor.newInstance(Integer.valueOf(netId));
        } catch (Exception e) {
            Log.w(TAG, e);
            return null;
        }
    }

    public static void disableNetworking(String key, ConnectivityManager connectivityManager) {
        String str = TAG;
        Log.i(str, "disableNetworking; key: " + key);
        sDisabledKeys.add(key);
        boolean res = false;
        try {
            int netId = (Build.VERSION.SDK_INT < 25 || Build.VERSION.SDK_INT >= 28) ? LOCAL_NET_ID : DUMMY_NET_ID;
            String str2 = TAG;
            Log.i(str2, "disableNetworking; netId: " + netId);
            if (Build.VERSION.SDK_INT >= 23) {
                res = connectivityManager.bindProcessToNetwork(newNetwork(netId));
                if (!res) {
                    res = connectivityManager.bindProcessToNetwork(newNetwork(DUMMY_NET_ID));
                }
            } else {
                ConnectivityManager.setProcessDefaultNetwork(newNetwork(netId));
            }
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
        String str3 = TAG;
        Log.i(str3, "disableNetworking; res: " + res);
    }

    public static void enableNetworking(String key, ConnectivityManager connectivityManager) {
        String str = TAG;
        Log.i(str, "enableNetworking; key: " + key);
        sDisabledKeys.remove(key);
        if (sDisabledKeys.isEmpty()) {
            boolean res = false;
            try {
                if (Build.VERSION.SDK_INT >= 23) {
                    res = connectivityManager.bindProcessToNetwork(null);
                } else {
                    ConnectivityManager.setProcessDefaultNetwork(null);
                }
            } catch (Throwable t) {
                Log.w(TAG, t);
            }
            String str2 = TAG;
            Log.i(str2, "enableNetworking; res: " + res);
            return;
        }
        String str3 = TAG;
        Log.i(str3, "enableNetworking; not enabling networking; sDisabledKeys: " + sDisabledKeys);
    }
}
