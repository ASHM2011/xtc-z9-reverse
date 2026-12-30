package com.alibaba.wireless.security.securitybody;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Build;
/* renamed from: com.alibaba.wireless.security.securitybody.в  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
class C0087 {

    /* renamed from: а  reason: contains not printable characters */
    private static Context f491 = null;

    /* renamed from: б  reason: contains not printable characters */
    private static WifiManager f492 = null;

    /* renamed from: в  reason: contains not printable characters */
    private static final String f493 = "02:00:00:00:00:00";

    /* renamed from: г  reason: contains not printable characters */
    private static final String f494 = "00:00:00:00:00:00";

    C0087() {
    }

    /* renamed from: а  reason: contains not printable characters */
    public static boolean m246() {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        Context context = f491;
        return context != null && context.checkSelfPermission("android.permission.INTERNET") == 0;
    }

    /* renamed from: б  reason: contains not printable characters */
    public static void m247(Context context) {
        if (context != null && f491 == null) {
            f491 = context;
        }
        if (context == null || f492 != null) {
            return;
        }
        try {
            f492 = (WifiManager) context.getSystemService("wifi");
        } catch (Throwable unused) {
        }
    }

    /* renamed from: в  reason: contains not printable characters */
    public static boolean m248(String str) {
        return (str == null || str.equalsIgnoreCase(f493) || str.equalsIgnoreCase(f494)) ? false : true;
    }
}
