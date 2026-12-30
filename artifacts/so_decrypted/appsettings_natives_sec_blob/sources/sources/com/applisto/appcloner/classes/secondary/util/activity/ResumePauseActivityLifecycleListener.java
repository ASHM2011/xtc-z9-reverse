package com.applisto.appcloner.classes.secondary.util.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import com.applisto.appcloner.classes.secondary.util.Log;
import java.util.HashSet;
import java.util.Set;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class ResumePauseActivityLifecycleListener extends ActivityLifecycleListener {
    private static final String TAG = ResumePauseActivityLifecycleListener.class.getSimpleName();
    private Set<Activity> mActivities = new HashSet();
    private Handler mHandler = new Handler();
    private boolean mResumed;

    protected abstract void onPaused(Context context);

    protected abstract void onResumed(Activity activity);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityResumed(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityResumed; activity: " + activity);
        if (!this.mResumed && !activity.getClass().getName().startsWith("com.applisto.appcloner.classes.PasswordActivity")) {
            onResumed(activity);
            this.mResumed = true;
        }
        this.mHandler.removeCallbacksAndMessages(null);
        this.mActivities.add(activity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityPaused(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityPaused; activity: " + activity);
        this.mActivities.remove(activity);
        if (this.mActivities.isEmpty()) {
            final Context context = activity.getApplicationContext();
            this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.util.activity.-$$Lambda$ResumePauseActivityLifecycleListener$C74WeNJULtOJihN689NmvGZgipg
                @Override // java.lang.Runnable
                public final void run() {
                    ResumePauseActivityLifecycleListener.this.lambda$onActivityPaused$0$ResumePauseActivityLifecycleListener(context);
                }
            }, 1000L);
        }
    }

    public /* synthetic */ void lambda$onActivityPaused$0$ResumePauseActivityLifecycleListener(Context context) {
        onPaused(context);
        this.mResumed = false;
    }
}
