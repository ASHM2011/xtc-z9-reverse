package com.alibaba.wireless.security.middletierplugin.open.fc.strategy;
/* renamed from: com.alibaba.wireless.security.middletierplugin.open.fc.strategy.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0026 {

    /* renamed from: com.alibaba.wireless.security.middletierplugin.open.fc.strategy.а$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public enum EnumC0027 {
        SUCCESS(0),
        FAIL(1),
        CANCEL(2),
        RETRY(4),
        TIMEOUT(8);
        

        /* renamed from: а  reason: contains not printable characters */
        private int f138;

        EnumC0027(int i) {
            this.f138 = 0;
            this.f138 = i;
        }

        /* renamed from: а  reason: contains not printable characters */
        public int m65() {
            return this.f138;
        }
    }

    /* renamed from: com.alibaba.wireless.security.middletierplugin.open.fc.strategy.а$б  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    enum EnumC0028 {
        WUA(1),
        NC(2),
        FL(4),
        LOGIN(8),
        DENY(16);
        

        /* renamed from: а  reason: contains not printable characters */
        private long f145;

        EnumC0028(long j) {
            this.f145 = 0L;
            this.f145 = j;
        }

        /* renamed from: а  reason: contains not printable characters */
        public long m66() {
            return this.f145;
        }
    }
}
