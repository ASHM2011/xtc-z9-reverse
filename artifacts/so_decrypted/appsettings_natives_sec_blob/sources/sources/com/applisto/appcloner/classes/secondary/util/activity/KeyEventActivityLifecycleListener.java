package com.applisto.appcloner.classes.secondary.util.activity;

import android.app.Activity;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.Window;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.WindowCallbackWrapper;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class KeyEventActivityLifecycleListener extends ActivityLifecycleListener {
    private static final String TAG = KeyEventActivityLifecycleListener.class.getSimpleName();
    private Handler mHandler = new Handler();

    protected abstract boolean handleKeyEvent(Activity activity, KeyEvent keyEvent);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(final Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityCreated; activity: " + activity);
        this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.util.activity.KeyEventActivityLifecycleListener.1
            @Override // java.lang.Runnable
            public void run() {
                Window window = activity.getWindow();
                Window.Callback originalCallback = window.getCallback();
                WindowCallbackWrapper callback = new WindowCallbackWrapper(originalCallback) { // from class: com.applisto.appcloner.classes.secondary.util.activity.KeyEventActivityLifecycleListener.1.1
                    @Override // com.applisto.appcloner.classes.secondary.util.WindowCallbackWrapper, android.view.Window.Callback
                    public boolean dispatchKeyEvent(KeyEvent event) {
                        String str2 = KeyEventActivityLifecycleListener.TAG;
                        Log.i(str2, "dispatchKeyEvent; event: " + event);
                        if (KeyEventActivityLifecycleListener.this.handleKeyEvent(activity, event)) {
                            return true;
                        }
                        return super.dispatchKeyEvent(event);
                    }
                };
                window.setCallback(callback);
            }
        }, 500L);
    }
}
