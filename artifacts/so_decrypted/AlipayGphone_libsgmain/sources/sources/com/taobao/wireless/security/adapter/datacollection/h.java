package com.taobao.wireless.security.adapter.datacollection;

import android.content.Context;
import android.telephony.TelephonyManager;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class h {
    private static TelephonyManager a;

    public static String a() {
        String deviceId;
        try {
            TelephonyManager telephonyManager = a;
            if (telephonyManager == null || (deviceId = telephonyManager.getDeviceId()) == null) {
                return null;
            }
            if (deviceId.length() != 0) {
                return deviceId;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static void a(Context context) {
        if (context == null || a != null) {
            return;
        }
        try {
            a = (TelephonyManager) context.getSystemService("phone");
        } catch (Throwable unused) {
        }
    }

    public static String b() {
        String subscriberId;
        try {
            TelephonyManager telephonyManager = a;
            if (telephonyManager == null || (subscriberId = telephonyManager.getSubscriberId()) == null) {
                return null;
            }
            if (subscriberId.length() != 0) {
                return subscriberId;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String c() {
        try {
            return a.getSimSerialNumber();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String d() {
        String networkOperatorName;
        try {
            TelephonyManager telephonyManager = a;
            if (telephonyManager == null || (networkOperatorName = telephonyManager.getNetworkOperatorName()) == null) {
                return null;
            }
            if (networkOperatorName.length() != 0) {
                return networkOperatorName;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String e() {
        TelephonyManager telephonyManager = a;
        if (telephonyManager != null) {
            try {
                switch (telephonyManager.getNetworkType()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        return "2g";
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return "3g";
                    case 13:
                        return "4g";
                    default:
                        return "unknown";
                }
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }
}
