package com.alibaba.wireless.security.middletierplugin;

import java.lang.reflect.Method;
/* renamed from: com.alibaba.wireless.security.middletierplugin.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0043 {

    /* renamed from: а  reason: contains not printable characters */
    private static Object f268;

    /* renamed from: б  reason: contains not printable characters */
    private static Method f269;

    /* renamed from: в  reason: contains not printable characters */
    private static Method f270;

    /* renamed from: а  reason: contains not printable characters */
    public static void m126() {
        try {
            Class<?> cls = Class.forName("com.alibaba.wireless.security.framework.SGApmMonitorManager");
            if (cls != null) {
                Method method = cls.getMethod("getInstance", new Class[0]);
                f269 = cls.getMethod("monitorStart", String.class);
                f270 = cls.getMethod("monitorEnd", String.class);
                if (method != null) {
                    f268 = method.invoke(cls, new Object[0]);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: б  reason: contains not printable characters */
    public static void m127(String str) {
        try {
            if (f268 == null || f270 == null) {
                return;
            }
            f270.invoke(f268, str);
        } catch (Exception unused) {
        }
    }

    /* renamed from: в  reason: contains not printable characters */
    public static void m128(String str) {
        try {
            if (f268 == null || f269 == null) {
                return;
            }
            f269.invoke(f268, str);
        } catch (Exception unused) {
        }
    }
}
