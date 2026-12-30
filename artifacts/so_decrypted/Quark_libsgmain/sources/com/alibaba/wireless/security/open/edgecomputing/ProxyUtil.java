package com.alibaba.wireless.security.open.edgecomputing;

import android.os.Handler;
import android.util.Base64;
import com.alibaba.wireless.security.middletierplugin.open.fc.C0032;
import com.alibaba.wireless.security.open.SecException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class ProxyUtil {

    /* renamed from: а  reason: contains not printable characters */
    private static volatile Handler f368;

    /* renamed from: com.alibaba.wireless.security.open.edgecomputing.ProxyUtil$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    static class C0061 implements InvocationHandler {

        /* renamed from: а  reason: contains not printable characters */
        final /* synthetic */ Object f369;

        /* renamed from: б  reason: contains not printable characters */
        final /* synthetic */ int f370;

        C0061(Object obj, int i) {
            this.f369 = obj;
            this.f370 = i;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Object obj2 = this.f369;
            try {
                ProxyUtil.m194(this.f370, obj, name, objArr, obj2 != null ? obj2.getClass().getCanonicalName() : null);
            } catch (SecException unused) {
            }
            Object obj3 = this.f369;
            if (obj3 != null) {
                return method.invoke(obj3, objArr);
            }
            String name2 = method.getReturnType().getName();
            char c = 65535;
            switch (name2.hashCode()) {
                case -1808118735:
                    if (name2.equals("String")) {
                        c = 2;
                        break;
                    }
                    break;
                case -672261858:
                    if (name2.equals("Integer")) {
                        c = 3;
                        break;
                    }
                    break;
                case 104431:
                    if (name2.equals("int")) {
                        c = 1;
                        break;
                    }
                    break;
                case 64711720:
                    if (name2.equals("boolean")) {
                        c = 0;
                        break;
                    }
                    break;
                case 1729365000:
                    if (name2.equals("Boolean")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c == 2) {
                        return "";
                    }
                    if (c != 3) {
                        if (c != 4) {
                            return null;
                        }
                    }
                }
                return 0;
            }
            return Boolean.FALSE;
        }
    }

    /* renamed from: com.alibaba.wireless.security.open.edgecomputing.ProxyUtil$б  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    static class C0062 implements InvocationHandler {

        /* renamed from: а  reason: contains not printable characters */
        final /* synthetic */ Object f371;

        /* renamed from: б  reason: contains not printable characters */
        final /* synthetic */ int f372;

        /* renamed from: в  reason: contains not printable characters */
        final /* synthetic */ long f373;

        /* renamed from: г  reason: contains not printable characters */
        final /* synthetic */ int f374;

        /* renamed from: д  reason: contains not printable characters */
        final /* synthetic */ String f375;

        /* renamed from: е  reason: contains not printable characters */
        final /* synthetic */ String f376;

        C0062(Object obj, int i, long j, int i2, String str, String str2) {
            this.f371 = obj;
            this.f372 = i;
            this.f373 = j;
            this.f374 = i2;
            this.f375 = str;
            this.f376 = str2;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            Object obj2;
            String name = method.getName();
            Object obj3 = this.f371;
            try {
                obj2 = ProxyUtil.m193(obj, name, objArr, obj3 != null ? obj3.getClass().getCanonicalName() : null, this.f372, this.f373, this.f374, this.f375, this.f376);
            } catch (SecException unused) {
                obj2 = null;
            }
            Object obj4 = this.f371;
            if (obj4 != null) {
                return method.invoke(obj4, objArr);
            }
            if (obj2 == null) {
                String name2 = method.getReturnType().getName();
                char c = 65535;
                switch (name2.hashCode()) {
                    case -1808118735:
                        if (name2.equals("String")) {
                            c = 3;
                            break;
                        }
                        break;
                    case -672261858:
                        if (name2.equals("Integer")) {
                            c = 4;
                            break;
                        }
                        break;
                    case 104431:
                        if (name2.equals("int")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 2374300:
                        if (name2.equals("Long")) {
                            c = 5;
                            break;
                        }
                        break;
                    case 3327612:
                        if (name2.equals("long")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 64711720:
                        if (name2.equals("boolean")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 1729365000:
                        if (name2.equals("Boolean")) {
                            c = 6;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                    case 6:
                        return Boolean.FALSE;
                    case 1:
                    case 2:
                    case C0032.f186 /* 4 */:
                        return 0;
                    case 3:
                        return "";
                    case 5:
                        return 0L;
                    default:
                        return null;
                }
            }
            return obj2;
        }
    }

    public static Handler getHandler() {
        return f368;
    }

    public static Object getProxyInstance(String str, Object obj, int i) {
        try {
            Class<?> cls = Class.forName(new String(Base64.decode(str, 0)));
            if (cls == null) {
                return null;
            }
            return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C0061(obj, i));
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object getProxyInstance(String str, Object obj, int i, long j, int i2, String str2, String str3) {
        try {
            Class<?> cls = Class.forName(new String(Base64.decode(str, 0)));
            if (cls == null) {
                return null;
            }
            return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C0062(obj, i, j, i2, str2, str3));
        } catch (Exception unused) {
            return null;
        }
    }

    public static void init(Handler handler) {
        f368 = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: в  reason: contains not printable characters */
    public static Object m193(Object obj, String str, Object[] objArr, String str2, int i, long j, int i2, String str3, String str4) throws SecException {
        return C0064.m198().doCommand(12613, new Object[]{obj, str, objArr, str2, Integer.valueOf(i), Long.valueOf(j), Integer.valueOf(i2), str3, str4});
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: г  reason: contains not printable characters */
    public static void m194(int i, Object obj, String str, Object[] objArr, String str2) throws SecException {
        C0064.m198().doCommand(i, new Object[]{obj, str, objArr, str2});
    }
}
