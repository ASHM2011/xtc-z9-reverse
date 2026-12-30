package com.taobao.wireless.security.adapter.common;

import java.util.HashMap;
import java.util.Map;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class HttpUtil {
    private static String a = "HttpUtil";
    private static int b = 1000;

    public static String downloadFileBridge(String str, String str2) {
        return c.a(str, str2);
    }

    public static String sendSyncHttpGetRequestBridge(String str) {
        b a2 = c.a(str, (Map<String, String>) null);
        if (a2 != null) {
            return a2.a;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0061 A[Catch: Exception -> 0x0064, TRY_LEAVE, TryCatch #0 {Exception -> 0x0064, blocks: (B:25:0x004b, B:27:0x0061), top: B:31:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String sendSyncHttpPostRequestBridge(String str, String str2, String str3, int i, int i2) {
        byte[] bytes;
        b a2;
        if (str == null || str.length() == 0 || str3 == null || str3.length() == 0) {
            return null;
        }
        try {
            if (i == 1) {
                if (str2 == null || str2.length() == 0) {
                    return null;
                }
                if (a.b(str2)) {
                    new HashMap().put("keyindex", str2);
                }
            } else if (i == 2) {
                bytes = str3.replace("+", "%2B").getBytes();
                a2 = c.a(str, null, bytes, "application/x-www-form-urlencoded;charset=UTF-8", i2 * b, i2 * b);
                if (a2.b != 200) {
                    return a2.a;
                }
                return null;
            }
            a2 = c.a(str, null, bytes, "application/x-www-form-urlencoded;charset=UTF-8", i2 * b, i2 * b);
            if (a2.b != 200) {
            }
        } catch (Exception unused) {
            return null;
        }
        bytes = str3.getBytes();
    }
}
