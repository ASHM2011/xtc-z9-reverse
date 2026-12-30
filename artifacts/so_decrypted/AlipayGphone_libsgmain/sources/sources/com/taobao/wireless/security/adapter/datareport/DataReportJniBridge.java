package com.taobao.wireless.security.adapter.datareport;

import android.content.Context;
import com.taobao.wireless.security.adapter.common.a;
import com.taobao.wireless.security.adapter.common.b;
import com.taobao.wireless.security.adapter.common.c;
import com.taobao.wireless.security.adapter.common.d;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class DataReportJniBridge {
    private static int a;
    private static int b;
    private static Class c;
    private static Method d;
    private static int e;
    private static int f;
    private static Class g;
    private static Method h;
    private static Context i;

    public static int accsAvaiableBridge() {
        if (b == 0) {
            synchronized (DataReportJniBridge.class) {
                if (b == 0) {
                    try {
                        c = Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.AccsAdapter");
                        Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.AccsListner");
                        d = c.getMethod("registerListner", Context.class);
                        a = 1;
                    } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    }
                    b = 1;
                }
            }
        }
        return a;
    }

    public static void initialize(Context context) {
        i = context;
        d.a(context);
    }

    public static int mtopAvaiableBridge() {
        return d.a();
    }

    public static int orangeAvailableBridge() {
        if (f == 0) {
            synchronized (DataReportJniBridge.class) {
                if (f == 0) {
                    try {
                        g = Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.OrangeAdapter");
                        Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.OrangeListener");
                        h = g.getMethod("registerListener", Context.class);
                        e = 1;
                    } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    }
                    f = 1;
                }
            }
        }
        return e;
    }

    public static int registerAccsListnerBridge() {
        try {
            if (accsAvaiableBridge() == 0 || i == null) {
                return 0;
            }
            d.invoke(c, i);
            return 1;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int registerOrangeListenerBridge() {
        try {
            if (orangeAvailableBridge() == 0 || i == null) {
                return 0;
            }
            h.invoke(g, i);
            return 1;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String sendReportBridge(String str, String str2, byte[] bArr) {
        HashMap hashMap;
        String str3;
        if (a.b(str2)) {
            hashMap = new HashMap();
            hashMap.put("keyindex", str2);
        } else {
            hashMap = null;
        }
        b a2 = c.a(str, hashMap, bArr, null, 11000, 11000);
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(a2.b));
        sb.append("|");
        if (a2.b != 200) {
            if (a2.b == 1002 && a2.c != null && a2.c.length() > 0) {
                str3 = a2.c;
            }
            return sb.toString();
        }
        str3 = a2.a;
        sb.append(str3);
        return sb.toString();
    }

    public static String sendReportBridgeHttps(String str, String str2, byte[] bArr) {
        HashMap hashMap;
        String str3;
        if (a.b(str2)) {
            hashMap = new HashMap();
            hashMap.put("keyindex", str2);
        } else {
            hashMap = null;
        }
        b a2 = c.a(str, hashMap, bArr, null, 11000, 11000);
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(a2.b));
        sb.append("|");
        if (a2.b != 200) {
            if (a2.b == 1002 && a2.c != null && a2.c.length() > 0) {
                str3 = a2.c;
            }
            return sb.toString();
        }
        str3 = a2.a;
        sb.append(str3);
        return sb.toString();
    }

    public static String sendReportBridgeMtop(String str, String str2, String str3, Map<String, String> map, byte[] bArr) {
        return d.a(str, str2, str3, map, bArr);
    }
}
