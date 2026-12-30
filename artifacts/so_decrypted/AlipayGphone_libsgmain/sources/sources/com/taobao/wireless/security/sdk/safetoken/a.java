package com.taobao.wireless.security.sdk.safetoken;

import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.safetoken.ISafeTokenComponent;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class a implements ISafeTokenComponent {
    private ISafeTokenComponent a;
    private ISecurityGuardPlugin b;

    public a(ISecurityGuardPlugin iSecurityGuardPlugin) {
        this.b = iSecurityGuardPlugin;
        this.a = (ISafeTokenComponent) iSecurityGuardPlugin.getInterface(ISafeTokenComponent.class);
    }

    public byte[] decryptWithToken(String str, byte[] bArr, int i) {
        try {
            return this.a.decryptWithToken(str, bArr, i);
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public byte[] encryptWithToken(String str, byte[] bArr, int i) {
        try {
            return this.a.encryptWithToken(str, bArr, i);
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public byte[] getOtp(String str, int i, String[] strArr, byte[][] bArr) {
        try {
            return this.a.getOtp(str, i, strArr, bArr);
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean isTokenExisted(String str) {
        try {
            return this.a.isTokenExisted(str);
        } catch (SecException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void removeToken(String str) {
        try {
            this.a.removeToken(str);
        } catch (SecException e) {
            e.printStackTrace();
        }
    }

    public boolean saveToken(String str, String str2, String str3, int i) {
        try {
            return this.a.saveToken(str, str2, str3, i);
        } catch (SecException e) {
            e.printStackTrace();
            return false;
        }
    }

    public String signWithToken(String str, byte[] bArr, int i) {
        try {
            return this.a.signWithToken(str, bArr, i);
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }
}
