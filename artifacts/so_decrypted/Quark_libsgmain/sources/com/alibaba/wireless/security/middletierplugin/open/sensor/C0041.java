package com.alibaba.wireless.security.middletierplugin.open.sensor;

import android.content.Context;
import com.alibaba.wireless.security.middletierplugin.C0045;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
/* renamed from: com.alibaba.wireless.security.middletierplugin.open.sensor.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0041 {

    /* renamed from: а  reason: contains not printable characters */
    private static ISecurityGuardPlugin f257 = null;

    /* renamed from: б  reason: contains not printable characters */
    private static Context f258 = null;

    /* renamed from: в  reason: contains not printable characters */
    private static C0041 f259 = null;

    /* renamed from: г  reason: contains not printable characters */
    private static volatile Object f260 = null;

    /* renamed from: д  reason: contains not printable characters */
    private static final String f261 = "init";

    /* renamed from: е  reason: contains not printable characters */
    private static final String f262 = "process";

    /* renamed from: ж  reason: contains not printable characters */
    private static final String f263 = "token";

    /* renamed from: з  reason: contains not printable characters */
    private static final String f264 = "processResult";

    /* renamed from: и  reason: contains not printable characters */
    private static final String f265 = "data";

    /* renamed from: й  reason: contains not printable characters */
    private static InvocationHandler f266 = new C0042();

    /* renamed from: ё  reason: contains not printable characters */
    private static final String f267 = "config";

    /* renamed from: com.alibaba.wireless.security.middletierplugin.open.sensor.а$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    static class C0042 implements InvocationHandler {
        C0042() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            char c;
            String name = method.getName();
            int hashCode = name.hashCode();
            if (hashCode != -309518737) {
                if (hashCode == 3237136 && name.equals(C0041.f261)) {
                    c = 0;
                }
                c = 65535;
            } else {
                if (name.equals(C0041.f262)) {
                    c = 1;
                }
                c = 65535;
            }
            if (c == 0) {
                C0041.f259.m124((HashMap) objArr[0]);
                return null;
            } else if (c != 1) {
                return null;
            } else {
                return C0041.f259.m125(Integer.parseInt(String.valueOf(objArr[0])));
            }
        }
    }

    private C0041(ISecurityGuardPlugin iSecurityGuardPlugin) {
        f257 = iSecurityGuardPlugin;
    }

    /* renamed from: б  reason: contains not printable characters */
    public static Object m123(Class cls, ISecurityGuardPlugin iSecurityGuardPlugin, Context context) {
        if (f260 == null) {
            synchronized (C0041.class) {
                if (f260 == null) {
                    f260 = C0045.m133(cls, f266);
                    f259 = new C0041(iSecurityGuardPlugin);
                    f258 = context;
                }
            }
        }
        return f260;
    }

    /* renamed from: в  reason: contains not printable characters */
    public void m124(HashMap<String, Object> hashMap) throws SecException {
        if (hashMap == null) {
            throw new SecException(2801);
        }
        f257.getRouter().doCommand(70701, new Object[]{(String) hashMap.get(f267), (String) hashMap.get(f263)});
    }

    /* renamed from: г  reason: contains not printable characters */
    public HashMap<String, Object> m125(int i) throws SecException {
        HashMap<String, Object> hashMap = new HashMap<>();
        if (i != 1 && i != 2) {
            if (i == 3) {
                byte[] bArr = (byte[]) f257.getRouter().doCommand(70702, new Object[]{Integer.valueOf(i)});
                if (bArr != null) {
                    hashMap.put(f265, new String(bArr));
                }
                return hashMap;
            } else if (i != 4) {
                throw new SecException(2801);
            }
        }
        hashMap.put(f264, Boolean.valueOf(((Boolean) f257.getRouter().doCommand(70702, new Object[]{Integer.valueOf(i)})).booleanValue()));
        return hashMap;
    }
}
