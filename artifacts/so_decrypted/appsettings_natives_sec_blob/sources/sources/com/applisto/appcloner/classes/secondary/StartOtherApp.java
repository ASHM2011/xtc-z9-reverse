package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class StartOtherApp extends OnAppExitListener {
    private static final String TAG = StartOtherApp.class.getSimpleName();
    private boolean mAppStarted;
    private Handler mHandler = new Handler();
    private String mOnExitPackageName;
    private int mOnStartDelaySeconds;
    private boolean mOnStartExitApp;
    private String mOnStartPackageName;

    public void install(String onStartPackageName, int onStartDelaySeconds, boolean onStartExitApp, String onExitPackageName) {
        String str = TAG;
        Log.i(str, "install; onStartPackageName: " + onStartPackageName + ", onStartDelaySeconds: " + onStartDelaySeconds + ", onStartExitApp: " + onStartExitApp + ", onExitPackageName: " + onExitPackageName);
        this.mOnStartPackageName = onStartPackageName;
        this.mOnStartDelaySeconds = onStartDelaySeconds;
        this.mOnStartExitApp = onStartExitApp;
        this.mOnExitPackageName = onExitPackageName;
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener, com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(final Activity activity) {
        final Intent i;
        super.onActivityCreated(activity);
        if (!this.mAppStarted) {
            this.mAppStarted = true;
            if (!TextUtils.isEmpty(this.mOnStartPackageName) && (i = Utils.getLaunchIntent(activity, this.mOnStartPackageName)) != null) {
                i.addFlags(268435456);
                this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$StartOtherApp$Y5DTeCnwriOWgvkA0ChThrhgqgY
                    @Override // java.lang.Runnable
                    public final void run() {
                        StartOtherApp.this.lambda$onActivityCreated$0$StartOtherApp(i, activity);
                    }
                }, this.mOnStartDelaySeconds * 1000);
            }
        }
    }

    public /* synthetic */ void lambda$onActivityCreated$0$StartOtherApp(Intent i, Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityCreated; i: " + i);
        try {
            activity.startActivity(i);
            if (this.mOnStartExitApp) {
                for (Activity a : getActivities()) {
                    String str2 = TAG;
                    Log.i(str2, "onActivityCreated; finishing activity: " + a);
                    a.finish();
                }
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener
    protected void onAppExit(Context context) {
        Intent i;
        this.mHandler.removeCallbacksAndMessages(null);
        this.mAppStarted = false;
        if (!TextUtils.isEmpty(this.mOnExitPackageName) && (i = Utils.getLaunchIntent(context, this.mOnExitPackageName)) != null) {
            i.addFlags(268435456);
            String str = TAG;
            Log.i(str, "onAppExit; i: " + i);
            context.startActivity(i);
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener
    protected int getDelayMillis() {
        return 250;
    }
}
