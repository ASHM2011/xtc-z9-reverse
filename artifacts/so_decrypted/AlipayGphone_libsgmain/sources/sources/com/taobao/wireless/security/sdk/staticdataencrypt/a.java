package com.taobao.wireless.security.sdk.staticdataencrypt;

import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class a implements IStaticDataEncryptComponent {
    private IStaticDataEncryptComponent a;

    public a(ISecurityGuardPlugin iSecurityGuardPlugin) {
        this.a = (IStaticDataEncryptComponent) iSecurityGuardPlugin.getInterface(IStaticDataEncryptComponent.class);
    }

    public byte[] staticBinarySafeDecrypt(int i, String str, byte[] bArr) {
        try {
            return this.a.staticBinarySafeDecrypt(i, str, bArr, "");
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public byte[] staticBinarySafeDecryptNoB64(int i, String str, byte[] bArr) {
        try {
            return this.a.staticBinarySafeDecryptNoB64(i, str, bArr, "");
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public byte[] staticBinarySafeEncrypt(int i, String str, byte[] bArr) {
        try {
            return this.a.staticBinarySafeEncrypt(i, str, bArr, "");
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public byte[] staticBinarySafeEncryptNoB64(int i, String str, byte[] bArr) {
        try {
            return this.a.staticBinarySafeEncryptNoB64(i, str, bArr, "");
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String staticSafeDecrypt(int i, String str, String str2) {
        try {
            return this.a.staticSafeDecrypt(i, str, str2, "");
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String staticSafeEncrypt(int i, String str, String str2) {
        try {
            return this.a.staticSafeEncrypt(i, str, str2, "");
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }
}
