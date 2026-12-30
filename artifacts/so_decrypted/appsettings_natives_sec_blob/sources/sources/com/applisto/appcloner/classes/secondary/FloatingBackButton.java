package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import com.applisto.appcloner.classes.secondary.util.FloatingActivityView;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class FloatingBackButton extends ActivityLifecycleListener {
    private static final String PREF_KEY_HIDDEN_FOR_ACTIVITIES = "app_cloner_fbb_hidden_for_activities";
    private static final String PREF_KEY_PREFIX_VIEW_POINT = "app_cloner_fbb_view_point_";
    private static final String TAG = FloatingBackButton.class.getSimpleName();
    private boolean mDoubleBackTap;
    private int mFloatingBackButtonColor;
    private String mFloatingBackButtonLongPressAction;
    private float mFloatingBackButtonOpacity;
    private String mFloatingBackButtonSize;
    private boolean mPositionPerActivity;
    private Handler mHandler = new Handler();
    private Map<Activity, FloatingActivityView> mFloatingActivityViews = new HashMap();

    public void init(Context context, String floatingBackButtonSize, String floatingBackButtonLongPressAction, boolean floatingBackButtonDoubleBackTap, boolean floatingBackButtonPositionPerScreen, int floatingBackButtonColor, float floatingBackButtonOpacity) {
        String str = TAG;
        Log.i(str, "init; floatingBackButtonSize: " + floatingBackButtonSize + ", floatingBackButtonLongPressAction: " + floatingBackButtonLongPressAction + ", floatingBackButtonDoubleBackTap: " + floatingBackButtonDoubleBackTap + ", floatingBackButtonPositionPerScreen: " + floatingBackButtonPositionPerScreen + ", floatingBackButtonColor: " + floatingBackButtonColor + ", floatingBackButtonOpacity: " + floatingBackButtonOpacity);
        this.mFloatingBackButtonSize = floatingBackButtonSize;
        this.mFloatingBackButtonLongPressAction = floatingBackButtonLongPressAction;
        this.mDoubleBackTap = floatingBackButtonDoubleBackTap;
        this.mPositionPerActivity = floatingBackButtonPositionPerScreen;
        this.mFloatingBackButtonColor = floatingBackButtonColor;
        this.mFloatingBackButtonOpacity = floatingBackButtonOpacity;
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(final Activity activity) {
        int size;
        String str;
        Log.i(TAG, "onActivityCreated; activity: " + activity);
        try {
            if (!this.mFloatingActivityViews.containsKey(activity)) {
                if ("NONE".equals(this.mFloatingBackButtonLongPressAction)) {
                    resetHiddenForActivities(activity);
                } else if (isHiddenForActivity(activity)) {
                    Log.i(TAG, "onActivityCreated; is hidden for activity: " + activity.getLocalClassName());
                    return;
                }
                if ("HUGE".equals(this.mFloatingBackButtonSize)) {
                    size = Utils.dp2px(activity, 112.0f);
                } else if ("LARGE".equals(this.mFloatingBackButtonSize)) {
                    size = Utils.dp2px(activity, 64.0f);
                } else if ("MEDIUM".equals(this.mFloatingBackButtonSize)) {
                    size = Utils.dp2px(activity, 48.0f);
                } else {
                    size = Utils.dp2px(activity, 32.0f);
                }
                Point viewSize = new Point(size, size);
                BackButtonView backButtonView = new BackButtonView(activity, viewSize);
                StringBuilder sb = new StringBuilder();
                sb.append(PREF_KEY_PREFIX_VIEW_POINT);
                if (this.mPositionPerActivity) {
                    str = activity.getLocalClassName() + "_";
                } else {
                    str = "";
                }
                sb.append(str);
                final FloatingActivityView floatingActivityView = new FloatingActivityView(activity, backButtonView, viewSize, sb.toString(), PREF_KEY_PREFIX_VIEW_POINT) { // from class: com.applisto.appcloner.classes.secondary.FloatingBackButton.1
                    @Override // com.applisto.appcloner.classes.secondary.util.FloatingActivityView
                    protected Point getDefaultViewPoint(int screenWidth, int screenHeight, Point viewSize2) {
                        return new Point(screenWidth - viewSize2.x, screenHeight / 2);
                    }
                };
                floatingActivityView.addView();
                floatingActivityView.setOnClickListener(new View.OnClickListener() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$FloatingBackButton$F6Fp2F0ETk63Nxu2ckxDrSe1gdY
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        FloatingBackButton.this.lambda$onActivityCreated$1$FloatingBackButton(activity, view);
                    }
                });
                floatingActivityView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$FloatingBackButton$Ni0DC_JbAuLM_-xahPoVzc-LJVU
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        return FloatingBackButton.this.lambda$onActivityCreated$2$FloatingBackButton(floatingActivityView, activity, view);
                    }
                });
                this.mFloatingActivityViews.put(activity, floatingActivityView);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    public /* synthetic */ void lambda$onActivityCreated$1$FloatingBackButton(final Activity activity, View v) {
        lambda$null$0$FloatingBackButton(activity);
        if (this.mDoubleBackTap) {
            this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$FloatingBackButton$JEr8x6BwU7-PnBxe_xmjgWZndxc
                @Override // java.lang.Runnable
                public final void run() {
                    FloatingBackButton.this.lambda$null$0$FloatingBackButton(activity);
                }
            }, 450L);
        }
    }

    public /* synthetic */ boolean lambda$onActivityCreated$2$FloatingBackButton(FloatingActivityView floatingActivityView, Activity activity, View v) {
        if ("HIDE_FOR_SCREEN_TEMPORARILY".equals(this.mFloatingBackButtonLongPressAction)) {
            floatingActivityView.removeView();
            return true;
        } else if ("HIDE_FOR_SCREEN_PERMANENTLY".equals(this.mFloatingBackButtonLongPressAction)) {
            floatingActivityView.removeView();
            setHiddenForActivity(activity);
            return true;
        } else {
            Log.i(TAG, "onLongClick; no long press action");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityPaused(Activity activity) {
        try {
            FloatingActivityView floatingActivityView = this.mFloatingActivityViews.get(activity);
            if (floatingActivityView != null) {
                floatingActivityView.hideView();
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityResumed(Activity activity) {
        try {
            FloatingActivityView floatingActivityView = this.mFloatingActivityViews.get(activity);
            if (floatingActivityView != null) {
                floatingActivityView.loadViewPoint();
                floatingActivityView.updateView();
                floatingActivityView.showView();
            }
            for (FloatingActivityView otherFloatingActivityView : this.mFloatingActivityViews.values()) {
                if (otherFloatingActivityView != floatingActivityView) {
                    otherFloatingActivityView.hideView();
                }
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityDestroyed(Activity activity) {
        try {
            FloatingActivityView floatingActivityView = this.mFloatingActivityViews.remove(activity);
            if (floatingActivityView != null) {
                floatingActivityView.removeView();
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: performBack */
    public void lambda$null$0$FloatingBackButton(Activity activity) {
        String str = TAG;
        Log.i(str, "performBack; activity: " + activity);
        try {
            Window window = activity.getWindow();
            final Window.Callback callback = window.getCallback();
            callback.dispatchKeyEvent(new KeyEvent(0, 4));
            this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$FloatingBackButton$4PLhijda_n876Ua7zSC3D6Bv_lc
                @Override // java.lang.Runnable
                public final void run() {
                    FloatingBackButton.lambda$performBack$3(callback);
                }
            }, 10L);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$performBack$3(Window.Callback callback) {
        try {
            callback.dispatchKeyEvent(new KeyEvent(1, 4));
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void resetHiddenForActivities(Context context) {
        Log.i(TAG, "resetHiddenForActivities; ");
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(context);
        preferences.edit().remove(PREF_KEY_HIDDEN_FOR_ACTIVITIES).apply();
    }

    private boolean isHiddenForActivity(Activity activity) {
        String localClassName = activity.getLocalClassName();
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(activity);
        Set<String> set = preferences.getStringSet(PREF_KEY_HIDDEN_FOR_ACTIVITIES, new HashSet());
        return set.contains(localClassName);
    }

    private void setHiddenForActivity(Activity activity) {
        String str = TAG;
        Log.i(str, "setHiddenForActivity; activity: " + activity);
        String localClassName = activity.getLocalClassName();
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(activity);
        Set<String> set = new HashSet<>(preferences.getStringSet(PREF_KEY_HIDDEN_FOR_ACTIVITIES, new HashSet()));
        set.add(localClassName);
        preferences.edit().putStringSet(PREF_KEY_HIDDEN_FOR_ACTIVITIES, set).apply();
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public class BackButtonView extends View {
        private float mCx;
        private float mCy;
        private Paint mPaint;
        private Path mPath;
        private Paint mTransparentPaint;

        public BackButtonView(Context context, Point viewSize) {
            super(context);
            this.mPaint = new Paint(1);
            this.mPaint.setColor((FloatingBackButton.this.mFloatingBackButtonColor & 16777215) | (Math.round(FloatingBackButton.this.mFloatingBackButtonOpacity * 255.0f) << 24));
            this.mTransparentPaint = new Paint();
            this.mTransparentPaint.setColor(0);
            this.mTransparentPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            this.mCx = viewSize.x / 2.0f;
            this.mCy = viewSize.y / 2.0f;
            this.mPath = new Path();
            this.mPath.setFillType(Path.FillType.EVEN_ODD);
            Path path = this.mPath;
            float f = this.mCx;
            path.moveTo(f - (f / 2.0f), this.mCy);
            Path path2 = this.mPath;
            float f2 = this.mCx;
            float f3 = this.mCy;
            path2.lineTo(f2 + (f2 / 2.0f), f3 - (f3 / 2.0f));
            Path path3 = this.mPath;
            float f4 = this.mCx;
            float f5 = this.mCy;
            path3.lineTo(f4 + (f4 / 2.0f), f5 + (f5 / 2.0f));
            this.mPath.close();
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            float f = this.mCx;
            float f2 = this.mCy;
            canvas.drawCircle(f, f2, Math.min(f, f2), this.mPaint);
            canvas.translate((-this.mCx) / 8.0f, 0.0f);
            canvas.drawPath(this.mPath, this.mTransparentPaint);
        }
    }
}
