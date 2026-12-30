package com.alibaba.wireless.security.securitybody;

import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class ApmSecurityBodyPluginAdapter {

    /* renamed from: а  reason: contains not printable characters */
    private static Object f395;

    /* renamed from: б  reason: contains not printable characters */
    private static Method f396;

    /* renamed from: в  reason: contains not printable characters */
    private static Method f397;

    public static void init() {
        try {
            Class<?> cls = Class.forName("com.alibaba.wireless.security.framework.SGApmMonitorManager");
            if (cls != null) {
                Method method = cls.getMethod("getInstance", new Class[0]);
                f396 = cls.getMethod("monitorStart", String.class);
                f397 = cls.getMethod("monitorEnd", String.class);
                if (method != null) {
                    f395 = method.invoke(cls, new Object[0]);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void monitorEnd(String str) {
        try {
            if (f395 == null || f397 == null) {
                return;
            }
            f397.invoke(f395, str);
        } catch (Exception unused) {
        }
    }

    public static void monitorStart(String str) {
        try {
            if (f395 == null || f396 == null) {
                return;
            }
            f396.invoke(f395, str);
        } catch (Exception unused) {
        }
    }
}
