package а.а.а.а.а.в;

import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.compat.ICompatComponent;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
/* renamed from: а.а.а.а.а.в.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0120 implements ICompatComponent {

    /* renamed from: а  reason: contains not printable characters */
    private static ISecurityGuardPlugin f669 = null;

    /* renamed from: б  reason: contains not printable characters */
    private static final int f670 = 32;

    /* renamed from: в  reason: contains not printable characters */
    private static final int f671 = 24;

    public C0120(ISecurityGuardPlugin iSecurityGuardPlugin) {
        init(iSecurityGuardPlugin, new Object[0]);
    }

    /* renamed from: а  reason: contains not printable characters */
    private String m377(int i) {
        return (String) f669.getRouter().doCommand(12801, new Object[]{Integer.valueOf(i)});
    }

    public String getCachedSecurityToken(int i) throws SecException {
        String m377 = m377(i);
        return (m377 == null || "".equals(m377) || !(m377.length() == 32 || m377.length() == f671)) ? "000000000000000000000000" : m377;
    }

    public int init(ISecurityGuardPlugin iSecurityGuardPlugin, Object... objArr) {
        f669 = iSecurityGuardPlugin;
        return 0;
    }
}
