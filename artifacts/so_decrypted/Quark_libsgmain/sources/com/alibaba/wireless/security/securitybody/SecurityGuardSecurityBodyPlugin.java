package com.alibaba.wireless.security.securitybody;

import android.content.Context;
import com.alibaba.wireless.security.framework.IRouterComponent;
import com.alibaba.wireless.security.framework.ISGPluginInfo;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.umid.IUMIDComponent;
import com.alibaba.wireless.security.open.umid.UMIDComponent;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class SecurityGuardSecurityBodyPlugin implements ISecurityGuardPlugin {
    public static final int FLAG_ENABLE_NETWORK = 1;
    public static ClassLoader sClassLoader = null;

    /* renamed from: д  reason: contains not printable characters */
    private static final String f442 = "SecurityBodyPlugin";

    /* renamed from: е  reason: contains not printable characters */
    private static final boolean f443 = false;

    /* renamed from: а  reason: contains not printable characters */
    private ConcurrentHashMap<Class, Object> f444 = null;

    /* renamed from: б  reason: contains not printable characters */
    private Context f445 = null;

    /* renamed from: в  reason: contains not printable characters */
    private ISGPluginInfo f446 = null;

    /* renamed from: г  reason: contains not printable characters */
    private IRouterComponent f447 = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alibaba.wireless.security.securitybody.SecurityGuardSecurityBodyPlugin$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public class RunnableC0074 implements Runnable {

        /* renamed from: а  reason: contains not printable characters */
        final /* synthetic */ ScheduledExecutorService f448;

        RunnableC0074(ScheduledExecutorService scheduledExecutorService) {
            this.f448 = scheduledExecutorService;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C0088.m270(SecurityGuardSecurityBodyPlugin.this.getRouter(), SecurityGuardSecurityBodyPlugin.this.getContext());
                C0091.m280(SecurityGuardSecurityBodyPlugin.this.getRouter(), SecurityGuardSecurityBodyPlugin.this.getContext());
                this.f448.shutdown();
            } catch (Throwable unused) {
            }
        }
    }

    public static ClassLoader getPluginClassLoader() {
        return sClassLoader;
    }

    /* renamed from: а  reason: contains not printable characters */
    private void m226(ConcurrentHashMap<Class, Object> concurrentHashMap) {
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
        }
        this.f444 = concurrentHashMap;
        new C0093().m284(this.f444, this);
    }

    public Context getContext() {
        return this.f445;
    }

    public <T> T getInterface(Class<T> cls) {
        T t;
        if (cls == null || (t = (T) this.f444.get(cls)) == null || !cls.isAssignableFrom(t.getClass())) {
            return null;
        }
        return t;
    }

    public IRouterComponent getRouter() {
        return this.f447;
    }

    public ISGPluginInfo getSGPluginInfo() {
        return this.f446;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:1|(2:3|(10:5|6|7|8|9|(2:11|12)(2:22|23)|13|(1:15)|16|17)(1:29))(1:31)|30|6|7|8|9|(0)(0)|13|(0)|16|17) */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public IRouterComponent onPluginLoaded(Context context, IRouterComponent iRouterComponent, ISGPluginInfo iSGPluginInfo, String str, Object... objArr) throws SecException {
        ConcurrentHashMap<Class, Object> concurrentHashMap;
        int i;
        boolean z;
        if (objArr.length >= 1) {
            i = ((Integer) objArr[0]).intValue();
            if (objArr.length >= 3) {
                z = ((Boolean) objArr[1]).booleanValue();
                concurrentHashMap = (ConcurrentHashMap) objArr[2];
                this.f445 = context;
                this.f447 = iRouterComponent;
                this.f446 = iSGPluginInfo;
                ApmSecurityBodyPluginAdapter.init();
                sClassLoader = getClass().getClassLoader();
                m226(concurrentHashMap);
                UMIDComponent.m205(this);
                if (z) {
                    System.loadLibrary(str);
                } else {
                    getRouter().doCommand(10103, new Object[0]);
                }
                if ((i & 1) != 0) {
                    ((UMIDComponent) this.f444.get(IUMIDComponent.class)).m206();
                }
                LifeCycle.init(context, iRouterComponent);
                SecurityBodyAdapter.initialize(getContext());
                InvocationHandlerAdapter.init(context, iRouterComponent);
                ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
                newSingleThreadScheduledExecutor.schedule(new RunnableC0074(newSingleThreadScheduledExecutor), 2L, TimeUnit.SECONDS);
                return iRouterComponent;
            }
            concurrentHashMap = null;
        } else {
            concurrentHashMap = null;
            i = 0;
        }
        z = false;
        this.f445 = context;
        this.f447 = iRouterComponent;
        this.f446 = iSGPluginInfo;
        ApmSecurityBodyPluginAdapter.init();
        sClassLoader = getClass().getClassLoader();
        m226(concurrentHashMap);
        UMIDComponent.m205(this);
        if (z) {
        }
        if ((i & 1) != 0) {
        }
        LifeCycle.init(context, iRouterComponent);
        SecurityBodyAdapter.initialize(getContext());
        InvocationHandlerAdapter.init(context, iRouterComponent);
        ScheduledExecutorService newSingleThreadScheduledExecutor2 = Executors.newSingleThreadScheduledExecutor();
        newSingleThreadScheduledExecutor2.schedule(new RunnableC0074(newSingleThreadScheduledExecutor2), 2L, TimeUnit.SECONDS);
        return iRouterComponent;
    }
}
