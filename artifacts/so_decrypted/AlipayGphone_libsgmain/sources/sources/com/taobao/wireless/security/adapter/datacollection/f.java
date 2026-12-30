package com.taobao.wireless.security.adapter.datacollection;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Process;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class f {
    private static String a;
    private static PackageManager b;
    private static Context c;

    public static String a() {
        return a;
    }

    public static void a(Context context) {
        if (context == null || b != null) {
            return;
        }
        c = context;
        try {
            a = context.getPackageName();
        } catch (Throwable unused) {
        }
        try {
            b = context.getPackageManager();
        } catch (Throwable unused2) {
        }
    }

    public static boolean a(String str) {
        try {
            PackageManager packageManager = b;
            if (packageManager != null) {
                return packageManager.hasSystemFeature(str);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String b() {
        ApplicationInfo applicationInfo;
        try {
            PackageManager packageManager = b;
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(a, 0)) == null) {
                return null;
            }
            return packageManager.getApplicationLabel(applicationInfo).toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String c() {
        PackageInfo packageInfo;
        String str;
        try {
            if (b == null || a == null || (packageInfo = b.getPackageInfo(a, 0)) == null || (str = packageInfo.versionName) == null) {
                return null;
            }
            if (str.length() != 0) {
                return str;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean d() {
        PackageInfo packageInfo;
        try {
            if (b == null || a == null || (packageInfo = b.getPackageInfo(a, 0)) == null || (packageInfo.applicationInfo.flags & 1) == 0) {
                return false;
            }
            return (packageInfo.applicationInfo.flags & 128) == 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean e() {
        try {
            int myPid = Process.myPid();
            if (c != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) c.getSystemService("activity")).getRunningAppProcesses()) {
                    if (runningAppProcessInfo.pid == myPid) {
                        return runningAppProcessInfo.importance == 100;
                    }
                }
                return false;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String f() {
        Signature[] signatureArr;
        try {
            if (c == null || (signatureArr = c.getPackageManager().getPackageInfo("android", 64).signatures) == null || signatureArr.length <= 0) {
                return null;
            }
            return d.a(signatureArr[0].toCharsString());
        } catch (Exception unused) {
            return null;
        }
    }
}
