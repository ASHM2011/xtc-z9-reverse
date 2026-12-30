package а.а.а.а.а.д;

import com.alibaba.wireless.security.mainplugin.C0007;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptFastComponent;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import а.а.а.а.а.б.C0119;
/* renamed from: а.а.а.а.а.д.б  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0123 implements IDynamicDataEncryptFastComponent {

    /* renamed from: б  reason: contains not printable characters */
    private static final int f678 = 14;

    /* renamed from: в  reason: contains not printable characters */
    private static final int f679 = 15;

    /* renamed from: а  reason: contains not printable characters */
    private ISecurityGuardPlugin f680 = null;

    public C0123(ISecurityGuardPlugin iSecurityGuardPlugin) {
        init(iSecurityGuardPlugin, new Object[0]);
    }

    /* renamed from: а  reason: contains not printable characters */
    private String m380(int i, String str) throws SecException {
        if (str == null || str.length() <= 0) {
            throw new SecException("Input data string is empty", 401);
        }
        byte[] bArr = (byte[]) this.f680.getRouter().doCommand(10501, new Object[]{Integer.valueOf(i), Boolean.TRUE, str});
        if (bArr != null) {
            try {
                if (bArr.length > 0) {
                    return new String(bArr, "UTF-8");
                }
            } catch (Exception unused) {
                throw new SecException("dynamic crypt return with invalid string data", 499);
            }
        }
        throw new SecException("dynamic crypt return with null data", 499);
    }

    /* renamed from: б  reason: contains not printable characters */
    private byte[] m381(int i, byte[] bArr) throws SecException {
        if (bArr == null || bArr.length <= 0) {
            throw new SecException("Input byte data is empty", 401);
        }
        return (byte[]) this.f680.getRouter().doCommand(10501, new Object[]{Integer.valueOf(i), Boolean.TRUE, C0119.m375(bArr)});
    }

    public byte[] dynamicDecryptByteArrayDDp(byte[] bArr) throws SecException {
        if (bArr == null || bArr.length <= 0) {
            throw new SecException(401);
        }
        return C0119.m376(m380(f679, new String(bArr)));
    }

    public String dynamicDecryptDDp(String str) throws SecException {
        C0007.m38("dynamicDecryptDDp");
        String m380 = m380(f679, str);
        C0007.m37("dynamicDecryptDDp");
        return m380;
    }

    public byte[] dynamicEncryptByteArrayDDp(byte[] bArr) throws SecException {
        return m381(f678, bArr);
    }

    public String dynamicEncryptDDp(String str) throws SecException {
        C0007.m38("dynamicEncryptDDp");
        String m380 = m380(f678, str);
        C0007.m37("dynamicEncryptDDp");
        return m380;
    }

    public int init(ISecurityGuardPlugin iSecurityGuardPlugin, Object... objArr) {
        this.f680 = iSecurityGuardPlugin;
        return 0;
    }
}
