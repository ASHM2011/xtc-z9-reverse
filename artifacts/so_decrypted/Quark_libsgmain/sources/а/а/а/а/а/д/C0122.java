package а.а.а.а.а.д;

import com.alibaba.wireless.security.mainplugin.C0007;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptComponent;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import а.а.а.а.а.б.C0119;
/* renamed from: а.а.а.а.а.д.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0122 implements IDynamicDataEncryptComponent {

    /* renamed from: б  reason: contains not printable characters */
    private static final int f673 = 1;

    /* renamed from: в  reason: contains not printable characters */
    private static final int f674 = 2;

    /* renamed from: г  reason: contains not printable characters */
    private static final int f675 = 3;

    /* renamed from: д  reason: contains not printable characters */
    private static final int f676 = 4;

    /* renamed from: а  reason: contains not printable characters */
    private ISecurityGuardPlugin f677 = null;

    public C0122(ISecurityGuardPlugin iSecurityGuardPlugin) {
        init(iSecurityGuardPlugin, new Object[0]);
    }

    /* renamed from: а  reason: contains not printable characters */
    private String m378(int i, String str, boolean z) throws SecException {
        if (str == null || str.length() <= 0) {
            throw new SecException("Input data string is empty", 401);
        }
        byte[] bArr = (byte[]) this.f677.getRouter().doCommand(10501, new Object[]{Integer.valueOf(i), Boolean.valueOf(z), str});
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
    private byte[] m379(int i, byte[] bArr, boolean z) throws SecException {
        if (bArr == null || bArr.length <= 0) {
            throw new SecException("Input byte data is empty", 401);
        }
        return (byte[]) this.f677.getRouter().doCommand(10501, new Object[]{Integer.valueOf(i), Boolean.valueOf(z), C0119.m375(bArr)});
    }

    public String dynamicDecrypt(String str) throws SecException {
        return m378(2, str, false);
    }

    public byte[] dynamicDecryptByteArray(byte[] bArr) throws SecException {
        if (bArr == null || bArr.length <= 0) {
            throw new SecException(401);
        }
        return C0119.m376(m378(2, new String(bArr), false));
    }

    public byte[] dynamicDecryptByteArrayDDp(byte[] bArr) throws SecException {
        if (bArr == null || bArr.length <= 0) {
            throw new SecException(401);
        }
        return C0119.m376(m378(4, new String(bArr), true));
    }

    public String dynamicDecryptDDp(String str) throws SecException {
        C0007.m38("dynamicDecryptDDp");
        String m378 = m378(4, str, true);
        C0007.m37("dynamicDecryptDDp");
        return m378;
    }

    public String dynamicEncrypt(String str) throws SecException {
        return m378(1, str, false);
    }

    public byte[] dynamicEncryptByteArray(byte[] bArr) throws SecException {
        return m379(1, bArr, false);
    }

    public byte[] dynamicEncryptByteArrayDDp(byte[] bArr) throws SecException {
        return m379(3, bArr, true);
    }

    public String dynamicEncryptDDp(String str) throws SecException {
        C0007.m38("dynamicEncryptDDp");
        String m378 = m378(3, str, true);
        C0007.m37("dynamicEncryptDDp");
        return m378;
    }

    public int init(ISecurityGuardPlugin iSecurityGuardPlugin, Object... objArr) {
        this.f677 = iSecurityGuardPlugin;
        return 0;
    }

    public boolean isVerifyCrypt(String str) throws SecException {
        if (str == null || str.length() <= 0) {
            throw new SecException(401);
        }
        return str.length() > 9 && str.charAt(8) == '@';
    }
}
