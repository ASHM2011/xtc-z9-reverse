package com.taobao.dp.util;

import com.alibaba.wireless.security.open.umid.IUMIDInitListenerEx;
/* renamed from: com.taobao.dp.util.в  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0099 implements IUMIDInitListenerEx {

    /* renamed from: д  reason: contains not printable characters */
    private static final String f548 = "SyncHelper";

    /* renamed from: е  reason: contains not printable characters */
    private static final boolean f549 = false;

    /* renamed from: а  reason: contains not printable characters */
    private int f550;

    /* renamed from: б  reason: contains not printable characters */
    private String f551;

    /* renamed from: в  reason: contains not printable characters */
    private int f552 = 908;

    /* renamed from: г  reason: contains not printable characters */
    private volatile boolean f553 = false;

    public C0099(int i) {
        this.f550 = i;
    }

    public void onUMIDInitFinishedEx(String str, int i) {
        this.f551 = str;
        this.f552 = i;
        synchronized (this) {
            this.f553 = true;
            notify();
        }
    }

    /* renamed from: а  reason: contains not printable characters */
    public int m303() {
        return this.f552;
    }

    /* renamed from: б  reason: contains not printable characters */
    public boolean m304() {
        boolean z;
        synchronized (this) {
            z = this.f553;
        }
        return z;
    }
}
