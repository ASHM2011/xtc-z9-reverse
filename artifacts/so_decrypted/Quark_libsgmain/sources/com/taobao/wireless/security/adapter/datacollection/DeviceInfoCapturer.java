package com.taobao.wireless.security.adapter.datacollection;

import android.content.Context;
import com.alibaba.wireless.security.mainplugin.SecurityGuardMainPlugin;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class DeviceInfoCapturer {

    /* renamed from: а  reason: contains not printable characters */
    private static final String f595 = "1";

    /* renamed from: б  reason: contains not printable characters */
    private static final String f596 = "0";

    /* renamed from: в  reason: contains not printable characters */
    private static final int f597 = 0;

    /* renamed from: г  reason: contains not printable characters */
    private static final int f598 = 104;

    /* renamed from: д  reason: contains not printable characters */
    private static final int f599 = 105;

    /* renamed from: е  reason: contains not printable characters */
    private static final int f600 = 109;

    /* renamed from: ж  reason: contains not printable characters */
    private static final int f601 = 122;

    /* renamed from: з  reason: contains not printable characters */
    private static final int f602 = 123;

    /* renamed from: и  reason: contains not printable characters */
    private static final int f603 = 126;

    /* renamed from: й  reason: contains not printable characters */
    private static final int f604 = 130;

    /* renamed from: к  reason: contains not printable characters */
    private static final int f605 = 135;

    /* renamed from: л  reason: contains not printable characters */
    private static final int f606 = 146;

    /* renamed from: м  reason: contains not printable characters */
    private static final int f607 = 147;

    /* renamed from: н  reason: contains not printable characters */
    private static Context f608 = null;

    /* renamed from: о  reason: contains not printable characters */
    private static C0105 f609 = null;

    /* renamed from: п  reason: contains not printable characters */
    private static SecurityGuardMainPlugin f610 = null;

    /* renamed from: р  reason: contains not printable characters */
    private static volatile boolean f611 = false;

    /* renamed from: с  reason: contains not printable characters */
    private static Object f612 = null;

    /* renamed from: ё  reason: contains not printable characters */
    private static final int f613 = 121;

    private DeviceInfoCapturer() {
    }

    public static String doCommandForString(int i) {
        if (!f611) {
            synchronized (f612) {
                if (!f611) {
                    C0111.m353(f608);
                    C0106.m342(f608);
                    C0112.m355(f608);
                    f611 = true;
                }
            }
        }
        String str = null;
        if (i == 0) {
            str = C0111.m352("android.hardware.wifi") ? f595 : f596;
        } else if (i == f603) {
            str = m330();
        } else if (i == f604) {
            str = C0106.m339();
        } else if (i == f605) {
            str = C0112.m354();
        } else if (i == f606) {
            str = C0106.m341();
        } else if (i != f607) {
            switch (i) {
                case f613 /* 121 */:
                    str = m329();
                    break;
                case f601 /* 122 */:
                    str = C0111.m351();
                    break;
                case f602 /* 123 */:
                    str = C0111.m350();
                    break;
                default:
                    return str;
            }
        } else {
            str = m328();
        }
        return str;
    }

    public static void initialize(ISecurityGuardPlugin iSecurityGuardPlugin, C0105 c0105) {
        SecurityGuardMainPlugin securityGuardMainPlugin = (SecurityGuardMainPlugin) iSecurityGuardPlugin;
        f610 = securityGuardMainPlugin;
        f608 = securityGuardMainPlugin.getContext();
        f609 = c0105;
        f612 = new Object();
    }

    /* renamed from: а  reason: contains not printable characters */
    private static String m328() {
        Method declaredMethod;
        try {
            Class<?> cls = Class.forName("com.alibaba.wireless.security.open.SecurityGuardManager");
            if (cls == null || (declaredMethod = cls.getDeclaredMethod("getGlobalUserData", new Class[0])) == null) {
                return null;
            }
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: б  reason: contains not printable characters */
    private static String m329() {
        C0105 c0105 = f609;
        if (c0105 != null) {
            return c0105.m335();
        }
        return null;
    }

    /* renamed from: в  reason: contains not printable characters */
    private static String m330() {
        C0105 c0105 = f609;
        if (c0105 != null) {
            return c0105.m336(64);
        }
        return null;
    }
}
