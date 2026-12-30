package com.applisto.appcloner.classes.secondary.floating;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.OverlayUtils;
import com.applisto.appcloner.classes.secondary.util.Utils;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class FloatingWindowManager {
    private static final String ACTION_RESTORE_FLOATING_APP = "com.applisto.appcloner.action.RESTORE_FLOATING_APP";
    private static final int NOTIFICATION_ID = 987213476;
    private static final String PREF_KEY_PREFIX_APP_CLONER_CURRENT_WINDOW = "app_cloner_current_window_";
    private static final String PREF_KEY_PREFIX_APP_CLONER_ORIGINAL_WINDOW = "app_cloner_original_window_";
    private static final String PREF_KEY_PREFIX_MINIMIZED_POINT = "app_cloner_minimized_point_";
    private static final String TAG = FloatingWindowManager.class.getSimpleName();
    private static boolean mRestoreNotificationShowing;
    private static boolean sAdjustWidthWhileResizingVertically;
    private View mBottomView;
    private Context mContext;
    private float mDensityDpiScale;
    private boolean mFloatingVisible;
    private Integer mHeaderColor;
    private int mLastPausedActivityHashCode;
    private View mLeftView;
    private Point mMinimizedPoint;
    private View mMinimizedView;
    private boolean mNotchMargin;
    private View mOverlayView;
    private SharedPreferences mPreferences;
    private View mRightView;
    private Point mScreenSize;
    private int mStatusBarHeight;
    Properties mStringsProperties;
    private View mTopView;
    private WindowManager mWindowManager;
    private Handler mHandler = new Handler();
    private WindowManager.LayoutParams mOverlayParams = createOverlayWindowLayoutParams();
    private WindowManager.LayoutParams mLeftParams = createWindowLayoutParams();
    private WindowManager.LayoutParams mTopParams = createWindowLayoutParams();
    private WindowManager.LayoutParams mRightParams = createWindowLayoutParams();
    private WindowManager.LayoutParams mBottomParams = createWindowLayoutParams();
    private WindowManager.LayoutParams mMinimizedParams = createMinimizedWindowLayoutParams();
    private LinkedHashSet<Activity> mCreatedActivities = new LinkedHashSet<>();
    private LinkedHashSet<Activity> mStartedActivities = new LinkedHashSet<>();
    private LinkedHashSet<Activity> mResumedActivities = new LinkedHashSet<>();
    private final Runnable mHideShowRunnable = new Runnable() { // from class: com.applisto.appcloner.classes.secondary.floating.-$$Lambda$FloatingWindowManager$G0rEfSqXYB02VyxCgZnofS3iGaY
        @Override // java.lang.Runnable
        public final void run() {
            FloatingWindowManager.this.lambda$new$0$FloatingWindowManager();
        }
    };
    private final Runnable mShowMinimizedRunnable = new Runnable() { // from class: com.applisto.appcloner.classes.secondary.floating.-$$Lambda$FloatingWindowManager$_ZytfQoTdW6YktU47t5ptnLFlCE
        @Override // java.lang.Runnable
        public final void run() {
            FloatingWindowManager.this.lambda$new$1$FloatingWindowManager();
        }
    };
    private final Runnable mRestoreUsingIntentRunnable = new Runnable() { // from class: com.applisto.appcloner.classes.secondary.floating.-$$Lambda$FloatingWindowManager$krtAlLF7qVIBVsR_ABpJlORGwuc
        @Override // java.lang.Runnable
        public final void run() {
            FloatingWindowManager.this.lambda$new$2$FloatingWindowManager();
        }
    };
    private Rect mRect = loadRect(PREF_KEY_PREFIX_APP_CLONER_CURRENT_WINDOW);
    private int mMinimizedSize = dp2px(80.0f);
    int mMinimizedPadding = dp2px(8.0f);
    private int mHeaderHeight = dp2px(40.0f);
    private int mResizeTouchMargin = dp2px(32.0f);
    private int mMinWidth = dp2px(160.0f);
    private int mMinHeight = dp2px(120.0f);

    public /* synthetic */ void lambda$new$0$FloatingWindowManager() {
        Log.i(TAG, "mHideShowRunnable.run; ");
        try {
            hideMinimized();
            hideFloating();
            if (!showFloating()) {
                maybeRetryScheduleHideShow();
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    public /* synthetic */ void lambda$new$1$FloatingWindowManager() {
        try {
            maybeShowMinimized();
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    public /* synthetic */ void lambda$new$2$FloatingWindowManager() {
        try {
            onRestoreUsingIntent();
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    public FloatingWindowManager(Context context, Integer headerColor, float densityDpiScale, boolean notchMargin, Properties stringsProperties) {
        this.mContext = context;
        this.mHeaderColor = headerColor;
        this.mDensityDpiScale = densityDpiScale;
        this.mNotchMargin = notchMargin;
        this.mPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        this.mStringsProperties = stringsProperties;
        String str = TAG;
        Log.i(str, "FloatingWindowManager; sAdjustWidthWhileResizingVertically: " + sAdjustWidthWhileResizingVertically);
        context.registerReceiver(new BroadcastReceiver() { // from class: com.applisto.appcloner.classes.secondary.floating.FloatingWindowManager.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                FloatingWindowManager.this.restore();
            }
        }, new IntentFilter(ACTION_RESTORE_FLOATING_APP));
    }

    public Context getContext() {
        return this.mContext;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getHeaderHeight() {
        return this.mHeaderHeight;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Integer getHeaderColor() {
        return this.mHeaderColor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getResizeTouchMargin() {
        return this.mResizeTouchMargin;
    }

    private boolean showFloating() {
        String str = TAG;
        Log.i(str, "showFloating; mFloatingVisible: " + this.mFloatingVisible);
        try {
            if (!this.mFloatingVisible) {
                Rect bounds = getBounds();
                if (bounds != null && !this.mRect.intersect(bounds)) {
                    Log.i(TAG, "showFloating; fixing no intersection");
                    try {
                        this.mRect = getDefaultRect();
                    } catch (Exception e) {
                        Log.w(TAG, e);
                    }
                }
                this.mOverlayView = createOverlayView();
                updateOverlayParams();
                this.mOverlayParams.token = null;
                this.mWindowManager.addView(this.mOverlayView, this.mOverlayParams);
                this.mLeftView = createLeftView();
                updateLeftParams();
                this.mLeftParams.token = null;
                this.mWindowManager.addView(this.mLeftView, this.mLeftParams);
                this.mTopView = createTopView();
                updateTopParams();
                this.mTopParams.token = null;
                this.mWindowManager.addView(this.mTopView, this.mTopParams);
                this.mRightView = createRightView();
                updateRightParams();
                this.mRightParams.token = null;
                this.mWindowManager.addView(this.mRightView, this.mRightParams);
                this.mBottomView = createBottomView();
                updateBottomParams();
                this.mBottomParams.token = null;
                this.mWindowManager.addView(this.mBottomView, this.mBottomParams);
                this.mFloatingVisible = true;
                Log.i(TAG, "showFloating; shown");
            }
            return true;
        } catch (Exception e2) {
            Log.w(TAG, e2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void hideFloating() {
        String str = TAG;
        Log.i(str, "hideFloating; mFloatingVisible: " + this.mFloatingVisible);
        try {
            if (this.mFloatingVisible) {
                removeView(this.mOverlayView);
                this.mOverlayView = null;
                removeView(this.mLeftView);
                this.mLeftView = null;
                removeView(this.mTopView);
                this.mTopView = null;
                removeView(this.mRightView);
                this.mRightView = null;
                removeView(this.mBottomView);
                this.mBottomView = null;
                this.mFloatingVisible = false;
                Log.i(TAG, "hideFloating; hidden");
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void removeView(View view) {
        if (view != null) {
            try {
                this.mWindowManager.removeViewImmediate(view);
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onActivityCreated(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityCreated; activity: " + activity);
        if (activity.getClass().getName().startsWith("org.chromium.chrome.browser")) {
            sAdjustWidthWhileResizingVertically = true;
        }
        this.mCreatedActivities.add(activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onActivityStarted(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityStarted; activity: " + activity);
        this.mStartedActivities.add(activity);
        scheduleHideShow(activity, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onActivityResumed(Activity activity) {
        View view;
        String str = TAG;
        Log.i(str, "onActivityResumed; activity: " + activity + ", mResumedActivities: " + this.mResumedActivities);
        this.mHandler.removeCallbacks(this.mRestoreUsingIntentRunnable);
        boolean wasEmpty = this.mResumedActivities.isEmpty();
        this.mResumedActivities.add(activity);
        if (wasEmpty && (view = this.mOverlayView) != null) {
            view.invalidate();
        }
        int i = this.mLastPausedActivityHashCode;
        if (i != 0 && i != System.identityHashCode(activity)) {
            Log.i(TAG, "onActivityResumed; scheduleHideShow...");
            scheduleHideShow(activity, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onActivityPaused(Activity activity) {
        View view;
        String str = TAG;
        Log.i(str, "onActivityPaused; activity: " + activity + ", mResumedActivities: " + this.mResumedActivities);
        this.mResumedActivities.remove(activity);
        if (this.mResumedActivities.isEmpty() && (view = this.mOverlayView) != null) {
            view.invalidate();
        }
        this.mLastPausedActivityHashCode = System.identityHashCode(activity);
    }

    private void scheduleHideShow(Activity activity, boolean topActivity) {
        String str = TAG;
        Log.i(str, "scheduleHideShow; activity: " + activity + ", topActivity: " + topActivity);
        this.mWindowManager = activity.getWindowManager();
        try {
            updateActivity(activity, topActivity);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
        this.mHandler.removeCallbacks(this.mHideShowRunnable);
        this.mHandler.postDelayed(this.mHideShowRunnable, 50L);
    }

    private void maybeRetryScheduleHideShow() {
        Log.i(TAG, "maybeRetryScheduleHideShow; ");
        WindowManager windowManager = null;
        try {
            Iterator<Activity> it = this.mStartedActivities.iterator();
            while (it.hasNext()) {
                Activity activity = it.next();
                if (!it.hasNext()) {
                    windowManager = activity.getWindowManager();
                }
            }
            if (windowManager != null && windowManager != this.mWindowManager) {
                String str = TAG;
                Log.i(str, "maybeRetryScheduleHideShow; mWindowManager: " + this.mWindowManager + ", windowManager: " + windowManager);
                this.mWindowManager = windowManager;
            }
            this.mHandler.postDelayed(this.mHideShowRunnable, 100L);
        } catch (Exception e1) {
            Log.w(TAG, e1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onActivityStopped(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityStopped; activity: " + activity);
        this.mStartedActivities.remove(activity);
        Iterator<Activity> it = this.mStartedActivities.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Activity activityBelow = it.next();
            if (!it.hasNext()) {
                String str2 = TAG;
                Log.i(str2, "onActivityStopped; activityBelow: " + activityBelow);
                String str3 = TAG;
                Log.i(str3, "onActivityStopped; mWindowManager: " + this.mWindowManager);
                String str4 = TAG;
                Log.i(str4, "onActivityStopped; activityBelow.getWindowManager(): " + activityBelow.getWindowManager());
                if (this.mWindowManager != activityBelow.getWindowManager()) {
                    Log.i(TAG, "onActivityStopped; calling scheduleHideShow from onActivityStopped");
                    scheduleHideShow(activityBelow, false);
                }
            }
        }
        scheduleMaybeShowMinimized();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onActivityDestroyed(Activity activity) {
        this.mCreatedActivities.remove(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateActivities() {
        Iterator<Activity> it = this.mCreatedActivities.iterator();
        while (it.hasNext()) {
            Activity activity = it.next();
            updateActivity(activity, !it.hasNext());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void updateActivity(Activity activity, boolean topActivity) {
        String str = TAG;
        Log.i(str, "updateActivity; activity: " + activity + ", topActivity: " + topActivity);
        try {
            Window window = activity.getWindow();
            View view = window.getDecorView();
            WindowManager.LayoutParams params = (WindowManager.LayoutParams) view.getLayoutParams();
            setActivityWindowParams(params, topActivity);
            this.mWindowManager.updateViewLayout(view, params);
        } catch (NullPointerException e) {
        } catch (Exception e2) {
            Log.w(TAG, e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setActivityWindowParams(WindowManager.LayoutParams params, boolean topActivity) {
        params.gravity = 51;
        params.x = topActivity ? this.mRect.left : 30000;
        params.y = this.mRect.top;
        params.width = this.mRect.width();
        params.height = this.mRect.height();
        params.flags |= 512;
        params.flags |= 32;
        params.flags |= 1024;
        if (Build.VERSION.SDK_INT >= 28) {
            params.layoutInDisplayCutoutMode = 1;
        }
        OverlayUtils.disableAnimations(params);
    }

    private void hideActivity(Activity activity) {
        try {
            Window window = activity.getWindow();
            View view = window.getDecorView();
            WindowManager.LayoutParams params = (WindowManager.LayoutParams) view.getLayoutParams();
            if (params != null) {
                params.x = 30000;
                params.y = 30000;
                activity.getWindowManager().updateViewLayout(view, params);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private View createOverlayView() {
        return new OverlayView(this.mContext, this) { // from class: com.applisto.appcloner.classes.secondary.floating.FloatingWindowManager.2
            @Override // android.view.View
            protected void onConfigurationChanged(Configuration newConfig) {
                super.onConfigurationChanged(newConfig);
                FloatingWindowManager.this.updateOverlayView();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateOverlayView() {
        try {
            updateOverlayParams();
            this.mWindowManager.updateViewLayout(this.mOverlayView, this.mOverlayParams);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void updateOverlayParams() {
        updateScreenSize();
        updateWindowLayoutParams(this.mOverlayParams, 0, 0, -1, -1);
    }

    private View createLeftView() {
        return new TouchViewLeft(this.mContext, this) { // from class: com.applisto.appcloner.classes.secondary.floating.FloatingWindowManager.3
            @Override // android.view.View
            protected void onConfigurationChanged(Configuration newConfig) {
                super.onConfigurationChanged(newConfig);
                FloatingWindowManager.this.updateLeftView();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateLeftView() {
        try {
            updateScreenSize();
            updateLeftParams();
            this.mWindowManager.updateViewLayout(this.mLeftView, this.mLeftParams);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void updateLeftParams() {
        updateWindowLayoutParams(this.mLeftParams, this.mRect.left - this.mResizeTouchMargin, this.mRect.top, this.mResizeTouchMargin, this.mRect.height());
    }

    private View createTopView() {
        return new TouchViewTop(this.mContext, this) { // from class: com.applisto.appcloner.classes.secondary.floating.FloatingWindowManager.4
            @Override // android.view.View
            protected void onConfigurationChanged(Configuration newConfig) {
                super.onConfigurationChanged(newConfig);
                FloatingWindowManager.this.updateTopView();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTopView() {
        try {
            updateScreenSize();
            updateTopParams();
            this.mWindowManager.updateViewLayout(this.mTopView, this.mTopParams);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void updateTopParams() {
        WindowManager.LayoutParams layoutParams = this.mTopParams;
        int i = this.mRect.left;
        int i2 = this.mRect.top;
        int i3 = this.mResizeTouchMargin;
        int i4 = (i2 - i3) - i3;
        int width = this.mRect.width();
        int i5 = this.mResizeTouchMargin;
        updateWindowLayoutParams(layoutParams, i, i4, width, i5 + i5);
    }

    private View createRightView() {
        return new TouchViewRight(this.mContext, this) { // from class: com.applisto.appcloner.classes.secondary.floating.FloatingWindowManager.5
            @Override // android.view.View
            protected void onConfigurationChanged(Configuration newConfig) {
                super.onConfigurationChanged(newConfig);
                FloatingWindowManager.this.updateRightView();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRightView() {
        try {
            updateScreenSize();
            updateRightParams();
            this.mWindowManager.updateViewLayout(this.mRightView, this.mRightParams);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void updateRightParams() {
        updateWindowLayoutParams(this.mRightParams, this.mRect.right, this.mRect.top, this.mResizeTouchMargin, this.mRect.height());
    }

    private View createBottomView() {
        return new TouchViewBottom(this.mContext, this) { // from class: com.applisto.appcloner.classes.secondary.floating.FloatingWindowManager.6
            @Override // android.view.View
            protected void onConfigurationChanged(Configuration newConfig) {
                super.onConfigurationChanged(newConfig);
                FloatingWindowManager.this.updateBottomView();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBottomView() {
        try {
            updateScreenSize();
            updateBottomParams();
            this.mWindowManager.updateViewLayout(this.mBottomView, this.mBottomParams);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void updateBottomParams() {
        updateWindowLayoutParams(this.mBottomParams, this.mRect.left, this.mRect.bottom, this.mRect.width(), this.mResizeTouchMargin);
    }

    private View createMinimizedView() {
        return new TouchViewMinimized(this.mContext, this) { // from class: com.applisto.appcloner.classes.secondary.floating.FloatingWindowManager.7
            @Override // android.view.View
            protected void onConfigurationChanged(Configuration newConfig) {
                super.onConfigurationChanged(newConfig);
                FloatingWindowManager.this.updateMinimizedView();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMinimizedView() {
        try {
            updateScreenSize();
            updateMinimizedParams();
            this.mWindowManager.updateViewLayout(this.mMinimizedView, this.mMinimizedParams);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void updateMinimizedParams() {
        int padding = this.mMinimizedSize / 30;
        if (this.mMinimizedPoint.x < padding) {
            this.mMinimizedPoint.x = padding;
        }
        if (this.mMinimizedPoint.x > (this.mScreenSize.x - this.mMinimizedSize) - padding) {
            this.mMinimizedPoint.x = (this.mScreenSize.x - this.mMinimizedSize) - padding;
        }
        int i = this.mMinimizedPoint.y;
        int i2 = this.mStatusBarHeight;
        if (i < padding - i2) {
            this.mMinimizedPoint.y = padding - i2;
        }
        if (this.mMinimizedPoint.y > (this.mScreenSize.y - this.mMinimizedSize) + this.mStatusBarHeight) {
            this.mMinimizedPoint.y = (this.mScreenSize.y - this.mMinimizedSize) + this.mStatusBarHeight;
        }
        WindowManager.LayoutParams layoutParams = this.mMinimizedParams;
        int i3 = this.mMinimizedPoint.x;
        int i4 = this.mMinimizedPoint.y;
        int i5 = this.mMinimizedSize;
        updateWindowLayoutParams(layoutParams, i3, i4, i5, i5);
    }

    private void updateWindowLayoutParams(WindowManager.LayoutParams params, int x, int y, int w, int h) {
        params.x = x;
        params.y = y - this.mStatusBarHeight;
        params.width = w;
        params.height = h;
    }

    private WindowManager.LayoutParams createOverlayWindowLayoutParams() {
        WindowManager.LayoutParams params = new WindowManager.LayoutParams(0, 0, -1, -1, 1, 536, -3);
        params.gravity = 51;
        OverlayUtils.disableAnimations(params);
        return params;
    }

    private WindowManager.LayoutParams createWindowLayoutParams() {
        WindowManager.LayoutParams params = new WindowManager.LayoutParams(0, 0, 0, 0, 1, 552, -3);
        params.gravity = 51;
        OverlayUtils.disableAnimations(params);
        return params;
    }

    private WindowManager.LayoutParams createMinimizedWindowLayoutParams() {
        WindowManager.LayoutParams params = new WindowManager.LayoutParams(0, 0, 0, 0, 2003, 552, -3);
        params.gravity = 51;
        OverlayUtils.disableAnimations(params);
        return params;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Rect getRect() {
        return this.mRect;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setRect(Rect rect) {
        setRect(rect, false);
    }

    Rect getDefaultRect() {
        return getDefaultRect(this.mWindowManager.getDefaultDisplay());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Rect getDefaultRect(Display display) {
        Point realScreenSize = Utils.getRealScreenSize(display);
        int width = Math.round(realScreenSize.x * 0.6f);
        int height = Math.round(realScreenSize.y * 0.6f);
        int x = Math.round((realScreenSize.x - width) / 2);
        int y = Math.round((realScreenSize.y - height) / 2);
        return new Rect(x, y, x + width, y + height);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setRect(Rect rect, boolean moving) {
        int dy;
        Rect bounds = getBounds();
        if (bounds != null && (dy = bounds.top - rect.top) > 0) {
            rect.top += dy;
            rect.bottom += dy;
        }
        int dw = rect.width() - this.mMinWidth;
        if (dw < 0) {
            rect.right -= dw;
        }
        int dh = rect.height() - this.mMinHeight;
        if (dh < 0) {
            rect.bottom -= dh;
        }
        this.mRect = rect;
        this.mHandler.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.floating.-$$Lambda$FloatingWindowManager$4v6LbPeZHCGxomx3KJwlLyZ5h4w
            @Override // java.lang.Runnable
            public final void run() {
                FloatingWindowManager.this.updateActivities();
            }
        });
        View view = this.mOverlayView;
        if (view != null) {
            view.invalidate();
        }
        if (!moving) {
            updateLeftView();
            updateTopView();
            updateRightView();
            updateBottomView();
            saveRect(PREF_KEY_PREFIX_APP_CLONER_CURRENT_WINDOW, rect);
            if (mRestoreNotificationShowing) {
                try {
                    NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService("notification");
                    if (notificationManager != null) {
                        notificationManager.cancel(NOTIFICATION_ID);
                    }
                } catch (Exception e) {
                    Log.w(TAG, e);
                }
                mRestoreNotificationShowing = false;
            }
        }
    }

    private Rect getBounds() {
        if (this.mScreenSize == null) {
            return null;
        }
        int topPadding = this.mHeaderHeight;
        if (this.mNotchMargin) {
            topPadding *= 2;
        }
        return new Rect(0, topPadding, this.mScreenSize.x, this.mScreenSize.y);
    }

    private void updateScreenSize() {
        Display display = this.mWindowManager.getDefaultDisplay();
        DisplayMetrics metrics = new DisplayMetrics();
        display.getMetrics(metrics);
        this.mScreenSize = new Point(metrics.widthPixels, metrics.heightPixels);
        String str = TAG;
        Log.i(str, "updateScreenSize; mScreenSize: " + this.mScreenSize);
        try {
            this.mStatusBarHeight = Math.round(Utils.getStatusBarHeight(this.mContext) / this.mDensityDpiScale);
        } catch (Exception e) {
            Log.w(TAG, e);
            this.mStatusBarHeight = 0;
        }
        String str2 = TAG;
        Log.i(str2, "updateScreenSize; mStatusBarHeight: " + this.mStatusBarHeight);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onMaximize() {
        Log.i(TAG, "onMaximize; ");
        Rect bounds = getBounds();
        if (bounds != null) {
            if (this.mRect.equals(bounds) && restore()) {
                return;
            }
            saveRect(PREF_KEY_PREFIX_APP_CLONER_ORIGINAL_WINDOW, this.mRect);
            setRect(bounds);
            NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService("notification");
            if (notificationManager != null) {
                Intent i = new Intent(ACTION_RESTORE_FLOATING_APP);
                i.setPackage(this.mContext.getPackageName());
                PendingIntent contentIntent = PendingIntent.getBroadcast(this.mContext, 0, i, 0);
                Notification.Builder builder = new Notification.Builder(this.mContext).setContentTitle(this.mStringsProperties.getProperty("floating_app_restore_notification_title")).setContentIntent(contentIntent).setAutoCancel(true).setWhen(0L);
                Utils.setSmallNotificationIcon(builder);
                notificationManager.notify(NOTIFICATION_ID, builder.getNotification());
                mRestoreNotificationShowing = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean restore() {
        Log.i(TAG, "restore; ");
        Rect rect = loadRect(PREF_KEY_PREFIX_APP_CLONER_ORIGINAL_WINDOW);
        if (!rect.isEmpty()) {
            setRect(rect);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onExit() {
        Log.i(TAG, "onExit; ");
        Iterator<Activity> it = this.mCreatedActivities.iterator();
        while (it.hasNext()) {
            Activity activity = it.next();
            String str = TAG;
            Log.i(str, "onExit; activity: " + activity);
            activity.finish();
        }
        this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.floating.-$$Lambda$FloatingWindowManager$uYeiRnsEze20vNF6ge83zYcanGA
            @Override // java.lang.Runnable
            public final void run() {
                System.exit(0);
            }
        }, 250L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onMinimize() {
        Log.i(TAG, "onMinimize; ");
        Iterator<Activity> it = this.mCreatedActivities.iterator();
        while (it.hasNext()) {
            Activity activity = it.next();
            String str = TAG;
            Log.i(str, "onMinimize; moveTaskToBack; activity: " + activity);
            hideActivity(activity);
            activity.moveTaskToBack(true);
        }
        hideFloating();
        showMinimized();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onRestoreIfPaused() {
        String str = TAG;
        Log.i(str, "onRestoreIfPaused; mResumedActivities: " + this.mResumedActivities);
        if (this.mResumedActivities.isEmpty()) {
            onRestore(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onRestore(boolean scheduleHideShow) {
        String str = TAG;
        Log.i(str, "onRestore; scheduleHideShow: " + scheduleHideShow);
        ActivityManager activityManager = (ActivityManager) this.mContext.getSystemService("activity");
        String str2 = TAG;
        Log.i(str2, "onRestore; mCreatedActivities: " + this.mCreatedActivities);
        Iterator<Activity> it = this.mCreatedActivities.iterator();
        while (it.hasNext()) {
            try {
                final Activity activity = it.next();
                if (it.hasNext()) {
                    updateActivity(activity, false);
                } else {
                    int taskId = activity.getTaskId();
                    String str3 = TAG;
                    Log.i(str3, "onRestore; moveTaskToFront; activity: " + activity + ", taskId: " + taskId);
                    activityManager.moveTaskToFront(taskId, 0);
                    updateActivity(activity, true);
                    this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.floating.-$$Lambda$FloatingWindowManager$xD-ln37cmbi0hsUJEDMAoifTwLk
                        @Override // java.lang.Runnable
                        public final void run() {
                            FloatingWindowManager.this.lambda$onRestore$4$FloatingWindowManager(activity);
                        }
                    }, 50L);
                    if (scheduleHideShow) {
                        scheduleHideShow(activity, true);
                    }
                }
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
        this.mHandler.postDelayed(this.mRestoreUsingIntentRunnable, 250L);
        hideMinimized();
    }

    public /* synthetic */ void lambda$onRestore$4$FloatingWindowManager(Activity activity) {
        updateActivity(activity, true);
    }

    private void onRestoreUsingIntent() {
        Log.i(TAG, "onRestoreUsingIntent; ");
        Activity lastActivity = null;
        Iterator<Activity> it = this.mCreatedActivities.iterator();
        while (it.hasNext()) {
            Activity activity = it.next();
            lastActivity = activity;
        }
        String str = TAG;
        Log.i(str, "onRestoreUsingIntent; lastActivity: " + lastActivity);
        if (lastActivity != null) {
            Intent intent = lastActivity.getIntent();
            Log.i(TAG, "onRestoreUsingIntent; using FLAG_ACTIVITY_NEW_TASK | FLAG_ACTIVITY_CLEAR_TOP");
            intent.addFlags(268435456);
            intent.addFlags(67108864);
            String str2 = TAG;
            Log.i(str2, "onRestoreUsingIntent; intent: " + intent);
            lastActivity.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean hasWindowFocus() {
        return !this.mResumedActivities.isEmpty();
    }

    private Rect loadRect(String keyPrefix) {
        SharedPreferences sharedPreferences = this.mPreferences;
        int i = sharedPreferences.getInt(keyPrefix + "left", -1);
        SharedPreferences sharedPreferences2 = this.mPreferences;
        int i2 = sharedPreferences2.getInt(keyPrefix + "top", -1);
        SharedPreferences sharedPreferences3 = this.mPreferences;
        int i3 = sharedPreferences3.getInt(keyPrefix + "right", -1);
        SharedPreferences sharedPreferences4 = this.mPreferences;
        return new Rect(i, i2, i3, sharedPreferences4.getInt(keyPrefix + "bottom", -1));
    }

    private void saveRect(String keyPrefix, Rect rect) {
        SharedPreferences.Editor edit = this.mPreferences.edit();
        SharedPreferences.Editor putInt = edit.putInt(keyPrefix + "left", rect.left);
        SharedPreferences.Editor putInt2 = putInt.putInt(keyPrefix + "top", rect.top);
        SharedPreferences.Editor putInt3 = putInt2.putInt(keyPrefix + "right", rect.right);
        putInt3.putInt(keyPrefix + "bottom", rect.bottom).apply();
    }

    private void scheduleMaybeShowMinimized() {
        Log.i(TAG, "scheduleMaybeShowMinimized; ");
        this.mHandler.removeCallbacks(this.mShowMinimizedRunnable);
        this.mHandler.postDelayed(this.mShowMinimizedRunnable, 500L);
    }

    private void maybeShowMinimized() {
        String str = TAG;
        Log.i(str, "maybeShowMinimized; mCreatedActivities: " + this.mCreatedActivities + ", mStartedActivities: " + this.mStartedActivities);
        if (!this.mCreatedActivities.isEmpty() && this.mStartedActivities.isEmpty()) {
            hideFloating();
            showMinimized();
        }
    }

    private synchronized void showMinimized() {
        Log.i(TAG, "showMinimized; ");
        try {
            if (this.mMinimizedView == null) {
                if (!Utils.maybeRequestDrawOverlayPermission(this.mContext)) {
                    loadMinimizedPoint();
                    this.mMinimizedView = createMinimizedView();
                    updateMinimizedParams();
                    this.mMinimizedParams.token = null;
                    WindowManager windowManager = (WindowManager) this.mContext.getSystemService("window");
                    windowManager.addView(this.mMinimizedView, this.mMinimizedParams);
                } else {
                    Log.i(TAG, "showMinimized; requested permission to draw overlays");
                }
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void hideMinimized() {
        Log.i(TAG, "hideMinimized; ");
        if (this.mMinimizedView != null) {
            try {
                WindowManager windowManager = (WindowManager) this.mContext.getSystemService("window");
                windowManager.removeViewImmediate(this.mMinimizedView);
            } catch (Exception e) {
                Log.w(TAG, e);
            }
            this.mMinimizedView = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Point getMinimizedPoint() {
        return this.mMinimizedPoint;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setMinimizedPoint(Point point, boolean moving) {
        this.mMinimizedPoint = point;
        updateMinimizedView();
        if (!moving) {
            saveMinimizedPoint();
        }
    }

    private void loadMinimizedPoint() {
        int x = this.mPreferences.getInt("app_cloner_minimized_point_x", -1);
        int y = this.mPreferences.getInt("app_cloner_minimized_point_y", -1);
        if (x == -1 && y == -1) {
            x = this.mRect.centerX();
            y = this.mRect.centerY();
        }
        this.mMinimizedPoint = new Point(x, y);
        String str = TAG;
        Log.i(str, "loadMinimizedPoint; mMinimizedPoint: " + this.mMinimizedPoint);
    }

    private void saveMinimizedPoint() {
        this.mPreferences.edit().putInt("app_cloner_minimized_point_x", this.mMinimizedPoint.x).putInt("app_cloner_minimized_point_y", this.mMinimizedPoint.y).apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean adjustWidthWhileResizingVertically() {
        return sAdjustWidthWhileResizingVertically;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int dp2px(float dp) {
        return dp2px(dp, false);
    }

    int dp2px(float dp, boolean densityIndependent) {
        return Math.round(((this.mContext.getResources().getDisplayMetrics().densityDpi * dp) / 160.0f) / (densityIndependent ? this.mDensityDpiScale : 1.0f));
    }
}
