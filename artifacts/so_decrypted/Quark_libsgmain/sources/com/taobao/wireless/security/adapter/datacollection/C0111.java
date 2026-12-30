package com.taobao.wireless.security.adapter.datacollection;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
/* renamed from: com.taobao.wireless.security.adapter.datacollection.д  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0111 {

    /* renamed from: а  reason: contains not printable characters */
    private static String f629;

    /* renamed from: б  reason: contains not printable characters */
    private static PackageManager f630;

    /* renamed from: в  reason: contains not printable characters */
    private static Context f631;

    /* renamed from: а  reason: contains not printable characters */
    public static String m350() {
        PackageInfo packageInfo;
        String str;
        try {
            if (f630 == null || f629 == null || (packageInfo = f630.getPackageInfo(f629, 0)) == null || (str = packageInfo.versionName) == null) {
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

    /* renamed from: б  reason: contains not printable characters */
    public static String m351() {
        return f629;
    }

    /* renamed from: в  reason: contains not printable characters */
    public static boolean m352(String str) {
        try {
            PackageManager packageManager = f630;
            if (packageManager != null) {
                return packageManager.hasSystemFeature(str);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: г  reason: contains not printable characters */
    public static void m353(Context context) {
        if (context == null || f630 != null) {
            return;
        }
        f631 = context;
        try {
            f629 = context.getPackageName();
        } catch (Throwable unused) {
        }
        try {
            f630 = context.getPackageManager();
        } catch (Throwable unused2) {
        }
    }
}
