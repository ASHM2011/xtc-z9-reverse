package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.view.View;
import android.view.WindowManager;
import com.applisto.appcloner.classes.secondary.util.FloatingActivityView;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import java.util.HashMap;
import java.util.Map;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class PalmRejection extends ActivityLifecycleListener {
    private static final String TAG = PalmRejection.class.getSimpleName();
    private int mWidthPercentage;
    private Handler mHandler = new Handler();
    private Map<Activity, PalmRejectionViews> mViews = new HashMap();
    private Map<Activity, FloatingActivityView> mFloatingActivityViews = new HashMap();

    public void install(Context context, int widthPercentage) {
        String str = TAG;
        Log.i(str, "install; widthPercentage: " + widthPercentage);
        this.mWidthPercentage = widthPercentage;
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityStarted(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityStarted; activity: " + activity);
        PalmRejectionViews palmRejectionViews = new PalmRejectionViews(activity);
        palmRejectionViews.show(this.mWidthPercentage);
        this.mViews.put(activity, palmRejectionViews);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected void onActivityStopped(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityStopped; activity: " + activity);
        try {
            activity.getWindowManager();
            PalmRejectionViews palmRejectionViews = this.mViews.remove(activity);
            if (palmRejectionViews != null) {
                palmRejectionViews.hide();
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class PalmRejectionViews {
        private final Activity mActivity;
        private View mLeftView;
        private View mRightView;

        PalmRejectionViews(Activity activity) {
            this.mActivity = activity;
        }

        public void show(int widthPercentage) {
            try {
                this.mLeftView = new View(this.mActivity);
                this.mRightView = new View(this.mActivity);
                WindowManager windowManager = this.mActivity.getWindowManager();
                Point displaySize = new Point();
                windowManager.getDefaultDisplay().getSize(displaySize);
                boolean vertical = displaySize.x < displaySize.y;
                int size = ((vertical ? displaySize.x : displaySize.y) * widthPercentage) / 100;
                windowManager.addView(this.mLeftView, getParams(true, vertical, size));
                windowManager.addView(this.mRightView, getParams(false, vertical, size));
            } catch (Exception e) {
                Log.w(PalmRejection.TAG, e);
            }
        }

        public void update(int widthPercentage) {
            try {
                WindowManager windowManager = this.mActivity.getWindowManager();
                Point displaySize = new Point();
                windowManager.getDefaultDisplay().getSize(displaySize);
                boolean vertical = displaySize.x < displaySize.y;
                int size = ((vertical ? displaySize.x : displaySize.y) * widthPercentage) / 100;
                windowManager.updateViewLayout(this.mLeftView, getParams(true, vertical, size));
                windowManager.updateViewLayout(this.mRightView, getParams(false, vertical, size));
            } catch (Exception e) {
                Log.w(PalmRejection.TAG, e);
            }
        }

        private WindowManager.LayoutParams getParams(boolean left, boolean vertical, int size) {
            WindowManager.LayoutParams params = new WindowManager.LayoutParams(vertical ? size : -1, vertical ? -1 : left ? 0 : size, 0, 0, 4, 40, -3);
            params.gravity = vertical ? left ? 3 : 5 : left ? 48 : 80;
            return params;
        }

        public void hide() {
            try {
                WindowManager windowManager = this.mActivity.getWindowManager();
                windowManager.removeViewImmediate(this.mLeftView);
                windowManager.removeViewImmediate(this.mRightView);
            } catch (Exception e) {
                Log.w(PalmRejection.TAG, e);
            }
        }
    }
}
