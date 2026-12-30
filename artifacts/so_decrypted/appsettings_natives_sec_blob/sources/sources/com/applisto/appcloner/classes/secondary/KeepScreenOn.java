package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class KeepScreenOn extends ActivityLifecycleListener {
    private static final String TAG = KeepScreenOn.class.getSimpleName();

    public void install() {
        Log.i(TAG, "install; ");
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityCreated; activity: " + activity);
        try {
            activity.getWindow().addFlags(128);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
