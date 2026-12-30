package com.taobao.wireless.security.adapter.datareport;

import com.alibaba.wireless.security.framework.IRouterComponent;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* renamed from: com.taobao.wireless.security.adapter.datareport.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0113 {

    /* renamed from: а  reason: contains not printable characters */
    private static final boolean f648 = false;

    /* renamed from: б  reason: contains not printable characters */
    private static final String f649 = "[NE-JAVA]";

    /* renamed from: в  reason: contains not printable characters */
    private static IRouterComponent f650;

    /* renamed from: г  reason: contains not printable characters */
    private static Executor f651;

    /* renamed from: д  reason: contains not printable characters */
    private static Boolean f652;

    /* renamed from: com.taobao.wireless.security.adapter.datareport.а$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    static class ThreadFactoryC0114 implements ThreadFactory {
        ThreadFactoryC0114() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "SGNE");
        }
    }

    /* renamed from: com.taobao.wireless.security.adapter.datareport.а$б  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    static class RunnableC0115 implements Runnable {

        /* renamed from: а  reason: contains not printable characters */
        final /* synthetic */ C0116 f653;

        RunnableC0115(C0116 c0116) {
            this.f653 = c0116;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C0113.f650.doCommand(13701, new Object[]{this.f653.m366(), Integer.valueOf(this.f653.m361()), Integer.valueOf(this.f653.m362()), Integer.valueOf(this.f653.m363()), Long.valueOf(this.f653.m364()), Long.valueOf(this.f653.m365())});
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.taobao.wireless.security.adapter.datareport.а$в  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public static class C0116 {

        /* renamed from: а  reason: contains not printable characters */
        String f654;

        /* renamed from: б  reason: contains not printable characters */
        int f655;

        /* renamed from: в  reason: contains not printable characters */
        int f656;

        /* renamed from: г  reason: contains not printable characters */
        int f657;

        /* renamed from: д  reason: contains not printable characters */
        long f658;

        /* renamed from: е  reason: contains not printable characters */
        long f659;

        /* renamed from: а  reason: contains not printable characters */
        public int m361() {
            return this.f655;
        }

        /* renamed from: б  reason: contains not printable characters */
        public int m362() {
            return this.f656;
        }

        /* renamed from: в  reason: contains not printable characters */
        public int m363() {
            return this.f657;
        }

        /* renamed from: г  reason: contains not printable characters */
        public long m364() {
            return this.f658;
        }

        /* renamed from: д  reason: contains not printable characters */
        public long m365() {
            return this.f659;
        }

        /* renamed from: е  reason: contains not printable characters */
        public String m366() {
            return this.f654;
        }

        /* renamed from: ж  reason: contains not printable characters */
        public void m367(int i) {
            this.f656 = i;
        }

        /* renamed from: з  reason: contains not printable characters */
        public void m368(int i) {
            this.f657 = i;
        }

        /* renamed from: и  reason: contains not printable characters */
        public void m369(long j) {
            this.f658 = j;
        }

        /* renamed from: й  reason: contains not printable characters */
        public void m370(long j) {
            this.f659 = j;
        }

        /* renamed from: к  reason: contains not printable characters */
        public void m371(String str) {
            this.f654 = str;
        }

        /* renamed from: ё  reason: contains not printable characters */
        public void m372(int i) {
            this.f655 = i;
        }
    }

    /* renamed from: а  reason: contains not printable characters */
    private static boolean m356() {
        IRouterComponent iRouterComponent = f650;
        if (iRouterComponent == null) {
            return false;
        }
        if (f652 == null) {
            try {
                Integer num = (Integer) iRouterComponent.doCommand(13702, new Object[0]);
                if (num != null) {
                    f652 = Boolean.valueOf(num.equals(1));
                }
            } catch (Throwable unused) {
            }
        }
        Boolean bool = f652;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: в  reason: contains not printable characters */
    public static void m358(C0116 c0116) {
        if (f650 == null || f651 == null || c0116 == null || !m356()) {
            return;
        }
        f651.execute(new RunnableC0115(c0116));
    }

    /* renamed from: г  reason: contains not printable characters */
    public static boolean m359() {
        return f650 != null && m356();
    }

    /* renamed from: д  reason: contains not printable characters */
    public static void m360(ISecurityGuardPlugin iSecurityGuardPlugin) {
        f650 = iSecurityGuardPlugin.getRouter();
        f651 = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(30), new ThreadFactoryC0114(), new ThreadPoolExecutor.DiscardPolicy());
    }
}
