package а.а.а.а.а.и;

import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent;
import java.io.UnsupportedEncodingException;
/* renamed from: а.а.а.а.а.и.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0127 implements IStaticDataEncryptComponent {

    /* renamed from: б  reason: contains not printable characters */
    public static final int f707 = 3;

    /* renamed from: в  reason: contains not printable characters */
    public static final int f708 = 16;

    /* renamed from: г  reason: contains not printable characters */
    public static final int f709 = 17;

    /* renamed from: д  reason: contains not printable characters */
    public static final int f710 = 18;

    /* renamed from: е  reason: contains not printable characters */
    public static final int f711 = 19;

    /* renamed from: ж  reason: contains not printable characters */
    public static final int f712 = 2;

    /* renamed from: з  reason: contains not printable characters */
    public static final int f713 = 1;

    /* renamed from: и  reason: contains not printable characters */
    public static final int f714 = 0;

    /* renamed from: ё  reason: contains not printable characters */
    public static final int f715 = 1;

    /* renamed from: а  reason: contains not printable characters */
    private ISecurityGuardPlugin f716 = null;

    public C0127(ISecurityGuardPlugin iSecurityGuardPlugin) {
        init(iSecurityGuardPlugin, new Object[0]);
    }

    /* renamed from: а  reason: contains not printable characters */
    private byte[] m387(int i, int i2, int i3, String str, byte[] bArr, String str2) {
        return (byte[]) this.f716.getRouter().doCommand(10601, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), str, bArr, str2});
    }

    /* renamed from: б  reason: contains not printable characters */
    private byte[] m388(int i, String str, byte[] bArr, String str2) {
        return m387(2, i, 0, str, bArr, str2);
    }

    /* renamed from: в  reason: contains not printable characters */
    private byte[] m389(int i, String str, byte[] bArr, String str2) {
        return m387(1, i, 0, str, bArr, str2);
    }

    public int init(ISecurityGuardPlugin iSecurityGuardPlugin, Object... objArr) {
        this.f716 = iSecurityGuardPlugin;
        return 0;
    }

    public byte[] staticBinarySafeDecrypt(int i, String str, byte[] bArr, String str2) throws SecException {
        if (str == null || str.length() <= 0 || i < 3 || i >= 19 || bArr == null || bArr.length <= 0) {
            throw new SecException("", 301);
        }
        return m387(2, i, 1, str, bArr, str2);
    }

    public byte[] staticBinarySafeDecryptNoB64(int i, String str, byte[] bArr, String str2) throws SecException {
        if (str == null || str.length() <= 0 || i < 3 || i >= 19 || bArr == null || bArr.length <= 0) {
            throw new SecException("", 301);
        }
        return m388(i, str, bArr, str2);
    }

    public byte[] staticBinarySafeEncrypt(int i, String str, byte[] bArr, String str2) throws SecException {
        if (str == null || str.length() <= 0 || i < 3 || i >= 19 || bArr == null || bArr.length <= 0) {
            throw new SecException("", 301);
        }
        return m387(1, i, 1, str, bArr, str2);
    }

    public byte[] staticBinarySafeEncryptNoB64(int i, String str, byte[] bArr, String str2) throws SecException {
        if (str == null || str.length() <= 0 || i < 3 || i >= 19 || bArr == null || bArr.length <= 0) {
            throw new SecException("", 301);
        }
        return m389(i, str, bArr, str2);
    }

    public String staticSafeDecrypt(int i, String str, String str2, String str3) throws SecException {
        if (str == null || str.length() <= 0 || i < 3 || i >= 19 || str2 == null || str2.length() <= 0) {
            throw new SecException("", 301);
        }
        byte[] m387 = m387(2, i, 1, str, str2.getBytes(), str3);
        if (m387 != null) {
            try {
                return new String(m387, "UTF-8");
            } catch (UnsupportedEncodingException unused) {
                return null;
            }
        }
        return null;
    }

    public String staticSafeEncrypt(int i, String str, String str2, String str3) throws SecException {
        if (str == null || str.length() <= 0 || i < 3 || i >= 19 || str2 == null || str2.length() <= 0) {
            throw new SecException("", 301);
        }
        byte[] m387 = m387(1, i, 1, str, str2.getBytes(), str3);
        if (m387 != null) {
            try {
                return new String(m387, "UTF-8");
            } catch (UnsupportedEncodingException unused) {
                return null;
            }
        }
        return null;
    }
}
