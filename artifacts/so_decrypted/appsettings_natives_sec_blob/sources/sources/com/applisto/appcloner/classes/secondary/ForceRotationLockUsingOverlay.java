package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ForceRotationLockUsingOverlay extends StartStopActivityLifecycleListener {
    private static final String TAG = ForceRotationLockUsingOverlay.class.getSimpleName();
    private Context mContext;
    private String mRotationLock;
    private View mView;

    public void init(Context context, String rotationLock) {
        this.mContext = context;
        this.mRotationLock = rotationLock;
        String str = TAG;
        Log.i(str, "init; rotationLock: " + rotationLock);
        try {
            init();
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener
    protected void onStarted(Activity activity) {
        Log.i(TAG, "onStarted; ");
        try {
            show();
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener
    protected void onStopped(Context context) {
        Log.i(TAG, "onStopped; ");
        try {
            hide();
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private synchronized void show() {
        Log.i(TAG, "show; ");
        try {
            if (this.mView == null) {
                if (!Utils.maybeRequestDrawOverlayPermission(this.mContext)) {
                    this.mView = new View(this.mContext);
                    WindowManager.LayoutParams params = new WindowManager.LayoutParams(1, 1, 0, 0, 2003, 552, -3);
                    params.gravity = 51;
                    if ("LANDSCAPE".equals(this.mRotationLock)) {
                        params.screenOrientation = 0;
                    } else if ("PORTRAIT".equals(this.mRotationLock)) {
                        params.screenOrientation = 1;
                    }
                    String str = TAG;
                    Log.i(str, "show; params: " + params);
                    WindowManager windowManager = (WindowManager) this.mContext.getSystemService("window");
                    if (windowManager != null) {
                        windowManager.addView(this.mView, params);
                        Log.i(TAG, "show; shown");
                    }
                } else {
                    Log.i(TAG, "show; requested permission to draw overlays");
                }
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private synchronized void hide() {
        Log.i(TAG, "hide; ");
        if (this.mView != null) {
            try {
                WindowManager windowManager = (WindowManager) this.mContext.getSystemService("window");
                if (windowManager != null) {
                    windowManager.removeViewImmediate(this.mView);
                    Log.i(TAG, "hide; hidden");
                }
            } catch (Exception e) {
                Log.w(TAG, e);
            }
            this.mView = null;
        }
    }
}
