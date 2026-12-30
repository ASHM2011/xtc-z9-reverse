package а.б.а.а.а.в;

import com.alibaba.wireless.security.mainplugin.SecurityGuardMainPlugin;
import com.alibaba.wireless.security.open.SecException;
import com.taobao.wireless.security.sdk.dynamicdataencrypt.IDynamicDataEncryptComponent;
/* renamed from: а.б.а.а.а.в.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0133 implements IDynamicDataEncryptComponent {

    /* renamed from: а  reason: contains not printable characters */
    private com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptComponent f730;

    public C0133(SecurityGuardMainPlugin securityGuardMainPlugin) {
        this.f730 = (com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptComponent) securityGuardMainPlugin.getInterface(com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptComponent.class);
    }

    public String dynamicDecrypt(String str) {
        try {
            return this.f730.dynamicDecrypt(str);
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String dynamicDecryptDDp(String str) {
        try {
            return this.f730.dynamicDecryptDDp(str);
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String dynamicEncrypt(String str) {
        try {
            return this.f730.dynamicEncrypt(str);
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String dynamicEncryptDDp(String str) {
        try {
            return this.f730.dynamicEncryptDDp(str);
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }
}
