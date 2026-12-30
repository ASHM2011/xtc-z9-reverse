package com.alibaba.wireless.security.middletierplugin.open.fc;

import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
/* renamed from: com.alibaba.wireless.security.middletierplugin.open.fc.е  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0039 {

    /* renamed from: а  reason: contains not printable characters */
    private static ISecurityGuardPlugin f251;

    /* renamed from: а  reason: contains not printable characters */
    public static void m119(int i) {
        try {
            f251.getRouter().doCommand(13501, new Object[]{Integer.valueOf(i)});
        } catch (Exception unused) {
        }
    }

    /* renamed from: б  reason: contains not printable characters */
    public static void m120(ISecurityGuardPlugin iSecurityGuardPlugin) {
        f251 = iSecurityGuardPlugin;
    }
}
