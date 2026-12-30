package com.alibaba.one.sdk;

import android.content.Context;
import android.telephony.TelephonyManager;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public final class a {
    private static TelephonyManager a = null;
    private static Context b = null;
    private static boolean c = false;

    public static void a(Context context) {
        if (context == null || a != null) {
            return;
        }
        b = context;
    }
}
