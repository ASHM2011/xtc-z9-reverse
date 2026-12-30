package com.taobao.wireless.security.adapter.datacollection;

import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.taobao.wireless.security.adapter.common.SPUtility2;
import com.taobao.wireless.security.adapter.datareport.DataReportJniBridge;
/* renamed from: com.taobao.wireless.security.adapter.datacollection.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0105 {

    /* renamed from: б  reason: contains not printable characters */
    private static final String f614 = "DataCollectionData";

    /* renamed from: в  reason: contains not printable characters */
    private static final String f615 = "key_nick";

    /* renamed from: г  reason: contains not printable characters */
    private static final Object f616 = new Object();

    /* renamed from: д  reason: contains not printable characters */
    private static final Object f617 = new Object();

    /* renamed from: е  reason: contains not printable characters */
    private static volatile C0105 f618;

    /* renamed from: а  reason: contains not printable characters */
    private ISecurityGuardPlugin f619;

    private C0105(ISecurityGuardPlugin iSecurityGuardPlugin) {
        this.f619 = iSecurityGuardPlugin;
        DeviceInfoCapturer.initialize(iSecurityGuardPlugin, this);
        DataReportJniBridge.initialize(iSecurityGuardPlugin.getContext());
    }

    /* renamed from: а  reason: contains not printable characters */
    public static C0105 m331(ISecurityGuardPlugin iSecurityGuardPlugin) {
        if (f618 == null) {
            synchronized (C0105.class) {
                if (f618 == null) {
                    f618 = new C0105(iSecurityGuardPlugin);
                }
            }
        }
        return f618;
    }

    /* renamed from: г  reason: contains not printable characters */
    private String m332() {
        return "unknown";
    }

    /* renamed from: д  reason: contains not printable characters */
    private String m333() {
        try {
            return (String) Class.forName("com.taobao.login4android.Login").getMethod("getNick", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ж  reason: contains not printable characters */
    private void m334(int i) {
        this.f619.getRouter().doCommand(10901, new Object[]{Integer.valueOf(i)});
    }

    /* renamed from: б  reason: contains not printable characters */
    public String m335() {
        return m336(0);
    }

    /* renamed from: в  reason: contains not printable characters */
    public String m336(int i) {
        String str;
        synchronized (f616) {
            str = null;
            try {
                if ((i & 64) != 0) {
                    str = m332();
                } else if (i == 0) {
                    str = m333();
                }
                if (str == null || str.length() == 0) {
                    String str2 = f615;
                    if (i != 0) {
                        str2 = f615 + "_" + i;
                    }
                    str = SPUtility2.readFromSPUnified(f614, str2, "");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* renamed from: е  reason: contains not printable characters */
    public boolean m337(String str) {
        return m338(0, str);
    }

    /* renamed from: ё  reason: contains not printable characters */
    public boolean m338(int i, String str) {
        boolean z;
        String m336 = m336(i);
        synchronized (f616) {
            if (str == null) {
                str = "";
            }
            String str2 = f615;
            if (i != 0) {
                str2 = f615 + "_" + i;
            }
            z = !str.equals(m336) && SPUtility2.saveToSPUnified(f614, str2, str, true);
        }
        if (z) {
            m334(i);
            return true;
        }
        return false;
    }
}
