package com.applisto.appcloner.classes.secondary.util.activity;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.ShowDialogHook;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class ActivityViewVisitorLifecycleListener extends ActivityLifecycleListener implements ViewTreeObserver.OnGlobalLayoutListener {
    private static final String TAG = ActivityViewVisitorLifecycleListener.class.getSimpleName();
    private static boolean sShowDialogHookInstalled;
    private View mRootView;

    protected abstract boolean processView(View view);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityResumed(Activity activity) {
        super.onActivityResumed(activity);
        this.mRootView = getRootView(activity);
        ViewTreeObserver viewTreeObserver = this.mRootView.getViewTreeObserver();
        viewTreeObserver.removeGlobalOnLayoutListener(this);
        viewTreeObserver.addOnGlobalLayoutListener(this);
        if (!sShowDialogHookInstalled) {
            new ShowDialogHook() { // from class: com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener.1
                @Override // com.applisto.appcloner.classes.secondary.util.ShowDialogHook
                protected Boolean handleShowDialog(Dialog dialog) {
                    ActivityViewVisitorLifecycleListener.this.handleShowDialog(dialog);
                    return null;
                }
            }.install(activity);
            sShowDialogHookInstalled = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleShowDialog(Dialog dialog) {
        try {
            final View rootView = dialog.getWindow().getDecorView().getRootView();
            String str = TAG;
            Log.i(str, "handleShowDialog; rootView: " + rootView);
            rootView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.applisto.appcloner.classes.secondary.util.activity.-$$Lambda$ActivityViewVisitorLifecycleListener$XFIiiJkz88qZnwyDs1tXnt_-EC8
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ActivityViewVisitorLifecycleListener.this.lambda$handleShowDialog$0$ActivityViewVisitorLifecycleListener(rootView);
                }
            });
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    public /* synthetic */ void lambda$handleShowDialog$0$ActivityViewVisitorLifecycleListener(View rootView) {
        try {
            beforeProcessViews();
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
        handleView(rootView);
        try {
            afterProcessViews();
        } catch (Throwable t2) {
            Log.w(TAG, t2);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        try {
            beforeProcessViews();
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
        handleView(this.mRootView);
        try {
            afterProcessViews();
        } catch (Throwable t2) {
            Log.w(TAG, t2);
        }
    }

    private boolean handleView(View v) {
        try {
            if (!processView(v)) {
                return false;
            }
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
        try {
            if (v instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) v;
                for (int n = 0; n < viewGroup.getChildCount(); n++) {
                    if (!handleView(viewGroup.getChildAt(n))) {
                        return false;
                    }
                }
                return true;
            }
            return true;
        } catch (Exception e) {
            Log.w(TAG, e);
            return true;
        }
    }

    protected void beforeProcessViews() {
    }

    protected void afterProcessViews() {
    }
}
