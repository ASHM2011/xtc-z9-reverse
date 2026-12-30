package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.applisto.appcloner.classes.secondary.util.DisableActivityPauseInstrumentationWrapper;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class MultiWindowNoPause extends ActivityLifecycleListener {
    private static final String TAG = MultiWindowNoPause.class.getSimpleName();

    public void init(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                init();
                new DisableActivityPauseInstrumentationWrapper() { // from class: com.applisto.appcloner.classes.secondary.MultiWindowNoPause.1
                    private long mMultiWindowModeEnteredTimestamp;

                    @Override // com.applisto.appcloner.classes.secondary.util.DisableActivityPauseInstrumentationWrapper
                    protected boolean disableCallActivityOnPause() {
                        return this.mMultiWindowModeEnteredTimestamp != 0 && System.currentTimeMillis() - this.mMultiWindowModeEnteredTimestamp > 500;
                    }

                    private void checkMultiWindowMode(Activity activity) {
                        if (activity.isInMultiWindowMode() || activity.isInPictureInPictureMode()) {
                            if (this.mMultiWindowModeEnteredTimestamp == 0) {
                                this.mMultiWindowModeEnteredTimestamp = System.currentTimeMillis();
                                return;
                            }
                            return;
                        }
                        this.mMultiWindowModeEnteredTimestamp = 0L;
                    }

                    @Override // com.applisto.appcloner.classes.secondary.util.DisableActivityPauseInstrumentationWrapper, com.applisto.appcloner.classes.secondary.util.InstrumentationWrapper, android.app.Instrumentation
                    public void callActivityOnPause(Activity activity) {
                        super.callActivityOnPause(activity);
                        checkMultiWindowMode(activity);
                    }

                    @Override // com.applisto.appcloner.classes.secondary.util.DisableActivityPauseInstrumentationWrapper, com.applisto.appcloner.classes.secondary.util.InstrumentationWrapper, android.app.Instrumentation
                    public void callActivityOnResume(Activity activity) {
                        super.callActivityOnResume(activity);
                        checkMultiWindowMode(activity);
                    }
                };
            }
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }
}
