package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.applisto.appcloner.classes.secondary.util.ExecStartActivityHook;
import com.applisto.appcloner.classes.secondary.util.Log;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class OpenLinksWith {
    private static final String TAG = OpenLinksWith.class.getSimpleName();

    public static void install(final Context context, String packageName) {
        String str = TAG;
        Log.i(str, "install; packageName: " + packageName);
        if ("SELF".equals(packageName)) {
            packageName = context.getPackageName();
        }
        final String finalPackageName = packageName;
        try {
            new ExecStartActivityHook() { // from class: com.applisto.appcloner.classes.secondary.OpenLinksWith.1
                @Override // com.applisto.appcloner.classes.secondary.util.ExecStartActivityHook
                protected boolean onExecStartActivity(ExecStartActivityHook.ExecStartActivityArgs args) {
                    Uri data;
                    String scheme;
                    try {
                        Intent intent = args.intent;
                        if (intent != null && "android.intent.action.VIEW".equals(intent.getAction()) && (data = intent.getData()) != null && (scheme = data.getScheme()) != null && scheme.startsWith("http") && OpenLinksWith.isApplicationInstalled(context, finalPackageName)) {
                            intent.setPackage(finalPackageName);
                            return true;
                        }
                        return true;
                    } catch (Exception e) {
                        Log.w(OpenLinksWith.TAG, e);
                        return true;
                    }
                }
            }.install(context);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isApplicationInstalled(Context context, String packageName) {
        try {
            PackageManager pm = context.getPackageManager();
            if (pm != null) {
                pm.getPackageInfo(packageName, 128);
                return true;
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }
}
