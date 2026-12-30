package а.б.а.а.а.ж;

import android.content.ContextWrapper;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.taobao.wireless.security.sdk.staticdataencrypt.IStaticDataEncryptComponent;
/* renamed from: а.б.а.а.а.ж.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0137 implements IStaticDataEncryptComponent {

    /* renamed from: а  reason: contains not printable characters */
    ContextWrapper f735;

    /* renamed from: б  reason: contains not printable characters */
    private com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent f736;

    public C0137(ISecurityGuardPlugin iSecurityGuardPlugin) {
        this.f736 = (com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent) iSecurityGuardPlugin.getInterface(com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent.class);
    }

    public byte[] staticBinarySafeDecrypt(int i, String str, byte[] bArr) {
        try {
            return this.f736.staticBinarySafeDecrypt(i, str, bArr, "");
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public byte[] staticBinarySafeDecryptNoB64(int i, String str, byte[] bArr) {
        try {
            return this.f736.staticBinarySafeDecryptNoB64(i, str, bArr, "");
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public byte[] staticBinarySafeEncrypt(int i, String str, byte[] bArr) {
        try {
            return this.f736.staticBinarySafeEncrypt(i, str, bArr, "");
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public byte[] staticBinarySafeEncryptNoB64(int i, String str, byte[] bArr) {
        try {
            return this.f736.staticBinarySafeEncryptNoB64(i, str, bArr, "");
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String staticSafeDecrypt(int i, String str, String str2) {
        try {
            return this.f736.staticSafeDecrypt(i, str, str2, "");
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String staticSafeEncrypt(int i, String str, String str2) {
        try {
            return this.f736.staticSafeEncrypt(i, str, str2, "");
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }
}
