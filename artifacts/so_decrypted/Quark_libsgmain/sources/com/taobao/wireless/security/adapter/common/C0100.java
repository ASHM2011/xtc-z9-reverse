package com.taobao.wireless.security.adapter.common;
/* renamed from: com.taobao.wireless.security.adapter.common.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0100 {
    /* renamed from: а  reason: contains not printable characters */
    public static String m313(String str) {
        if (str == null || str.length() != 0) {
            return str;
        }
        return null;
    }

    /* renamed from: б  reason: contains not printable characters */
    public static boolean m314(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        return (str == null || str2 == null || !str.equals(str2)) ? false : true;
    }

    /* renamed from: в  reason: contains not printable characters */
    public static boolean m315(String... strArr) {
        return !m316(strArr);
    }

    /* renamed from: г  reason: contains not printable characters */
    public static boolean m316(String... strArr) {
        for (String str : strArr) {
            if (str == null || "".equals(str)) {
                return true;
            }
        }
        return false;
    }
}
