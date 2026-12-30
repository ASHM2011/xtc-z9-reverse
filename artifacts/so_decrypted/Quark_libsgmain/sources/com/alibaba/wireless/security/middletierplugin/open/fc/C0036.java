package com.alibaba.wireless.security.middletierplugin.open.fc;

import com.alibaba.wireless.security.middletierplugin.open.fc.strategy.C0029;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
/* renamed from: com.alibaba.wireless.security.middletierplugin.open.fc.в  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0036 {

    /* renamed from: а  reason: contains not printable characters */
    public static final String f203 = "bx-action";

    /* renamed from: б  reason: contains not printable characters */
    public static final String f204 = "bx-log-ratio";

    /* renamed from: в  reason: contains not printable characters */
    public static final String f205 = "bx-retry";

    /* renamed from: г  reason: contains not printable characters */
    public static final String f206 = "bx-subcode";

    /* renamed from: д  reason: contains not printable characters */
    public static final String f207 = "bx-close-btn";

    /* renamed from: е  reason: contains not printable characters */
    public static final String f208 = "location";

    /* renamed from: ж  reason: contains not printable characters */
    public static final String f209 = "bx-sleep";

    /* renamed from: з  reason: contains not printable characters */
    public static final String f210 = "x-skip-bx-sleep";

    /* renamed from: и  reason: contains not printable characters */
    public static final String f211 = "bx-view-timeout";

    /* renamed from: й  reason: contains not printable characters */
    public static final String f212 = "bx-extra-info";

    /* renamed from: к  reason: contains not printable characters */
    public static final String f213 = "x-bx-resend";

    /* renamed from: л  reason: contains not printable characters */
    public static final String f214 = "bx-uuid";

    /* renamed from: м  reason: contains not printable characters */
    public static final String f215 = "bx-download-config";

    /* renamed from: н  reason: contains not printable characters */
    public static final String f216 = "uuid=";

    /* renamed from: о  reason: contains not printable characters */
    public static final String f217 = "bx-view-interval";

    /* renamed from: п  reason: contains not printable characters */
    public static final String f218 = "bx-show";

    /* renamed from: р  reason: contains not printable characters */
    public static final String f219 = "bx-show-new";

    /* renamed from: с  reason: contains not printable characters */
    public static final String f220 = "bx-cover-close";

    /* renamed from: т  reason: contains not printable characters */
    public static final String f221 = "bx-subtype";

    /* renamed from: у  reason: contains not printable characters */
    public static final String f222 = "login";

    /* renamed from: ф  reason: contains not printable characters */
    public static final String f223 = "sample";

    /* renamed from: х  reason: contains not printable characters */
    private static volatile boolean f224 = false;

    /* renamed from: ц  reason: contains not printable characters */
    public static int f225 = 10;

    /* renamed from: ч  reason: contains not printable characters */
    private static volatile long f226 = 0;

    /* renamed from: ш  reason: contains not printable characters */
    public static final String f227 = "BXLOG";

    /* renamed from: ё  reason: contains not printable characters */
    public static final String f228 = "Location";

    /* renamed from: а  reason: contains not printable characters */
    public static HashMap<String, Object> m112(JSONObject jSONObject) {
        HashMap<String, Object> hashMap = new HashMap<>();
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject.get(next));
            }
        } catch (Exception e) {
            String str = "JsonToMap Exception : " + e.getMessage();
        }
        return hashMap;
    }

    /* renamed from: б  reason: contains not printable characters */
    public static String m113(int i, HashMap hashMap, String str, String str2, String str3) {
        String[] split;
        String substring;
        try {
            if (!hashMap.containsKey(str2)) {
                if (str == null || str.isEmpty()) {
                    return "";
                }
                for (String str4 : str.split("&")) {
                    if (str4.startsWith(str3)) {
                        substring = str4.substring(str3.length());
                    }
                }
                return "";
            }
            Object obj = hashMap.get(str2);
            if (i == 0) {
                return (String) obj;
            }
            if (i != 1) {
                return "";
            }
            substring = (String) ((List) obj).get(0);
            return substring;
        } catch (Exception e) {
            String str5 = "getBXUUID : " + e.getMessage();
            return "";
        }
    }

    /* renamed from: в  reason: contains not printable characters */
    public static boolean m114() {
        return f224;
    }

    /* renamed from: г  reason: contains not printable characters */
    public static boolean m115(C0029 c0029, boolean z) {
        if (c0029.m91() == 0 || z) {
            return true;
        }
        return f226 <= 0 || System.currentTimeMillis() >= f226;
    }

    /* renamed from: д  reason: contains not printable characters */
    public static void m116(C0029 c0029) {
        if (c0029.m91() == 0) {
            return;
        }
        f226 = System.currentTimeMillis() + c0029.m91();
    }

    /* renamed from: е  reason: contains not printable characters */
    public static void m117(boolean z) {
        f224 = z;
    }

    /* renamed from: ё  reason: contains not printable characters */
    public static boolean m118(long j, String str) {
        boolean z = j % ((long) f225) == 0;
        if (str != null) {
            try {
                return j % ((long) f225) < ((long) Integer.parseInt(str));
            } catch (Exception e) {
                String str2 = "shouldUtOrNot needUT = " + str + ", error : " + e.getMessage();
                return z;
            }
        }
        return z;
    }
}
