package com.applisto.appcloner.classes.secondary;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class HideOtherApps {
    private static final String TAG = HideOtherApps.class.getSimpleName();
    private static boolean sInstalled;
    private static String sOwnPackageName;
    private static Collection<String> sPackageNames;

    public static synchronized void install(Context context, Collection<String> packageNames) {
        synchronized (HideOtherApps.class) {
            String str = TAG;
            Log.i(str, "install; packageNames: " + packageNames);
            if (!sInstalled) {
                Hooking.initHooking(Utils.getApplication());
                Hooking.addHookClass(Hook.class);
                Log.i(TAG, "install; hooks installed");
                sInstalled = true;
            }
            sOwnPackageName = context.getPackageName();
            if (packageNames == null) {
                sPackageNames = null;
            } else {
                if (sPackageNames == null) {
                    sPackageNames = new ArrayList();
                }
                sPackageNames.addAll(packageNames);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean hidePackageName(String packageName) {
        if (packageName != null) {
            Collection<String> collection = sPackageNames;
            return collection == null ? (packageName.equals(sOwnPackageName) || packageName.startsWith("com.android.") || packageName.startsWith("com.google.android.webview")) ? false : true : collection.contains(packageName);
        }
        return false;
    }

    @HookReflectClass("android.app.ApplicationPackageManager")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("getInstalledApplications")
        @MethodParams({int.class})
        static Method getInstalledApplicationsBackup;
        @HookMethodBackup("getInstalledPackages")
        @MethodParams({int.class})
        static Method getInstalledPackagesBackup;
        @HookMethodBackup("getInstallerPackageName")
        @MethodParams({String.class})
        static Method getInstallerPackageNameBackup;
        @HookMethodBackup("getLaunchIntentForPackage")
        @MethodParams({String.class})
        static Method getLaunchIntentForPackageBackup;
        @HookMethodBackup("getLeanbackLaunchIntentForPackage")
        @MethodParams({String.class})
        static Method getLeanbackLaunchIntentForPackageBackup;
        @HookMethodBackup("getPackageInfo")
        @MethodParams({String.class, int.class})
        static Method getPackageInfoBackup;
        @HookMethodBackup("getProviderInfo")
        @MethodParams({ComponentName.class, int.class})
        static Method getProviderInfoBackup;
        @HookMethodBackup("getReceiverInfo")
        @MethodParams({ComponentName.class, int.class})
        static Method getReceiverInfoBackup;
        @HookMethodBackup("getResourcesForActivity")
        @MethodParams({ComponentName.class})
        static Method getResourcesForActivityBackup;
        @HookMethodBackup("getResourcesForApplication")
        @MethodParams({ApplicationInfo.class})
        static Method getResourcesForApplicationBackup1;
        @HookMethodBackup("getResourcesForApplication")
        @MethodParams({String.class})
        static Method getResourcesForApplicationBackup2;
        @HookMethodBackup("getServiceInfo")
        @MethodParams({ComponentName.class, int.class})
        static Method getServiceInfoBackup;

        @MethodParams({int.class})
        @HookMethod("getInstalledApplications")
        public static List<ApplicationInfo> getInstalledApplicationsHook(PackageManager thiz, int flags) throws Throwable {
            List<ApplicationInfo> applicationInfos = (List) Hooking.callInstanceOrigin(getInstalledApplicationsBackup, thiz, new Object[]{Integer.valueOf(flags)});
            Iterator<ApplicationInfo> it = applicationInfos.iterator();
            while (it.hasNext()) {
                String packageName = it.next().packageName;
                if (HideOtherApps.hidePackageName(packageName)) {
                    it.remove();
                }
            }
            return applicationInfos;
        }

        @MethodParams({int.class})
        @HookMethod("getInstalledPackages")
        public static List<PackageInfo> getInstalledPackagesHook(PackageManager thiz, int flags) throws Throwable {
            List<PackageInfo> packageInfos = (List) Hooking.callInstanceOrigin(getInstalledPackagesBackup, thiz, new Object[]{Integer.valueOf(flags)});
            Iterator<PackageInfo> it = packageInfos.iterator();
            while (it.hasNext()) {
                String packageName = it.next().packageName;
                if (HideOtherApps.hidePackageName(packageName)) {
                    it.remove();
                }
            }
            return packageInfos;
        }

        @MethodParams({String.class})
        @HookMethod("getInstallerPackageName")
        public static String getInstallerPackageNameHook(PackageManager thiz, String packageName) throws Throwable {
            if (HideOtherApps.hidePackageName(packageName)) {
                throw new IllegalArgumentException();
            }
            return (String) Hooking.callInstanceOrigin(getInstallerPackageNameBackup, thiz, new Object[]{packageName});
        }

        @MethodParams({String.class, int.class})
        @HookMethod("getPackageInfo")
        public static PackageInfo getPackageInfoHook(PackageManager thiz, String packageName, int flags) throws Throwable {
            if (HideOtherApps.hidePackageName(packageName)) {
                throw new PackageManager.NameNotFoundException(packageName);
            }
            return (PackageInfo) Hooking.callInstanceOrigin(getPackageInfoBackup, thiz, new Object[]{packageName, Integer.valueOf(flags)});
        }

        @MethodParams({String.class})
        @HookMethod("getLaunchIntentForPackage")
        public static Intent getLaunchIntentForPackageHook(PackageManager thiz, String packageName) throws Throwable {
            if (HideOtherApps.hidePackageName(packageName)) {
                return null;
            }
            return (Intent) Hooking.callInstanceOrigin(getLaunchIntentForPackageBackup, thiz, new Object[]{packageName});
        }

        @MethodParams({String.class})
        @HookMethod("getLeanbackLaunchIntentForPackage")
        public static Intent getLeanbackLaunchIntentForPackageHook(PackageManager thiz, String packageName) throws Throwable {
            if (HideOtherApps.hidePackageName(packageName)) {
                return null;
            }
            return (Intent) Hooking.callInstanceOrigin(getLeanbackLaunchIntentForPackageBackup, thiz, new Object[]{packageName});
        }

        @MethodParams({ComponentName.class, int.class})
        @HookMethod("getProviderInfo")
        public static ProviderInfo getProviderInfoHook(PackageManager thiz, ComponentName componentName, int flags) throws Throwable {
            String packageName = componentName.getPackageName();
            if (HideOtherApps.hidePackageName(packageName)) {
                throw new PackageManager.NameNotFoundException(packageName);
            }
            return (ProviderInfo) Hooking.callInstanceOrigin(getProviderInfoBackup, thiz, new Object[]{componentName, Integer.valueOf(flags)});
        }

        @MethodParams({ComponentName.class, int.class})
        @HookMethod("getReceiverInfo")
        public static ActivityInfo getReceiverInfoHook(PackageManager thiz, ComponentName componentName, int flags) throws Throwable {
            String packageName = componentName.getPackageName();
            if (HideOtherApps.hidePackageName(packageName)) {
                throw new PackageManager.NameNotFoundException(packageName);
            }
            return (ActivityInfo) Hooking.callInstanceOrigin(getReceiverInfoBackup, thiz, new Object[]{componentName, Integer.valueOf(flags)});
        }

        @MethodParams({ComponentName.class, int.class})
        @HookMethod("getServiceInfo")
        public static ServiceInfo getServiceInfoHook(PackageManager thiz, ComponentName componentName, int flags) throws Throwable {
            String packageName = componentName.getPackageName();
            if (HideOtherApps.hidePackageName(packageName)) {
                throw new PackageManager.NameNotFoundException(packageName);
            }
            return (ServiceInfo) Hooking.callInstanceOrigin(getServiceInfoBackup, thiz, new Object[]{componentName, Integer.valueOf(flags)});
        }

        @MethodParams({ComponentName.class})
        @HookMethod("getResourcesForActivity")
        public static Resources getResourcesForActivityHook(PackageManager thiz, ComponentName componentName) throws Throwable {
            String packageName = componentName.getPackageName();
            if (HideOtherApps.hidePackageName(packageName)) {
                throw new PackageManager.NameNotFoundException(packageName);
            }
            return (Resources) Hooking.callInstanceOrigin(getResourcesForActivityBackup, thiz, new Object[]{componentName});
        }

        @MethodParams({ApplicationInfo.class})
        @HookMethod("getResourcesForApplication")
        public static Resources getResourcesForApplicationHook1(PackageManager thiz, ApplicationInfo applicationInfo) throws Throwable {
            String packageName = applicationInfo.packageName;
            if (HideOtherApps.hidePackageName(packageName)) {
                throw new PackageManager.NameNotFoundException(packageName);
            }
            return (Resources) Hooking.callInstanceOrigin(getResourcesForApplicationBackup1, thiz, new Object[]{applicationInfo});
        }

        @MethodParams({String.class})
        @HookMethod("getResourcesForApplication")
        public static Resources getResourcesForApplicationHook2(PackageManager thiz, String packageName) throws Throwable {
            if (HideOtherApps.hidePackageName(packageName)) {
                throw new PackageManager.NameNotFoundException(packageName);
            }
            return (Resources) Hooking.callInstanceOrigin(getResourcesForApplicationBackup2, thiz, new Object[]{packageName});
        }
    }
}
