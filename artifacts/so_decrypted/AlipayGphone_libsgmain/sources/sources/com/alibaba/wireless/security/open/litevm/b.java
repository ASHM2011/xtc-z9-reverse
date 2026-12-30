package com.alibaba.wireless.security.open.litevm;

import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
class b {
    private ISecurityGuardPlugin a;
    private volatile long b;
    private AtomicBoolean c = new AtomicBoolean(false);
    private String d;
    private String e;

    private b(ISecurityGuardPlugin iSecurityGuardPlugin, long j, String str, String str2) {
        this.d = "";
        this.e = "";
        this.b = j;
        this.d = str;
        this.e = str2;
        this.a = iSecurityGuardPlugin;
        this.c.set(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static b a(ISecurityGuardPlugin iSecurityGuardPlugin, String str, String str2, byte[] bArr, Object[] objArr) {
        return new b(iSecurityGuardPlugin, ((Long) iSecurityGuardPlugin.getRouter().doCommand(12501, new Object[]{str, str2, bArr, objArr})).longValue(), str, str2);
    }

    private Long c() {
        return Long.valueOf(this.b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object a(int i, LiteVMParameterWrapper[] liteVMParameterWrapperArr, int i2, int i3) throws SecException {
        if (a()) {
            return this.a.getRouter().doCommand(i3, new Object[]{Long.valueOf(c().longValue()), Integer.valueOf(liteVMParameterWrapperArr != null ? liteVMParameterWrapperArr.length : 0), liteVMParameterWrapperArr, Integer.valueOf(i), Integer.valueOf(i2)});
        }
        throw new SecException("LVM instance not valid", 2101);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(byte[] bArr) throws SecException {
        if (!a()) {
            throw new SecException("LVM instance not valid", 2101);
        }
        this.a.getRouter().doCommand(12502, new Object[]{Long.valueOf(c().longValue()), bArr});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return this.c.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() throws SecException {
        if (!a()) {
            throw new SecException("LVM instance not valid", 2101);
        }
        this.c.set(false);
        this.a.getRouter().doCommand(12503, new Object[]{Long.valueOf(c().longValue())});
    }
}
