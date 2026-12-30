package com.applisto.appcloner.classes.secondary.util;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class HomeKeyLocker {
    private static final String TAG = HomeKeyLocker.class.getSimpleName();
    private OverlayDialog mOverlayDialog;

    public void lock(Activity activity) {
        if (this.mOverlayDialog == null) {
            this.mOverlayDialog = new OverlayDialog(activity);
            this.mOverlayDialog.show();
        }
    }

    public void unlock() {
        OverlayDialog overlayDialog = this.mOverlayDialog;
        if (overlayDialog != null) {
            overlayDialog.dismiss();
            this.mOverlayDialog = null;
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    private static class OverlayDialog extends AlertDialog {
        private Activity mActivity;

        OverlayDialog(Activity activity) {
            super(activity, 16973841);
            this.mActivity = activity;
            WindowManager.LayoutParams originalParams = activity.getWindow().getAttributes();
            WindowManager.LayoutParams params = new WindowManager.LayoutParams(originalParams.type, originalParams.flags, originalParams.format);
            params.screenBrightness = originalParams.screenBrightness;
            params.type = Build.VERSION.SDK_INT >= 26 ? 2038 : 2010;
            params.dimAmount = 0.0f;
            params.width = -1;
            params.height = -1;
            params.gravity = 80;
            Window window = getWindow();
            window.setAttributes(params);
            window.requestFeature(1);
            window.setFlags(524320, 16777215);
            window.addFlags(1024);
            setOwnerActivity(activity);
            setCancelable(false);
        }

        @Override // android.app.Dialog, android.view.Window.Callback
        public final boolean dispatchTouchEvent(MotionEvent motionevent) {
            return true;
        }

        @Override // android.app.AlertDialog, android.app.Dialog, android.view.KeyEvent.Callback
        public boolean onKeyDown(int keyCode, KeyEvent event) {
            return keyCode == 24 || keyCode == 25 || super.onKeyDown(keyCode, event);
        }

        @Override // android.app.AlertDialog, android.app.Dialog
        protected final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            try {
                Window window = getWindow();
                int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
                int originalSystemUiVisibility = this.mActivity.getWindow().getDecorView().getSystemUiVisibility();
                if ((originalSystemUiVisibility & 2) != 0) {
                    systemUiVisibility |= 2;
                }
                if ((originalSystemUiVisibility & 1) != 0) {
                    systemUiVisibility |= 1;
                }
                if ((originalSystemUiVisibility & 4096) != 0) {
                    systemUiVisibility |= 4096;
                }
                window.getDecorView().setSystemUiVisibility(systemUiVisibility);
            } catch (Exception e) {
                android.util.Log.w(HomeKeyLocker.TAG, e);
            }
            FrameLayout framelayout = new FrameLayout(getContext());
            framelayout.setBackgroundColor(0);
            setContentView(framelayout);
        }
    }
}
