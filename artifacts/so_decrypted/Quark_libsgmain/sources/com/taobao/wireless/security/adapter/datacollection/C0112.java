package com.taobao.wireless.security.adapter.datacollection;

import android.content.Context;
/* renamed from: com.taobao.wireless.security.adapter.datacollection.е  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0112 {

    /* renamed from: а  reason: contains not printable characters */
    private static Context f632;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* renamed from: а  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m354() {
        String str;
        String str2 = null;
        try {
            str = (String) Class.forName("com.ut.device.UTDevice").getMethod("getUtdid", Context.class).invoke(null, f632);
            if (str != null) {
                try {
                    if (str.contains("?")) {
                        str = "";
                    }
                } catch (Exception unused) {
                    str2 = str;
                    str = str2;
                    if (str == null) {
                    }
                }
            }
        } catch (Exception unused2) {
        }
        return str == null ? str : "";
    }

    /* renamed from: б  reason: contains not printable characters */
    public static void m355(Context context) {
        if (context == null || f632 != null) {
            return;
        }
        f632 = context;
    }
}
