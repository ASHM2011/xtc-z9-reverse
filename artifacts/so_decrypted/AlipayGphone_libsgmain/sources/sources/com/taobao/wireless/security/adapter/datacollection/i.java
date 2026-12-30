package com.taobao.wireless.security.adapter.datacollection;

import android.content.Context;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class i {
    private static Context a;

    public static String a() {
        String str;
        String str2 = null;
        try {
            str = (String) Class.forName("com.ut.device.UTDevice").getMethod("getUtdid", Context.class).invoke(null, a);
        } catch (Exception unused) {
        }
        if (str != null) {
            try {
                if (str.contains("?")) {
                    str2 = "";
                    str = str2;
                }
            } catch (Exception unused2) {
            }
        }
        return str != null ? str : "";
    }

    public static void a(Context context) {
        if (context == null || a != null) {
            return;
        }
        a = context;
    }
}
