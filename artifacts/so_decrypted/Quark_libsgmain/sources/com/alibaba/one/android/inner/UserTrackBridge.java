package com.alibaba.one.android.inner;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Process;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class UserTrackBridge {
    private static Context a;
    private static String b;
    private static long c = System.nanoTime();
    private static long d = System.currentTimeMillis();
    private static volatile int e = 0;
    private static volatile int f = 0;
    private static Class g = null;
    private static Class h = null;
    private static Class i = null;
    private static Constructor j = null;
    private static Method k = null;
    private static Method l = null;
    private static Method m = null;
    private static Method n = null;

    public static void addUtRecord(String str, String str2, String str3) {
        Map map;
        Object invoke;
        Object invoke2;
        if (isUtAvaiable() != 0 && str2 != null && str2.length() != 0) {
            try {
                String valueOf = String.valueOf(str);
                HashMap hashMap = new HashMap();
                hashMap.put("pn", getProcessName());
                StringBuilder sb = new StringBuilder();
                sb.append(Process.myPid());
                hashMap.put("pid", sb.toString());
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Process.myTid());
                hashMap.put("ppid", sb2.toString());
                hashMap.put("pa", b);
                long nanoTime = System.nanoTime();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                hashMap.put("ct", sb3.toString());
                hashMap.put("ctu", String.valueOf((d * 1000) + ((nanoTime - c) / 1000)));
                String convertWithIteration = convertWithIteration(hashMap);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("v", String.valueOf(str3));
                Object newInstance = j.newInstance("Page_EcoOneSDK", 19997, str2, valueOf, convertWithIteration, hashMap2);
                if (newInstance == null || (map = (Map) k.invoke(newInstance, new Object[0])) == null || map.size() == 0 || (invoke = l.invoke(h, new Object[0])) == null || (invoke2 = m.invoke(invoke, new Object[0])) == null) {
                    return;
                }
                n.invoke(invoke2, map);
            } catch (Exception unused) {
            }
        }
    }

    public static String convertWithIteration(Map<String, ?> map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : map.keySet()) {
            sb.append(str + "=" + map.get(str) + ",");
        }
        sb.delete(sb.length() - 1, sb.length());
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
        if (r2 == null) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getProcessName() {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                return (String) Class.forName("android.app.Application").getDeclaredMethod("getProcessName", new Class[0]).invoke(null, new Object[0]);
            } catch (Exception unused) {
            }
        }
        try {
            bufferedReader = new BufferedReader(new FileReader(new File("/proc/" + Process.myPid() + "/cmdline")));
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    String trim = readLine.trim();
                    try {
                        bufferedReader.close();
                    } catch (IOException unused2) {
                    }
                    return trim;
                }
            } catch (Exception unused3) {
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bufferedReader.close();
        } catch (IOException unused6) {
            return null;
        }
    }

    public static void init(Context context) {
        ApplicationInfo applicationInfo;
        if (context != null) {
            a = context;
            if (context == null || (applicationInfo = context.getApplicationInfo()) == null) {
                return;
            }
            b = applicationInfo.packageName;
        }
    }

    public static int isUtAvaiable() {
        if (f == 0) {
            synchronized (UserTrackBridge.class) {
                if (f == 0) {
                    try {
                        g = Class.forName("com.ut.mini.internal.UTOriginalCustomHitBuilder");
                        h = Class.forName("com.ut.mini.UTAnalytics");
                        i = Class.forName("com.ut.mini.UTTracker");
                        j = g.getConstructor(String.class, Integer.TYPE, String.class, String.class, String.class, Map.class);
                        k = g.getMethod("build", new Class[0]);
                        l = h.getMethod("getInstance", new Class[0]);
                        m = h.getMethod("getDefaultTracker", new Class[0]);
                        n = i.getMethod("send", Map.class);
                        e = 1;
                    } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    }
                    f = 1;
                }
            }
        }
        return e;
    }
}
