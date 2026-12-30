package com.alibaba.wireless.security.open.dynamicdatastore;

import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import java.io.UnsupportedEncodingException;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class a implements IDynamicDataStoreComponent {
    private ISecurityGuardPlugin a;

    public a(ISecurityGuardPlugin iSecurityGuardPlugin) {
        init(iSecurityGuardPlugin, new Object[0]);
    }

    private int a(String str, String str2, String str3, boolean z) throws SecException {
        return ((Integer) this.a.getRouter().doCommand(10502, new Object[]{5, str3, Boolean.valueOf(z), str, str2})).intValue();
    }

    private Object a(int i, String str, byte[] bArr, int i2) throws SecException {
        if (str == null || str.length() <= 0) {
            throw new SecException("", 501);
        }
        if (i == 8 || i == 9 || i == 13 || i == 12) {
            return (Boolean) this.a.getRouter().doCommand(10503, new Object[]{Integer.valueOf(i), str, bArr, Integer.valueOf(i2)});
        }
        if (i == 10 || i == 11) {
            byte[] bArr2 = (byte[]) this.a.getRouter().doCommand(10503, new Object[]{Integer.valueOf(i), str, bArr, Integer.valueOf(i2)});
            return i == 10 ? new String(bArr2) : bArr2;
        }
        return null;
    }

    private String a(String str, String str2, boolean z) throws SecException {
        byte[] bArr = (byte[]) this.a.getRouter().doCommand(10502, new Object[]{6, str2, Boolean.valueOf(z), str, null});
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

    private void b(String str, String str2, boolean z) throws SecException {
        this.a.getRouter().doCommand(10502, new Object[]{7, str2, Boolean.valueOf(z), str, null});
    }

    public boolean getBoolean(String str) throws SecException {
        String a = a(str, "Z", false);
        if (a != null) {
            try {
                return "1".equals(a);
            } catch (Throwable unused) {
                return false;
            }
        }
        return false;
    }

    public byte[] getByteArray(String str) throws SecException {
        String a = a(str, "[B", false);
        if (a != null) {
            try {
                return com.alibaba.wireless.security.open.a.a.a(a);
            } catch (Throwable unused) {
                return null;
            }
        }
        return null;
    }

    public byte[] getByteArrayDDp(String str) throws SecException {
        String a = a(str, "[B", true);
        if (a != null) {
            try {
                return com.alibaba.wireless.security.open.a.a.a(a);
            } catch (Throwable unused) {
                return null;
            }
        }
        return null;
    }

    public byte[] getByteArrayDDpEx(String str, int i) throws SecException {
        return (byte[]) a(11, str, (byte[]) null, i);
    }

    public float getFloat(String str) throws SecException {
        String a = a(str, "F", false);
        if (a != null) {
            try {
                return Float.parseFloat(a);
            } catch (Throwable unused) {
                return -1.0f;
            }
        }
        return -1.0f;
    }

    public int getInt(String str) throws SecException {
        String a = a(str, "I", false);
        if (a != null) {
            try {
                return Integer.parseInt(a);
            } catch (Throwable unused) {
                return -1;
            }
        }
        return -1;
    }

    public long getLong(String str) throws SecException {
        String a = a(str, "J", false);
        if (a != null) {
            try {
                return Long.parseLong(a);
            } catch (Throwable unused) {
                return -1L;
            }
        }
        return -1L;
    }

    public String getString(String str) throws SecException {
        return a(str, "LString", false);
    }

    public String getStringDDp(String str) throws SecException {
        return a(str, "LString", true);
    }

    public String getStringDDpEx(String str, int i) throws SecException {
        return (String) a(10, str, (byte[]) null, i);
    }

    public int init(ISecurityGuardPlugin iSecurityGuardPlugin, Object... objArr) {
        this.a = iSecurityGuardPlugin;
        return 0;
    }

    public int putBoolean(String str, boolean z) throws SecException {
        return a(str, z ? "1" : "0", "Z", false);
    }

    public int putByteArray(String str, byte[] bArr) throws SecException {
        return a(str, com.alibaba.wireless.security.open.a.a.a(bArr), "[B", false);
    }

    public int putByteArrayDDp(String str, byte[] bArr) throws SecException {
        return a(str, com.alibaba.wireless.security.open.a.a.a(bArr), "[B", true);
    }

    public boolean putByteArrayDDpEx(String str, byte[] bArr, int i) throws SecException {
        return ((Boolean) a(9, str, bArr, i)).booleanValue();
    }

    public int putFloat(String str, float f) throws SecException {
        return a(str, Float.toString(f), "F", false);
    }

    public int putInt(String str, int i) throws SecException {
        return a(str, Integer.toString(i), "I", false);
    }

    public int putLong(String str, long j) throws SecException {
        return a(str, Long.toString(j), "J", false);
    }

    public int putString(String str, String str2) throws SecException {
        return a(str, str2, "LString", false);
    }

    public int putStringDDp(String str, String str2) throws SecException {
        return a(str, str2, "LString", true);
    }

    public boolean putStringDDpEx(String str, String str2, int i) throws SecException {
        if (str2 == null || str2.length() <= 0) {
            throw new SecException("", 501);
        }
        try {
            return ((Boolean) a(8, str, str2.getBytes("UTF-8"), i)).booleanValue();
        } catch (UnsupportedEncodingException unused) {
            throw new SecException("", 501);
        }
    }

    public void removeBoolean(String str) throws SecException {
        b(str, "Z", false);
    }

    public void removeByteArray(String str) throws SecException {
        b(str, "[B", false);
    }

    public void removeByteArrayDDp(String str) throws SecException {
        b(str, "[B", true);
    }

    public void removeByteArrayDDpEx(String str, int i) throws SecException {
        a(13, str, (byte[]) null, i);
    }

    public void removeFloat(String str) throws SecException {
        b(str, "F", false);
    }

    public void removeInt(String str) throws SecException {
        b(str, "I", false);
    }

    public void removeLong(String str) throws SecException {
        b(str, "J", false);
    }

    public void removeString(String str) throws SecException {
        b(str, "LString", false);
    }

    public void removeStringDDp(String str) throws SecException {
        b(str, "LString", true);
    }

    public void removeStringDDpEx(String str, int i) throws SecException {
        a(12, str, (byte[]) null, i);
    }
}
