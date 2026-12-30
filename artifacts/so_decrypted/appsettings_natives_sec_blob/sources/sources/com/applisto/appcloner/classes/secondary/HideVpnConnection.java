package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.GetNetworkInterfacesHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import java.net.NetworkInterface;
import java.net.SocketException;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class HideVpnConnection {
    private static final String TAG = HideVpnConnection.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        new GetNetworkInterfacesHook() { // from class: com.applisto.appcloner.classes.secondary.HideVpnConnection.1
            @Override // com.applisto.appcloner.classes.secondary.util.GetNetworkInterfacesHook
            protected boolean allowNetworkInterface(NetworkInterface networkInterface) {
                if (networkInterface.isVirtual()) {
                    String str = HideVpnConnection.TAG;
                    Log.i(str, "allowNetworkInterface; excluded virtual networkInterface: " + networkInterface);
                    return false;
                }
                try {
                    if (networkInterface.isPointToPoint()) {
                        String str2 = HideVpnConnection.TAG;
                        Log.i(str2, "allowNetworkInterface; excluded point-to-point networkInterface: " + networkInterface);
                        return false;
                    }
                } catch (SocketException e) {
                }
                String name = networkInterface.getName();
                if (name != null && name.startsWith("tun")) {
                    String str3 = HideVpnConnection.TAG;
                    Log.i(str3, "allowNetworkInterface; excluded tunnel networkInterface: " + networkInterface);
                    return false;
                }
                return true;
            }
        }.install();
    }
}
