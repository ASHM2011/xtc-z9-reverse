package com.taobao.wireless.security.sdk.datacollection;

import com.alibaba.wireless.security.mainplugin.SecurityGuardMainPlugin;
import com.taobao.wireless.security.adapter.datacollection.b;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class a implements IDataCollectionComponent {
    private b a;

    public a(SecurityGuardMainPlugin securityGuardMainPlugin) {
        this.a = b.a(securityGuardMainPlugin);
    }

    public String getEncryptedDevAndEnvInfo(int i, String str) {
        return null;
    }

    public String getNick() {
        try {
            return this.a.a();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getNickEx(int i) {
        try {
            return this.a.a(i);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean setNick(String str) {
        try {
            return this.a.a(str);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean setNickEx(int i, String str) {
        try {
            return this.a.a(i, str);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
