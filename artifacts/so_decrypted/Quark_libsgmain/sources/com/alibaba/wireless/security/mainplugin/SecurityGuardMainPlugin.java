package com.alibaba.wireless.security.mainplugin;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import com.alibaba.wireless.security.framework.IRouterComponent;
import com.alibaba.wireless.security.framework.ISGPluginInfo;
import com.alibaba.wireless.security.framework.SGApmMonitorManager;
import com.alibaba.wireless.security.framework.utils.FLOG;
import com.alibaba.wireless.security.framework.utils.UserTrackMethodJniBridge;
import com.alibaba.wireless.security.middletierplugin.SecurityGuardMiddleTierPlugin;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.edgecomputing.C0064;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.securitybody.SecurityGuardSecurityBodyPlugin;
import com.taobao.wireless.security.adapter.common.C0102;
import com.taobao.wireless.security.adapter.common.SPUtility2;
import com.taobao.wireless.security.adapter.datacollection.C0108;
import com.taobao.wireless.security.adapter.datareport.C0113;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class SecurityGuardMainPlugin implements ISecurityGuardPlugin {
    public static final int FLAG_KEEP_ALIVE_PROCESS = 32;

    /* renamed from: ш  reason: contains not printable characters */
    private static final int f4 = 1;

    /* renamed from: щ  reason: contains not printable characters */
    private static final int f5 = 2;

    /* renamed from: ъ  reason: contains not printable characters */
    private static final int f6 = 4;

    /* renamed from: ы  reason: contains not printable characters */
    private static final int f7 = 8;

    /* renamed from: э  reason: contains not printable characters */
    private static final int f8 = 16;

    /* renamed from: ю  reason: contains not printable characters */
    private static final String f9 = "SecurityGuardMainPlugin";

    /* renamed from: я  reason: contains not printable characters */
    private static final boolean f10 = false;

    /* renamed from: α  reason: contains not printable characters */
    private static final HashSet<String> f0 = new HashSet<>(Arrays.asList("com.alibaba.wireless.security.open.atlasencrypt.IAtlasEncryptComponent", "com.alibaba.wireless.security.open.datacollection.IDataCollectionComponent", "com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptComponent", "com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptFastComponent", "com.alibaba.wireless.security.open.dynamicdatastore.IDynamicDataStoreComponent", "com.alibaba.wireless.security.open.opensdk.IOpenSDKComponent", "com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent", "com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent", "com.alibaba.wireless.security.open.staticdatastore.IStaticDataStoreComponent", "com.alibaba.wireless.security.open.statickeyencrypt.IStaticKeyEncryptComponent", "com.alibaba.wireless.security.open.safetoken.ISafeTokenComponent", "com.alibaba.wireless.security.open.compat.ICompatComponent", "com.taobao.wireless.security.sdk.atlasencrypt.IAtlasEncryptComponent", "com.taobao.wireless.security.sdk.datacollection.IDataCollectionComponent", "com.taobao.wireless.security.sdk.dynamicdataencrypt.IDynamicDataEncryptComponent", "com.taobao.wireless.security.sdk.dynamicdatastore.IDynamicDataStoreComponent", "com.taobao.wireless.security.sdk.securesignature.ISecureSignatureComponent", "com.taobao.wireless.security.sdk.staticdataencrypt.IStaticDataEncryptComponent", "com.taobao.wireless.security.sdk.staticdatastore.IStaticDataStoreComponent", "com.taobao.wireless.security.sdk.safetoken.ISafeTokenComponent"));

    /* renamed from: β  reason: contains not printable characters */
    private static final HashSet<String> f1 = new HashSet<>(Arrays.asList("com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptFastComponent"));

    /* renamed from: γ  reason: contains not printable characters */
    private static volatile HashSet<String> f2 = null;

    /* renamed from: δ  reason: contains not printable characters */
    private static volatile HashSet<String> f3 = null;
    public static ClassLoader sClassLoader = null;
    public static ClassLoader sParentClassLoader = null;
    public static int sLoadVersion = 0;

    /* renamed from: а  reason: contains not printable characters */
    private ConcurrentHashMap<Class, Object> f11 = null;

    /* renamed from: б  reason: contains not printable characters */
    private ConcurrentHashMap<Class, Object> f12 = null;

    /* renamed from: в  reason: contains not printable characters */
    private ConcurrentHashMap<Class, Object> f13 = null;

    /* renamed from: г  reason: contains not printable characters */
    private final Object f14 = new Object();

    /* renamed from: д  reason: contains not printable characters */
    private final Object f15 = new Object();

    /* renamed from: е  reason: contains not printable characters */
    private final Object f16 = new Object();

    /* renamed from: ё  reason: contains not printable characters */
    private final Object f35 = new Object();

    /* renamed from: ж  reason: contains not printable characters */
    private final boolean f17 = true;

    /* renamed from: з  reason: contains not printable characters */
    private volatile boolean f18 = false;

    /* renamed from: и  reason: contains not printable characters */
    private volatile boolean f19 = false;

    /* renamed from: й  reason: contains not printable characters */
    private volatile boolean f20 = false;

    /* renamed from: к  reason: contains not printable characters */
    private volatile boolean f21 = false;

    /* renamed from: л  reason: contains not printable characters */
    private volatile boolean f22 = false;

    /* renamed from: м  reason: contains not printable characters */
    private volatile boolean f23 = false;

    /* renamed from: н  reason: contains not printable characters */
    private volatile int f24 = 0;

    /* renamed from: о  reason: contains not printable characters */
    private volatile int f25 = 0;

    /* renamed from: п  reason: contains not printable characters */
    private volatile int f26 = 0;

    /* renamed from: р  reason: contains not printable characters */
    private boolean f27 = true;

    /* renamed from: с  reason: contains not printable characters */
    private boolean f28 = false;

    /* renamed from: т  reason: contains not printable characters */
    private Context f29 = null;

    /* renamed from: у  reason: contains not printable characters */
    private ISGPluginInfo f30 = null;

    /* renamed from: ф  reason: contains not printable characters */
    private IRouterComponent f31 = null;

    /* renamed from: х  reason: contains not printable characters */
    private C0013 f32 = new C0013();

    /* renamed from: ц  reason: contains not printable characters */
    private final SecurityGuardSecurityBodyPlugin f33 = new SecurityGuardSecurityBodyPlugin();

    /* renamed from: ч  reason: contains not printable characters */
    private final SecurityGuardMiddleTierPlugin f34 = new SecurityGuardMiddleTierPlugin();

    /* renamed from: com.alibaba.wireless.security.mainplugin.SecurityGuardMainPlugin$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    class C0002 extends TimerTask {

        /* renamed from: com.alibaba.wireless.security.mainplugin.SecurityGuardMainPlugin$а$а  reason: contains not printable characters */
        /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
        class C0003 extends Thread {
            C0003() {
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    C0108.m347(SecurityGuardMainPlugin.this.getContext(), SecurityGuardMainPlugin.this.f31);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        C0002() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            new C0003().start();
        }
    }

    /* renamed from: com.alibaba.wireless.security.mainplugin.SecurityGuardMainPlugin$б  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    class C0004 extends Thread {

        /* renamed from: а  reason: contains not printable characters */
        final /* synthetic */ Context f38;

        /* renamed from: б  reason: contains not printable characters */
        final /* synthetic */ int f39;

        /* renamed from: в  reason: contains not printable characters */
        final /* synthetic */ String f40;

        /* renamed from: г  reason: contains not printable characters */
        final /* synthetic */ String f41;

        /* renamed from: д  reason: contains not printable characters */
        final /* synthetic */ String f42;

        /* renamed from: е  reason: contains not printable characters */
        final /* synthetic */ String f43;

        /* renamed from: ж  reason: contains not printable characters */
        final /* synthetic */ String f44;

        /* renamed from: з  reason: contains not printable characters */
        final /* synthetic */ String f45;

        /* renamed from: и  reason: contains not printable characters */
        final /* synthetic */ boolean f46;

        /* renamed from: й  reason: contains not printable characters */
        final /* synthetic */ ISGPluginInfo f47;

        /* renamed from: к  reason: contains not printable characters */
        final /* synthetic */ String f48;

        /* renamed from: ё  reason: contains not printable characters */
        final /* synthetic */ String f50;

        /* renamed from: com.alibaba.wireless.security.mainplugin.SecurityGuardMainPlugin$б$а  reason: contains not printable characters */
        /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
        class C0005 extends TimerTask {

            /* renamed from: com.alibaba.wireless.security.mainplugin.SecurityGuardMainPlugin$б$а$а  reason: contains not printable characters */
            /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
            class C0006 extends Thread {
                C0006() {
                }

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        C0108.m347(SecurityGuardMainPlugin.this.getContext(), SecurityGuardMainPlugin.this.f31);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }

            C0005() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                new C0006().start();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0004(String str, Context context, int i, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, ISGPluginInfo iSGPluginInfo, String str9) {
            super(str);
            this.f38 = context;
            this.f39 = i;
            this.f40 = str2;
            this.f41 = str3;
            this.f42 = str4;
            this.f43 = str5;
            this.f50 = str6;
            this.f44 = str7;
            this.f45 = str8;
            this.f46 = z;
            this.f47 = iSGPluginInfo;
            this.f48 = str9;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            long j = FLOG.get_currentTime();
            synchronized (SecurityGuardMainPlugin.this.f15) {
                if (SecurityGuardMainPlugin.this.f18) {
                    try {
                        IRouterComponent router = SecurityGuardMainPlugin.this.getRouter();
                        Object[] objArr = new Object[11];
                        objArr[0] = this.f38;
                        objArr[1] = Integer.valueOf(this.f39);
                        objArr[2] = this.f40;
                        objArr[3] = this.f41;
                        objArr[4] = this.f42;
                        objArr[5] = this.f43;
                        objArr[6] = this.f50;
                        objArr[7] = this.f44;
                        objArr[SecurityGuardMainPlugin.f7] = this.f45;
                        objArr[9] = Integer.valueOf(this.f46 ? 1 : 0);
                        objArr[10] = SecurityGuardMainPlugin.this;
                        int intValue = ((Integer) router.doCommand(10101, objArr)).intValue();
                        if (intValue != 0) {
                            throw new SecException(intValue);
                        }
                        C0113.m360(SecurityGuardMainPlugin.this);
                        new Timer().schedule(new C0005(), 3000L);
                    } catch (SecException e) {
                        SecurityGuardMainPlugin.this.f24 = e.getErrorCode();
                        SecurityGuardMainPlugin.this.m23("main", this.f47.getVersion(), SecurityGuardMainPlugin.this.f24);
                    }
                }
                SecurityGuardMainPlugin.this.f19 = true;
                SecurityGuardMainPlugin.this.f15.notifyAll();
            }
            FLOG.printTimeCost("main", "onPluginLoaded", "main doCommand", j);
            long j2 = FLOG.get_currentTime();
            if (!SecurityGuardMainPlugin.this.f23) {
                SGApmMonitorManager.getInstance().monitorStart("securitybody");
                synchronized (SecurityGuardMainPlugin.this.f16) {
                    if (SecurityGuardMainPlugin.this.f24 == 0) {
                        try {
                            SecurityGuardMainPlugin.this.f33.onPluginLoaded(this.f38, SecurityGuardMainPlugin.this.f31, this.f47, this.f48, Integer.valueOf(this.f39 & 1), Boolean.TRUE, SecurityGuardMainPlugin.this.f12);
                        } catch (SecException e2) {
                            SecurityGuardMainPlugin.this.f25 = e2.getErrorCode();
                            SecurityGuardMainPlugin.this.m23("securitybody", this.f47.getVersion(), SecurityGuardMainPlugin.this.f25);
                        }
                    } else {
                        SecurityGuardMainPlugin.this.f25 = SecurityGuardMainPlugin.this.f24;
                    }
                    SecurityGuardMainPlugin.this.f22 = true;
                    SecurityGuardMainPlugin.this.f16.notifyAll();
                }
                SGApmMonitorManager.getInstance().monitorEnd("securitybody");
                FLOG.printTimeCost("main", "onPluginLoaded", "securityBody", j2);
                long j3 = FLOG.get_currentTime();
                SGApmMonitorManager.getInstance().monitorStart("middletier");
                synchronized (SecurityGuardMainPlugin.this.f35) {
                    if (SecurityGuardMainPlugin.this.f25 == 0) {
                        try {
                            SecurityGuardMainPlugin.this.f34.onPluginLoaded(this.f38, SecurityGuardMainPlugin.this.f31, this.f47, this.f48, Integer.valueOf(this.f39 & 1), Boolean.TRUE, SecurityGuardMainPlugin.this.f13);
                        } catch (SecException e3) {
                            SecurityGuardMainPlugin.this.f26 = e3.getErrorCode();
                            SecurityGuardMainPlugin.this.m23("middletier", this.f47.getVersion(), SecurityGuardMainPlugin.this.f26);
                        }
                    } else {
                        SecurityGuardMainPlugin.this.f26 = SecurityGuardMainPlugin.this.f25;
                    }
                    SecurityGuardMainPlugin.this.f21 = true;
                    SecurityGuardMainPlugin.this.f35.notifyAll();
                }
                SGApmMonitorManager.getInstance().monitorEnd("middletier");
                FLOG.printTimeCost("main", "onPluginLoaded", "middleTier", j3);
            }
            SGApmMonitorManager.getInstance().monitorEnd("plugin");
        }
    }

    public static ClassLoader getMainPluginClassLoader() {
        return sClassLoader;
    }

    public static ClassLoader getMainPluginParentClassLoader() {
        return sParentClassLoader;
    }

    public static String getProcessName(Context context) {
        String m27 = m27();
        if (m27 != null) {
            return m27;
        }
        try {
            int myPid = Process.myPid();
            if (context != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                    if (runningAppProcessInfo.pid == myPid) {
                        return runningAppProcessInfo.processName != null ? runningAppProcessInfo.processName : "";
                    }
                }
                return "";
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: α  reason: contains not printable characters */
    private void m0() {
        if (this.f19) {
            return;
        }
        synchronized (this.f15) {
            while (!this.f19) {
                try {
                    this.f15.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    /* renamed from: β  reason: contains not printable characters */
    private void m1() {
        if (this.f21) {
            return;
        }
        synchronized (this.f35) {
            while (!this.f21) {
                try {
                    this.f35.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    /* renamed from: γ  reason: contains not printable characters */
    private void m2() {
        if (this.f22) {
            return;
        }
        synchronized (this.f16) {
            while (!this.f22) {
                try {
                    this.f16.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    /* renamed from: у  reason: contains not printable characters */
    private static void m22(JSONObject jSONObject) throws JSONException {
        f2 = new HashSet<>(Arrays.asList("com.alibaba.wireless.security.open.lbsrisk.ILBSRiskComponent", "com.alibaba.wireless.security.open.securitybodysdk.ISecurityBodyPageTrack", "com.taobao.wireless.security.sdk.rootdetect.IRootDetectComponent", "com.taobao.wireless.security.sdk.securitybody.ISecurityBodyComponent", "com.taobao.wireless.security.sdk.simulatordetect.ISimulatorDetectComponent", "com.alibaba.wireless.security.open.maldetection.IMalDetect", "com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent", "com.alibaba.wireless.security.open.simulatordetect.ISimulatorDetectComponent", "com.alibaba.wireless.security.open.umid.IUMIDComponent", "com.alibaba.wireless.security.jaq.securitybody.IJAQVerificationComponent"));
        f3 = new HashSet<>(Arrays.asList("com.alibaba.wireless.security.open.middletier.IMiddleTierGenericComponent", "com.alibaba.wireless.security.open.middletier.fc.IFCComponent", "com.alibaba.wireless.security.open.middletier.IUnifiedSecurityComponent", "com.alibaba.wireless.security.open.middletier.ISensorComponent", "com.alibaba.wireless.security.jaq.avmp.IJAQAVMPSignComponent", "com.alibaba.wireless.security.open.avmp.IAVMPGenericComponent", "com.alibaba.wireless.security.open.avmp.IAVMPSafeTokenComponent", "com.alibaba.wireless.security.open.avmp.IAVMPSoftCertComponent"));
        Iterator<String> it = f2.iterator();
        while (it.hasNext()) {
            jSONObject.put(it.next(), "main");
        }
        Iterator<String> it2 = f3.iterator();
        while (it2.hasNext()) {
            jSONObject.put(it2.next(), "main");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ф  reason: contains not printable characters */
    public void m23(String str, String str2, int i) {
        UserTrackMethodJniBridge.addUtRecord("100044", 111, 0, str2, 0L, "SGLOAD", str, "error=" + i, "", "");
    }

    /* renamed from: х  reason: contains not printable characters */
    private boolean m24() {
        boolean z;
        Method method;
        Method method2;
        String str = "0";
        boolean z2 = false;
        try {
            z = ((Boolean) Class.forName("com.alibaba.wireless.security.open.SecurityGuardManager").getMethod("getSilentMode", new Class[0]).invoke(null, new Object[0])).booleanValue();
        } catch (Exception unused) {
            z = false;
        }
        try {
            Class<?> cls = Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.OrangeListener");
            if (cls != null && (method2 = cls.getMethod("getOrangeConfig", String.class, String.class, String.class)) != null) {
                str = (String) method2.invoke(cls, "securityguard_orange_namespace", "113", "0");
            }
        } catch (Throwable unused2) {
        }
        boolean equals = "1".equals(str) | z;
        try {
            Class<?> cls2 = Class.forName("com.taobao.adaemon.ADaemon");
            if (cls2 != null && (method = cls2.getMethod("isChannelMemOptimizeEnable", Context.class)) != null) {
                z2 = ((Boolean) method.invoke(cls2, this.f29)).booleanValue();
            }
        } catch (Throwable unused3) {
        }
        return equals | z2;
    }

    /* renamed from: ц  reason: contains not printable characters */
    private <T> T m25(Class<T> cls) {
        if (f0.contains(cls.getName())) {
            if (f1.contains(cls.getName())) {
                m33();
            } else {
                m0();
            }
            if (this.f24 > 0) {
                Log.e("SGLOAD", "SecException ErrorCode: " + this.f24);
                return null;
            }
            T t = (T) this.f11.get(cls);
            if (t == null || !cls.isAssignableFrom(t.getClass())) {
                try {
                    m30(cls.getName());
                    return (T) this.f11.get(cls);
                } catch (Exception unused) {
                    return null;
                }
            }
            return t;
        }
        return null;
    }

    /* renamed from: ч  reason: contains not printable characters */
    private <T> T m26(Class<T> cls) {
        if (f3.contains(cls.getName())) {
            m1();
            if (this.f26 > 0) {
                Log.e("SGLOAD", "SecException ErrorCode: " + this.f26);
                return null;
            }
            T t = (T) this.f13.get(cls);
            if (t == null || !cls.isAssignableFrom(t.getClass())) {
                return null;
            }
            return t;
        }
        return null;
    }

    /* renamed from: ш  reason: contains not printable characters */
    private static String m27() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, new Object[0]);
            if (invoke instanceof String) {
                return (String) invoke;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: щ  reason: contains not printable characters */
    private <T> T m28(Class<T> cls) {
        if (f2.contains(cls.getName())) {
            m2();
            if (this.f25 > 0) {
                Log.e("SGLOAD", "SecException ErrorCode: " + this.f25);
                return null;
            }
            T t = (T) this.f12.get(cls);
            if (t == null || !cls.isAssignableFrom(t.getClass())) {
                return null;
            }
            return t;
        }
        return null;
    }

    /* renamed from: ъ  reason: contains not printable characters */
    private static boolean m29(String str) {
        return "com.taobao.taobao:channel".equals(str) || "com.alibaba.wireless.securityguard:channel2".equals(str);
    }

    /* renamed from: ы  reason: contains not printable characters */
    private void m30(String str) {
        if (str == null) {
            return;
        }
        this.f32.m40(this.f11, str, this);
    }

    /* renamed from: э  reason: contains not printable characters */
    private static void m31(String str) throws SecException {
        Field field;
        boolean z;
        try {
            boolean isEmpty = str.isEmpty();
            Object m35 = C0007.m35();
            if (m35 == null) {
                throw new Exception("SecurityGuardMainPlugin pluginManagerObj is null");
            }
            Field[] declaredFields = m35.getClass().getDeclaredFields();
            int length = declaredFields.length;
            int i = 0;
            Field field2 = null;
            while (true) {
                if (i >= length) {
                    field = null;
                    break;
                }
                Field field3 = declaredFields[i];
                if (!field3.isSynthetic() && !field3.getType().isPrimitive() && !Modifier.isStatic(field3.getModifiers()) && Modifier.isPrivate(field3.getModifiers()) && !Modifier.isFinal(field3.getModifiers()) && !field3.getType().getPackage().getName().startsWith("android.") && !field3.getType().getPackage().getName().startsWith("java.")) {
                    Field[] declaredFields2 = field3.getType().getDeclaredFields();
                    int length2 = declaredFields2.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            z = false;
                            break;
                        }
                        Field field4 = declaredFields2[i2];
                        if (!field4.isSynthetic() && !field4.getType().isPrimitive() && !Modifier.isStatic(field4.getModifiers()) && Modifier.isPrivate(field4.getModifiers()) && !Modifier.isFinal(field4.getModifiers()) && !field3.getType().getPackage().getName().startsWith("android.") && !field3.getType().getPackage().getName().startsWith("java.") && "org.json.JSONObject".equals(field4.getType().getName())) {
                            field2 = field4;
                            z = true;
                            break;
                        }
                        i2++;
                    }
                    if (z) {
                        field = field3;
                        break;
                    }
                }
                i++;
            }
            if (field == null) {
                throw new Exception("SecurityGuardMainPlugin initConfigField is null");
            }
            field.setAccessible(true);
            Object obj = field.get(m35);
            if (isEmpty) {
                Constructor<?> declaredConstructor = field.getType().getDeclaredConstructor(JSONObject.class);
                declaredConstructor.setAccessible(true);
                obj = declaredConstructor.newInstance(new JSONObject());
            }
            if (obj == null) {
                throw new Exception("SecurityGuardMainPlugin initConfigObj is null");
            }
            field2.setAccessible(true);
            Object obj2 = field2.get(obj);
            if (obj2 == null) {
                throw new Exception("SecurityGuardMainPlugin jsonObjectObj is null");
            }
            JSONObject jSONObject = (JSONObject) obj2;
            m22(jSONObject);
            field2.set(obj, jSONObject);
            if (isEmpty) {
                field.set(m35, obj);
            }
        } catch (Exception e) {
            throw new SecException(e.toString(), 143);
        }
    }

    /* renamed from: ю  reason: contains not printable characters */
    private void m32() {
        this.f11 = new ConcurrentHashMap<>();
        this.f12 = new ConcurrentHashMap<>();
        this.f13 = new ConcurrentHashMap<>();
        this.f32.m41(this.f11, this);
    }

    /* renamed from: я  reason: contains not printable characters */
    private void m33() {
        if (this.f20) {
            return;
        }
        synchronized (this.f14) {
            while (!this.f20) {
                try {
                    this.f14.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public Context getContext() {
        return this.f29;
    }

    public <T> T getInterface(Class<T> cls) {
        if (cls == null) {
            return null;
        }
        T t = (T) m25(cls);
        if (this.f23) {
            return t;
        }
        if (t == null) {
            t = (T) m28(cls);
        }
        return t == null ? (T) m26(cls) : t;
    }

    public IRouterComponent getRouter() {
        return this.f31;
    }

    public ISGPluginInfo getSGPluginInfo() {
        return this.f30;
    }

    public void mainPluginLoadFastPathNotify() {
        synchronized (this.f14) {
            this.f20 = true;
            this.f14.notifyAll();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0190  */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [int] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public IRouterComponent onPluginLoaded(Context context, IRouterComponent iRouterComponent, ISGPluginInfo iSGPluginInfo, String str, Object... objArr) throws SecException {
        SecurityGuardMainPlugin securityGuardMainPlugin;
        String str2;
        String str3;
        String str4;
        int i;
        String str5;
        String str6;
        String str7;
        if (this.f27) {
            long j = FLOG.get_currentTime();
            this.f29 = context;
            this.f30 = iSGPluginInfo;
            C0007.m36();
            try {
                ClassLoader classLoader = getClass().getClassLoader();
                sClassLoader = classLoader;
                if (classLoader != null) {
                    sParentClassLoader = classLoader.getParent();
                }
            } catch (Throwable unused) {
            }
            SPUtility2.init(context);
            C0102.m323(context);
            m32();
            C0012 c0012 = new C0012();
            this.f31 = c0012;
            C0064.m199(context, c0012, this);
            try {
                System.loadLibrary(str);
                boolean z = true;
                if (objArr.length >= 4 && (objArr[0] instanceof Integer) && (objArr[1] instanceof String) && (objArr[2] instanceof String)) {
                    int intValue = ((Integer) objArr[0]).intValue();
                    String str8 = (String) objArr[1];
                    str2 = (String) objArr[2];
                    str3 = objArr[3] instanceof String ? (String) objArr[3] : "";
                    str4 = str8;
                    i = intValue;
                } else {
                    str2 = "";
                    str3 = str2;
                    str4 = str3;
                    i = 0;
                }
                JSONObject jSONObject = objArr.length >= 5 ? (JSONObject) objArr[4] : null;
                String packageName = context.getPackageName();
                String processName = getProcessName(context);
                try {
                    str5 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                    try {
                        str6 = str5;
                        str7 = String.valueOf(Build.VERSION.RELEASE);
                    } catch (Exception unused2) {
                        str6 = str5;
                        str7 = "";
                        if (packageName == null) {
                        }
                        if (packageName != null) {
                            this.f18 = true;
                        }
                        FLOG.printTimeCost("main", "onPluginLoaded", "first part", j);
                        if (!this.f18) {
                        }
                        if ((i & 32) <= 0) {
                            z = false;
                        }
                        this.f23 = z;
                        new C0004("SGLOAD", context, i, str4, str2, str3, packageName, str6, str7, processName, r22, iSGPluginInfo, str).start();
                        securityGuardMainPlugin = this;
                        if (!securityGuardMainPlugin.f23) {
                        }
                        securityGuardMainPlugin.f27 = false;
                        return securityGuardMainPlugin.f31;
                    }
                } catch (Exception unused3) {
                    str5 = "";
                }
                ?? m24 = (packageName == null && packageName.contains("com.taobao.taobao")) ? m24() : 0;
                if (packageName != null && (packageName.contains("com.taobao.taobao") || packageName.contains("com.alibaba.wireless.securityguard") || packageName.contains("com.taobao.securityguardlib.gradle") || packageName.contains("com.alibaba.wireless.security"))) {
                    this.f18 = true;
                }
                FLOG.printTimeCost("main", "onPluginLoaded", "first part", j);
                if (!this.f18) {
                    long j2 = FLOG.get_currentTime();
                    int intValue2 = ((Integer) getRouter().doCommand(10101, new Object[]{context, Integer.valueOf(i), str4, str2, str3, packageName, str6, str7, processName, Integer.valueOf((int) m24), this})).intValue();
                    if (intValue2 != 0) {
                        throw new SecException(intValue2);
                    }
                    C0113.m360(this);
                    new Timer().schedule(new C0002(), 3000L);
                    this.f19 = true;
                    FLOG.printTimeCost("main", "onPluginLoaded", "second part", j2);
                }
                if ((i & 32) <= 0 && !m29(processName)) {
                    z = false;
                }
                this.f23 = z;
                new C0004("SGLOAD", context, i, str4, str2, str3, packageName, str6, str7, processName, m24, iSGPluginInfo, str).start();
                securityGuardMainPlugin = this;
                if (!securityGuardMainPlugin.f23) {
                    if (jSONObject != null) {
                        try {
                            m22(jSONObject);
                        } catch (JSONException e) {
                            throw new SecException(e.toString(), 143);
                        }
                    } else {
                        m31(str4);
                    }
                }
                securityGuardMainPlugin.f27 = false;
            } catch (Throwable th) {
                throw new SecException(th.toString(), 103);
            }
        } else {
            securityGuardMainPlugin = this;
        }
        return securityGuardMainPlugin.f31;
    }
}
