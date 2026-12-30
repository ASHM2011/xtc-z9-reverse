package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ExecuteTaskerTasks extends CreateDestroyActivityLifecycleListener {
    private static final String TAG = ExecuteTaskerTasks.class.getSimpleName();
    private String mTaskerStartTaskName;
    private String mTaskerStopTaskName;

    public void init(Context context, String taskerStartTaskName, String taskerStopTaskName) {
        String str = TAG;
        Log.i(str, "init; mTaskerStartTaskName: " + this.mTaskerStartTaskName + ", mTaskerStopTaskName: " + this.mTaskerStopTaskName);
        this.mTaskerStartTaskName = taskerStartTaskName;
        this.mTaskerStopTaskName = taskerStopTaskName;
        init();
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener
    protected void onCreated(Activity activity) {
        Log.i(TAG, "onStarted; ");
        try {
            Utils.sendTaskerBroadcast(activity, this.mTaskerStartTaskName);
        } catch (Throwable t) {
            Log.w(TAG, t);
            Toast.makeText(activity, "Failed to execute Tasker task.", 1).show();
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener
    protected void onDestroyed(Context context) {
        Log.i(TAG, "onStopped; ");
        try {
            Utils.sendTaskerBroadcast(context, this.mTaskerStopTaskName);
        } catch (Throwable t) {
            Log.w(TAG, t);
            Toast.makeText(context, "Failed to execute Tasker task.", 1).show();
        }
    }
}
