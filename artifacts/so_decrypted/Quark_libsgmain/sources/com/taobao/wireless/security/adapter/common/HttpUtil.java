package com.taobao.wireless.security.adapter.common;

import java.util.HashMap;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class HttpUtil {

    /* renamed from: а  reason: contains not printable characters */
    private static String f554 = "HttpUtil";

    /* renamed from: б  reason: contains not printable characters */
    private static int f555 = 1000;

    public static String downloadFileBridge(String str, String str2) {
        return C0102.m321(str, str2);
    }

    public static String sendSyncHttpGetRequestBridge(String str) {
        C0101 m318 = C0102.m318(str, null);
        if (m318 != null) {
            return m318.f571;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0060 A[Catch: Exception -> 0x0063, TRY_LEAVE, TryCatch #0 {Exception -> 0x0063, blocks: (B:25:0x004a, B:27:0x0060), top: B:31:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String sendSyncHttpPostRequestBridge(String str, String str2, String str3, int i, int i2) {
        byte[] bytes;
        C0101 m320;
        if (str == null || str.length() == 0 || str3 == null || str3.length() == 0) {
            return null;
        }
        try {
            if (i == 1) {
                if (str2 == null || str2.length() == 0) {
                    return null;
                }
                if (C0100.m315(str2)) {
                    new HashMap().put("keyindex", str2);
                }
            } else if (i == 2) {
                bytes = str3.replace("+", "%2B").getBytes();
                m320 = C0102.m320(str, null, bytes, "application/x-www-form-urlencoded;charset=UTF-8", i2 * f555, i2 * f555);
                if (m320.f572 != 200) {
                    return m320.f571;
                }
                return null;
            }
            m320 = C0102.m320(str, null, bytes, "application/x-www-form-urlencoded;charset=UTF-8", i2 * f555, i2 * f555);
            if (m320.f572 != 200) {
            }
        } catch (Exception unused) {
            return null;
        }
        bytes = str3.getBytes();
    }
}
