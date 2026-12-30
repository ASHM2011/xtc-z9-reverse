package а.а.а.а.а.а;

import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.atlasencrypt.IAtlasEncryptComponent;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import java.io.UnsupportedEncodingException;
/* renamed from: а.а.а.а.а.а.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0117 implements IAtlasEncryptComponent {

    /* renamed from: а  reason: contains not printable characters */
    private ISecurityGuardPlugin f661;

    public C0117(ISecurityGuardPlugin iSecurityGuardPlugin) {
        init(iSecurityGuardPlugin, new Object[0]);
    }

    /* renamed from: а  reason: contains not printable characters */
    private byte[] m373(String str, String str2, String str3) {
        return (byte[]) this.f661.getRouter().doCommand(11901, new Object[]{str, str2, str3});
    }

    public String atlasSafeEncrypt(String str, String str2) throws SecException {
        if (str == null || str.length() <= 0) {
            throw new SecException("", 1001);
        }
        byte[] m373 = m373("a", str, str2);
        if (m373 != null) {
            try {
                return new String(m373, "UTF-8");
            } catch (UnsupportedEncodingException unused) {
                return null;
            }
        }
        return null;
    }

    public int init(ISecurityGuardPlugin iSecurityGuardPlugin, Object... objArr) {
        this.f661 = iSecurityGuardPlugin;
        return 0;
    }
}
