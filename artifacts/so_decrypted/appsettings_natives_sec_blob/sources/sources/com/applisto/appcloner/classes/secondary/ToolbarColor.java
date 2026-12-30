package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ToolbarColor extends ActivityLifecycleListener {
    private static final String TAG = ToolbarColor.class.getSimpleName();
    private int mToolbarColor;

    public void install(int toolbarColor) {
        String str = TAG;
        Log.i(str, "install; toolbarColor: " + toolbarColor);
        this.mToolbarColor = toolbarColor;
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(Activity activity) {
        setColor(activity);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected void onActivityTimer(Activity activity) {
        setColor(activity);
    }

    private void setColor(Activity activity) {
        try {
            setToolbarColor(getRootView(activity));
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private boolean setToolbarColor(View view) {
        if (view != null) {
            String className = view.getClass().getName();
            if ("android.widget.Toolbar".equals(className)) {
                view.setBackgroundColor(InvertColorsDarkMode.maybeInvertColor(this.mToolbarColor));
                return true;
            } else if ("android.support.v7.widget.Toolbar".equals(className) && ((ViewGroup) view).getChildCount() > 0) {
                view.setBackgroundColor(InvertColorsDarkMode.maybeInvertColor(this.mToolbarColor));
                return true;
            } else if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int n = 0; n < viewGroup.getChildCount(); n++) {
                    if (setToolbarColor(viewGroup.getChildAt(n))) {
                        return true;
                    }
                }
                return false;
            } else {
                return false;
            }
        }
        return false;
    }
}
