package com.alibaba.wireless.security.securitybody.open;

import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.simulatordetect.ISimulatorDetectComponent;
/* renamed from: com.alibaba.wireless.security.securitybody.open.д  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0084 implements ISimulatorDetectComponent {

    /* renamed from: а  reason: contains not printable characters */
    private ISecurityGuardPlugin f482;

    public C0084(ISecurityGuardPlugin iSecurityGuardPlugin) {
        init(iSecurityGuardPlugin, new Object[0]);
    }

    public int init(ISecurityGuardPlugin iSecurityGuardPlugin, Object... objArr) {
        this.f482 = iSecurityGuardPlugin;
        return 0;
    }

    public boolean isSimulator() {
        return ((Boolean) this.f482.getRouter().doCommand(11001, new Object[0])).booleanValue();
    }
}
