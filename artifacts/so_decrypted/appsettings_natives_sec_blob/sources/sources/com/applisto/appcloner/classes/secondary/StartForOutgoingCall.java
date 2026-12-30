package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class StartForOutgoingCall extends CreateDestroyActivityLifecycleListener {
    private static final String PERMISSION = "android.permission.PROCESS_OUTGOING_CALLS";
    private static final String TAG = SneezeToExit.class.getSimpleName();

    public void install(Context context) {
        Log.i(TAG, "install; ");
        init();
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener
    protected void onCreated(Activity activity) {
        if (Build.VERSION.SDK_INT < 23 || activity.checkSelfPermission(PERMISSION) == 0) {
            return;
        }
        activity.requestPermissions(new String[]{PERMISSION}, 0);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener
    protected void onDestroyed(Context context) {
    }
}
