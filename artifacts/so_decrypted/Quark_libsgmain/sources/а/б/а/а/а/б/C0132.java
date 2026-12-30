package а.б.а.а.а.б;

import com.alibaba.wireless.security.mainplugin.SecurityGuardMainPlugin;
import com.taobao.wireless.security.adapter.datacollection.C0105;
import com.taobao.wireless.security.sdk.datacollection.IDataCollectionComponent;
/* renamed from: а.б.а.а.а.б.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0132 implements IDataCollectionComponent {

    /* renamed from: а  reason: contains not printable characters */
    private C0105 f729;

    public C0132(SecurityGuardMainPlugin securityGuardMainPlugin) {
        this.f729 = C0105.m331(securityGuardMainPlugin);
    }

    public String getEncryptedDevAndEnvInfo(int i, String str) {
        return null;
    }

    public String getNick() {
        try {
            return this.f729.m335();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getNickEx(int i) {
        try {
            return this.f729.m336(i);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean setNick(String str) {
        try {
            return this.f729.m337(str);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean setNickEx(int i, String str) {
        try {
            return this.f729.m338(i, str);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
