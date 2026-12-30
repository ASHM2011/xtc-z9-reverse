package а.б.а.а.а.а;

import com.alibaba.wireless.security.mainplugin.SecurityGuardMainPlugin;
import com.alibaba.wireless.security.open.SecException;
import com.taobao.wireless.security.sdk.atlasencrypt.IAtlasEncryptComponent;
/* renamed from: а.б.а.а.а.а.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0131 implements IAtlasEncryptComponent {

    /* renamed from: а  reason: contains not printable characters */
    private com.alibaba.wireless.security.open.atlasencrypt.IAtlasEncryptComponent f728;

    public C0131(SecurityGuardMainPlugin securityGuardMainPlugin) {
        this.f728 = (com.alibaba.wireless.security.open.atlasencrypt.IAtlasEncryptComponent) securityGuardMainPlugin.getInterface(com.alibaba.wireless.security.open.atlasencrypt.IAtlasEncryptComponent.class);
    }

    public String atlasSafeEncrypt(String str) {
        try {
            return this.f728.atlasSafeEncrypt(str, "");
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }
}
