package com.alibaba.wireless.security.mainplugin;

import android.content.Context;
import com.alibaba.wireless.security.framework.IRouterComponent;
import com.alibaba.wireless.security.framework.ISGPluginInfo;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.umid.IUMIDComponent;
import com.alibaba.wireless.security.open.umid.UMIDComponent;
import com.taobao.wireless.security.adapter.common.SPUtility2;
import com.taobao.wireless.security.adapter.common.c;
import java.util.HashMap;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class SecurityGuardMainPlugin implements ISecurityGuardPlugin {
    public static ClassLoader sClassLoader;
    private HashMap<Class, Object> a = null;
    private boolean b = true;
    private boolean c = false;
    private Context d = null;
    private ISGPluginInfo e = null;
    private IRouterComponent f = null;
    private b g = new b();

    private void a() {
        this.a = new HashMap<>();
        this.g.a(this.a, this);
    }

    private void a(String str) {
        if (str == null) {
            return;
        }
        this.g.a(this.a, str, this);
    }

    public static ClassLoader getMainPluginClassLoader() {
        return sClassLoader;
    }

    public Context getContext() {
        return this.d;
    }

    public <T> T getInterface(Class<T> cls) {
        if (cls == null) {
            return null;
        }
        T t = (T) this.a.get(cls);
        if (t == null || !cls.isAssignableFrom(t.getClass())) {
            try {
                a(cls.getName());
                return (T) this.a.get(cls);
            } catch (Exception unused) {
                return null;
            }
        }
        return t;
    }

    public IRouterComponent getRouter() {
        return this.f;
    }

    public ISGPluginInfo getSGPluginInfo() {
        return this.e;
    }

    public IRouterComponent onPluginLoaded(Context context, IRouterComponent iRouterComponent, ISGPluginInfo iSGPluginInfo, String str, Object... objArr) throws SecException {
        String str2;
        String str3;
        int i;
        if (this.b) {
            this.d = context;
            this.e = iSGPluginInfo;
            try {
                sClassLoader = getClass().getClassLoader();
            } catch (Throwable unused) {
            }
            SPUtility2.init(context);
            c.a(context);
            a();
            UMIDComponent.a(this);
            this.f = new a();
            com.alibaba.wireless.security.open.edgecomputing.a.a(context, this.f, this);
            try {
                System.loadLibrary(str);
                String str4 = "";
                if (objArr.length >= 4 && (objArr[0] instanceof Integer) && (objArr[1] instanceof String) && (objArr[2] instanceof String)) {
                    i = ((Integer) objArr[0]).intValue();
                    str3 = (String) objArr[1];
                    str2 = (String) objArr[2];
                    if (objArr[3] instanceof String) {
                        str4 = (String) objArr[3];
                    }
                } else {
                    str2 = "";
                    str3 = "";
                    i = 0;
                }
                if ((i & 1) != 0) {
                    ((UMIDComponent) this.a.get(IUMIDComponent.class)).b();
                }
                int intValue = ((Integer) getRouter().doCommand(10101, new Object[]{context, Integer.valueOf(i), str3, str2, str4})).intValue();
                if (intValue != 0) {
                    throw new SecException(intValue);
                }
                this.b = false;
            } catch (Throwable th) {
                throw new SecException(th.toString(), 103);
            }
        }
        return this.f;
    }
}
