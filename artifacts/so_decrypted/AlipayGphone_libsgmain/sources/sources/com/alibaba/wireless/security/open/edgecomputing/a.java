package com.alibaba.wireless.security.open.edgecomputing;

import android.content.Context;
import com.alibaba.wireless.security.framework.IRouterComponent;
import com.alibaba.wireless.security.mainplugin.SecurityGuardMainPlugin;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class a {
    public static Context a;
    public static IRouterComponent b;
    private static SecurityGuardMainPlugin c;

    public static Context a() {
        return a;
    }

    public static void a(Context context, IRouterComponent iRouterComponent, SecurityGuardMainPlugin securityGuardMainPlugin) {
        a = context;
        b = iRouterComponent;
        c = securityGuardMainPlugin;
    }

    public static IRouterComponent b() {
        return b;
    }
}
