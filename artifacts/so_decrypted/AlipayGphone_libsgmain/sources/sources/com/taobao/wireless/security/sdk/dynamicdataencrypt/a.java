package com.taobao.wireless.security.sdk.dynamicdataencrypt;

import com.alibaba.wireless.security.mainplugin.SecurityGuardMainPlugin;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptComponent;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class a implements IDynamicDataEncryptComponent {
    private IDynamicDataEncryptComponent a;

    public a(SecurityGuardMainPlugin securityGuardMainPlugin) {
        this.a = (IDynamicDataEncryptComponent) securityGuardMainPlugin.getInterface(IDynamicDataEncryptComponent.class);
    }

    public String dynamicDecrypt(String str) {
        try {
            return this.a.dynamicDecrypt(str);
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String dynamicDecryptDDp(String str) {
        try {
            return this.a.dynamicDecryptDDp(str);
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String dynamicEncrypt(String str) {
        try {
            return this.a.dynamicEncrypt(str);
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String dynamicEncryptDDp(String str) {
        try {
            return this.a.dynamicEncryptDDp(str);
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }
}
