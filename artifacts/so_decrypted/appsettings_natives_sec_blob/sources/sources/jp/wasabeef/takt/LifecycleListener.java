package jp.wasabeef.takt;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class LifecycleListener implements Application.ActivityLifecycleCallbacks {
    private LifecycleCallbackListener listener;
    private int startedActivityCounter = 0;

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public interface LifecycleCallbackListener {
        void onAppBackground();

        void onAppForeground();
    }

    public LifecycleListener(LifecycleCallbackListener listener) {
        this.listener = listener;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        synchronized (this) {
            this.startedActivityCounter++;
            if (this.startedActivityCounter == 1 && this.listener != null) {
                this.listener.onAppForeground();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        synchronized (this) {
            this.startedActivityCounter--;
            if (this.startedActivityCounter == 0 && this.listener != null) {
                this.listener.onAppBackground();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }
}
