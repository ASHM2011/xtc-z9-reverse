package а.а.а.а.а.ж;

import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.safetoken.ISafeTokenComponent;
import java.io.UnsupportedEncodingException;
/* renamed from: а.а.а.а.а.ж.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0125 implements ISafeTokenComponent {

    /* renamed from: б  reason: contains not printable characters */
    private static final int f698 = 0;

    /* renamed from: в  reason: contains not printable characters */
    private static final int f699 = 1;

    /* renamed from: г  reason: contains not printable characters */
    private static final int f700 = 2;

    /* renamed from: д  reason: contains not printable characters */
    private static final int f701 = 3;

    /* renamed from: е  reason: contains not printable characters */
    private static final int f702 = 4;

    /* renamed from: ж  reason: contains not printable characters */
    private static final int f703 = 6;

    /* renamed from: ё  reason: contains not printable characters */
    private static final int f704 = 5;

    /* renamed from: а  reason: contains not printable characters */
    private ISecurityGuardPlugin f705;

    public C0125(ISecurityGuardPlugin iSecurityGuardPlugin) {
        init(iSecurityGuardPlugin, new Object[0]);
    }

    /* renamed from: а  reason: contains not printable characters */
    private Object m386(int i, String str, byte[] bArr, String str2, int i2) throws SecException {
        if (str == null || str.length() <= 0) {
            throw new SecException("", 1601);
        }
        if (i <= 0 || i >= 4) {
            if (i <= 3 || i > f703) {
                return null;
            }
            byte[] bArr2 = (byte[]) this.f705.getRouter().doCommand(12101, new Object[]{Integer.valueOf(i), str, bArr, str2, Integer.valueOf(i2)});
            return i == f703 ? new String(bArr2) : bArr2;
        }
        return (Boolean) this.f705.getRouter().doCommand(12101, new Object[]{Integer.valueOf(i), str, bArr, str2, Integer.valueOf(i2)});
    }

    public byte[] decryptWithToken(String str, byte[] bArr, int i) throws SecException {
        return (byte[]) m386(f704, str, bArr, null, i);
    }

    public byte[] encryptWithToken(String str, byte[] bArr, int i) throws SecException {
        return (byte[]) m386(4, str, bArr, null, i);
    }

    public byte[] getOtp(String str, int i, String[] strArr, byte[][] bArr) throws SecException {
        if (str == null || str.length() <= 0) {
            throw new SecException("", 1601);
        }
        return (byte[]) this.f705.getRouter().doCommand(12102, new Object[]{str, Integer.valueOf(i), strArr, bArr, ""});
    }

    public byte[] getOtp(String str, int i, String[] strArr, byte[][] bArr, String str2) throws SecException {
        if (str == null || str.length() <= 0) {
            throw new SecException("", 1601);
        }
        return (byte[]) this.f705.getRouter().doCommand(12102, new Object[]{str, Integer.valueOf(i), strArr, bArr, str2});
    }

    public int init(ISecurityGuardPlugin iSecurityGuardPlugin, Object... objArr) {
        this.f705 = iSecurityGuardPlugin;
        return 0;
    }

    public boolean isTokenExisted(String str) throws SecException {
        return ((Boolean) m386(2, str, null, null, 0)).booleanValue();
    }

    public void removeToken(String str) throws SecException {
        m386(3, str, null, null, 0);
    }

    public boolean saveToken(String str, String str2, String str3, int i) throws SecException {
        if (str2 == null || str2.length() <= 0) {
            throw new SecException("", 1601);
        }
        try {
            return ((Boolean) m386(1, str, str2.getBytes("UTF-8"), str3, i)).booleanValue();
        } catch (UnsupportedEncodingException unused) {
            throw new SecException("", 1601);
        }
    }

    public String signWithToken(String str, byte[] bArr, int i) throws SecException {
        return (String) m386(f703, str, bArr, null, i);
    }
}
