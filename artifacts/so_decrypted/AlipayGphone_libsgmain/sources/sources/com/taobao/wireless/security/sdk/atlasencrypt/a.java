package com.taobao.wireless.security.sdk.atlasencrypt;

import com.alibaba.wireless.security.mainplugin.SecurityGuardMainPlugin;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.atlasencrypt.IAtlasEncryptComponent;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class a implements IAtlasEncryptComponent {
    private IAtlasEncryptComponent a;

    public a(SecurityGuardMainPlugin securityGuardMainPlugin) {
        this.a = (IAtlasEncryptComponent) securityGuardMainPlugin.getInterface(IAtlasEncryptComponent.class);
    }

    public String atlasSafeEncrypt(String str) {
        try {
            return this.a.atlasSafeEncrypt(str, "");
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }
}
