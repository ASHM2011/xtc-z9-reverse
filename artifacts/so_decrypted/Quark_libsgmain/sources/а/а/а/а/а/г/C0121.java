package а.а.а.а.а.г;

import com.alibaba.wireless.security.open.datacollection.IDataCollectionComponent;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.taobao.wireless.security.adapter.datacollection.C0105;
/* renamed from: а.а.а.а.а.г.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0121 implements IDataCollectionComponent {

    /* renamed from: а  reason: contains not printable characters */
    private C0105 f672;

    public C0121(ISecurityGuardPlugin iSecurityGuardPlugin) {
        init(iSecurityGuardPlugin, new Object[0]);
    }

    public String getNick() {
        return this.f672.m335();
    }

    public int init(ISecurityGuardPlugin iSecurityGuardPlugin, Object... objArr) {
        this.f672 = C0105.m331(iSecurityGuardPlugin);
        return 0;
    }

    public boolean setNick(String str) {
        return this.f672.m337(str);
    }
}
