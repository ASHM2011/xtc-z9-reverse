package com.alibaba.wireless.security.securitybody.open;

import android.util.Log;
import com.alibaba.wireless.security.framework.IRouterComponent;
import com.alibaba.wireless.security.framework.utils.UserTrackMethodJniBridge;
import com.alibaba.wireless.security.securitybody.C0088;
import com.alibaba.wireless.security.securitybody.C0091;
import java.util.ArrayDeque;
/* renamed from: com.alibaba.wireless.security.securitybody.open.г  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0081 {

    /* renamed from: б  reason: contains not printable characters */
    private static final int f476 = 50;

    /* renamed from: в  reason: contains not printable characters */
    private static IRouterComponent f477;

    /* renamed from: а  reason: contains not printable characters */
    private final ArrayDeque<C0083> f478;

    /* renamed from: com.alibaba.wireless.security.securitybody.open.г$б  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    private static class C0083 {

        /* renamed from: а  reason: contains not printable characters */
        String f479;

        /* renamed from: б  reason: contains not printable characters */
        String f480;

        /* renamed from: в  reason: contains not printable characters */
        int f481;

        private C0083() {
        }
    }

    public C0081(IRouterComponent iRouterComponent) {
        f477 = iRouterComponent;
        this.f478 = new ArrayDeque<>();
    }

    /* renamed from: а  reason: contains not printable characters */
    public void m243(boolean z) {
        if (this.f478.isEmpty() || f477 == null) {
            return;
        }
        Log.i("x-n-x", "RetryUTNodes: " + this.f478.size());
        int i = this.f478.peekLast().f481;
        if (i > f476) {
            UserTrackMethodJniBridge.addUtRecord("100214", 0, 7, "1", 0L, "x_max_ut_retry: " + i, (String) null, (String) null, (String) null, (String) null);
        }
        C0083 peekFirst = this.f478.peekFirst();
        try {
            f477.doCommand(z ? C0091.f526 : C0088.f514, new Object[]{peekFirst.f479, peekFirst.f480});
            this.f478.poll();
            while (!this.f478.isEmpty()) {
                C0083 poll = this.f478.poll();
                f477.doCommand(z ? C0091.f526 : C0088.f514, new Object[]{poll.f479, poll.f480});
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: б  reason: contains not printable characters */
    public void m244(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        Log.i("x-n-x", "storeRetryUTNode: " + str + " " + str2);
        C0083 c0083 = new C0083();
        c0083.f479 = str;
        c0083.f480 = str2;
        c0083.f481 = this.f478.isEmpty() ? 0 : this.f478.peekLast().f481 + 1;
        this.f478.offer(c0083);
        if (c0083.f481 == f476) {
            UserTrackMethodJniBridge.addUtRecord("100214", 0, 1, "1", 0L, "x_too_long_ut_fail", (String) null, (String) null, (String) null, (String) null);
        }
        if (this.f478.size() > f476) {
            this.f478.poll();
        }
    }
}
