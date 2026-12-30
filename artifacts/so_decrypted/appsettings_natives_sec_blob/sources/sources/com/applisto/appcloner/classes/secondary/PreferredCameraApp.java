package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.content.Intent;
import com.applisto.appcloner.classes.secondary.util.ExecStartActivityHook;
import com.applisto.appcloner.classes.secondary.util.Log;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class PreferredCameraApp {
    private static final String TAG = PreferredCameraApp.class.getSimpleName();

    public static void install(Context context, final String packageName) {
        String str = TAG;
        Log.i(str, "install; packageName: " + packageName);
        try {
            new ExecStartActivityHook() { // from class: com.applisto.appcloner.classes.secondary.PreferredCameraApp.1
                @Override // com.applisto.appcloner.classes.secondary.util.ExecStartActivityHook
                protected boolean onExecStartActivity(ExecStartActivityHook.ExecStartActivityArgs args) {
                    try {
                        Intent intent = args.intent;
                        if (intent != null) {
                            String action = intent.getAction();
                            if ("android.media.action.IMAGE_CAPTURE".equals(action) || "android.media.action.IMAGE_CAPTURE_SECURE".equals(action) || "android.media.action.VIDEO_CAPTURE".equals(action)) {
                                intent.setPackage(packageName);
                                return true;
                            }
                            return true;
                        }
                        return true;
                    } catch (Exception e) {
                        Log.w(PreferredCameraApp.TAG, e);
                        return true;
                    }
                }
            }.install(context);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
