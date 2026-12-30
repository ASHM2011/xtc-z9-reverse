package com.taobao.wireless.security.adapter.datareport;

import android.content.Context;
import android.util.Log;
import com.taobao.wireless.security.adapter.common.C0100;
import com.taobao.wireless.security.adapter.common.C0101;
import com.taobao.wireless.security.adapter.common.C0102;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class DataReportJniBridge {

    /* renamed from: а  reason: contains not printable characters */
    private static final boolean f633 = false;

    /* renamed from: б  reason: contains not printable characters */
    private static final String f634 = "DataReportJniBridge";

    /* renamed from: в  reason: contains not printable characters */
    private static volatile int f635;

    /* renamed from: г  reason: contains not printable characters */
    private static volatile int f636;

    /* renamed from: д  reason: contains not printable characters */
    private static Class f637;

    /* renamed from: е  reason: contains not printable characters */
    private static Method f638;

    /* renamed from: ж  reason: contains not printable characters */
    private static volatile int f639;

    /* renamed from: з  reason: contains not printable characters */
    private static volatile int f640;

    /* renamed from: и  reason: contains not printable characters */
    private static volatile int f641;

    /* renamed from: й  reason: contains not printable characters */
    private static Class f642;

    /* renamed from: к  reason: contains not printable characters */
    private static Class f643;

    /* renamed from: л  reason: contains not printable characters */
    private static Method f644;

    /* renamed from: м  reason: contains not printable characters */
    private static Method f645;

    /* renamed from: н  reason: contains not printable characters */
    private static Context f646;

    /* renamed from: ё  reason: contains not printable characters */
    private static volatile int f647;

    public static int accsAvaiableBridge() {
        if (f636 == 0) {
            synchronized (DataReportJniBridge.class) {
                if (f636 == 0) {
                    try {
                        f637 = Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.AccsAdapter");
                        Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.AccsListner");
                        f638 = f637.getMethod("registerListner", Context.class);
                        f635 = 1;
                    } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    }
                    f636 = 1;
                }
            }
        }
        return f635;
    }

    public static void initialize(Context context) {
        f646 = context;
    }

    public static int orangeAvailableBridge() {
        if (f640 == 0) {
            synchronized (DataReportJniBridge.class) {
                if (f640 == 0) {
                    try {
                        f642 = Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.OrangeAdapter");
                        Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.OrangeListener");
                        f644 = f642.getMethod("registerListener", Context.class);
                        f647 = 1;
                    } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    }
                    f640 = 1;
                }
            }
        }
        return f647;
    }

    public static int registerAccsListnerBridge() {
        try {
            if (accsAvaiableBridge() != 0 && f646 != null) {
                f638.invoke(f637, f646);
                return 1;
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int registerOrangeListenerBridge() {
        try {
            if (orangeAvailableBridge() != 0 && f646 != null) {
                f644.invoke(f642, f646);
                return 1;
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int registerWindVaneListenerBridge() {
        Exception e;
        int i = 1;
        try {
            if (windVaneCallBackAvailableBridge() != 0 && f646 != null) {
                f645.invoke(f643, f646);
                try {
                    Log.e(f634, "registerWindVaneListenerBridge invoke success !!!");
                    return 1;
                } catch (Exception e2) {
                    e = e2;
                    Log.e(f634, e.toString());
                    return i;
                }
            }
            return 0;
        } catch (Exception e3) {
            e = e3;
            i = 0;
        }
    }

    public static String sendReportBridge(String str, String str2, Map<String, String> map, byte[] bArr) {
        String str3;
        String str4;
        HashMap hashMap = new HashMap();
        if (C0100.m315(str2)) {
            hashMap.put("keyindex", str2);
        }
        if (map != null) {
            hashMap.putAll(map);
        }
        C0101 m320 = C0102.m320(str, hashMap, bArr, null, 11000, 11000);
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(m320.f572));
        sb.append("|");
        int i = m320.f572;
        if (i != 200) {
            if (i == 1002 && (str3 = m320.f573) != null && str3.length() > 0) {
                str4 = m320.f573;
            }
            return sb.toString();
        }
        str4 = m320.f571;
        sb.append(str4);
        return sb.toString();
    }

    public static String sendReportBridge(String str, String str2, byte[] bArr) {
        return sendReportBridge(str, str2, null, bArr);
    }

    public static String sendReportBridgeHttps(String str, String str2, byte[] bArr) {
        HashMap hashMap;
        String str3;
        String str4;
        if (C0100.m315(str2)) {
            hashMap = new HashMap();
            hashMap.put("keyindex", str2);
        } else {
            hashMap = null;
        }
        C0101 m320 = C0102.m320(str, hashMap, bArr, null, 11000, 11000);
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(m320.f572));
        sb.append("|");
        int i = m320.f572;
        if (i != 200) {
            if (i == 1002 && (str3 = m320.f573) != null && str3.length() > 0) {
                str4 = m320.f573;
            }
            return sb.toString();
        }
        str4 = m320.f571;
        sb.append(str4);
        return sb.toString();
    }

    public static int windVaneCallBackAvailableBridge() {
        if (f641 == 0) {
            synchronized (DataReportJniBridge.class) {
                if (f641 == 0) {
                    try {
                        f643 = Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.WindvaneAdapter");
                        Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.WindvaneListener");
                        f645 = f643.getMethod("registerWindVaneListener", Context.class);
                        f639 = 1;
                    } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    }
                    f641 = 1;
                }
            }
        }
        return f639;
    }
}
