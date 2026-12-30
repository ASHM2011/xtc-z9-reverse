package com.applisto.appcloner.classes.secondary.util.activity;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import java.util.HashSet;
import java.util.Set;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class StartStopActivityLifecycleListener extends ActivityLifecycleListener {
    private static final String TAG = StartStopActivityLifecycleListener.class.getSimpleName();
    private Set<Activity> mActivities = new HashSet();
    private Handler mHandler = new Handler();
    private boolean mStarted;

    protected abstract void onStarted(Activity activity);

    protected abstract void onStopped(Context context);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public boolean onInit(final Application application) {
        Utils.addShutdownHook(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.util.activity.-$$Lambda$StartStopActivityLifecycleListener$Db6AQLe8Jb5MqcK_UKf12RLQLPA
            @Override // java.lang.Runnable
            public final void run() {
                StartStopActivityLifecycleListener.this.lambda$onInit$0$StartStopActivityLifecycleListener(application);
            }
        });
        return super.onInit(application);
    }

    public /* synthetic */ void lambda$onInit$0$StartStopActivityLifecycleListener(Application application) {
        if (this.mStarted) {
            this.mStarted = false;
            onStopped(application);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityStarted(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityStarted; activity: " + activity);
        if (!this.mStarted && !activity.getClass().getName().startsWith("com.applisto.appcloner.classes.PasswordActivity")) {
            onStarted(activity);
            this.mStarted = true;
        }
        this.mHandler.removeCallbacksAndMessages(null);
        this.mActivities.add(activity);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected void onActivityStopped(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityStopped; activity: " + activity);
        this.mActivities.remove(activity);
        if (this.mActivities.isEmpty()) {
            final Context context = activity.getApplicationContext();
            this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.util.activity.-$$Lambda$StartStopActivityLifecycleListener$stfjLSCd_l5rQz83Hp6uHvO8zuU
                @Override // java.lang.Runnable
                public final void run() {
                    StartStopActivityLifecycleListener.this.lambda$onActivityStopped$1$StartStopActivityLifecycleListener(context);
                }
            }, 1000L);
        }
    }

    public /* synthetic */ void lambda$onActivityStopped$1$StartStopActivityLifecycleListener(Context context) {
        onStopped(context);
        this.mStarted = false;
    }
}
