package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.util.Base64;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class PackageNameCheckWorkaround {
    private static final String TAG = PackageNameCheckWorkaround.class.getSimpleName();
    private static String sOriginalPackageName;
    private static String sOriginalPackageNameBase64;
    private static String sOriginalPackageNameMd5;
    private static String sPackageName;
    private static String sPackageNameBase64;
    private static String sPackageNameMd5;

    public static void install(Context context, String originalPackageName) {
        String str = TAG;
        Log.i(str, "install; originalPackageName: " + originalPackageName);
        try {
            String packageName = context.getPackageName();
            sPackageName = packageName;
            sOriginalPackageName = originalPackageName;
            sPackageNameBase64 = Base64.encodeToString(packageName.getBytes(), 2);
            sOriginalPackageNameBase64 = Base64.encodeToString(originalPackageName.getBytes(), 2);
            sPackageNameMd5 = Utils.bytesToHex(Utils.generateMd5(packageName.getBytes("UTF-8")));
            sOriginalPackageNameMd5 = Utils.bytesToHex(Utils.generateMd5(originalPackageName.getBytes("UTF-8")));
            String str2 = TAG;
            Log.i(str2, "install; sPackageName: " + sPackageName + ", sOriginalPackageName: " + sOriginalPackageName + ", sPackageNameBase64: " + sPackageNameBase64 + ", sOriginalPackageNameBase64: " + sOriginalPackageNameBase64 + ", sPackageNameMd5: " + sPackageNameMd5 + ", sOriginalPackageNameMd5: " + sOriginalPackageNameMd5);
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook.class);
            Log.i(TAG, "install; hooks installed");
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    @HookClass(String.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("compareTo")
        @MethodParams({String.class})
        static Method compareToBackup;

        @MethodParams({String.class})
        @HookMethod("compareTo")
        public static int compareToHook(String thiz, String anotherString) throws Throwable {
            if ((equalsIgnoreCase(PackageNameCheckWorkaround.sPackageName, thiz) && equalsIgnoreCase(PackageNameCheckWorkaround.sOriginalPackageName, anotherString)) || ((equalsIgnoreCase(PackageNameCheckWorkaround.sOriginalPackageName, thiz) && equalsIgnoreCase(PackageNameCheckWorkaround.sPackageName, anotherString)) || ((equalsIgnoreCase(PackageNameCheckWorkaround.sPackageNameBase64, thiz) && equalsIgnoreCase(PackageNameCheckWorkaround.sOriginalPackageNameBase64, anotherString)) || ((equalsIgnoreCase(PackageNameCheckWorkaround.sOriginalPackageNameBase64, thiz) && equalsIgnoreCase(PackageNameCheckWorkaround.sPackageNameBase64, anotherString)) || ((equalsIgnoreCase(PackageNameCheckWorkaround.sPackageNameMd5, thiz) && equalsIgnoreCase(PackageNameCheckWorkaround.sOriginalPackageNameMd5, anotherString)) || (equalsIgnoreCase(PackageNameCheckWorkaround.sOriginalPackageNameMd5, thiz) && equalsIgnoreCase(PackageNameCheckWorkaround.sPackageNameMd5, anotherString))))))) {
                String str = PackageNameCheckWorkaround.TAG;
                Log.i(str, "compareToHook; returning true; thiz: " + thiz + ", anotherString: " + anotherString);
                return 0;
            }
            return ((Integer) Hooking.callInstanceOrigin(compareToBackup, thiz, new Object[]{anotherString})).intValue();
        }

        private static boolean equalsIgnoreCase(String s, Object anObject) {
            if (s == anObject) {
                return true;
            }
            if (anObject instanceof String) {
                String anotherString = (String) anObject;
                int n = s.length();
                if (n == anotherString.length()) {
                    int i = 0;
                    while (true) {
                        int n2 = n - 1;
                        if (n == 0) {
                            return true;
                        }
                        if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(anotherString.charAt(i))) {
                            return false;
                        }
                        i++;
                        n = n2;
                    }
                }
            }
            return false;
        }
    }
}
