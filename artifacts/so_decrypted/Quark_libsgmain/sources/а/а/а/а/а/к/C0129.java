package а.а.а.а.а.к;

import android.util.Base64;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.statickeyencrypt.IStaticKeyEncryptComponent;
import com.taobao.wireless.security.adapter.common.SPUtility2;
/* renamed from: а.а.а.а.а.к.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0129 implements IStaticKeyEncryptComponent {

    /* renamed from: б  reason: contains not printable characters */
    private static final String f718 = "StaticKey";

    /* renamed from: в  reason: contains not printable characters */
    private static final int f719 = 700;

    /* renamed from: г  reason: contains not printable characters */
    private static final int f720 = 701;

    /* renamed from: д  reason: contains not printable characters */
    private static final int f721 = 702;

    /* renamed from: е  reason: contains not printable characters */
    private static final int f722 = 703;

    /* renamed from: ж  reason: contains not printable characters */
    private static final int f723 = 705;

    /* renamed from: з  reason: contains not printable characters */
    private static final int f724 = 799;

    /* renamed from: ё  reason: contains not printable characters */
    private static final int f725 = 704;

    /* renamed from: а  reason: contains not printable characters */
    private ISecurityGuardPlugin f726 = null;

    public C0129(ISecurityGuardPlugin iSecurityGuardPlugin) {
        init(iSecurityGuardPlugin, new Object[0]);
    }

    /* renamed from: а  reason: contains not printable characters */
    private byte[] m390(int i, int i2, byte[] bArr, byte[] bArr2) {
        return (byte[]) this.f726.getRouter().doCommand(10605, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), bArr, bArr2});
    }

    /* renamed from: б  reason: contains not printable characters */
    private byte[] m391(int i, String str, byte[] bArr) throws SecException {
        String readFromSPUnified = SPUtility2.readFromSPUnified(f718, str, null);
        if (readFromSPUnified == null || readFromSPUnified.length() <= 0) {
            throw new SecException((int) f722);
        }
        return m390(f721, i, readFromSPUnified.getBytes(), Base64.encode(bArr, 2));
    }

    /* renamed from: в  reason: contains not printable characters */
    private byte[] m392(int i, String str, byte[] bArr) throws SecException {
        String readFromSPUnified = SPUtility2.readFromSPUnified(f718, str, null);
        if (readFromSPUnified == null || readFromSPUnified.length() <= 0) {
            throw new SecException((int) f722);
        }
        byte[] m390 = m390(f720, i, readFromSPUnified.getBytes(), bArr);
        return (m390 == null || m390.length <= 0) ? m390 : Base64.decode(m390, 0);
    }

    /* renamed from: г  reason: contains not printable characters */
    private byte[] m393(int i, String str, String str2) throws SecException {
        String readFromSPUnified = SPUtility2.readFromSPUnified(f718, str, null);
        String readFromSPUnified2 = SPUtility2.readFromSPUnified(f718, str2, null);
        if (readFromSPUnified == null || readFromSPUnified.length() == 0) {
            throw new SecException((int) f722);
        }
        if (readFromSPUnified2 == null || readFromSPUnified2.length() == 0) {
            throw new SecException((int) f722);
        }
        byte[] m390 = m390(f722, i, readFromSPUnified.getBytes(), readFromSPUnified2.getBytes());
        if (m390 == null || m390.length <= 0) {
            return m390;
        }
        try {
            return Base64.decode(m390, 0);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: д  reason: contains not printable characters */
    private byte[] m394(int i, byte[] bArr) {
        return (byte[]) this.f726.getRouter().doCommand(10605, new Object[]{Integer.valueOf(i), bArr});
    }

    /* renamed from: ж  reason: contains not printable characters */
    private int m395(String str) {
        if (SPUtility2.readFromSPUnified(f718, str, null) == null) {
            return 2;
        }
        return SPUtility2.removeFromSPUnified(f718, str, true) ? 1 : 0;
    }

    /* renamed from: з  reason: contains not printable characters */
    private byte[] m396(int i, byte[] bArr, byte[] bArr2) {
        return (byte[]) this.f726.getRouter().doCommand(10605, new Object[]{Integer.valueOf(i), bArr, bArr2});
    }

    /* renamed from: и  reason: contains not printable characters */
    private int m397(String str, byte[] bArr) throws SecException {
        if (str == null || str.length() <= 0 || bArr == null || bArr.length <= 0) {
            throw new SecException((int) f720);
        }
        byte[] m396 = m396(f725, str.getBytes(), bArr);
        if (m396 != null && m396.length > 0) {
            String readFromSPUnified = SPUtility2.readFromSPUnified(f718, str, null);
            if (SPUtility2.saveToSPUnified(f718, str, new String(m396), true)) {
                return (readFromSPUnified == null || readFromSPUnified.length() <= 0) ? 1 : 2;
            }
        }
        return 0;
    }

    /* renamed from: ё  reason: contains not printable characters */
    private boolean m398(String str) {
        String readFromSPUnified = SPUtility2.readFromSPUnified(f718, str, null);
        return readFromSPUnified != null && readFromSPUnified.length() > 0;
    }

    public byte[] decrypt(int i, String str, byte[] bArr) throws SecException {
        if (str == null || str.length() <= 0 || bArr == null || bArr.length <= 0 || i < 16 || i > 18) {
            throw new SecException((int) f720);
        }
        return m391(i, str, bArr);
    }

    public byte[] encrypt(int i, String str, byte[] bArr) throws SecException {
        if (str == null || str.length() <= 0 || bArr == null || bArr.length <= 0 || i < 16 || i > 18) {
            throw new SecException((int) f720);
        }
        return m392(i, str, bArr);
    }

    public byte[] encryptSecretData(int i, String str, String str2) throws SecException {
        if (str == null || str.length() <= 0 || str2 == null || str2.length() <= 0 || i < 16 || i > 18) {
            throw new SecException((int) f720);
        }
        return m393(i, str, str2);
    }

    public int init(ISecurityGuardPlugin iSecurityGuardPlugin, Object... objArr) {
        this.f726 = iSecurityGuardPlugin;
        return 0;
    }

    public boolean isSecretExist(String str) throws SecException {
        if (str == null || str.length() <= 0) {
            throw new SecException((int) f720);
        }
        return m398(str);
    }

    public int removeSecret(String str) throws SecException {
        if (str == null || str.length() <= 0) {
            throw new SecException((int) f720);
        }
        return m395(str);
    }

    public int saveSecret(String str, byte[] bArr) throws SecException {
        if (str == null || str.length() <= 0 || bArr == null || bArr.length <= 0) {
            throw new SecException((int) f720);
        }
        return m397(str, bArr);
    }

    /* renamed from: е  reason: contains not printable characters */
    public String m399(String str) {
        byte[] m394;
        if (str == null || str.length() <= 0) {
            return null;
        }
        String readFromSPUnified = SPUtility2.readFromSPUnified(f718, str, null);
        return (readFromSPUnified == null || readFromSPUnified.length() <= 0 || (m394 = m394(f723, readFromSPUnified.getBytes())) == null || m394.length <= 0) ? readFromSPUnified : Base64.encodeToString(m394, 2);
    }
}
