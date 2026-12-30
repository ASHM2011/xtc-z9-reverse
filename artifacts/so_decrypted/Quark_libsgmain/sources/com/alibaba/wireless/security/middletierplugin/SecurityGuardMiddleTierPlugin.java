package com.alibaba.wireless.security.middletierplugin;

import android.content.Context;
import android.util.Log;
import com.alibaba.wireless.security.framework.IRouterComponent;
import com.alibaba.wireless.security.framework.ISGPluginInfo;
import com.alibaba.wireless.security.middletierplugin.open.sensor.SensorUtil;
import com.alibaba.wireless.security.middletierplugin.г.а.C0046;
import com.alibaba.wireless.security.middletierplugin.г.а.C0050;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.middletier.MidBridge;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class SecurityGuardMiddleTierPlugin implements ISecurityGuardPlugin {
    public static ClassLoader sClassLoader;

    /* renamed from: а  reason: contains not printable characters */
    private ConcurrentHashMap<Class, Object> f65 = null;

    /* renamed from: б  reason: contains not printable characters */
    private Context f66 = null;

    /* renamed from: в  reason: contains not printable characters */
    private ISGPluginInfo f67 = null;

    /* renamed from: г  reason: contains not printable characters */
    private IRouterComponent f68 = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alibaba.wireless.security.middletierplugin.SecurityGuardMiddleTierPlugin$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public class RunnableC0014 implements Runnable {

        /* renamed from: а  reason: contains not printable characters */
        final /* synthetic */ boolean f69;

        /* renamed from: б  reason: contains not printable characters */
        final /* synthetic */ ExecutorService f70;

        RunnableC0014(boolean z, ExecutorService executorService) {
            this.f69 = z;
            this.f70 = executorService;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.f69) {
                    C0050.m158(SecurityGuardMiddleTierPlugin.this);
                }
                C0046.m147(SecurityGuardMiddleTierPlugin.this, SecurityGuardMiddleTierPlugin.this.f66);
                SensorUtil.init(SecurityGuardMiddleTierPlugin.this);
                MidBridge.init(SecurityGuardMiddleTierPlugin.this);
                this.f70.shutdown();
            } catch (Throwable unused) {
            }
        }
    }

    public static ClassLoader getPluginClassLoader() {
        return sClassLoader;
    }

    public static Object getProxyInstance(Class cls, InvocationHandler invocationHandler) {
        return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, invocationHandler);
    }

    /* renamed from: б  reason: contains not printable characters */
    private void m43() {
        try {
            Class<?> cls = Class.forName("com.alibaba.wireless.security.sgxdatainit.SGXDataInit");
            cls.getMethod("initPlugin", Context.class).invoke(cls.newInstance(), this.f66);
        } catch (Exception e) {
            Log.i("SGB", "SGXDataPlugin not exist is OK in taobao, call SGXDataPlugin.onPluginLoaded failed, " + e.getMessage());
        }
    }

    public Context getContext() {
        return this.f66;
    }

    public <T> T getInterface(Class<T> cls) {
        T t;
        if (cls == null || (t = (T) this.f65.get(cls)) == null || !cls.isAssignableFrom(t.getClass())) {
            return null;
        }
        return t;
    }

    public IRouterComponent getRouter() {
        return this.f68;
    }

    public ISGPluginInfo getSGPluginInfo() {
        return this.f67;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:1|(2:3|(11:5|6|(1:8)|9|10|11|12|(2:24|25)(2:14|15)|16|(1:18)|19))|32|6|(0)|9|10|11|12|(0)(0)|16|(0)|19|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public IRouterComponent onPluginLoaded(Context context, IRouterComponent iRouterComponent, ISGPluginInfo iSGPluginInfo, String str, Object... objArr) throws SecException {
        ConcurrentHashMap<Class, Object> concurrentHashMap;
        boolean z;
        if (objArr.length >= 1) {
            ((Integer) objArr[0]).intValue();
            if (objArr.length >= 3) {
                z = ((Boolean) objArr[1]).booleanValue();
                concurrentHashMap = (ConcurrentHashMap) objArr[2];
                this.f68 = iRouterComponent;
                this.f66 = context;
                this.f67 = iSGPluginInfo;
                if (concurrentHashMap == null) {
                    concurrentHashMap = new ConcurrentHashMap<>();
                }
                this.f65 = concurrentHashMap;
                C0043.m126();
                sClassLoader = getClass().getClassLoader();
                new C0045().m134(this.f65, this, context);
                if (z) {
                    try {
                        System.loadLibrary(str);
                    } catch (Throwable th) {
                        th.toString();
                        throw new SecException(103);
                    }
                } else {
                    getRouter().doCommand(10104, new Object[0]);
                }
                ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(1);
                newFixedThreadPool.execute(new RunnableC0014(z, newFixedThreadPool));
                if (!z) {
                    m43();
                }
                return iRouterComponent;
            }
        }
        concurrentHashMap = null;
        z = false;
        this.f68 = iRouterComponent;
        this.f66 = context;
        this.f67 = iSGPluginInfo;
        if (concurrentHashMap == null) {
        }
        this.f65 = concurrentHashMap;
        C0043.m126();
        sClassLoader = getClass().getClassLoader();
        new C0045().m134(this.f65, this, context);
        if (z) {
        }
        ExecutorService newFixedThreadPool2 = Executors.newFixedThreadPool(1);
        newFixedThreadPool2.execute(new RunnableC0014(z, newFixedThreadPool2));
        if (!z) {
        }
        return iRouterComponent;
    }
}
