package com.alibaba.wireless.security.open.statickeyencrypt;

import android.util.Base64;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.taobao.wireless.security.adapter.common.SPUtility2;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class a implements IStaticKeyEncryptComponent {
    private ISecurityGuardPlugin a = null;

    public a(ISecurityGuardPlugin iSecurityGuardPlugin) {
        init(iSecurityGuardPlugin, new Object[0]);
    }

    private int a(String str, byte[] bArr) throws SecException {
        if (str == null || str.length() <= 0 || bArr == null || bArr.length <= 0) {
            throw new SecException(701);
        }
        byte[] a = a(704, str.getBytes(), bArr);
        if (a != null && a.length > 0) {
            String readFromSPUnified = SPUtility2.readFromSPUnified("StaticKey", str, null);
            if (SPUtility2.saveToSPUnified("StaticKey", str, new String(a), true)) {
                return (readFromSPUnified == null || readFromSPUnified.length() <= 0) ? 1 : 2;
            }
        }
        return 0;
    }

    private boolean a(String str) {
        String readFromSPUnified = SPUtility2.readFromSPUnified("StaticKey", str, null);
        return readFromSPUnified != null && readFromSPUnified.length() > 0;
    }

    private byte[] a(int i, int i2, byte[] bArr, byte[] bArr2) {
        return (byte[]) this.a.getRouter().doCommand(10605, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), bArr, bArr2});
    }

    private byte[] a(int i, String str, String str2) throws SecException {
        String readFromSPUnified = SPUtility2.readFromSPUnified("StaticKey", str, null);
        String readFromSPUnified2 = SPUtility2.readFromSPUnified("StaticKey", str2, null);
        if (readFromSPUnified == null || readFromSPUnified.length() == 0) {
            throw new SecException(703);
        }
        if (readFromSPUnified2 == null || readFromSPUnified2.length() == 0) {
            throw new SecException(703);
        }
        byte[] a = a(703, i, readFromSPUnified.getBytes(), readFromSPUnified2.getBytes());
        if (a == null || a.length <= 0) {
            return a;
        }
        try {
            return Base64.decode(a, 0);
        } catch (Exception unused) {
            return null;
        }
    }

    private byte[] a(int i, String str, byte[] bArr) throws SecException {
        String readFromSPUnified = SPUtility2.readFromSPUnified("StaticKey", str, null);
        if (readFromSPUnified == null || readFromSPUnified.length() <= 0) {
            throw new SecException(703);
        }
        byte[] a = a(701, i, readFromSPUnified.getBytes(), bArr);
        return (a == null || a.length <= 0) ? a : Base64.decode(a, 0);
    }

    private byte[] a(int i, byte[] bArr, byte[] bArr2) {
        return (byte[]) this.a.getRouter().doCommand(10605, new Object[]{Integer.valueOf(i), bArr, bArr2});
    }

    private int b(String str) {
        if (SPUtility2.readFromSPUnified("StaticKey", str, null) == null) {
            return 2;
        }
        return SPUtility2.removeFromSPUnified("StaticKey", str, true) ? 1 : 0;
    }

    private byte[] b(int i, String str, byte[] bArr) throws SecException {
        String readFromSPUnified = SPUtility2.readFromSPUnified("StaticKey", str, null);
        if (readFromSPUnified == null || readFromSPUnified.length() <= 0) {
            throw new SecException(703);
        }
        return a(702, i, readFromSPUnified.getBytes(), Base64.encode(bArr, 2));
    }

    public byte[] decrypt(int i, String str, byte[] bArr) throws SecException {
        if (str == null || str.length() <= 0 || bArr == null || bArr.length <= 0 || i < 16 || i > 18) {
            throw new SecException(701);
        }
        return b(i, str, bArr);
    }

    public byte[] encrypt(int i, String str, byte[] bArr) throws SecException {
        if (str == null || str.length() <= 0 || bArr == null || bArr.length <= 0 || i < 16 || i > 18) {
            throw new SecException(701);
        }
        return a(i, str, bArr);
    }

    public byte[] encryptSecretData(int i, String str, String str2) throws SecException {
        if (str == null || str.length() <= 0 || str2 == null || str2.length() <= 0 || i < 16 || i > 18) {
            throw new SecException(701);
        }
        return a(i, str, str2);
    }

    public int init(ISecurityGuardPlugin iSecurityGuardPlugin, Object... objArr) {
        this.a = iSecurityGuardPlugin;
        return 0;
    }

    public boolean isSecretExist(String str) throws SecException {
        if (str == null || str.length() <= 0) {
            throw new SecException(701);
        }
        return a(str);
    }

    public int removeSecret(String str) throws SecException {
        if (str == null || str.length() <= 0) {
            throw new SecException(701);
        }
        return b(str);
    }

    public int saveSecret(String str, byte[] bArr) throws SecException {
        if (str == null || str.length() <= 0 || bArr == null || bArr.length <= 0) {
            throw new SecException(701);
        }
        return a(str, bArr);
    }
}
