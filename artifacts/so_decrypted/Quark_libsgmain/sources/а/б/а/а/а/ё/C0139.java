package а.б.а.а.а.ё;

import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.taobao.wireless.security.sdk.rootdetect.IRootDetectComponent;
/* renamed from: а.б.а.а.а.ё.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0139 implements IRootDetectComponent {

    /* renamed from: а  reason: contains not printable characters */
    ISecurityGuardPlugin f738;

    public C0139(ISecurityGuardPlugin iSecurityGuardPlugin) {
        this.f738 = iSecurityGuardPlugin;
    }

    public boolean isRoot() {
        return ((Boolean) this.f738.getRouter().doCommand(10701, new Object[0])).booleanValue();
    }
}
