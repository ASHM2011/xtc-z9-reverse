package com.taobao.wireless.security.adapter.common;

import android.content.Context;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class d {
    private static Context a;
    private static int b;
    private static int c;
    private static Class d;
    private static Class e;
    private static Class f;
    private static Class g;
    private static Class h;
    private static Class i;
    private static Class j;
    private static Method k;
    private static Method l;
    private static Method m;
    private static Method n;
    private static Method o;
    private static Method p;
    private static Method q;
    private static Method r;
    private static Method s;
    private static Method t;
    private static Method u;
    private static Method v;
    private static Method w;
    private static Method x;
    private static Method y;

    public static int a() {
        if (c == 0) {
            synchronized (d.class) {
                if (c == 0) {
                    try {
                        d = Class.forName("mtopsdk.mtop.intf.Mtop");
                        e = Class.forName("mtopsdk.mtop.domain.MethodEnum");
                        f = Class.forName("mtopsdk.mtop.domain.EnvModeEnum");
                        g = Class.forName("mtopsdk.mtop.domain.MtopRequest");
                        h = Class.forName("mtopsdk.mtop.domain.MtopResponse");
                        i = Class.forName("mtopsdk.mtop.intf.MtopBuilder");
                        j = Class.forName("mtopsdk.mtop.util.ReflectUtil");
                        k = g.getMethod("setApiName", String.class);
                        l = g.getMethod("setVersion", String.class);
                        m = g.getMethod("setData", String.class);
                        n = d.getMethod("instance", String.class, Context.class);
                        o = d.getMethod("build", g, String.class);
                        p = i.getMethod("reqMethod", e);
                        q = i.getMethod("syncRequest", new Class[0]);
                        r = i.getMethod("setCustomDomain", String.class);
                        s = i.getMethod("setConnectionTimeoutMilliSecond", Integer.TYPE);
                        t = i.getMethod("setSocketTimeoutMilliSecond", Integer.TYPE);
                        u = h.getMethod("isApiSuccess", new Class[0]);
                        v = h.getMethod("getDataJsonObject", new Class[0]);
                        w = h.getMethod("getRetCode", new Class[0]);
                        x = h.getMethod("getRetMsg", new Class[0]);
                        y = j.getMethod("convertMapToDataStr", Map.class);
                        b = 1;
                    } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    }
                    c = 1;
                }
            }
        }
        return b;
    }

    public static String a(String str, String str2, String str3, Map<String, String> map, byte[] bArr) {
        if (a() == 0) {
            return null;
        }
        try {
            Object newInstance = g.newInstance();
            k.invoke(newInstance, str);
            l.invoke(newInstance, str2);
            if (map == null) {
                map = new HashMap<>();
            }
            map.put("payload", new String(bArr, "UTF-8"));
            HashMap hashMap = new HashMap();
            hashMap.put("request", (String) y.invoke(null, map));
            m.invoke(newInstance, (String) y.invoke(null, hashMap));
            Object invoke = o.invoke(n.invoke(null, null, a), newInstance, null);
            p.invoke(invoke, Enum.valueOf(e, "POST"));
            if (!TextUtils.isEmpty(str3)) {
                r.invoke(invoke, str3);
            }
            s.invoke(invoke, 5000);
            t.invoke(invoke, 5000);
            Object invoke2 = q.invoke(invoke, new Object[0]);
            if (invoke2 == null) {
                return null;
            }
            String str4 = (String) w.invoke(invoke2, new Object[0]);
            String str5 = (String) x.invoke(invoke2, new Object[0]);
            if (!((Boolean) u.invoke(invoke2, new Object[0])).booleanValue()) {
                return str4.concat("|") + str5;
            }
            JSONObject jSONObject = (JSONObject) v.invoke(invoke2, new Object[0]);
            if (jSONObject != null) {
                return str4.concat("|") + jSONObject.toString();
            }
            return str4.concat("|") + str5;
        } catch (Exception unused) {
            return null;
        }
    }

    public static void a(Context context) {
        if (context != null) {
            a = context;
        }
    }
}
