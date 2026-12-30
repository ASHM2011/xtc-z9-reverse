package а.б.а.а.а.ё;

import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.securitybody.ApmSecurityBodyPluginAdapter;
import com.taobao.wireless.security.sdk.securitybody.ISecurityBodyComponent;
import java.util.HashMap;
/* renamed from: а.б.а.а.а.ё.б  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0140 implements ISecurityBodyComponent {

    /* renamed from: а  reason: contains not printable characters */
    private ISecurityGuardPlugin f739;

    /* renamed from: б  reason: contains not printable characters */
    private com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent f740;

    public C0140(ISecurityGuardPlugin iSecurityGuardPlugin) {
        this.f739 = iSecurityGuardPlugin;
        if (iSecurityGuardPlugin != null) {
            this.f740 = (com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent) iSecurityGuardPlugin.getInterface(com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent.class);
        }
    }

    public String getSecurityBodyData(String str) {
        return getSecurityBodyDataEx(str, null, 0);
    }

    public String getSecurityBodyData(String str, String str2) {
        return getSecurityBodyDataEx(str, str2, 0);
    }

    public String getSecurityBodyDataEx(String str, String str2, int i) {
        ApmSecurityBodyPluginAdapter.monitorStart("getSecurityBodyDataEx");
        try {
            String securityBodyDataEx = this.f740.getSecurityBodyDataEx(str, str2, "", (HashMap) null, i, 3);
            ApmSecurityBodyPluginAdapter.monitorEnd("getSecurityBodyDataEx");
            return securityBodyDataEx;
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean initSecurityBody(String str) {
        if (str == null) {
            return false;
        }
        return ((Boolean) this.f739.getRouter().doCommand(20101, new Object[]{str, this.f739.getContext().getPackageName()})).booleanValue();
    }

    public boolean putUserActionRecord(String str, String str2, float f, float f2) {
        if (str == null || str2 == null) {
            return false;
        }
        return ((Boolean) this.f739.getRouter().doCommand(20104, new Object[]{str, str2, Float.valueOf(f), Float.valueOf(f2)})).booleanValue();
    }

    public boolean putUserTrackRecord(String str) {
        if (str == null) {
            return false;
        }
        return ((Boolean) this.f739.getRouter().doCommand(20103, new Object[]{str})).booleanValue();
    }

    public void setSecurityBodyServer(int i) {
        this.f739.getRouter().doCommand(20105, new Object[]{Integer.valueOf(i)});
    }
}
