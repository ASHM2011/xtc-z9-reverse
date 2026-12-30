package com.alibaba.wireless.security.middletierplugin.д.б;

import android.content.Context;
import com.alibaba.wireless.security.middletierplugin.C0045;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.avmp.IAVMPGenericComponent;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
/* renamed from: com.alibaba.wireless.security.middletierplugin.д.б.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0055 {

    /* renamed from: б  reason: contains not printable characters */
    private static Context f309 = null;

    /* renamed from: в  reason: contains not printable characters */
    private static volatile Object f310 = null;

    /* renamed from: г  reason: contains not printable characters */
    private static C0055 f311 = null;

    /* renamed from: д  reason: contains not printable characters */
    private static ISecurityGuardPlugin f312 = null;

    /* renamed from: е  reason: contains not printable characters */
    private static final String f313 = "init";

    /* renamed from: ж  reason: contains not printable characters */
    private static final String f314 = "getMiniWua";

    /* renamed from: з  reason: contains not printable characters */
    private static final String f315 = "getWua";

    /* renamed from: и  reason: contains not printable characters */
    private static String f316 = "";

    /* renamed from: й  reason: contains not printable characters */
    private static String f317 = "mwua";

    /* renamed from: к  reason: contains not printable characters */
    private static String f318 = "sgcipher2";

    /* renamed from: л  reason: contains not printable characters */
    private static final String f319 = "auth_code";

    /* renamed from: м  reason: contains not printable characters */
    private static final String f320 = "data";

    /* renamed from: н  reason: contains not printable characters */
    private static final String f321 = "env";

    /* renamed from: о  reason: contains not printable characters */
    private static final String f322 = "appkey";

    /* renamed from: п  reason: contains not printable characters */
    private static final String f323 = "extend_paras";

    /* renamed from: р  reason: contains not printable characters */
    private static final String f324 = "_mwua";

    /* renamed from: с  reason: contains not printable characters */
    private static final String f325 = "x-sign";

    /* renamed from: т  reason: contains not printable characters */
    private static final String f326 = "x-miniwua";

    /* renamed from: у  reason: contains not printable characters */
    private static final String f327 = "wua";

    /* renamed from: ф  reason: contains not printable characters */
    private static InvocationHandler f328 = new C0056();

    /* renamed from: ё  reason: contains not printable characters */
    private static final String f329 = "getSign";

    /* renamed from: а  reason: contains not printable characters */
    private volatile IAVMPGenericComponent.IAVMPGenericInstance f330 = null;

    /* renamed from: com.alibaba.wireless.security.middletierplugin.д.б.а$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    static class C0056 implements InvocationHandler {
        C0056() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            char c;
            String name = method.getName();
            switch (name.hashCode()) {
                case -1249346035:
                    if (name.equals(C0055.f315)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -75151821:
                    if (name.equals(C0055.f329)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 3237136:
                    if (name.equals(C0055.f313)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 2101377334:
                    if (name.equals(C0055.f314)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                        if (c != 3) {
                            return null;
                        }
                        return C0055.f311.m179((HashMap) objArr[0]);
                    }
                    return C0055.f311.m177((HashMap) objArr[0]);
                }
                return C0055.f311.m178((HashMap) objArr[0]);
            }
            return Boolean.valueOf(C0055.f311.m180((HashMap) objArr[0]));
        }
    }

    private C0055(ISecurityGuardPlugin iSecurityGuardPlugin) {
        f312 = iSecurityGuardPlugin;
    }

    /* renamed from: б  reason: contains not printable characters */
    private String m173(byte[] bArr, int i, HashMap<String, Object> hashMap) throws SecException {
        try {
            String str = new String(bArr, "UTF-8");
            String str2 = (String) hashMap.get(f322);
            if (str2 == null || str2.length() <= 0) {
                throw new SecException(2302);
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put("INPUT", str);
            if (i == 2) {
                hashMap2.put("ATLAS", "daily");
            }
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.appKey = str2;
            securityGuardParamContext.requestType = 7;
            securityGuardParamContext.paramMap = hashMap2;
            return SecurityGuardManager.getInstance(f309).getSecureSignatureComp().signRequest(securityGuardParamContext, f316);
        } catch (UnsupportedEncodingException unused) {
            throw new SecException(2304);
        }
    }

    /* renamed from: г  reason: contains not printable characters */
    public static Object m174(Class cls, ISecurityGuardPlugin iSecurityGuardPlugin, Context context) {
        if (f310 == null) {
            synchronized (C0055.class) {
                if (f310 == null) {
                    f310 = C0045.m133(cls, f328);
                    f311 = new C0055(iSecurityGuardPlugin);
                    f309 = context;
                }
            }
        }
        return f310;
    }

    /* renamed from: ж  reason: contains not printable characters */
    private boolean m175() throws SecException {
        return false;
    }

    /* renamed from: з  reason: contains not printable characters */
    private String m176(byte[] bArr, int i) throws SecException {
        return null;
    }

    /* renamed from: в  reason: contains not printable characters */
    public HashMap<String, String> m177(HashMap<String, Object> hashMap) throws SecException {
        HashMap hashMap2;
        int i;
        if (hashMap == null || !hashMap.isEmpty()) {
            hashMap2 = null;
            i = 0;
        } else {
            int intValue = hashMap.containsKey(f321) ? ((Integer) hashMap.get(f321)).intValue() : 0;
            if (hashMap.containsKey(f323)) {
                i = intValue;
                hashMap2 = (HashMap) hashMap.get(f323);
            } else {
                hashMap2 = null;
                i = intValue;
            }
        }
        if (i == 0 || i == 1 || i == 2) {
            if (m180(hashMap)) {
                String securityBodyDataEx = ((ISecurityBodyComponent) SecurityGuardManager.getInstance(f309).getInterface(ISecurityBodyComponent.class)).getSecurityBodyDataEx((String) null, (String) null, (String) null, hashMap2, 8, i);
                if (securityBodyDataEx != null) {
                    HashMap<String, String> hashMap3 = new HashMap<>();
                    hashMap3.put(f326, securityBodyDataEx);
                    return hashMap3;
                }
                return null;
            }
            throw new SecException(2303);
        }
        throw new SecException(2301);
    }

    /* renamed from: д  reason: contains not printable characters */
    public HashMap<String, String> m178(HashMap<String, Object> hashMap) throws SecException {
        if (hashMap == null || hashMap.isEmpty()) {
            throw new SecException(2301);
        }
        byte[] bArr = (byte[]) hashMap.get(f320);
        int intValue = hashMap.containsKey(f321) ? ((Integer) hashMap.get(f321)).intValue() : 0;
        if (bArr == null || bArr.length <= 0 || !(intValue == 0 || intValue == 1 || intValue == 2)) {
            throw new SecException(2301);
        }
        if (m180(hashMap)) {
            String m173 = m173(bArr, intValue, hashMap);
            if (m173 != null) {
                HashMap<String, String> hashMap2 = new HashMap<>();
                hashMap2.put(f325, m173);
                return hashMap2;
            }
            return null;
        }
        throw new SecException(2303);
    }

    /* renamed from: е  reason: contains not printable characters */
    public HashMap<String, String> m179(HashMap<String, Object> hashMap) throws SecException {
        return null;
    }

    /* renamed from: ё  reason: contains not printable characters */
    public boolean m180(HashMap<String, Object> hashMap) throws SecException {
        String str;
        if (this.f330 == null) {
            synchronized (C0055.class) {
                if (hashMap != null) {
                    if (!hashMap.isEmpty() && hashMap.containsKey(f319) && (str = (String) hashMap.get(f319)) != null && str.length() > 0) {
                        f316 = str;
                        f317 = str + f324;
                    }
                }
            }
            return true;
        }
        return true;
    }
}
