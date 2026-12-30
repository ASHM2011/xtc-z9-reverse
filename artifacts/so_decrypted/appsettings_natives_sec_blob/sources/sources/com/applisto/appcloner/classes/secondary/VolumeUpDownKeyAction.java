package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.applisto.appcloner.classes.secondary.util.Action;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.KeyEventActivityLifecycleListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class VolumeUpDownKeyAction extends KeyEventActivityLifecycleListener {
    private static final String TAG = VolumeUpDownKeyAction.class.getSimpleName();
    private Action mVolumeDownKeyAction;
    private boolean mVolumeDownKeyPressed;
    private Action mVolumeUpDownKeyAction;
    private Action mVolumeUpKeyAction;
    private boolean mVolumeUpKeyPressed;

    public void install(String volumeUpKeyAction, String volumeUpKeyActionParam, String volumeDownKeyAction, String volumeDownKeyActionParam, String volumeUpDownKeyAction, String volumeUpDownKeyActionParam) {
        String str = TAG;
        Log.i(str, "install; volumeUpKeyAction: " + volumeUpKeyAction + ", volumeUpKeyActionParam: " + volumeUpKeyActionParam + ", volumeDownKeyAction: " + volumeDownKeyAction + ", volumeDownKeyActionParam: " + volumeDownKeyActionParam + ", volumeUpDownKeyAction: " + volumeUpDownKeyAction + ", volumeUpDownKeyActionParam: " + volumeUpDownKeyActionParam);
        init();
        if (!TextUtils.isEmpty(volumeUpKeyAction) && !"NONE".equals(volumeUpKeyAction)) {
            this.mVolumeUpKeyAction = new Action(volumeUpKeyAction, volumeUpKeyActionParam);
        }
        if (!TextUtils.isEmpty(volumeDownKeyAction) && !"NONE".equals(volumeDownKeyAction)) {
            this.mVolumeDownKeyAction = new Action(volumeDownKeyAction, volumeDownKeyActionParam);
        }
        if (!TextUtils.isEmpty(volumeUpDownKeyAction) && !"NONE".equals(volumeUpDownKeyAction)) {
            this.mVolumeUpDownKeyAction = new Action(volumeUpDownKeyAction, volumeUpDownKeyActionParam);
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.KeyEventActivityLifecycleListener
    protected boolean handleKeyEvent(Activity activity, KeyEvent event) {
        int keyCode = event.getKeyCode();
        int action = event.getAction();
        Action action2 = this.mVolumeUpKeyAction;
        if (action2 != null && keyCode == 24 && action == 0) {
            action2.performAction(activity);
            return true;
        }
        Action action3 = this.mVolumeDownKeyAction;
        if (action3 != null && keyCode == 25 && action == 0) {
            action3.performAction(activity);
            return true;
        }
        if (this.mVolumeUpDownKeyAction != null) {
            if (keyCode == 24) {
                if (action == 0) {
                    this.mVolumeUpKeyPressed = true;
                } else if (action == 1) {
                    this.mVolumeUpKeyPressed = false;
                }
            } else if (keyCode == 25) {
                if (action == 0) {
                    this.mVolumeDownKeyPressed = true;
                } else if (action == 1) {
                    this.mVolumeDownKeyPressed = false;
                }
            }
            if (this.mVolumeUpKeyPressed && this.mVolumeDownKeyPressed) {
                Log.i(TAG, "handleKeyEvent; volume up / down key");
                this.mVolumeUpDownKeyAction.performAction(activity);
                this.mVolumeUpKeyPressed = false;
                this.mVolumeDownKeyPressed = false;
                return true;
            }
        }
        return false;
    }
}
