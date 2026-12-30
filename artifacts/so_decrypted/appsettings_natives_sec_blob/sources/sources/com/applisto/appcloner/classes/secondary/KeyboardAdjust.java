package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class KeyboardAdjust extends ActivityLifecycleListener {
    private static final String TAG = KeyboardAdjust.class.getSimpleName();
    private int mSoftInputMode;

    public void install(String keyboardMode) {
        String str = TAG;
        Log.i(str, "install; keyboardMode: " + keyboardMode);
        if ("ADJUST_RESIZE".equals(keyboardMode)) {
            this.mSoftInputMode = 16;
        } else if ("ADJUST_PAN".equals(keyboardMode)) {
            this.mSoftInputMode = 32;
        } else if ("ADJUST_NOTHING".equals(keyboardMode)) {
            this.mSoftInputMode = 48;
        }
        init();
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected int getActivityTimerDelayMillis() {
        return 1000;
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected void onActivityTimer(Activity activity) {
        setSoftInputMode(activity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(Activity activity) {
        setSoftInputMode(activity);
    }

    private void setSoftInputMode(Activity activity) {
        String str = TAG;
        Log.i(str, "setSoftInputMode; mSoftInputMode: " + this.mSoftInputMode);
        try {
            activity.getWindow().setSoftInputMode(this.mSoftInputMode);
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }
}
