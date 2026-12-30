package com.applisto.appcloner.classes.secondary.util;

import android.app.Activity;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Set;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisableActivityPauseInstrumentationWrapper extends InstrumentationWrapper {
    private static final String TAG = DisableActivityPauseInstrumentationWrapper.class.getSimpleName();
    private static Field sResumedField;
    private Set<Activity> mActivitiesSkipNextOnResume = new HashSet();

    static {
        try {
            sResumedField = Activity.class.getDeclaredField("mResumed");
            sResumedField.setAccessible(true);
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    protected boolean disableCallActivityOnPause() {
        return true;
    }

    @Override // com.applisto.appcloner.classes.secondary.util.InstrumentationWrapper, android.app.Instrumentation
    public void callActivityOnPause(Activity activity) {
        String str = TAG;
        Log.i(str, "callActivityOnPause; activity: " + activity);
        if (disableCallActivityOnPause()) {
            Log.i(TAG, "callActivityOnPause; skipping callActivityOnPause");
            this.mActivitiesSkipNextOnResume.add(activity);
            try {
                Field f = Activity.class.getDeclaredField("mCalled");
                f.setAccessible(true);
                f.set(activity, true);
                sResumedField.set(activity, false);
                return;
            } catch (Throwable t) {
                Log.w(TAG, t);
                return;
            }
        }
        super.callActivityOnPause(activity);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.InstrumentationWrapper, android.app.Instrumentation
    public void callActivityOnResume(Activity activity) {
        String str = TAG;
        Log.i(str, "callActivityOnResume; activity: " + activity + ", mActivitiesSkipNextOnResume: " + this.mActivitiesSkipNextOnResume);
        if (this.mActivitiesSkipNextOnResume.remove(activity)) {
            Log.i(TAG, "callActivityOnPause; skipping callActivityOnResume");
            try {
                Field f = Activity.class.getDeclaredField("mCalled");
                f.setAccessible(true);
                f.set(activity, true);
                sResumedField.set(activity, true);
                return;
            } catch (Throwable t) {
                Log.w(TAG, t);
                return;
            }
        }
        super.callActivityOnResume(activity);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.InstrumentationWrapper, android.app.Instrumentation
    public void callActivityOnStop(Activity activity) {
        String str = TAG;
        Log.i(str, "callActivityOnStop; activity: " + activity + ", mActivitiesSkipNextOnResume: " + this.mActivitiesSkipNextOnResume);
        if (this.mActivitiesSkipNextOnResume.remove(activity)) {
            Log.i(TAG, "callActivityOnStop; activity is being stopped, invoking callActivityOnPause before");
            try {
                super.callActivityOnPause(activity);
            } catch (Throwable t) {
                Log.w(TAG, t);
            }
        }
        super.callActivityOnStop(activity);
    }
}
