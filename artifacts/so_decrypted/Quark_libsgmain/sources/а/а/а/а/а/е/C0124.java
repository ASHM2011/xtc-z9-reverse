package а.а.а.а.а.е;

import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.dynamicdatastore.IDynamicDataStoreComponent;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import java.io.UnsupportedEncodingException;
import а.а.а.а.а.б.C0119;
/* renamed from: а.а.а.а.а.е.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0124 implements IDynamicDataStoreComponent {

    /* renamed from: б  reason: contains not printable characters */
    private static final String f681 = "DynamicData";

    /* renamed from: в  reason: contains not printable characters */
    private static final String f682 = "[B";

    /* renamed from: г  reason: contains not printable characters */
    private static final String f683 = "LString";

    /* renamed from: д  reason: contains not printable characters */
    private static final String f684 = "I";

    /* renamed from: е  reason: contains not printable characters */
    private static final String f685 = "F";

    /* renamed from: ж  reason: contains not printable characters */
    private static final String f686 = "Z";

    /* renamed from: з  reason: contains not printable characters */
    private static final int f687 = 5;

    /* renamed from: и  reason: contains not printable characters */
    private static final int f688 = 6;

    /* renamed from: й  reason: contains not printable characters */
    private static final int f689 = 7;

    /* renamed from: к  reason: contains not printable characters */
    private static final int f690 = 8;

    /* renamed from: л  reason: contains not printable characters */
    private static final int f691 = 9;

    /* renamed from: м  reason: contains not printable characters */
    private static final int f692 = 10;

    /* renamed from: н  reason: contains not printable characters */
    private static final int f693 = 11;

    /* renamed from: о  reason: contains not printable characters */
    private static final int f694 = 12;

    /* renamed from: п  reason: contains not printable characters */
    private static final int f695 = 13;

    /* renamed from: ё  reason: contains not printable characters */
    private static final String f696 = "J";

    /* renamed from: а  reason: contains not printable characters */
    private ISecurityGuardPlugin f697;

    public C0124(ISecurityGuardPlugin iSecurityGuardPlugin) {
        init(iSecurityGuardPlugin, new Object[0]);
    }

    /* renamed from: а  reason: contains not printable characters */
    private Object m382(int i, String str, byte[] bArr, int i2) throws SecException {
        if (str == null || str.length() <= 0) {
            throw new SecException("", 501);
        }
        if (i == f690 || i == f691 || i == f695 || i == f694) {
            return (Boolean) this.f697.getRouter().doCommand(10503, new Object[]{Integer.valueOf(i), str, bArr, Integer.valueOf(i2)});
        }
        if (i == f692 || i == f693) {
            byte[] bArr2 = (byte[]) this.f697.getRouter().doCommand(10503, new Object[]{Integer.valueOf(i), str, bArr, Integer.valueOf(i2)});
            return i == f692 ? new String(bArr2) : bArr2;
        }
        return null;
    }

    /* renamed from: б  reason: contains not printable characters */
    private String m383(String str, String str2, boolean z) throws SecException {
        byte[] bArr = (byte[]) this.f697.getRouter().doCommand(10502, new Object[]{Integer.valueOf((int) f688), str2, Boolean.valueOf(z), str, null});
        if (bArr != null) {
            try {
                if (bArr.length > 0) {
                    return new String(bArr, "UTF-8");
                }
            } catch (Exception unused) {
                throw new SecException("return invalid String result", 499);
            }
        }
        throw new SecException("return null byteResult", 499);
    }

    /* renamed from: в  reason: contains not printable characters */
    private int m384(String str, String str2, String str3, boolean z) throws SecException {
        return ((Integer) this.f697.getRouter().doCommand(10502, new Object[]{Integer.valueOf((int) f687), str3, Boolean.valueOf(z), str, str2})).intValue();
    }

    /* renamed from: г  reason: contains not printable characters */
    private void m385(String str, String str2, boolean z) throws SecException {
        this.f697.getRouter().doCommand(10502, new Object[]{7, str2, Boolean.valueOf(z), str, null});
    }

    public boolean getBoolean(String str) throws SecException {
        String m383 = m383(str, f686, false);
        if (m383 != null) {
            try {
                return "1".equals(m383);
            } catch (Throwable unused) {
                return false;
            }
        }
        return false;
    }

    public byte[] getByteArray(String str) throws SecException {
        String m383 = m383(str, f682, false);
        if (m383 != null) {
            try {
                return C0119.m376(m383);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public byte[] getByteArrayDDp(String str) throws SecException {
        String m383 = m383(str, f682, true);
        if (m383 != null) {
            try {
                return C0119.m376(m383);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public byte[] getByteArrayDDpEx(String str, int i) throws SecException {
        return (byte[]) m382(f693, str, null, i);
    }

    public float getFloat(String str) throws SecException {
        String m383 = m383(str, f685, false);
        if (m383 != null) {
            try {
                return Float.parseFloat(m383);
            } catch (Throwable unused) {
            }
        }
        return -1.0f;
    }

    public int getInt(String str) throws SecException {
        String m383 = m383(str, f684, false);
        if (m383 != null) {
            try {
                return Integer.parseInt(m383);
            } catch (Throwable unused) {
            }
        }
        return -1;
    }

    public long getLong(String str) throws SecException {
        String m383 = m383(str, f696, false);
        if (m383 != null) {
            try {
                return Long.parseLong(m383);
            } catch (Throwable unused) {
            }
        }
        return -1L;
    }

    public String getString(String str) throws SecException {
        return m383(str, f683, false);
    }

    public String getStringDDp(String str) throws SecException {
        return m383(str, f683, true);
    }

    public String getStringDDpEx(String str, int i) throws SecException {
        return (String) m382(f692, str, null, i);
    }

    public int init(ISecurityGuardPlugin iSecurityGuardPlugin, Object... objArr) {
        this.f697 = iSecurityGuardPlugin;
        return 0;
    }

    public int putBoolean(String str, boolean z) throws SecException {
        return m384(str, z ? "1" : "0", f686, false);
    }

    public int putByteArray(String str, byte[] bArr) throws SecException {
        return m384(str, C0119.m375(bArr), f682, false);
    }

    public int putByteArrayDDp(String str, byte[] bArr) throws SecException {
        return m384(str, C0119.m375(bArr), f682, true);
    }

    public boolean putByteArrayDDpEx(String str, byte[] bArr, int i) throws SecException {
        return ((Boolean) m382(f691, str, bArr, i)).booleanValue();
    }

    public int putFloat(String str, float f) throws SecException {
        return m384(str, Float.toString(f), f685, false);
    }

    public int putInt(String str, int i) throws SecException {
        return m384(str, Integer.toString(i), f684, false);
    }

    public int putLong(String str, long j) throws SecException {
        return m384(str, Long.toString(j), f696, false);
    }

    public int putString(String str, String str2) throws SecException {
        return m384(str, str2, f683, false);
    }

    public int putStringDDp(String str, String str2) throws SecException {
        return m384(str, str2, f683, true);
    }

    public boolean putStringDDpEx(String str, String str2, int i) throws SecException {
        if (str2 == null || str2.length() <= 0) {
            throw new SecException("", 501);
        }
        try {
            return ((Boolean) m382(f690, str, str2.getBytes("UTF-8"), i)).booleanValue();
        } catch (UnsupportedEncodingException unused) {
            throw new SecException("", 501);
        }
    }

    public void removeBoolean(String str) throws SecException {
        m385(str, f686, false);
    }

    public void removeByteArray(String str) throws SecException {
        m385(str, f682, false);
    }

    public void removeByteArrayDDp(String str) throws SecException {
        m385(str, f682, true);
    }

    public void removeByteArrayDDpEx(String str, int i) throws SecException {
        m382(f695, str, null, i);
    }

    public void removeFloat(String str) throws SecException {
        m385(str, f685, false);
    }

    public void removeInt(String str) throws SecException {
        m385(str, f684, false);
    }

    public void removeLong(String str) throws SecException {
        m385(str, f696, false);
    }

    public void removeString(String str) throws SecException {
        m385(str, f683, false);
    }

    public void removeStringDDp(String str) throws SecException {
        m385(str, f683, true);
    }

    public void removeStringDDpEx(String str, int i) throws SecException {
        m382(f694, str, null, i);
    }
}
