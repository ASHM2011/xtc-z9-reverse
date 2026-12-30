package com.alibaba.wireless.security.securitybody.open;

import android.location.Location;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.securitybody.C0093;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
/* renamed from: com.alibaba.wireless.security.securitybody.open.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0076 {

    /* renamed from: а  reason: contains not printable characters */
    private static volatile Object f456 = null;

    /* renamed from: б  reason: contains not printable characters */
    private static C0076 f457 = null;

    /* renamed from: в  reason: contains not printable characters */
    private static ISecurityGuardPlugin f458 = null;

    /* renamed from: г  reason: contains not printable characters */
    private static final String f459 = "initLBSManager";

    /* renamed from: д  reason: contains not printable characters */
    private static final String f460 = "putLocationData";

    /* renamed from: е  reason: contains not printable characters */
    private static final String f461 = "getLocationData";

    /* renamed from: ж  reason: contains not printable characters */
    private static final String f462 = "toString";

    /* renamed from: з  reason: contains not printable characters */
    private static InvocationHandler f463 = new C0077();

    /* renamed from: ё  reason: contains not printable characters */
    private static final String f464 = "clearLocationData";

    /* renamed from: com.alibaba.wireless.security.securitybody.open.а$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    static class C0077 implements InvocationHandler {
        C0077() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            char c;
            String name = method.getName();
            switch (name.hashCode()) {
                case -1776922004:
                    if (name.equals(C0076.f462)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -1602740244:
                    if (name.equals(C0076.f464)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1543173714:
                    if (name.equals(C0076.f460)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -1036535712:
                    if (name.equals(C0076.f459)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 1567732597:
                    if (name.equals(C0076.f461)) {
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
                            if (c != 4) {
                                return null;
                            }
                            return obj.getClass().getName() + "&ID=" + hashCode();
                        }
                        return Boolean.valueOf(C0076.f457.m230());
                    }
                    return C0076.f457.m231(((Integer) objArr[0]).intValue());
                }
                return Boolean.valueOf(C0076.f457.m233((Location) objArr[0]));
            }
            return Boolean.valueOf(C0076.f457.m232((HashMap) objArr[0]));
        }
    }

    private C0076(ISecurityGuardPlugin iSecurityGuardPlugin) {
        f458 = iSecurityGuardPlugin;
    }

    /* renamed from: г  reason: contains not printable characters */
    public static Object m229(Class cls, ISecurityGuardPlugin iSecurityGuardPlugin) {
        if (f456 == null) {
            synchronized (C0076.class) {
                if (f456 == null) {
                    f456 = C0093.m283(cls, f463);
                    f457 = new C0076(iSecurityGuardPlugin);
                }
            }
        }
        return f456;
    }

    /* renamed from: б  reason: contains not printable characters */
    public boolean m230() throws SecException {
        return true;
    }

    /* renamed from: в  reason: contains not printable characters */
    public String m231(int i) throws SecException {
        return "Abandoned";
    }

    /* renamed from: д  reason: contains not printable characters */
    public boolean m232(HashMap<String, Object> hashMap) throws SecException {
        return true;
    }

    /* renamed from: е  reason: contains not printable characters */
    public boolean m233(Location location) throws SecException {
        return true;
    }
}
