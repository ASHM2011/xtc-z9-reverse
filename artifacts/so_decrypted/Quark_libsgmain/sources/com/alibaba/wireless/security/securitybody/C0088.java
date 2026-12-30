package com.alibaba.wireless.security.securitybody;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.alibaba.wireless.security.framework.IRouterComponent;
import com.alibaba.wireless.security.framework.utils.UserTrackMethodJniBridge;
import com.alibaba.wireless.security.securitybody.C0094;
import com.alibaba.wireless.security.securitybody.open.C0081;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;
/* renamed from: com.alibaba.wireless.security.securitybody.г  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0088 {

    /* renamed from: а  reason: contains not printable characters */
    private static final boolean f495 = false;

    /* renamed from: б  reason: contains not printable characters */
    private static final String f496 = "SecurityBodyUTCallback";

    /* renamed from: в  reason: contains not printable characters */
    private static boolean f497 = false;

    /* renamed from: г  reason: contains not printable characters */
    private static final String f498 = "YTEC";

    /* renamed from: д  reason: contains not printable characters */
    private static IRouterComponent f499 = null;

    /* renamed from: е  reason: contains not printable characters */
    private static SharedPreferences f500 = null;

    /* renamed from: ж  reason: contains not printable characters */
    private static int f501 = -1;

    /* renamed from: з  reason: contains not printable characters */
    private static volatile int f502 = 0;

    /* renamed from: и  reason: contains not printable characters */
    private static int f503 = 0;

    /* renamed from: й  reason: contains not printable characters */
    private static volatile int f504 = -1;

    /* renamed from: к  reason: contains not printable characters */
    private static volatile int f505 = -1;

    /* renamed from: л  reason: contains not printable characters */
    private static ExecutorService f506 = null;

    /* renamed from: м  reason: contains not printable characters */
    private static boolean f507 = false;

    /* renamed from: н  reason: contains not printable characters */
    private static volatile Integer f508 = 0;

    /* renamed from: о  reason: contains not printable characters */
    private static Integer f509 = -1;

    /* renamed from: п  reason: contains not printable characters */
    private static C0094 f510 = null;

    /* renamed from: р  reason: contains not printable characters */
    private static int f511 = -1;

    /* renamed from: с  reason: contains not printable characters */
    private static C0081 f512 = null;

    /* renamed from: т  reason: contains not printable characters */
    private static boolean f513 = false;

    /* renamed from: у  reason: contains not printable characters */
    public static final int f514 = 13801;

    /* renamed from: ё  reason: contains not printable characters */
    private static int[] f515;

    /* renamed from: com.alibaba.wireless.security.securitybody.г$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    static class C0089 implements InvocationHandler {

        /* renamed from: а  reason: contains not printable characters */
        final /* synthetic */ int[] f516;

        /* renamed from: com.alibaba.wireless.security.securitybody.г$а$а  reason: contains not printable characters */
        /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
        class RunnableC0090 implements Runnable {

            /* renamed from: а  reason: contains not printable characters */
            final /* synthetic */ Map f517;

            /* renamed from: б  reason: contains not printable characters */
            final /* synthetic */ Object[] f518;

            RunnableC0090(Map map, Object[] objArr) {
                this.f517 = map;
                this.f518 = objArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C0088.f505 == -1 && C0088.f500 != null) {
                    int unused = C0088.f504 = C0088.f500.getInt("ut_sync_count", 0);
                    int unused2 = C0088.f505 = C0088.f500.getInt("ut_async_count", 0);
                }
                C0088.m259();
                C0088.m266(this.f517, this.f518);
                if (C0088.f503 % 10 == 0) {
                    C0088.m273();
                }
            }
        }

        C0089(int[] iArr) {
            this.f516 = iArr;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v12, types: [java.util.Map, java.util.HashMap] */
        /* JADX WARN: Type inference failed for: r0v13 */
        /* JADX WARN: Type inference failed for: r0v14 */
        /* JADX WARN: Type inference failed for: r0v15 */
        /* JADX WARN: Type inference failed for: r0v16 */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v9, types: [java.util.Map, java.util.HashMap] */
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String str;
            try {
                String name = method.getName();
                ?? r0 = -1;
                r0 = -1;
                r0 = -1;
                r0 = -1;
                r0 = -1;
                switch (name.hashCode()) {
                    case -1377993658:
                        if (name.equals("getAttentionEventIds")) {
                            r0 = 0;
                            break;
                        }
                        break;
                    case -767441515:
                        if (name.equals("onEventDispatch")) {
                            r0 = 1;
                            break;
                        }
                        break;
                    case -739186612:
                        if (name.equals("onEventDispatchExt")) {
                            r0 = 2;
                            break;
                        }
                        break;
                    case -684964780:
                        if (name.equals("getPluginName")) {
                            r0 = 3;
                            break;
                        }
                        break;
                }
                if (r0 != 0) {
                    if (r0 != 1) {
                        if (r0 != 2) {
                            if (r0 != 3) {
                                return null;
                            }
                            return C0088.f498;
                        } else if (C0088.f513) {
                            if (objArr.length > 5) {
                                r0 = new HashMap();
                                r0.put("eventID", String.valueOf(objArr[1]));
                                r0.put("packageName", String.valueOf(objArr[0]));
                                r0.put("arg1", String.valueOf(objArr[2]));
                                r0.put("arg2", String.valueOf(objArr[3]));
                                r0.put("arg3", String.valueOf(objArr[4]));
                                r0.put("args", String.valueOf(objArr[5]));
                                r0.put("cctime", String.valueOf(System.currentTimeMillis()));
                                if (C0088.m255()) {
                                    if (C0088.f506 == null) {
                                        ExecutorService unused = C0088.f506 = Executors.newSingleThreadExecutor();
                                    }
                                    if (C0088.f503 > 50 && !C0088.f507) {
                                        boolean unused2 = C0088.f507 = true;
                                        C0088.m276();
                                    }
                                    C0088.m263();
                                    C0088.f506.execute(new RunnableC0090(r0, objArr));
                                } else {
                                    C0088.m266(r0, objArr);
                                }
                                return r0;
                            }
                            return null;
                        } else {
                            str = "mUTArgsEnabled is false";
                        }
                    } else if (!C0088.f513) {
                        if (objArr.length > 4) {
                            r0 = new HashMap();
                            r0.put("eventID", String.valueOf(objArr[1]));
                            r0.put("packageName", String.valueOf(objArr[0]));
                            r0.put("arg1", String.valueOf(objArr[2]));
                            r0.put("arg2", String.valueOf(objArr[3]));
                            r0.put("arg3", String.valueOf(objArr[4]));
                            JSONObject jSONObject = new JSONObject((Map) r0);
                            C0088.m274(jSONObject.toString());
                            jSONObject.remove("packageName");
                            jSONObject.put("pageName", String.valueOf(objArr[0]));
                            C0088.m275(String.valueOf(objArr[1]), jSONObject.toString());
                            return r0;
                        }
                        return null;
                    } else {
                        str = "mUTArgsEnabled is true";
                    }
                    Log.d("UTTTTT", str);
                    return null;
                }
                return this.f516;
            } catch (Throwable unused3) {
                return null;
            }
        }
    }

    /* renamed from: ж  reason: contains not printable characters */
    static /* synthetic */ boolean m255() {
        return m272();
    }

    /* renamed from: к  reason: contains not printable characters */
    static /* synthetic */ int m259() {
        int i = f503;
        f503 = i + 1;
        return i;
    }

    /* renamed from: о  reason: contains not printable characters */
    static /* synthetic */ int m263() {
        int i = f502;
        f502 = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: с  reason: contains not printable characters */
    public static void m266(Map<String, String> map, Object[] objArr) {
        try {
            JSONObject jSONObject = new JSONObject(map);
            m274(jSONObject.toString());
            jSONObject.remove("packageName");
            jSONObject.put("pageName", String.valueOf(objArr[0]));
            if (m269().intValue() == 1) {
                C0094.C0096 m295 = new C0094.C0096().m293(jSONObject.getString("eventID")).m295(String.valueOf(objArr[0]));
                Integer num = f508;
                f508 = Integer.valueOf(f508.intValue() + 1);
                C0094 m291 = m295.m296(num.intValue()).m292(System.currentTimeMillis()).m294(f510).m291();
                jSONObject.put("verification", m291.toString());
                f510 = m291;
            }
            m275(String.valueOf(objArr[1]), jSONObject.toString());
        } catch (Throwable unused) {
        }
    }

    /* renamed from: т  reason: contains not printable characters */
    private static int[] m267() {
        IRouterComponent iRouterComponent;
        if (f515 == null && (iRouterComponent = f499) != null) {
            try {
                int[] iArr = (int[]) iRouterComponent.doCommand(20802, new Object[]{0});
                int[] iArr2 = (int[]) f499.doCommand(13806, new Object[]{0});
                if (iArr2 != null && iArr != null) {
                    int[] iArr3 = new int[iArr.length + iArr2.length];
                    int i = 0;
                    for (int i2 : iArr) {
                        iArr3[i] = i2;
                        i++;
                    }
                    for (int i3 : iArr2) {
                        iArr3[i] = i3;
                        i++;
                    }
                    iArr = iArr3;
                }
                f515 = iArr;
            } catch (Throwable unused) {
            }
        }
        return f515;
    }

    /* renamed from: у  reason: contains not printable characters */
    private static int m268() {
        try {
            if (f511 == -1 && f499 != null) {
                f511 = ((Integer) f499.doCommand(13204, new Object[]{0, "u_ry742", 0, 1})).intValue();
            }
        } catch (Throwable unused) {
        }
        return f511;
    }

    /* renamed from: ф  reason: contains not printable characters */
    private static Integer m269() {
        IRouterComponent iRouterComponent;
        if (f509.intValue() == -1 && (iRouterComponent = f499) != null) {
            f509 = (Integer) iRouterComponent.doCommand(13204, new Object[]{0, "u_cjb26", 0, 1});
        }
        return f509;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x007c -> B:31:0x007d). Please submit an issue!!! */
    /* renamed from: х  reason: contains not printable characters */
    public static synchronized void m270(IRouterComponent iRouterComponent, Context context) {
        Class<?> cls;
        Class<?> cls2;
        Method method;
        synchronized (C0088.class) {
            if (f497) {
                return;
            }
            f499 = iRouterComponent;
            f512 = new C0081(f499);
            if (context != null) {
                f500 = context.getSharedPreferences("security_body_ut_callback", 0);
            }
            f497 = true;
            if (m271()) {
                int[] m267 = m267();
                if (m267 == null) {
                    return;
                }
                try {
                    try {
                        cls = Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.usertrack.UserTrackAdaptor");
                        try {
                            cls2 = Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.usertrack.IUserTrackPlugin");
                            try {
                                if (cls2.getMethod("onEventDispatchExt", String.class, Integer.TYPE, String.class, String.class, String.class, Map.class) != null) {
                                    f513 = true;
                                }
                                method = cls.getDeclaredMethod("registerListener", cls2);
                            } catch (Throwable unused) {
                                method = cls.getDeclaredMethod("registerListener", cls2);
                                if (cls != null) {
                                }
                                return;
                            }
                        } catch (Throwable unused2) {
                            cls2 = null;
                        }
                    } catch (Throwable unused3) {
                        method = null;
                    }
                } catch (Throwable unused4) {
                    cls = null;
                    cls2 = null;
                }
                if (cls != null || method == null || cls2 == null) {
                    return;
                }
                try {
                    method.invoke(null, Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new C0089(m267)));
                } catch (Throwable unused5) {
                }
            }
        }
    }

    /* renamed from: ц  reason: contains not printable characters */
    private static boolean m271() {
        IRouterComponent iRouterComponent = f499;
        if (iRouterComponent != null) {
            try {
                return ((Boolean) iRouterComponent.doCommand(20803, new Object[]{0})).booleanValue();
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
        if (r0 == 1) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0029, code lost:
        if (com.alibaba.wireless.security.securitybody.C0088.f501 == 1) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002c, code lost:
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002e, code lost:
        return r1;
     */
    /* renamed from: ч  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m272() {
        IRouterComponent iRouterComponent = f499;
        boolean z = true;
        if (iRouterComponent != null && f501 == -1) {
            try {
                int i = "1".equals(iRouterComponent.doCommand(20804, new Object[0])) ? 1 : 0;
                f501 = i;
            } catch (Throwable unused) {
                f501 = 0;
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ш  reason: contains not printable characters */
    public static void m273() {
        SharedPreferences sharedPreferences = f500;
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("ut_sync_count", f502);
        edit.putInt("ut_async_count", f503).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: щ  reason: contains not printable characters */
    public static void m274(String str) {
        IRouterComponent iRouterComponent = f499;
        if (iRouterComponent != null) {
            try {
                iRouterComponent.doCommand(20801, new Object[]{0, str});
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ъ  reason: contains not printable characters */
    public static void m275(String str, String str2) {
        if (f499 != null) {
            try {
                if (m268() == 1) {
                    f512.m243(false);
                }
                f499.doCommand((int) f514, new Object[]{str, str2});
            } catch (Throwable unused) {
                if (m268() == 1) {
                    f512.m244(str, str2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ы  reason: contains not printable characters */
    public static void m276() {
        if (f504 <= 0 || Math.abs(f504 - f505) < 10) {
            return;
        }
        UserTrackMethodJniBridge.addUtRecord("100137", 0, 1, "1", 0L, "SyncReportCount is " + f504, "AsyncReportCount is " + f505, (String) null, (String) null, (String) null);
    }
}
