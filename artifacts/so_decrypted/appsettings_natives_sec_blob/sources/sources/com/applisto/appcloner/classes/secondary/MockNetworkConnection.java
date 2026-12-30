package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import com.applisto.appcloner.classes.secondary.util.GetNetworkInterfacesHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.ReflectionUtil;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class MockNetworkConnection {
    private static final String TAG = MockNetworkConnection.class.getSimpleName();
    public static Boolean sEthernetConnected;
    public static Boolean sMobileConnected;
    public static Boolean sWifiConnected;

    public static void install(Context context, String mockWifiConnection, String mockMobileConnection, String mockEthernetConnection) {
        String str = TAG;
        Log.i(str, "install; mockWifiConnection: " + mockWifiConnection + ", mockMobileConnection: " + mockMobileConnection + ", mockEthernetConnection: " + mockEthernetConnection);
        if ("CONNECTED".equals(mockWifiConnection)) {
            sWifiConnected = true;
        } else if ("DISCONNECTED".equals(mockWifiConnection)) {
            sWifiConnected = false;
        }
        if ("CONNECTED".equals(mockMobileConnection)) {
            sMobileConnected = true;
        } else if ("DISCONNECTED".equals(mockMobileConnection)) {
            sMobileConnected = false;
        }
        if ("CONNECTED".equals(mockEthernetConnection)) {
            sEthernetConnected = true;
        } else if ("DISCONNECTED".equals(mockEthernetConnection)) {
            sEthernetConnected = false;
        }
        String str2 = TAG;
        Log.i(str2, "install; sWifiConnected: " + sWifiConnected + ", sMobileConnected: " + sMobileConnected + ", sEthernetConnected: " + sEthernetConnected);
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook1.class);
        Hooking.addHookClass(Hook2.class);
        Hooking.addHookClass(Hook3.class);
        Hooking.addHookClass(Hook4.class);
        Log.i(TAG, "install; hooks installed");
        new GetNetworkInterfacesHook() { // from class: com.applisto.appcloner.classes.secondary.MockNetworkConnection.1
            @Override // com.applisto.appcloner.classes.secondary.util.GetNetworkInterfacesHook
            protected boolean allowNetworkInterface(NetworkInterface networkInterface) {
                String name = networkInterface.getName();
                if (name != null) {
                    if (MockNetworkConnection.sWifiConnected != null && !MockNetworkConnection.sWifiConnected.booleanValue() && name.startsWith("wlan")) {
                        String str3 = MockNetworkConnection.TAG;
                        Log.i(str3, "allowNetworkInterface; excluded networkInterface: " + networkInterface);
                        return false;
                    } else if (MockNetworkConnection.sMobileConnected != null && !MockNetworkConnection.sMobileConnected.booleanValue() && name.startsWith("rmnet")) {
                        String str4 = MockNetworkConnection.TAG;
                        Log.i(str4, "allowNetworkInterface; excluded networkInterface: " + networkInterface);
                        return false;
                    } else if (MockNetworkConnection.sEthernetConnected != null && !MockNetworkConnection.sEthernetConnected.booleanValue() && name.startsWith("eth")) {
                        String str5 = MockNetworkConnection.TAG;
                        Log.i(str5, "allowNetworkInterface; excluded networkInterface: " + networkInterface);
                        return false;
                    } else {
                        return true;
                    }
                }
                return true;
            }
        }.install();
    }

    @HookClass(WifiInfo.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @HookMethodBackup("getSupplicantState")
        static Method getSupplicantStateBackup;

        @HookMethod("getSupplicantState")
        public static SupplicantState getSupplicantStateHook(WifiInfo thiz) throws Throwable {
            String str = MockNetworkConnection.TAG;
            Log.i(str, "getSupplicantStateHook; thiz: " + thiz);
            if (MockNetworkConnection.sWifiConnected != null) {
                SupplicantState supplicantState = MockNetworkConnection.sWifiConnected.booleanValue() ? SupplicantState.COMPLETED : SupplicantState.DISCONNECTED;
                String str2 = MockNetworkConnection.TAG;
                Log.i(str2, "getSupplicantStateHook; returning supplicantState: " + supplicantState);
                return supplicantState;
            }
            return (SupplicantState) Hooking.callInstanceOrigin(getSupplicantStateBackup, thiz, new Object[0]);
        }
    }

    @HookClass(NetworkInfo.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @HookMethodBackup("getState")
        static Method getStateBackup;
        @HookMethodBackup("isConnected")
        static Method isConnectedBackup;
        @HookMethodBackup("isConnectedOrConnecting")
        static Method isConnectedOrConnectingBackup;

        @HookMethod("isConnected")
        public static boolean isConnectedHook(NetworkInfo thiz) throws Throwable {
            String str = MockNetworkConnection.TAG;
            Log.i(str, "isConnectedHook; thiz: " + thiz);
            if (thiz.getType() == 1 && MockNetworkConnection.sWifiConnected != null) {
                String str2 = MockNetworkConnection.TAG;
                Log.i(str2, "isConnectedHook; returning sWifiConnected: " + MockNetworkConnection.sWifiConnected);
                return MockNetworkConnection.sWifiConnected.booleanValue();
            } else if (thiz.getType() == 0 && MockNetworkConnection.sMobileConnected != null) {
                String str3 = MockNetworkConnection.TAG;
                Log.i(str3, "isConnectedHook; returning sMobileConnected: " + MockNetworkConnection.sMobileConnected);
                return MockNetworkConnection.sMobileConnected.booleanValue();
            } else if (thiz.getType() == 9 && MockNetworkConnection.sEthernetConnected != null) {
                String str4 = MockNetworkConnection.TAG;
                Log.i(str4, "isConnectedHook; returning sEthernetConnected: " + MockNetworkConnection.sEthernetConnected);
                return MockNetworkConnection.sEthernetConnected.booleanValue();
            } else {
                return ((Boolean) Hooking.callInstanceOrigin(isConnectedBackup, thiz, new Object[0])).booleanValue();
            }
        }

        @HookMethod("isConnectedOrConnecting")
        public static boolean isConnectedOrConnectingHook(NetworkInfo thiz) throws Throwable {
            String str = MockNetworkConnection.TAG;
            Log.i(str, "isConnectedOrConnectingHook; thiz: " + thiz);
            if (thiz.getType() == 1 && MockNetworkConnection.sWifiConnected != null) {
                String str2 = MockNetworkConnection.TAG;
                Log.i(str2, "isConnectedOrConnectingHook; returning sWifiConnected: " + MockNetworkConnection.sWifiConnected);
                return MockNetworkConnection.sWifiConnected.booleanValue();
            } else if (thiz.getType() == 0 && MockNetworkConnection.sMobileConnected != null) {
                String str3 = MockNetworkConnection.TAG;
                Log.i(str3, "isConnectedOrConnectingHook; returning sMobileConnected: " + MockNetworkConnection.sMobileConnected);
                return MockNetworkConnection.sMobileConnected.booleanValue();
            } else if (thiz.getType() == 9 && MockNetworkConnection.sEthernetConnected != null) {
                String str4 = MockNetworkConnection.TAG;
                Log.i(str4, "isConnectedOrConnectingHook; returning sEthernetConnected: " + MockNetworkConnection.sEthernetConnected);
                return MockNetworkConnection.sEthernetConnected.booleanValue();
            } else {
                return ((Boolean) Hooking.callInstanceOrigin(isConnectedOrConnectingBackup, thiz, new Object[0])).booleanValue();
            }
        }

        @HookMethod("getState")
        public static NetworkInfo.State getStateHook(NetworkInfo thiz) throws Throwable {
            String str = MockNetworkConnection.TAG;
            Log.i(str, "getStateHook; thiz: " + thiz);
            if (thiz.getType() == 1 && MockNetworkConnection.sWifiConnected != null) {
                NetworkInfo.State state = MockNetworkConnection.sWifiConnected.booleanValue() ? NetworkInfo.State.CONNECTED : NetworkInfo.State.DISCONNECTED;
                String str2 = MockNetworkConnection.TAG;
                Log.i(str2, "getStateHook; returning state: " + state);
                return state;
            } else if (thiz.getType() == 0 && MockNetworkConnection.sMobileConnected != null) {
                NetworkInfo.State state2 = MockNetworkConnection.sMobileConnected.booleanValue() ? NetworkInfo.State.CONNECTED : NetworkInfo.State.DISCONNECTED;
                String str3 = MockNetworkConnection.TAG;
                Log.i(str3, "getStateHook; returning state: " + state2);
                return state2;
            } else if (thiz.getType() == 9 && MockNetworkConnection.sEthernetConnected != null) {
                NetworkInfo.State state3 = MockNetworkConnection.sEthernetConnected.booleanValue() ? NetworkInfo.State.CONNECTED : NetworkInfo.State.DISCONNECTED;
                String str4 = MockNetworkConnection.TAG;
                Log.i(str4, "getStateHook; returning state: " + state3);
                return state3;
            } else {
                return (NetworkInfo.State) Hooking.callInstanceOrigin(getStateBackup, thiz, new Object[0]);
            }
        }
    }

    @HookClass(ConnectivityManager.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook3 {
        @HookMethodBackup("getActiveNetworkInfo")
        static Method getActiveNetworkInfoBackup;
        @HookMethodBackup("getNetworkCapabilities")
        @MethodParams({Network.class})
        static Method getNetworkCapabilitiesBackup;
        @HookMethodBackup("getNetworkInfo")
        @MethodParams({int.class})
        static Method getNetworkInfoBackup;

        @MethodParams({int.class})
        @HookMethod("getNetworkInfo")
        public static NetworkInfo getNetworkInfoHook(ConnectivityManager thiz, int networkType) throws Throwable {
            String str = MockNetworkConnection.TAG;
            Log.i(str, "getNetworkInfoHook; thiz: " + thiz + ", networkType: " + networkType);
            NetworkInfo networkInfo = (NetworkInfo) Hooking.callInstanceOrigin(getNetworkInfoBackup, thiz, new Object[]{Integer.valueOf(networkType)});
            if (networkInfo == null) {
                if (MockNetworkConnection.sWifiConnected != null && networkType == 1) {
                    return (NetworkInfo) ReflectionUtil.newInstance(NetworkInfo.class, 1, 0, "WIFI", "UNKNOWN");
                }
                if (MockNetworkConnection.sMobileConnected != null && networkType == 0) {
                    return (NetworkInfo) ReflectionUtil.newInstance(NetworkInfo.class, 0, 13, "MOBILE", "LTE");
                }
                if (MockNetworkConnection.sEthernetConnected != null && networkType == 9) {
                    return (NetworkInfo) ReflectionUtil.newInstance(NetworkInfo.class, 9, 0, "ETHERNET", "UNKNOWN");
                }
                return networkInfo;
            }
            return networkInfo;
        }

        @HookMethod("getActiveNetworkInfo")
        public static NetworkInfo getActiveNetworkInfoHook(ConnectivityManager thiz) throws Throwable {
            String str = MockNetworkConnection.TAG;
            Log.i(str, "getActiveNetworkInfoHook; thiz: " + thiz);
            NetworkInfo networkInfo = (NetworkInfo) Hooking.callInstanceOrigin(getActiveNetworkInfoBackup, thiz, new Object[0]);
            if (MockNetworkConnection.sWifiConnected != null) {
                if (MockNetworkConnection.sWifiConnected.booleanValue()) {
                    NetworkInfo networkInfo2 = (NetworkInfo) ReflectionUtil.newInstance(NetworkInfo.class, 1, 0, "WIFI", "UNKNOWN");
                    ReflectionUtil.invokeMethod(networkInfo2, "setDetailedState", NetworkInfo.DetailedState.CONNECTED, null, null);
                    ReflectionUtil.invokeMethod(networkInfo2, "setIsAvailable", true);
                    return networkInfo2;
                } else if (!MockNetworkConnection.sWifiConnected.booleanValue() && networkInfo != null && networkInfo.getType() == 1) {
                    networkInfo = null;
                }
            }
            if (MockNetworkConnection.sMobileConnected != null) {
                if (MockNetworkConnection.sMobileConnected.booleanValue()) {
                    NetworkInfo networkInfo3 = (NetworkInfo) ReflectionUtil.newInstance(NetworkInfo.class, 0, 13, "MOBILE", "LTE");
                    ReflectionUtil.invokeMethod(networkInfo3, "setDetailedState", NetworkInfo.DetailedState.CONNECTED, null, null);
                    ReflectionUtil.invokeMethod(networkInfo3, "setIsAvailable", true);
                    return networkInfo3;
                } else if (!MockNetworkConnection.sMobileConnected.booleanValue() && networkInfo != null && networkInfo.getType() == 0) {
                    networkInfo = null;
                }
            }
            if (MockNetworkConnection.sEthernetConnected != null) {
                if (MockNetworkConnection.sEthernetConnected.booleanValue()) {
                    NetworkInfo networkInfo4 = (NetworkInfo) ReflectionUtil.newInstance(NetworkInfo.class, 9, 0, "ETHERNET", "UNKNOWN");
                    ReflectionUtil.invokeMethod(networkInfo4, "setDetailedState", NetworkInfo.DetailedState.CONNECTED, null, null);
                    ReflectionUtil.invokeMethod(networkInfo4, "setIsAvailable", true);
                    return networkInfo4;
                } else if (!MockNetworkConnection.sEthernetConnected.booleanValue() && networkInfo != null && networkInfo.getType() == 9) {
                    return null;
                } else {
                    return networkInfo;
                }
            }
            return networkInfo;
        }

        @MethodParams({Network.class})
        @HookMethod("getNetworkCapabilities")
        public static NetworkCapabilities getNetworkCapabilitiesHook(ConnectivityManager thiz, Network network) throws Throwable {
            String str = MockNetworkConnection.TAG;
            Log.i(str, "getNetworkCapabilitiesHook; thiz: " + thiz + ", network: " + network);
            NetworkCapabilities capabilities = (NetworkCapabilities) Hooking.callInstanceOrigin(getNetworkCapabilitiesBackup, thiz, new Object[]{network});
            if (capabilities != null && Build.VERSION.SDK_INT >= 28) {
                if (MockNetworkConnection.sWifiConnected != null) {
                    ReflectionUtil.invokeMethod(capabilities, "setTransportType", 1, MockNetworkConnection.sWifiConnected);
                }
                if (MockNetworkConnection.sMobileConnected != null) {
                    ReflectionUtil.invokeMethod(capabilities, "setTransportType", 0, MockNetworkConnection.sMobileConnected);
                }
                if (MockNetworkConnection.sEthernetConnected != null) {
                    ReflectionUtil.invokeMethod(capabilities, "setTransportType", 3, MockNetworkConnection.sEthernetConnected);
                }
            }
            return capabilities;
        }
    }

    @HookClass(WifiManager.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook4 {
        @HookMethodBackup("isWifiEnabled")
        static Method isWifiEnabledBackup;

        @HookMethod("isWifiEnabled")
        public static boolean isWifiEnabledHook(WifiManager thiz) throws Throwable {
            String str = MockNetworkConnection.TAG;
            Log.i(str, "isWifiEnabledHook; thiz: " + thiz);
            if (MockNetworkConnection.sWifiConnected != null) {
                return MockNetworkConnection.sWifiConnected.booleanValue();
            }
            return ((Boolean) Hooking.callInstanceOrigin(isWifiEnabledBackup, thiz, new Object[0])).booleanValue();
        }
    }
}
