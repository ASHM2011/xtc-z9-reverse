package com.alibaba.wireless.security.securitybody;
/* renamed from: com.alibaba.wireless.security.securitybody.ё  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0094 {

    /* renamed from: а  reason: contains not printable characters */
    private int f527;

    /* renamed from: б  reason: contains not printable characters */
    private String f528;

    /* renamed from: в  reason: contains not printable characters */
    private String f529;

    /* renamed from: г  reason: contains not printable characters */
    private long f530;

    /* renamed from: д  reason: contains not printable characters */
    private String f531;

    /* renamed from: е  reason: contains not printable characters */
    private String f532;

    /* renamed from: ё  reason: contains not printable characters */
    private long f533;

    /* renamed from: com.alibaba.wireless.security.securitybody.ё$б  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public static class C0096 {

        /* renamed from: а  reason: contains not printable characters */
        private int f534;

        /* renamed from: б  reason: contains not printable characters */
        String f535;

        /* renamed from: в  reason: contains not printable characters */
        private String f536;

        /* renamed from: г  reason: contains not printable characters */
        String f537;

        /* renamed from: д  reason: contains not printable characters */
        String f538;

        /* renamed from: е  reason: contains not printable characters */
        long f539;

        /* renamed from: ё  reason: contains not printable characters */
        private long f540;

        /* renamed from: г  reason: contains not printable characters */
        public C0094 m291() {
            return new C0094(this);
        }

        /* renamed from: д  reason: contains not printable characters */
        public C0096 m292(long j) {
            this.f540 = j;
            return this;
        }

        /* renamed from: е  reason: contains not printable characters */
        public C0096 m293(String str) {
            this.f536 = str;
            return this;
        }

        /* renamed from: ж  reason: contains not printable characters */
        public C0096 m294(C0094 c0094) {
            if (c0094 == null) {
                return this;
            }
            this.f537 = c0094.f529;
            this.f538 = c0094.f528;
            this.f539 = c0094.f530;
            return this;
        }

        /* renamed from: з  reason: contains not printable characters */
        public C0096 m295(String str) {
            this.f535 = str;
            return this;
        }

        /* renamed from: ё  reason: contains not printable characters */
        public C0096 m296(int i) {
            this.f534 = i;
            return this;
        }
    }

    private C0094(C0096 c0096) {
        this.f527 = -1;
        this.f528 = "";
        this.f529 = "";
        this.f530 = -1L;
        this.f531 = "";
        this.f532 = "";
        this.f533 = -1L;
        this.f527 = c0096.f534;
        this.f528 = c0096.f536;
        this.f531 = c0096.f537;
        this.f532 = c0096.f538;
        this.f533 = c0096.f539;
        this.f530 = c0096.f540;
        this.f529 = c0096.f535;
    }

    public String toString() {
        return this.f527 + "_" + this.f528 + "_" + this.f532 + "_" + this.f531 + "_" + this.f533;
    }
}
