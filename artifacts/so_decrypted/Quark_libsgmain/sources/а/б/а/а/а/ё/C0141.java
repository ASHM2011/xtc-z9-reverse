package а.б.а.а.а.ё;

import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.taobao.wireless.security.sdk.simulatordetect.ISimulatorDetectComponent;
/* renamed from: а.б.а.а.а.ё.в  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0141 implements ISimulatorDetectComponent {

    /* renamed from: а  reason: contains not printable characters */
    private com.alibaba.wireless.security.open.simulatordetect.ISimulatorDetectComponent f741;

    public C0141(ISecurityGuardPlugin iSecurityGuardPlugin) {
        this.f741 = (com.alibaba.wireless.security.open.simulatordetect.ISimulatorDetectComponent) iSecurityGuardPlugin.getInterface(com.alibaba.wireless.security.open.simulatordetect.ISimulatorDetectComponent.class);
    }

    public boolean isSimulator() {
        return this.f741.isSimulator();
    }
}
