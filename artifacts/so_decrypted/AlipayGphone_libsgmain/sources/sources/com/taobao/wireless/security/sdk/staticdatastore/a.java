package com.taobao.wireless.security.sdk.staticdatastore;

import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.staticdatastore.IStaticDataStoreComponent;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class a implements IStaticDataStoreComponent {
    private IStaticDataStoreComponent a;

    public a(ISecurityGuardPlugin iSecurityGuardPlugin) {
        this.a = (IStaticDataStoreComponent) iSecurityGuardPlugin.getInterface(IStaticDataStoreComponent.class);
    }

    public String getAppKeyByIndex(int i) {
        try {
            return this.a.getAppKeyByIndex(i, "");
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getExtraData(String str) {
        try {
            return this.a.getExtraData(str, "");
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public int getKeyType(String str) {
        try {
            return this.a.getKeyType(str, "");
        } catch (SecException e) {
            e.printStackTrace();
            return 4;
        }
    }
}
