package com.taobao.wireless.security.adapter.datacollection;

import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.taobao.wireless.security.adapter.common.SPUtility2;
import com.taobao.wireless.security.adapter.datareport.DataReportJniBridge;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class b {
    private static final Object a = new Object();
    private static final Object b = new Object();
    private static b d;
    private ISecurityGuardPlugin c;

    private b(ISecurityGuardPlugin iSecurityGuardPlugin) {
        this.c = iSecurityGuardPlugin;
        DeviceInfoCapturer.initialize(this.c, this);
        DataReportJniBridge.initialize(iSecurityGuardPlugin.getContext());
    }

    public static b a(ISecurityGuardPlugin iSecurityGuardPlugin) {
        if (d == null) {
            synchronized (b.class) {
                if (d == null) {
                    d = new b(iSecurityGuardPlugin);
                }
            }
        }
        return d;
    }

    private String b() {
        try {
            return (String) Class.forName("com.taobao.login4android.Login").getMethod("getNick", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    private void b(int i) {
        this.c.getRouter().doCommand(10901, new Object[]{Integer.valueOf(i)});
    }

    private String c() {
        Object invoke;
        try {
            if (!"com.autonavi.minimap".equalsIgnoreCase(f.a()) && (invoke = Class.forName("com.alipay.mobile.framework.LauncherApplicationAgent").getMethod("getInstance", new Class[0]).invoke(null, new Object[0])) != null) {
                Object invoke2 = invoke.getClass().getMethod("getMicroApplicationContext", new Class[0]).invoke(invoke, new Object[0]);
                Method method = invoke2.getClass().getMethod("getExtServiceByInterface", String.class);
                Class<?> cls = Class.forName("com.alipay.mobile.framework.service.ext.security.AccountService");
                return (String) cls.getMethod("getCurrentLoginLogonId", new Class[0]).invoke(method.invoke(invoke2, cls.getName()), new Object[0]);
            }
        } catch (Exception e) {
            e.toString();
        }
        return null;
    }

    public String a() {
        return a(0);
    }

    public String a(int i) {
        String str;
        synchronized (a) {
            str = null;
            try {
                if ((i & 64) != 0) {
                    str = c();
                } else if (i == 0) {
                    str = b();
                }
                if (str == null || str.length() == 0) {
                    String str2 = "key_nick";
                    if (i != 0) {
                        str2 = "key_nick_" + i;
                    }
                    str = SPUtility2.readFromSPUnified("DataCollectionData", str2, "");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public boolean a(int i, String str) {
        boolean z;
        String a2 = a(i);
        synchronized (a) {
            if (str == null) {
                str = "";
            }
            String str2 = "key_nick";
            if (i != 0) {
                try {
                    str2 = "key_nick_" + i;
                } catch (Throwable th) {
                    throw th;
                }
            }
            z = !str.equals(a2) && SPUtility2.saveToSPUnified("DataCollectionData", str2, str, true);
        }
        if (z) {
            b(i);
            return true;
        }
        return false;
    }

    public boolean a(String str) {
        return a(0, str);
    }
}
