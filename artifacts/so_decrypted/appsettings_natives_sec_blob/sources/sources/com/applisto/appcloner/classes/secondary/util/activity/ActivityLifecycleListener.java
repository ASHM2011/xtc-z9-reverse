package com.applisto.appcloner.classes.secondary.util.activity;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import java.util.HashSet;
import java.util.Set;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class ActivityLifecycleListener {
    private static final String TAG = ActivityLifecycleListener.class.getSimpleName();
    private Set<Activity> mActivities = new HashSet();
    private Handler mHandler = new Handler();
    private Runnable mRunnable = new Runnable() { // from class: com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!ActivityLifecycleListener.this.mActivities.isEmpty()) {
                    for (Activity activity : ActivityLifecycleListener.this.mActivities) {
                        try {
                            ActivityLifecycleListener.this.onActivityTimer(activity);
                        } catch (Exception e) {
                            Log.w(ActivityLifecycleListener.TAG, e);
                        }
                    }
                    ActivityLifecycleListener.this.mHandler.postDelayed(this, ActivityLifecycleListener.this.getActivityTimerDelayMillis());
                }
            } catch (Exception e2) {
                Log.w(ActivityLifecycleListener.TAG, e2);
            }
        }
    };

    protected int getActivityTimerInitialDelayMillis() {
        return 0;
    }

    protected int getActivityTimerDelayMillis() {
        return 3000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean onInit(Application application) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onActivityCreated(Activity activity) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onActivityStarted(Activity activity) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onActivityResumed(Activity activity) {
    }

    protected void onActivityTimer(Activity activity) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onActivityPaused(Activity activity) {
    }

    protected void onActivityStopped(Activity activity) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onActivityDestroyed(Activity activity) {
    }

    public void init() {
        Application application = Utils.getApplication();
        if (application != null && onInit(application)) {
            application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener.2
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
                    ActivityLifecycleListener.this.onActivityCreated(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                    ActivityLifecycleListener.this.onActivityStarted(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    ActivityLifecycleListener.this.onActivityResumed(activity);
                    ActivityLifecycleListener.this.mActivities.add(activity);
                    ActivityLifecycleListener.this.mHandler.removeCallbacksAndMessages(null);
                    ActivityLifecycleListener.this.mHandler.postDelayed(ActivityLifecycleListener.this.mRunnable, ActivityLifecycleListener.this.getActivityTimerInitialDelayMillis());
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                    ActivityLifecycleListener.this.onActivityPaused(activity);
                    ActivityLifecycleListener.this.mActivities.remove(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                    ActivityLifecycleListener.this.onActivityStopped(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    ActivityLifecycleListener.this.onActivityDestroyed(activity);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public View getRootView(Activity activity) {
        return activity.getWindow().getDecorView().getRootView();
    }
}
