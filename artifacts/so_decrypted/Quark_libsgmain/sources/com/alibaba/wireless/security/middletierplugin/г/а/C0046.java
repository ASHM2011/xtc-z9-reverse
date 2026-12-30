package com.alibaba.wireless.security.middletierplugin.г.а;

import android.content.Context;
import android.os.Build;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.alibaba.wireless.security.framework.utils.UserTrackMethodJniBridge;
import com.alibaba.wireless.security.middletierplugin.open.fc.FCComponent;
import com.alibaba.wireless.security.middletierplugin.г.а.C0050;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.URL;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* renamed from: com.alibaba.wireless.security.middletierplugin.г.а.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0046 {

    /* renamed from: з  reason: contains not printable characters */
    private static final String f273 = "[NE-SG-ANET]";

    /* renamed from: и  reason: contains not printable characters */
    private static Method f274 = null;

    /* renamed from: й  reason: contains not printable characters */
    private static final boolean f275 = false;

    /* renamed from: к  reason: contains not printable characters */
    private static ISecurityGuardPlugin f276 = null;

    /* renamed from: л  reason: contains not printable characters */
    private static Context f277 = null;

    /* renamed from: м  reason: contains not printable characters */
    private static volatile boolean f278 = false;

    /* renamed from: н  reason: contains not printable characters */
    private static CookieManager f279;

    /* renamed from: о  reason: contains not printable characters */
    private static Random f280 = new Random();

    /* renamed from: п  reason: contains not printable characters */
    private static ExecutorService f281;

    /* renamed from: а  reason: contains not printable characters */
    private Method f282;

    /* renamed from: б  reason: contains not printable characters */
    private Method f283;

    /* renamed from: в  reason: contains not printable characters */
    private Method f284;

    /* renamed from: г  reason: contains not printable characters */
    private Method f285;

    /* renamed from: д  reason: contains not printable characters */
    private Method f286;

    /* renamed from: е  reason: contains not printable characters */
    private Method f287;

    /* renamed from: ж  reason: contains not printable characters */
    private Class<?> f288;

    /* renamed from: ё  reason: contains not printable characters */
    private Method f289;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alibaba.wireless.security.middletierplugin.г.а.а$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public class RunnableC0047 implements Runnable {

        /* renamed from: а  reason: contains not printable characters */
        final /* synthetic */ String f290;

        /* renamed from: б  reason: contains not printable characters */
        final /* synthetic */ String f291;

        /* renamed from: в  reason: contains not printable characters */
        final /* synthetic */ int f292;

        RunnableC0047(String str, String str2, int i) {
            this.f290 = str;
            this.f291 = str2;
            this.f292 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C0046.this.m150(this.f290, this.f291, this.f292);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.alibaba.wireless.security.middletierplugin.г.а.а$б  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    private static class C0048 implements InvocationHandler {

        /* renamed from: а  reason: contains not printable characters */
        private final C0050.C0053 f294;

        /* renamed from: б  reason: contains not printable characters */
        private final Object f295;

        C0048(C0050.C0053 c0053, Object obj) {
            this.f294 = c0053;
            this.f295 = obj;
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
            if (r0 == 1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
            r5.f294.m165(((java.lang.Integer) com.alibaba.wireless.security.middletierplugin.г.а.C0046.f274.invoke(r8[0], new java.lang.Object[0])).intValue());
            r5.f294.m167(java.lang.System.currentTimeMillis() - r5.f294.m163());
            com.alibaba.wireless.security.middletierplugin.г.а.C0050.m156(r5.f294);
         */
        @Override // java.lang.reflect.InvocationHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            try {
                C0046.m135("url = " + this.f294.f303 + ", method =" + method.getName());
                String name = method.getName();
                char c = 65535;
                int hashCode = name.hashCode();
                if (hashCode != 1029576603) {
                    if (hashCode == 1123967826 && name.equals("onFinish")) {
                        c = 1;
                    }
                } else if (name.equals("onDataReceiveSize")) {
                    c = 0;
                }
                if (objArr.length >= 3) {
                    this.f294.m166(((Integer) objArr[1]).intValue());
                }
                if (this.f295 != null) {
                    method.invoke(this.f295, objArr);
                    return null;
                }
                return null;
            } catch (Throwable th) {
                C0046.m135("" + th);
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alibaba.wireless.security.middletierplugin.г.а.а$в  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public class C0049 implements InvocationHandler {
        private C0049() {
        }

        /* synthetic */ C0049(C0046 c0046, RunnableC0047 runnableC0047) {
            this();
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (!"intercept".equals(method.getName()) || objArr == null || objArr.length < 1) {
                return null;
            }
            Object obj2 = objArr[0];
            Object invoke = C0046.this.f285.invoke(obj2, new Object[0]);
            Object invoke2 = C0046.this.f286.invoke(obj2, new Object[0]);
            C0046.this.m149(invoke);
            if (C0050.m157()) {
                C0050.C0053 c0053 = new C0050.C0053();
                Object invoke3 = C0046.this.f284.invoke(invoke, new Object[0]);
                if (invoke3 instanceof URL) {
                    c0053.m169(invoke3.toString());
                }
                Object invoke4 = C0046.this.f289.invoke(invoke, new Object[0]);
                if (invoke4 instanceof byte[]) {
                    c0053.m170(((byte[]) invoke4).length);
                }
                c0053.m168(System.currentTimeMillis());
                invoke2 = Proxy.newProxyInstance(C0046.this.f288.getClassLoader(), new Class[]{C0046.this.f288}, new C0048(c0053, invoke2));
            }
            return C0046.this.f287.invoke(obj2, invoke, invoke2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: а  reason: contains not printable characters */
    public static void m135(String str) {
    }

    /* renamed from: л  reason: contains not printable characters */
    public static synchronized void m145(Context context) {
        synchronized (C0046.class) {
            if (f278) {
                return;
            }
            try {
                if (Build.VERSION.SDK_INT < 21) {
                    CookieSyncManager.createInstance(context);
                }
                CookieManager cookieManager = CookieManager.getInstance();
                f279 = cookieManager;
                cookieManager.setAcceptCookie(true);
                if (Build.VERSION.SDK_INT < 21) {
                    f279.removeExpiredCookie();
                }
            } catch (Throwable unused) {
            }
            f278 = true;
        }
    }

    /* renamed from: м  reason: contains not printable characters */
    private String m146(String str) {
        try {
            m145(f277);
            return f279.getCookie(m148(str));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: н  reason: contains not printable characters */
    public static void m147(ISecurityGuardPlugin iSecurityGuardPlugin, Context context) {
        f276 = iSecurityGuardPlugin;
        f277 = context;
        C0046 c0046 = new C0046();
        f281 = Executors.newSingleThreadExecutor();
        c0046.m153();
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a5, code lost:
        if (r1 <= 65535) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0109  */
    /* renamed from: о  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m148(String str) {
        int i;
        String str2;
        String str3;
        int i2;
        int i3;
        int i4;
        String substring;
        StringBuilder sb;
        if (str != null && str.length() != 0) {
            String trim = str.trim();
            int i5 = 0;
            if (trim.startsWith("//")) {
                str2 = null;
                i = 0;
            } else if (trim.regionMatches(true, 0, "https:", 0, 6)) {
                i = 6;
                str2 = "https";
            } else if (trim.regionMatches(true, 0, "http:", 0, 5)) {
                i = 5;
                str2 = "http";
            }
            int length = trim.length();
            int i6 = i + 2;
            int i7 = i6;
            boolean z = false;
            while (i7 < length) {
                char charAt = trim.charAt(i7);
                if (charAt != '[') {
                    if (charAt != ']') {
                        if (charAt == '/' || charAt == '?' || charAt == '#' || (charAt == ':' && !z)) {
                            str3 = trim.substring(i6, i7);
                            break;
                        }
                    } else {
                        z = false;
                    }
                } else {
                    z = true;
                }
                i7++;
            }
            str3 = "";
            if (i7 == length) {
                str3 = trim.substring(i6);
            }
            int i8 = 0;
            while (i7 < length) {
                char charAt2 = trim.charAt(i7);
                if (charAt2 == ':' && i8 == 0) {
                    i8 = i7 + 1;
                } else if (charAt2 == '/' || charAt2 == '#' || charAt2 == '?') {
                    i2 = i7;
                    break;
                }
                i7++;
            }
            i2 = length;
            if (i8 != 0) {
                try {
                    i3 = Integer.parseInt(trim.substring(i8, i2));
                    if (i3 > 0) {
                    }
                } catch (NumberFormatException unused) {
                }
                return null;
            }
            i3 = 0;
            while (i7 < length) {
                char charAt3 = trim.charAt(i7);
                if (charAt3 == '/' && i5 == 0) {
                    i5 = i7;
                } else if (charAt3 == '?' || charAt3 == '#') {
                    if (i5 != 0) {
                        i4 = i7;
                        substring = i5 != 0 ? trim.substring(i5, i4) : null;
                        if (str2 == null) {
                            if (i3 == 80) {
                                str2 = "http";
                            } else if (i3 == 443) {
                                str2 = "https";
                            }
                        }
                        if (str2 != null && str3 != null) {
                            sb = new StringBuilder(str2);
                            sb.append("://");
                            sb.append(str3);
                            if (i3 != 0 && (("http".equals(str2) && i3 != 80) || ("https".equals(str2) && i3 != 443))) {
                                sb.append(":");
                                sb.append(i3);
                            }
                            if (substring == null) {
                                if (i7 != length) {
                                    substring = "/";
                                }
                                return sb.toString();
                            }
                            sb.append(substring);
                            return sb.toString();
                        }
                    }
                    i4 = length;
                    if (i5 != 0) {
                    }
                    if (str2 == null) {
                    }
                    if (str2 != null) {
                        sb = new StringBuilder(str2);
                        sb.append("://");
                        sb.append(str3);
                        if (i3 != 0) {
                            sb.append(":");
                            sb.append(i3);
                        }
                        if (substring == null) {
                        }
                        sb.append(substring);
                        return sb.toString();
                    }
                }
                i7++;
            }
            i4 = length;
            if (i5 != 0) {
            }
            if (str2 == null) {
            }
            if (str2 != null) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: п  reason: contains not printable characters */
    public void m149(Object obj) {
        try {
            int intValue = ((Integer) f276.getRouter().doCommand(70901, new Object[0])).intValue();
            if (intValue == 0) {
                return;
            }
            Map map = (Map) this.f283.invoke(obj, new Object[0]);
            String obj2 = map != null ? map.toString() : "";
            if (obj2.indexOf("x-sign") < 0) {
                return;
            }
            URL url = (URL) this.f284.invoke(obj, new Object[0]);
            f281.execute(new RunnableC0047(url != null ? url.toString() : "", obj2, intValue));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: р  reason: contains not printable characters */
    public void m150(String str, String str2, int i) {
        String m146;
        try {
            String m1462 = m146(str);
            if (m1462 != null && m1462.indexOf("sgcookie") < 0) {
                if (str2.indexOf("x-uid") >= 0) {
                    String str3 = (String) f276.getRouter().doCommand(71101, new Object[0]);
                    if (str3.length() > 0) {
                        m151(str, "sgcookie=" + str3);
                        UserTrackMethodJniBridge.addUtRecord("100142", 0, 7, FCComponent.getPluginVersion(), 0L, "&urlLen=" + str.length() + "&originalCookielength=" + m1462.length() + "&nowCookielength=" + m146.length(), m1462, m146(str), str, (String) null);
                    }
                }
            }
            int length = str.length() + str2.length() + m1462.length();
            String str4 = "totalLen=" + length + "&urlLen=" + str.length() + "&headersLen=" + str2.length() + "&cookiesLen=" + m1462.length();
            f276.getRouter().doCommand(70902, new Object[]{Integer.valueOf(length), Integer.valueOf(str.length()), Integer.valueOf(str2.length()), Integer.valueOf(m1462.length())});
            if (f280.nextInt(i) % i != 0) {
                return;
            }
            UserTrackMethodJniBridge.addUtRecord("100133", 0, 7, FCComponent.getPluginVersion(), 0L, str4, str, (String) null, (String) null, (String) null);
        } catch (Exception e) {
            UserTrackMethodJniBridge.addUtRecord("100142", 0, 7, FCComponent.getPluginVersion(), 0L, e.toString(), str, (String) null, (String) null, (String) null);
        }
    }

    /* renamed from: с  reason: contains not printable characters */
    private void m151(String str, String str2) {
        try {
            m145(f277);
            f279.setCookie(m148(str2), str);
        } catch (Exception unused) {
        }
    }

    /* renamed from: к  reason: contains not printable characters */
    public void m153() {
        try {
            Class<?> cls = Class.forName("anetwork.channel.interceptor.InterceptorManager");
            Class<?> cls2 = Class.forName("anetwork.channel.interceptor.Interceptor");
            Class<?> cls3 = Class.forName("anet.channel.request.Request");
            this.f288 = Class.forName("anetwork.channel.interceptor.Callback");
            Class<?> cls4 = Class.forName("anetwork.channel.aidl.DefaultFinishEvent");
            Class<?> cls5 = Class.forName("anetwork.channel.interceptor.Interceptor$Chain");
            this.f282 = cls.getDeclaredMethod("addInterceptor", cls2);
            this.f283 = cls3.getDeclaredMethod("getHeaders", new Class[0]);
            this.f284 = cls3.getDeclaredMethod("getUrl", new Class[0]);
            this.f285 = cls5.getDeclaredMethod("request", new Class[0]);
            this.f286 = cls5.getDeclaredMethod("callback", new Class[0]);
            this.f287 = cls5.getDeclaredMethod("proceed", cls3, this.f288);
            this.f289 = cls3.getDeclaredMethod("getBodyBytes", new Class[0]);
            f274 = cls4.getDeclaredMethod("getHttpCode", new Class[0]);
            try {
                this.f282.invoke(cls, Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new C0049(this, null)));
            } catch (Throwable unused) {
            }
        } catch (Throwable th) {
            m135("Reflect NetworkSDK interceptor failed." + th);
        }
    }
}
