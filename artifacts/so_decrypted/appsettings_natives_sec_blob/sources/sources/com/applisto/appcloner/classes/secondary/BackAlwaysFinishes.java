package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.view.KeyEvent;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.KeyEventActivityLifecycleListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class BackAlwaysFinishes extends KeyEventActivityLifecycleListener {
    private static final String TAG = BackAlwaysFinishes.class.getSimpleName();
    private long mFinishedTimestamp;

    public void install() {
        Log.i(TAG, "install; ");
        init();
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.KeyEventActivityLifecycleListener
    protected boolean handleKeyEvent(Activity activity, KeyEvent event) {
        if (event.getKeyCode() == 4 && event.getAction() == 1) {
            long now = System.currentTimeMillis();
            if (now - this.mFinishedTimestamp > 1000) {
                Log.i(TAG, "handleKeyEvent; finishing activity...");
                activity.finish();
                this.mFinishedTimestamp = now;
                return false;
            }
            return false;
        }
        return false;
    }
}
