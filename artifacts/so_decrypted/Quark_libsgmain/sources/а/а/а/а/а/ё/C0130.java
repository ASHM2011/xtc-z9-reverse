package а.а.а.а.а.ё;

import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.opensdk.IOpenSDKComponent;
import java.nio.ByteBuffer;
/* renamed from: а.а.а.а.а.ё.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0130 implements IOpenSDKComponent {

    /* renamed from: а  reason: contains not printable characters */
    private ISecurityGuardPlugin f727;

    public C0130(ISecurityGuardPlugin iSecurityGuardPlugin) {
        init(iSecurityGuardPlugin, new Object[0]);
    }

    /* renamed from: а  reason: contains not printable characters */
    private byte[] m400(String str, String str2, String str3, byte[] bArr, String str4) {
        return (byte[]) this.f727.getRouter().doCommand(11601, new Object[]{str, str2, str3, bArr, str4});
    }

    /* renamed from: б  reason: contains not printable characters */
    private long m401(byte[] bArr) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.put(bArr, 0, bArr.length);
        allocate.flip();
        return allocate.getLong();
    }

    public Long analyzeOpenId(String str, String str2, String str3, byte[] bArr, String str4) throws SecException {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0 || str3 == null || str2.length() == 0 || bArr == null || bArr.length == 0) {
            throw new SecException(1101);
        }
        byte[] m400 = m400(str, str2, str3, bArr, str4);
        if (m400 == null || m400.length > 8 || m400.length <= 0) {
            return null;
        }
        return Long.valueOf(m401(m400));
    }

    public int init(ISecurityGuardPlugin iSecurityGuardPlugin, Object... objArr) {
        this.f727 = iSecurityGuardPlugin;
        return 0;
    }
}
