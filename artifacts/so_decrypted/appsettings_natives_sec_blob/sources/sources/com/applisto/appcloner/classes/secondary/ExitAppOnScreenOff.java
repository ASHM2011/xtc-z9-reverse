package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import java.util.HashSet;
import java.util.Set;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ExitAppOnScreenOff extends ActivityLifecycleListener {
    private static final String TAG = ExitAppOnScreenOff.class.getSimpleName();
    private final Set<Activity> mActivities = new HashSet();
    private final Handler mDelayHandler = new Handler();
    private int mDelaySeconds;

    public void install(int delaySeconds) {
        String str = TAG;
        Log.i(str, "install; delaySeconds: " + delaySeconds);
        this.mDelaySeconds = delaySeconds;
        try {
            Application application = Utils.getApplication();
            if (application != null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                application.registerReceiver(new BroadcastReceiver() { // from class: com.applisto.appcloner.classes.secondary.ExitAppOnScreenOff.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        String str2 = ExitAppOnScreenOff.TAG;
                        Log.i(str2, "onReceive; intent: " + intent);
                        if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                            ExitAppOnScreenOff.this.unscheduleExit();
                        } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                            ExitAppOnScreenOff.this.scheduleExit();
                        }
                    }
                }, intentFilter);
                init();
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleExit() {
        Log.i(TAG, "scheduleExit; ");
        this.mDelayHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$ExitAppOnScreenOff$zCjf_4Gs6PbIOAnObp5geBR0Co0
            @Override // java.lang.Runnable
            public final void run() {
                ExitAppOnScreenOff.this.exit();
            }
        }, this.mDelaySeconds * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unscheduleExit() {
        Log.i(TAG, "unscheduleExit; ");
        this.mDelayHandler.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.applisto.appcloner.classes.secondary.ExitAppOnScreenOff$2] */
    public void exit() {
        Log.i(TAG, "exit; ");
        for (Activity activity : this.mActivities) {
            try {
                activity.finish();
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
        new Thread() { // from class: com.applisto.appcloner.classes.secondary.ExitAppOnScreenOff.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(3000L);
                } catch (InterruptedException e2) {
                }
                System.exit(0);
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(Activity activity) {
        this.mActivities.add(activity);
        unscheduleExit();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityResumed(Activity activity) {
        unscheduleExit();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityStarted(Activity activity) {
        unscheduleExit();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityDestroyed(Activity activity) {
        this.mActivities.remove(activity);
    }
}
