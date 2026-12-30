package com.alibaba.one.sdk;

import android.content.Context;
import android.telephony.TelephonyManager;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public final class f {
    private static TelephonyManager a;

    public static String a() {
        try {
            return a.getSimOperatorName();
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
}
