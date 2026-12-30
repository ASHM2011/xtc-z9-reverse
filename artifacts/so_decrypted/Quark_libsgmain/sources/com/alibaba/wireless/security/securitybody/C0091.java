package com.alibaba.wireless.security.securitybody;

import android.content.Context;
import android.util.Log;
import com.alibaba.wireless.security.framework.IRouterComponent;
import com.alibaba.wireless.security.securitybody.open.C0081;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
/* renamed from: com.alibaba.wireless.security.securitybody.д  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0091 {

    /* renamed from: а  reason: contains not printable characters */
    private static boolean f520 = false;

    /* renamed from: б  reason: contains not printable characters */
    private static IRouterComponent f521 = null;

    /* renamed from: в  reason: contains not printable characters */
    private static int f522 = -1;

    /* renamed from: г  reason: contains not printable characters */
    private static final String f523 = "x-n-x";

    /* renamed from: д  reason: contains not printable characters */
    private static C0081 f524 = null;

    /* renamed from: е  reason: contains not printable characters */
    private static int f525 = -1;

    /* renamed from: ё  reason: contains not printable characters */
    public static final int f526 = 13816;

    /* renamed from: com.alibaba.wireless.security.securitybody.д$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    static class C0092 implements InvocationHandler {
        C0092() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            char c;
            String str;
            String name = method.getName();
            switch (name.hashCode()) {
                case -1102162901:
                    if (name.equals("updateEventPageName")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -597401775:
                    if (name.equals("updateEvent")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 395530423:
                    if (name.equals("trackerListenerName")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 1088228209:
                    if (name.equals("beginEvent")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 1701595775:
                    if (name.equals("endEvent")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c != 0) {
                if ((c == 1 || c == 2 || c == 3 || c == 4) && objArr != null && objArr.length != 0 && (objArr[0] instanceof String)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(name);
                    sb.append(":");
                    sb.append(objArr[0]);
                    if (objArr.length > 1) {
                        str = ":" + objArr[1];
                    } else {
                        str = "";
                    }
                    sb.append(str);
                    Log.i(C0091.f523, sb.toString());
                    C0091.m282(name, (String) objArr[0]);
                    return null;
                }
                return null;
            }
            return "SgUtTrackerListener";
        }
    }

    /* renamed from: б  reason: contains not printable characters */
    private static int m279() {
        try {
            if (f525 == -1 && f521 != null) {
                f525 = ((Integer) f521.doCommand(13204, new Object[]{0, "u_sr_59", 0, 0})).intValue();
            }
        } catch (Throwable unused) {
        }
        return f525;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062 A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* renamed from: в  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void m280(IRouterComponent iRouterComponent, Context context) {
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3;
        Method method;
        Constructor<?> constructor;
        Method method2;
        synchronized (C0091.class) {
            if (f520) {
                return;
            }
            f520 = true;
            f521 = iRouterComponent;
            f524 = new C0081(f521);
            if (m281()) {
                try {
                    cls = Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.usertrack.SgUtTrackerListener");
                    try {
                        cls2 = Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.usertrack.UserTrackAdaptor");
                    } catch (Throwable th) {
                        th = th;
                        cls2 = null;
                        cls3 = cls2;
                        method = cls3;
                        Log.e(f523, "SecurityBodyUTCallbackNew init error", th);
                        constructor = null;
                        method2 = method;
                        if (cls2 != null) {
                            method2.invoke(null, constructor.newInstance(Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, new C0092())));
                            return;
                        }
                        Log.e(f523, "SecurityBodyUTCallbackNew init error, userTrackAdaptorClass or registerListenerMethod or iUserTrackPluginInterface is null");
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cls = null;
                    cls2 = null;
                }
                try {
                    cls3 = Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.usertrack.IUserTrackPluginNew");
                    try {
                        method = cls2.getDeclaredMethod("registerUserTrackListener", Object.class);
                        try {
                            constructor = cls.getConstructor(cls3);
                            method2 = method;
                        } catch (Throwable th3) {
                            th = th3;
                            Log.e(f523, "SecurityBodyUTCallbackNew init error", th);
                            constructor = null;
                            method2 = method;
                            if (cls2 != null) {
                            }
                            Log.e(f523, "SecurityBodyUTCallbackNew init error, userTrackAdaptorClass or registerListenerMethod or iUserTrackPluginInterface is null");
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        method = 0;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    cls3 = null;
                    method = cls3;
                    Log.e(f523, "SecurityBodyUTCallbackNew init error", th);
                    constructor = null;
                    method2 = method;
                    if (cls2 != null) {
                    }
                    Log.e(f523, "SecurityBodyUTCallbackNew init error, userTrackAdaptorClass or registerListenerMethod or iUserTrackPluginInterface is null");
                }
                if (cls2 != null && method2 != null && cls3 != null && constructor != null && cls != null) {
                    method2.invoke(null, constructor.newInstance(Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, new C0092())));
                    return;
                }
                Log.e(f523, "SecurityBodyUTCallbackNew init error, userTrackAdaptorClass or registerListenerMethod or iUserTrackPluginInterface is null");
            }
        }
    }

    /* renamed from: г  reason: contains not printable characters */
    private static boolean m281() {
        try {
            if (f522 == -1 && f521 != null) {
                f522 = ((Integer) f521.doCommand(13204, new Object[]{0, "u_nw_59", 0, 0})).intValue();
            }
        } catch (Throwable unused) {
        }
        return f522 == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: д  reason: contains not printable characters */
    public static void m282(String str, String str2) {
        if (f521 != null) {
            try {
                if (m279() == 1) {
                    f524.m243(true);
                }
                f521.doCommand((int) f526, new Object[]{str, str2});
            } catch (Throwable th) {
                if (m279() == 1) {
                    f524.m244(str, str2);
                }
                Log.e(f523, "SecurityBodyUTCallbackNew pushUwb error", th);
            }
        }
    }
}
