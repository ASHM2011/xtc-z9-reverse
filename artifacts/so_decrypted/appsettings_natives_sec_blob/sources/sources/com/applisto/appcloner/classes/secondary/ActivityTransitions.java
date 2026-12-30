package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.PersistableBundle;
import com.applisto.appcloner.classes.secondary.util.InstrumentationWrapper;
import com.applisto.appcloner.classes.secondary.util.Log;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ActivityTransitions {
    private static final String TAG = ActivityTransitions.class.getSimpleName();
    private static long sPausedTimestamp;

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        try {
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128);
            Bundle metaData = applicationInfo.metaData;
            final int animEnter = metaData.getInt("com.applisto.appcloner.animEnter");
            final int animEnterReverse = metaData.getInt("com.applisto.appcloner.animEnterReverse");
            final int animExit = metaData.getInt("com.applisto.appcloner.animExit");
            final int animExitReverse = metaData.getInt("com.applisto.appcloner.animExitReverse");
            String str = TAG;
            Log.i(str, "install; animEnter: " + animEnter + ", animEnterReverse: " + animEnterReverse + ", animExit: " + animExit + ", animExitReverse: " + animExitReverse);
            new InstrumentationWrapper() { // from class: com.applisto.appcloner.classes.secondary.ActivityTransitions.1
                @Override // com.applisto.appcloner.classes.secondary.util.InstrumentationWrapper, android.app.Instrumentation
                public void callActivityOnCreate(Activity activity, Bundle icicle) {
                    super.callActivityOnCreate(activity, icicle);
                    try {
                        String str2 = ActivityTransitions.TAG;
                        Log.i(str2, "callActivityOnCreate; activity: " + activity + ", animEnter: " + animEnter + ", animExit: " + animExit);
                        activity.overridePendingTransition(animEnter, animExit);
                    } catch (Exception e) {
                        Log.w(ActivityTransitions.TAG, e);
                    }
                }

                @Override // com.applisto.appcloner.classes.secondary.util.InstrumentationWrapper, android.app.Instrumentation
                public void callActivityOnCreate(Activity activity, Bundle icicle, PersistableBundle persistentState) {
                    super.callActivityOnCreate(activity, icicle, persistentState);
                    try {
                        String str2 = ActivityTransitions.TAG;
                        Log.i(str2, "callActivityOnCreate; activity: " + activity + ", animEnter: " + animEnter + ", animExit: " + animExit);
                        activity.overridePendingTransition(animEnter, animExit);
                    } catch (Exception e) {
                        Log.w(ActivityTransitions.TAG, e);
                    }
                }

                @Override // com.applisto.appcloner.classes.secondary.util.InstrumentationWrapper, android.app.Instrumentation
                public void callActivityOnStart(Activity activity) {
                    super.callActivityOnStart(activity);
                    if (System.currentTimeMillis() - System.currentTimeMillis() < 500) {
                        Log.i(ActivityTransitions.TAG, "callActivityOnStart; ignore due to recent pause");
                        return;
                    }
                    try {
                        String str2 = ActivityTransitions.TAG;
                        Log.i(str2, "callActivityOnStart; activity: " + activity + ", animEnter: " + animEnter + ", animExit: " + animExit);
                        activity.overridePendingTransition(animEnter, animExit);
                    } catch (Exception e) {
                        Log.w(ActivityTransitions.TAG, e);
                    }
                }

                @Override // com.applisto.appcloner.classes.secondary.util.InstrumentationWrapper, android.app.Instrumentation
                public void callActivityOnRestart(Activity activity) {
                    super.callActivityOnRestart(activity);
                    if (System.currentTimeMillis() - System.currentTimeMillis() < 500) {
                        Log.i(ActivityTransitions.TAG, "callActivityOnRestart; ignore due to recent pause");
                        return;
                    }
                    try {
                        String str2 = ActivityTransitions.TAG;
                        Log.i(str2, "callActivityOnRestart; activity: " + activity + ", animEnter: " + animEnter + ", animExit: " + animExit);
                        activity.overridePendingTransition(animExit, animEnter);
                    } catch (Exception e) {
                        Log.w(ActivityTransitions.TAG, e);
                    }
                }

                @Override // com.applisto.appcloner.classes.secondary.util.InstrumentationWrapper, android.app.Instrumentation
                public void callActivityOnPause(Activity activity) {
                    super.callActivityOnPause(activity);
                    try {
                        String str2 = ActivityTransitions.TAG;
                        Log.i(str2, "callActivityOnPause; activity: " + activity + ", animEnterReverse: " + animEnterReverse + ", animExitReverse: " + animExitReverse);
                        activity.overridePendingTransition(animEnterReverse, animExitReverse);
                        long unused = ActivityTransitions.sPausedTimestamp = System.currentTimeMillis();
                    } catch (Exception e) {
                        Log.w(ActivityTransitions.TAG, e);
                    }
                }

                @Override // com.applisto.appcloner.classes.secondary.util.InstrumentationWrapper, android.app.Instrumentation
                public void callActivityOnResume(Activity activity) {
                    super.callActivityOnResume(activity);
                    if (System.currentTimeMillis() - System.currentTimeMillis() < 500) {
                        Log.i(ActivityTransitions.TAG, "callActivityOnResume; ignore due to recent pause");
                        return;
                    }
                    try {
                        String str2 = ActivityTransitions.TAG;
                        Log.i(str2, "callActivityOnResume; activity: " + activity + ", animEnter: " + animEnter + ", animExit: " + animExit);
                        activity.overridePendingTransition(animEnter, animExit);
                    } catch (Exception e) {
                        Log.w(ActivityTransitions.TAG, e);
                    }
                }
            };
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }
}
