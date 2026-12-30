package com.alibaba.wireless.security.middletierplugin.г.а;

import com.alibaba.wireless.security.framework.IRouterComponent;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* renamed from: com.alibaba.wireless.security.middletierplugin.г.а.б  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0050 {

    /* renamed from: а  reason: contains not printable characters */
    private static final boolean f297 = false;

    /* renamed from: б  reason: contains not printable characters */
    private static final String f298 = "[NE-JAVA]";

    /* renamed from: в  reason: contains not printable characters */
    private static IRouterComponent f299;

    /* renamed from: г  reason: contains not printable characters */
    private static Executor f300;

    /* renamed from: д  reason: contains not printable characters */
    private static Boolean f301;

    /* renamed from: com.alibaba.wireless.security.middletierplugin.г.а.б$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    static class ThreadFactoryC0051 implements ThreadFactory {
        ThreadFactoryC0051() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "SGNE");
        }
    }

    /* renamed from: com.alibaba.wireless.security.middletierplugin.г.а.б$б  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    static class RunnableC0052 implements Runnable {

        /* renamed from: а  reason: contains not printable characters */
        final /* synthetic */ C0053 f302;

        RunnableC0052(C0053 c0053) {
            this.f302 = c0053;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C0050.f299.doCommand(13701, new Object[]{this.f302.m164(), Integer.valueOf(this.f302.m159()), Integer.valueOf(this.f302.m160()), Integer.valueOf(this.f302.m161()), Long.valueOf(this.f302.m162()), Long.valueOf(this.f302.m163())});
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.alibaba.wireless.security.middletierplugin.г.а.б$в  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public static class C0053 {

        /* renamed from: а  reason: contains not printable characters */
        String f303;

        /* renamed from: б  reason: contains not printable characters */
        int f304;

        /* renamed from: в  reason: contains not printable characters */
        int f305;

        /* renamed from: г  reason: contains not printable characters */
        int f306;

        /* renamed from: д  reason: contains not printable characters */
        long f307;

        /* renamed from: е  reason: contains not printable characters */
        long f308;

        /* renamed from: а  reason: contains not printable characters */
        public int m159() {
            return this.f304;
        }

        /* renamed from: б  reason: contains not printable characters */
        public int m160() {
            return this.f305;
        }

        /* renamed from: в  reason: contains not printable characters */
        public int m161() {
            return this.f306;
        }

        /* renamed from: г  reason: contains not printable characters */
        public long m162() {
            return this.f307;
        }

        /* renamed from: д  reason: contains not printable characters */
        public long m163() {
            return this.f308;
        }

        /* renamed from: е  reason: contains not printable characters */
        public String m164() {
            return this.f303;
        }

        /* renamed from: ж  reason: contains not printable characters */
        public void m165(int i) {
            this.f305 = i;
        }

        /* renamed from: з  reason: contains not printable characters */
        public void m166(int i) {
            this.f306 = i;
        }

        /* renamed from: и  reason: contains not printable characters */
        public void m167(long j) {
            this.f307 = j;
        }

        /* renamed from: й  reason: contains not printable characters */
        public void m168(long j) {
            this.f308 = j;
        }

        /* renamed from: к  reason: contains not printable characters */
        public void m169(String str) {
            this.f303 = str;
        }

        /* renamed from: ё  reason: contains not printable characters */
        public void m170(int i) {
            this.f304 = i;
        }
    }

    /* renamed from: а  reason: contains not printable characters */
    private static boolean m154() {
        IRouterComponent iRouterComponent = f299;
        if (iRouterComponent == null) {
            return false;
        }
        if (f301 == null) {
            try {
                Integer num = (Integer) iRouterComponent.doCommand(13702, new Object[0]);
                if (num != null) {
                    f301 = Boolean.valueOf(num.equals(1));
                }
            } catch (Throwable unused) {
            }
        }
        Boolean bool = f301;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: в  reason: contains not printable characters */
    public static void m156(C0053 c0053) {
        if (f299 == null || f300 == null || c0053 == null || !m154()) {
            return;
        }
        f300.execute(new RunnableC0052(c0053));
    }

    /* renamed from: г  reason: contains not printable characters */
    public static boolean m157() {
        return f299 != null && m154();
    }

    /* renamed from: д  reason: contains not printable characters */
    public static void m158(ISecurityGuardPlugin iSecurityGuardPlugin) {
        f299 = iSecurityGuardPlugin.getRouter();
        f300 = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(30), new ThreadFactoryC0051(), new ThreadPoolExecutor.DiscardPolicy());
    }
}
