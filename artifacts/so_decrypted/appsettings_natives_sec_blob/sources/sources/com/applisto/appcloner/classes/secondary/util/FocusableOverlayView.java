package com.applisto.appcloner.classes.secondary.util;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class FocusableOverlayView {
    private Application mApplication;
    private boolean mFocusable;
    private boolean mShowing;
    private View mView;
    protected WindowManager mWindowManager;

    public FocusableOverlayView install(View view) {
        this.mView = view;
        this.mApplication = Utils.getApplication();
        this.mWindowManager = (WindowManager) this.mApplication.getSystemService("window");
        this.mApplication.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.applisto.appcloner.classes.secondary.util.FocusableOverlayView.1
            private int mStartedActivityCounter;

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                synchronized (this) {
                    this.mStartedActivityCounter++;
                    if (this.mStartedActivityCounter == 1) {
                        FocusableOverlayView.this.start();
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                synchronized (this) {
                    this.mStartedActivityCounter--;
                    if (this.mStartedActivityCounter == 0) {
                        FocusableOverlayView.this.stop();
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }
        });
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.applisto.appcloner.classes.secondary.util.-$$Lambda$FocusableOverlayView$0D2E1VIFjytZdloNnhvKkMDwWjA
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return FocusableOverlayView.this.lambda$install$0$FocusableOverlayView(view2, motionEvent);
            }
        });
        return this;
    }

    public /* synthetic */ boolean lambda$install$0$FocusableOverlayView(View v, MotionEvent event) {
        if (event.getAction() == 4) {
            if (this.mFocusable) {
                this.mFocusable = false;
                update();
            }
        } else if (!this.mFocusable) {
            this.mFocusable = true;
            update();
        }
        return false;
    }

    public void start() {
        if (!hasOverlayPermission()) {
            startOverlaySettingActivity();
        } else if (!this.mShowing) {
            this.mWindowManager.addView(this.mView, getParams());
            this.mShowing = true;
        }
    }

    public void update() {
        View view = this.mView;
        if (view != null) {
            try {
                this.mWindowManager.updateViewLayout(view, getParams());
            } catch (Exception e) {
            }
        }
    }

    public void stop() {
        View view = this.mView;
        if (view != null) {
            try {
                this.mWindowManager.removeView(view);
            } catch (Exception e) {
            }
            this.mShowing = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public WindowManager.LayoutParams createLayoutParams() {
        WindowManager.LayoutParams params = new WindowManager.LayoutParams();
        params.width = -2;
        params.height = -2;
        return params;
    }

    private WindowManager.LayoutParams getParams() {
        WindowManager.LayoutParams params = createLayoutParams();
        if (isOverlayApiDeprecated()) {
            params.type = 2038;
        } else {
            params.type = 2005;
        }
        params.flags = 262176;
        if (!this.mFocusable) {
            params.flags |= 131080;
        }
        params.format = -3;
        return params;
    }

    private static boolean isOverlayApiDeprecated() {
        return Build.VERSION.SDK_INT >= 26;
    }

    private boolean hasOverlayPermission() {
        return Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(this.mApplication);
    }

    private void startOverlaySettingActivity() {
        if (Build.VERSION.SDK_INT >= 23) {
            Application application = this.mApplication;
            application.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + this.mApplication.getPackageName())).addFlags(268435456));
        }
    }
}
