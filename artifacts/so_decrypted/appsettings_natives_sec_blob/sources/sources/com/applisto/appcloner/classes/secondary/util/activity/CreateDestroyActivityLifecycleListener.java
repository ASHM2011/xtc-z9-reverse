package com.applisto.appcloner.classes.secondary.util.activity;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class CreateDestroyActivityLifecycleListener extends ActivityLifecycleListener {
    private static final String TAG = CreateDestroyActivityLifecycleListener.class.getSimpleName();
    private boolean mCreated;
    private Set<Activity> mActivities = new HashSet();
    private Handler mHandler = new Handler();

    protected abstract void onCreated(Activity activity);

    protected abstract void onDestroyed(Context context);

    /* JADX INFO: Access modifiers changed from: protected */
    public Collection<Activity> getActivities() {
        return Collections.unmodifiableSet(this.mActivities);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public boolean onInit(final Application application) {
        Utils.addShutdownHook(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.util.activity.-$$Lambda$CreateDestroyActivityLifecycleListener$9-LiKInUTYHUMWhxHlZkHNQrJ7k
            @Override // java.lang.Runnable
            public final void run() {
                CreateDestroyActivityLifecycleListener.this.lambda$onInit$0$CreateDestroyActivityLifecycleListener(application);
            }
        });
        return super.onInit(application);
    }

    public /* synthetic */ void lambda$onInit$0$CreateDestroyActivityLifecycleListener(Application application) {
        if (this.mCreated) {
            this.mCreated = false;
            onDestroyed(application);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityCreated; activity: " + activity);
        if (!this.mCreated && !activity.getClass().getName().startsWith("com.applisto.appcloner.classes.PasswordActivity")) {
            onCreated(activity);
            this.mCreated = true;
        }
        this.mHandler.removeCallbacksAndMessages(null);
        this.mActivities.add(activity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityDestroyed(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityDestroyed; activity: " + activity);
        this.mActivities.remove(activity);
        if (this.mCreated && this.mActivities.isEmpty()) {
            final Context context = activity.getApplicationContext();
            String className = activity.getClass().getName();
            if ("ch.iAgentur.i20Mio.MainActivity".equals(className) || className.startsWith("com.facebook.messenger.")) {
                this.mCreated = false;
                onDestroyed(context);
                return;
            }
            this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.util.activity.-$$Lambda$CreateDestroyActivityLifecycleListener$QaM-Y8k6HLwbgj3avajNtYZCa2o
                @Override // java.lang.Runnable
                public final void run() {
                    CreateDestroyActivityLifecycleListener.this.lambda$onActivityDestroyed$1$CreateDestroyActivityLifecycleListener(context);
                }
            }, getDelayMillis());
        }
    }

    public /* synthetic */ void lambda$onActivityDestroyed$1$CreateDestroyActivityLifecycleListener(Context context) {
        this.mCreated = false;
        onDestroyed(context);
    }

    protected int getDelayMillis() {
        return 1000;
    }
}
