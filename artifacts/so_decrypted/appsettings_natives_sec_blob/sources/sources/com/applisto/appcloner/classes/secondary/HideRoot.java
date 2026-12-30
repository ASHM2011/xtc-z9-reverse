package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.os.Build;
import com.applisto.appcloner.classes.secondary.util.ExecHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import java.io.File;
import java.io.FilenameFilter;
import java.lang.reflect.Method;
import java.util.Arrays;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class HideRoot {
    private static final String TAG = HideRoot.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                FilenameFilter filenameFilter = new FilenameFilter() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$HideRoot$DJvMGXUPnvjfLjlvis7SY7Ay718
                    @Override // java.io.FilenameFilter
                    public final boolean accept(File file, String str) {
                        return HideRoot.lambda$install$0(file, str);
                    }
                };
                Class<?> clazz = Class.forName("com.applisto.appcloner.classes.AppClonerNative");
                Method m = clazz.getMethod("registerFilenameFilter", FilenameFilter.class);
                m.invoke(null, filenameFilter);
            }
            new ExecHook() { // from class: com.applisto.appcloner.classes.secondary.HideRoot.1
                @Override // com.applisto.appcloner.classes.secondary.util.ExecHook
                protected String[] handleExec(String[] cmdarray) {
                    for (int n = 0; n < cmdarray.length; n++) {
                        String s = cmdarray[n];
                        if (s != null) {
                            if (s.endsWith("su") || s.endsWith("busybox")) {
                                cmdarray[n] = "?!";
                            } else if (s.equals("getprop") || s.equals("mount")) {
                                cmdarray[n] = "echo";
                            }
                        }
                    }
                    return cmdarray;
                }
            }.install();
            HideOtherApps.install(context, Arrays.asList("com.noshufou.android.su", "com.noshufou.android.su.elite", "eu.chainfire.supersu", "com.koushikdutta.superuser", "com.thirdparty.superuser", "com.yellowes.su", "com.topjohnwu.magisk", "com.koushikdutta.rommanager", "com.koushikdutta.rommanager.license", "com.dimonvideo.luckypatcher", "com.chelpus.lackypatch", "com.ramdroid.appquarantine", "com.ramdroid.appquarantinepro", "com.android.vending.billing.InAppBillingService.COIN", "com.chelpus.luckypatcher", "com.devadvance.rootcloak", "com.devadvance.rootcloakplus", "de.robv.android.xposed.installer", "com.saurik.substrate", "com.zachspong.temprootremovejb", "com.amphoras.hidemyroot", "com.amphoras.hidemyrootadfree", "com.formyhm.hiderootPremium", "com.formyhm.hideroot", "me.twrp.twrpapp"));
            BuildProps.setBuildProp("TAGS", "ro.build.tags", "release-keys");
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$install$0(File dir, String name) {
        if (name.endsWith("/su") || name.endsWith("/.su") || name.endsWith("/busybox") || name.endsWith("/Superuser.apk") || name.endsWith("/99SuperSUDaemon") || name.endsWith("/daemonsu") || name.contains("xposed") || name.contains("Xposed") || name.contains("magisk") || name.contains("TWRP") || name.endsWith("/system/bin/app_process32_orig") || name.endsWith("/system/bin/app_process64_orig") || name.contains("/system/etc/security/cacerts/")) {
            String str = TAG;
            Log.i(str, "accept; rejecting name: " + name);
            return false;
        }
        return true;
    }
}
