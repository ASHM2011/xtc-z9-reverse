package а.б.а.а.а.з;

import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.taobao.wireless.security.sdk.staticdatastore.IStaticDataStoreComponent;
/* renamed from: а.б.а.а.а.з.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0138 implements IStaticDataStoreComponent {

    /* renamed from: а  reason: contains not printable characters */
    private com.alibaba.wireless.security.open.staticdatastore.IStaticDataStoreComponent f737;

    public C0138(ISecurityGuardPlugin iSecurityGuardPlugin) {
        this.f737 = (com.alibaba.wireless.security.open.staticdatastore.IStaticDataStoreComponent) iSecurityGuardPlugin.getInterface(com.alibaba.wireless.security.open.staticdatastore.IStaticDataStoreComponent.class);
    }

    public String getAppKeyByIndex(int i) {
        try {
            return this.f737.getAppKeyByIndex(i, "");
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getExtraData(String str) {
        try {
            return this.f737.getExtraData(str, "");
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public int getKeyType(String str) {
        try {
            return this.f737.getKeyType(str, "");
        } catch (SecException e) {
            e.printStackTrace();
            return 4;
        }
    }
}
