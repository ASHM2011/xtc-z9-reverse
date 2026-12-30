package com.alibaba.wireless.security.securitybody;

import android.content.Context;
import android.telephony.TelephonyManager;
/* renamed from: com.alibaba.wireless.security.securitybody.б  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
class C0086 {

    /* renamed from: а  reason: contains not printable characters */
    private static TelephonyManager f484 = null;

    /* renamed from: б  reason: contains not printable characters */
    private static volatile String f485 = null;

    /* renamed from: в  reason: contains not printable characters */
    private static volatile String f486 = null;

    /* renamed from: г  reason: contains not printable characters */
    private static final int f487 = 2;

    /* renamed from: д  reason: contains not printable characters */
    private static int f488;

    /* renamed from: е  reason: contains not printable characters */
    private static int f489;

    /* renamed from: ё  reason: contains not printable characters */
    private static Context f490;

    C0086() {
    }

    /* renamed from: а  reason: contains not printable characters */
    public static void m245(Context context) {
        if (context != null && f490 == null) {
            f490 = context;
        }
        if (context == null || f484 != null) {
            return;
        }
        try {
            f484 = (TelephonyManager) context.getSystemService("phone");
        } catch (Throwable unused) {
        }
    }
}
