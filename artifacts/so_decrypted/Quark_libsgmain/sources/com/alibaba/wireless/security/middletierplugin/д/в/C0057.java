package com.alibaba.wireless.security.middletierplugin.д.в;

import android.content.Context;
import android.util.Log;
import com.alibaba.wireless.security.middletierplugin.C0043;
import com.alibaba.wireless.security.middletierplugin.C0045;
import com.alibaba.wireless.security.middletierplugin.open.fc.FCComponent;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.util.HashMap;
/* renamed from: com.alibaba.wireless.security.middletierplugin.д.в.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0057 {

    /* renamed from: а  reason: contains not printable characters */
    private static Context f331 = null;

    /* renamed from: б  reason: contains not printable characters */
    private static volatile Object f332 = null;

    /* renamed from: в  reason: contains not printable characters */
    private static volatile int f333 = 0;

    /* renamed from: г  reason: contains not printable characters */
    private static ISecurityGuardPlugin f334 = null;

    /* renamed from: д  reason: contains not printable characters */
    private static C0057 f335 = null;

    /* renamed from: е  reason: contains not printable characters */
    private static final String f336 = "init";

    /* renamed from: ж  reason: contains not printable characters */
    private static final String f337 = "authCode";

    /* renamed from: з  reason: contains not printable characters */
    private static final String f338 = "data";

    /* renamed from: и  reason: contains not printable characters */
    private static final String f339 = "appkey";

    /* renamed from: й  reason: contains not printable characters */
    private static final String f340 = "api";

    /* renamed from: к  reason: contains not printable characters */
    private static final String f341 = "env";

    /* renamed from: л  reason: contains not printable characters */
    private static final String f342 = "extendParas";

    /* renamed from: м  reason: contains not printable characters */
    private static final String f343 = "useWua";

    /* renamed from: н  reason: contains not printable characters */
    private static final String f344 = "signKey";

    /* renamed from: о  reason: contains not printable characters */
    private static final String f345 = "miniWua";

    /* renamed from: п  reason: contains not printable characters */
    private static final String f346 = "requestId";

    /* renamed from: р  reason: contains not printable characters */
    private static final String f347 = "bizId";

    /* renamed from: с  reason: contains not printable characters */
    private static final String f348 = "flag";

    /* renamed from: т  reason: contains not printable characters */
    private static boolean f349 = false;

    /* renamed from: у  reason: contains not printable characters */
    private static InvocationHandler f350 = new C0058();

    /* renamed from: ё  reason: contains not printable characters */
    private static final String f351 = "getSecurityFactors";

    /* renamed from: com.alibaba.wireless.security.middletierplugin.д.в.а$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    static class C0058 implements InvocationHandler {
        C0058() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            char c;
            String name = method.getName();
            int hashCode = name.hashCode();
            if (hashCode != 3237136) {
                if (hashCode == 165313390 && name.equals(C0057.f351)) {
                    c = 1;
                }
                c = 65535;
            } else {
                if (name.equals(C0057.f336)) {
                    c = 0;
                }
                c = 65535;
            }
            if (c == 0) {
                C0057.f335.m188((HashMap) objArr[0]);
                return null;
            } else if (c != 1) {
                return null;
            } else {
                return C0057.f335.m187((HashMap) objArr[0]);
            }
        }
    }

    private C0057(ISecurityGuardPlugin iSecurityGuardPlugin) {
        f334 = iSecurityGuardPlugin;
    }

    /* renamed from: б  reason: contains not printable characters */
    private String m182(HashMap<String, String> hashMap) {
        String m186;
        StringBuilder sb = new StringBuilder();
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                String m1862 = m186(str);
                if (m1862 != null && m1862.length() > 0 && (m186 = m186(hashMap.get(m1862))) != null) {
                    if (sb.length() != 0) {
                        sb.append("&");
                    }
                    sb.append(m1862);
                    sb.append("=");
                    sb.append(m186);
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: в  reason: contains not printable characters */
    public static Long m183() {
        Long valueOf = Long.valueOf(System.currentTimeMillis() * 1000);
        Long valueOf2 = Long.valueOf(System.nanoTime());
        return Long.valueOf(valueOf.longValue() + ((valueOf2.longValue() - ((valueOf2.longValue() / 1000000) * 1000000)) / 1000));
    }

    /* renamed from: г  reason: contains not printable characters */
    public static int m184() {
        return f333;
    }

    /* renamed from: д  reason: contains not printable characters */
    public static Object m185(Class cls, ISecurityGuardPlugin iSecurityGuardPlugin, Context context) {
        if (f332 == null) {
            synchronized (C0057.class) {
                if (f332 == null) {
                    f332 = C0045.m133(cls, f350);
                    f335 = new C0057(iSecurityGuardPlugin);
                    f331 = context;
                }
            }
        }
        return f332;
    }

    /* renamed from: ж  reason: contains not printable characters */
    private String m186(String str) {
        if (str != null) {
            try {
                return URLEncoder.encode(str, "UTF-8");
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: е  reason: contains not printable characters */
    public HashMap<String, String> m187(HashMap<String, Object> hashMap) throws SecException {
        int i;
        HashMap<String, String> hashMap2;
        if (hashMap == null || hashMap.isEmpty()) {
            throw new SecException(2401);
        }
        if (hashMap.isEmpty() || !hashMap.containsKey(f339) || !hashMap.containsKey(f338) || !hashMap.containsKey(f343) || hashMap.get(f339) == null || hashMap.get(f338) == null || hashMap.get(f343) == null) {
            throw new SecException(2401);
        }
        C0043.m128(f351);
        String str = (String) hashMap.get(f339);
        String str2 = (String) hashMap.get(f338);
        boolean booleanValue = ((Boolean) hashMap.get(f343)).booleanValue();
        String str3 = null;
        String str4 = (!hashMap.containsKey(f337) || hashMap.get(f337) == null) ? null : (String) hashMap.get(f337);
        String str5 = (!hashMap.containsKey(f344) || hashMap.get(f344) == null) ? null : (String) hashMap.get(f344);
        if (!hashMap.containsKey(f341) || hashMap.get(f341) == null) {
            i = 0;
        } else {
            i = ((Integer) hashMap.get(f341)).intValue();
            if (FCComponent.getFcbxstSwitch() > 0) {
                f333 = i;
            }
        }
        String str6 = hashMap.get(f340) != null ? (String) hashMap.get(f340) : null;
        String m182 = (!hashMap.containsKey(f342) || hashMap.get(f342) == null) ? null : m182((HashMap) hashMap.get(f342));
        String str7 = (!hashMap.containsKey(f345) || hashMap.get(f345) == null) ? null : (String) hashMap.get(f345);
        if (hashMap.containsKey(f346) && hashMap.get(f346) != null) {
            str3 = (String) hashMap.get(f346);
        }
        int intValue = (!hashMap.containsKey(f347) || hashMap.get(f347) == null) ? 0 : ((Integer) hashMap.get(f347)).intValue();
        int intValue2 = (!hashMap.containsKey(f348) || hashMap.get(f348) == null) ? 0 : ((Integer) hashMap.get(f348)).intValue();
        synchronized (f350) {
            f334.getRouter().doCommand(70103, new Object[]{Integer.valueOf(intValue)});
            hashMap2 = (HashMap) f334.getRouter().doCommand(70102, new Object[]{str, str2, Boolean.valueOf(booleanValue), Integer.valueOf(i), str6, m182, str4, str5, str7, str3, Integer.valueOf(intValue), Integer.valueOf(intValue2)});
        }
        C0043.m127(f351);
        if (!f349) {
            Log.e("ValarMorghulis", "f");
            f349 = true;
        }
        return hashMap2;
    }

    /* renamed from: ё  reason: contains not printable characters */
    public void m188(HashMap<String, Object> hashMap) throws SecException {
        f334.getRouter().doCommand(70101, new Object[]{(hashMap == null || hashMap.isEmpty() || !hashMap.containsKey(f337)) ? "" : (String) hashMap.get(f337), Integer.valueOf(hashMap.containsKey(f348) ? ((Integer) hashMap.get(f348)).intValue() : 0)});
    }
}
