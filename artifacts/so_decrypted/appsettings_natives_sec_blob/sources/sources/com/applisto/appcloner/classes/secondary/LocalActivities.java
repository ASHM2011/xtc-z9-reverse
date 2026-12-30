package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import android.util.Base64;
import com.applisto.appcloner.classes.secondary.util.ExecStartActivityHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import java.util.Iterator;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class LocalActivities {
    private static final String TAG = LocalActivities.class.getSimpleName();

    public static void install(final Context context, final String originalPackageName) {
        String str = TAG;
        Log.i(str, "install; originalPackageName: " + originalPackageName);
        try {
            final String packageName = context.getPackageName();
            new ExecStartActivityHook() { // from class: com.applisto.appcloner.classes.secondary.LocalActivities.1
                @Override // com.applisto.appcloner.classes.secondary.util.ExecStartActivityHook
                protected boolean onExecStartActivity(ExecStartActivityHook.ExecStartActivityArgs args) {
                    try {
                        Intent intent = args.intent;
                        if (intent != null) {
                            LocalActivities.handleIntent(context, "onExecStartActivity", intent, originalPackageName, packageName, true);
                            return true;
                        }
                        return true;
                    } catch (Exception e) {
                        Log.w(LocalActivities.TAG, e);
                        return true;
                    }
                }
            }.install(context);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void handleIntent(Context context, String name, Intent intent, String originalPackageName, String packageName, boolean isActivity) {
        String intentPackageName = intent.getPackage();
        String str = TAG;
        Log.i(str, "handleIntent; intent: " + intent + ", intentPackageName: " + intentPackageName + ", originalPackageName: " + originalPackageName);
        if (TextUtils.isEmpty(intentPackageName) || TextUtils.equals(originalPackageName, intentPackageName)) {
            boolean doHandle = false;
            if (isActivity) {
                PackageManager packageManager = context.getPackageManager();
                List<ResolveInfo> resolveInfos = packageManager.queryIntentActivities(intent, 65536);
                if (resolveInfos.size() > 1) {
                    Iterator<ResolveInfo> it = resolveInfos.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ResolveInfo resolveInfo = it.next();
                        String str2 = TAG;
                        Log.i(str2, "handleIntent; resolveInfo: " + resolveInfo);
                        if (resolveInfo.activityInfo != null) {
                            if (originalPackageName.equals(resolveInfo.activityInfo.packageName)) {
                                Log.i(TAG, "handleIntent; points to original app");
                                doHandle = true;
                                break;
                            }
                            try {
                                PackageInfo packageInfo = packageManager.getPackageInfo(resolveInfo.activityInfo.packageName, 128);
                                if (packageInfo.applicationInfo.metaData != null) {
                                    String resolvedOriginalPackageName = packageInfo.applicationInfo.metaData.getString("com.applisto.appcloner.originalPackageName");
                                    if (TextUtils.isEmpty(resolvedOriginalPackageName)) {
                                        continue;
                                    } else {
                                        String resolvedOriginalPackageName2 = new String(Base64.decode(resolvedOriginalPackageName, 2));
                                        String str3 = TAG;
                                        Log.i(str3, "handleIntent; resolvedOriginalPackageName: " + resolvedOriginalPackageName2);
                                        if (originalPackageName.equals(resolvedOriginalPackageName2)) {
                                            Log.i(TAG, "handleIntent; points to cloned app");
                                            doHandle = true;
                                            break;
                                        }
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            } catch (Exception e) {
                                Log.w(TAG, e);
                            }
                        }
                    }
                }
            }
            String action = intent.getAction();
            String str4 = TAG;
            Log.i(str4, "handleIntent; doHandle: " + doHandle + ", action: " + action);
            if (doHandle || action == null || (!action.startsWith("android.intent.action.") && !action.startsWith("android.content.action.") && !action.startsWith("android.media.action.") && !action.startsWith("com.huawei.intent.action.") && !action.contains("CHOOSER"))) {
                intent.setPackage(packageName);
                String str5 = TAG;
                Log.i(str5, "handleIntent; " + name + "; set intent package: " + packageName + ", intent: " + intent);
            }
        }
    }
}
