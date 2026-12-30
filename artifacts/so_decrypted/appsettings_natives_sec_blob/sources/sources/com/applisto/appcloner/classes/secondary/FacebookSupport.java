package com.applisto.appcloner.classes.secondary;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.applisto.appcloner.classes.secondary.util.ExecStartActivityHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class FacebookSupport {
    private static final String TAG = FacebookSupport.class.getSimpleName();
    private static String sMessengerPackageName;

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        try {
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128);
            Bundle metaData = applicationInfo.metaData;
            sMessengerPackageName = metaData.getString("com.applisto.appcloner.messengerPackageName");
            String str = TAG;
            Log.i(str, "install; sMessengerPackageName: " + sMessengerPackageName);
            new ExecStartActivityHook() { // from class: com.applisto.appcloner.classes.secondary.FacebookSupport.1
                @Override // com.applisto.appcloner.classes.secondary.util.ExecStartActivityHook
                protected boolean onExecStartActivity(ExecStartActivityHook.ExecStartActivityArgs args) {
                    ComponentName component;
                    try {
                        Intent intent = args.intent;
                        if (intent != null && (component = intent.getComponent()) != null) {
                            String className = component.getClassName();
                            if (className.endsWith(".diode.DiodeMessengerActivity")) {
                                Intent i = Utils.getLaunchIntent(args.who, FacebookSupport.sMessengerPackageName);
                                String str2 = FacebookSupport.TAG;
                                Log.i(str2, "startActivityForResultHook; i: " + i);
                                if (i != null) {
                                    args.intent = i;
                                    return true;
                                }
                                return true;
                            }
                            return true;
                        }
                        return true;
                    } catch (Exception e) {
                        Log.w(FacebookSupport.TAG, e);
                        return true;
                    }
                }
            }.install(context);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
