package com.alibaba.one.sdk;

import android.content.Context;
import android.net.Proxy;
import android.net.wifi.WifiManager;
import android.os.Build;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public final class h {
    private static Context a;
    private static WifiManager b;

    public static void a(Context context) {
        if (context != null && a == null) {
            a = context;
        }
        if (context == null || b != null) {
            return;
        }
        try {
            b = (WifiManager) context.getSystemService("wifi");
        } catch (Throwable unused) {
        }
    }

    public static boolean a() {
        if (Build.VERSION.SDK_INT > 14) {
            String property = System.getProperty("http.proxyHost");
            return property != null && property.length() > 0;
        }
        String host = Proxy.getHost(a);
        return host != null && host.length() > 0;
    }
}
