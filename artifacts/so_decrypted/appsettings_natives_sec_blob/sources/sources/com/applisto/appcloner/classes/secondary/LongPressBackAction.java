package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.applisto.appcloner.classes.secondary.util.Action;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.KeyEventActivityLifecycleListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class LongPressBackAction extends KeyEventActivityLifecycleListener {
    private static final String TAG = LongPressBackAction.class.getSimpleName();
    private Action mAction;
    private Handler mHandler = new Handler();

    public void install(String longPressBackAction, String longPressBackActionParam) {
        String str = TAG;
        Log.i(str, "install; longPressBackAction: " + longPressBackAction + ", longPressBackActionParam: " + longPressBackActionParam);
        init();
        this.mAction = new Action(longPressBackAction, longPressBackActionParam);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.KeyEventActivityLifecycleListener
    protected boolean handleKeyEvent(final Activity activity, KeyEvent event) {
        if (event.getKeyCode() == 4) {
            this.mHandler.removeCallbacksAndMessages(null);
            if (event.getAction() == 0) {
                if (event.isLongPress()) {
                    Log.i(TAG, "handleKeyEvent; long-press Back");
                    this.mAction.performAction(activity);
                    return true;
                }
                this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$LongPressBackAction$AC5fUNLC3MxcvP8RyqEQjUNiPQU
                    @Override // java.lang.Runnable
                    public final void run() {
                        LongPressBackAction.this.lambda$handleKeyEvent$0$LongPressBackAction(activity);
                    }
                }, ViewConfiguration.getLongPressTimeout());
                return false;
            }
            return false;
        }
        return false;
    }

    public /* synthetic */ void lambda$handleKeyEvent$0$LongPressBackAction(Activity activity) {
        Log.i(TAG, "handleKeyEvent; long-press Back");
        this.mAction.performAction(activity);
    }
}
