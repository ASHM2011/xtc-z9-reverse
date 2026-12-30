package com.applisto.appcloner.classes.secondary.util;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import com.applisto.appcloner.classes.secondary.util.FloatingActivityView;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class FloatingActivityView {
    private static final String TAG = FloatingActivityView.class.getSimpleName();
    private WindowManager.LayoutParams mLayoutParams;
    private View.OnClickListener mOnClickListener;
    private View.OnLongClickListener mOnLongClickListener;
    private final String mPrefKeyPrefix;
    private final String mPrefKeyPrefixFallback;
    private final SharedPreferences mPreferences;
    private final View mView;
    private Point mViewPoint;
    private final Point mViewSize;
    private final WindowManager mWindowManager;

    public FloatingActivityView(Activity activity, View view, Point viewSize, String prefKeyPrefix) {
        this(activity, view, viewSize, prefKeyPrefix, null);
    }

    public FloatingActivityView(Activity activity, View view, Point viewSize, String prefKeyPrefix, String prefKeyPrefixFallback) {
        this.mLayoutParams = createLayoutParams();
        this.mWindowManager = activity.getWindowManager();
        this.mView = view;
        this.mViewSize = viewSize;
        this.mPrefKeyPrefix = prefKeyPrefix;
        this.mPrefKeyPrefixFallback = prefKeyPrefixFallback;
        this.mPreferences = PreferenceManager.getDefaultSharedPreferences(activity);
        addOnTouchListener(activity);
        loadViewPoint();
        String str = TAG;
        Log.i(str, "FloatingActivityView; mViewPoint: " + this.mViewPoint + ", mPrefKeyPrefix: " + this.mPrefKeyPrefix + ", mPrefKeyPrefixFallback: " + this.mPrefKeyPrefixFallback);
    }

    protected void addOnTouchListener(Activity activity) {
        this.mView.setOnTouchListener(new ViewTouchListener(activity));
    }

    public View getView() {
        return this.mView;
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }

    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.mOnLongClickListener = onLongClickListener;
    }

    public Point getViewPoint() {
        return this.mViewPoint;
    }

    public void setViewPoint(Point point) {
        setViewPoint(point, false);
    }

    public void setViewPoint(Point point, boolean moving) {
        this.mViewPoint = point;
        updateView();
        if (!moving) {
            saveViewPoint();
        }
    }

    public void loadViewPoint() {
        int x = -1;
        int y = -1;
        if (this.mPrefKeyPrefix != null) {
            SharedPreferences sharedPreferences = this.mPreferences;
            x = sharedPreferences.getInt(this.mPrefKeyPrefix + "x", -1);
            SharedPreferences sharedPreferences2 = this.mPreferences;
            y = sharedPreferences2.getInt(this.mPrefKeyPrefix + "y", -1);
            if (x == -1 && y == -1 && this.mPrefKeyPrefixFallback != null) {
                SharedPreferences sharedPreferences3 = this.mPreferences;
                x = sharedPreferences3.getInt(this.mPrefKeyPrefixFallback + "x", -1);
                SharedPreferences sharedPreferences4 = this.mPreferences;
                y = sharedPreferences4.getInt(this.mPrefKeyPrefixFallback + "y", -1);
            }
        }
        if (x == -1 && y == -1) {
            Display display = this.mWindowManager.getDefaultDisplay();
            DisplayMetrics metrics = new DisplayMetrics();
            display.getMetrics(metrics);
            Point defaultViewPoint = getDefaultViewPoint(metrics.widthPixels, metrics.heightPixels, this.mViewSize);
            x = defaultViewPoint.x;
            y = defaultViewPoint.y;
        }
        this.mViewPoint = new Point(x, y);
    }

    protected Point getDefaultViewPoint(int screenWidth, int screenHeight, Point viewSize) {
        return new Point(screenWidth / 2, screenHeight / 2);
    }

    public void saveViewPoint() {
        if (this.mPrefKeyPrefix != null) {
            SharedPreferences.Editor edit = this.mPreferences.edit();
            SharedPreferences.Editor putInt = edit.putInt(this.mPrefKeyPrefix + "x", this.mViewPoint.x);
            SharedPreferences.Editor editor = putInt.putInt(this.mPrefKeyPrefix + "y", this.mViewPoint.y);
            if (this.mPrefKeyPrefixFallback != null) {
                SharedPreferences.Editor putInt2 = editor.putInt(this.mPrefKeyPrefixFallback + "x", this.mViewPoint.x);
                putInt2.putInt(this.mPrefKeyPrefixFallback + "y", this.mViewPoint.y);
            }
            editor.apply();
        }
    }

    public void addView() {
        Log.i(TAG, "addView; ");
        try {
            updateParams();
            this.mLayoutParams.token = null;
            this.mWindowManager.addView(this.mView, this.mLayoutParams);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    public void showView() {
        Log.i(TAG, "showView; ");
        try {
            this.mView.setVisibility(0);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    public void hideView() {
        Log.i(TAG, "hideView; ");
        try {
            this.mView.setVisibility(8);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    public boolean isViewVisible() {
        return this.mView.getVisibility() == 0;
    }

    public void removeView() {
        Log.i(TAG, "removeView; ");
        try {
            this.mWindowManager.removeView(this.mView);
        } catch (IllegalArgumentException e) {
        } catch (Exception e2) {
            Log.w(TAG, e2);
        }
    }

    public void updateView() {
        try {
            updateParams();
            this.mWindowManager.updateViewLayout(this.mView, this.mLayoutParams);
        } catch (IllegalArgumentException e) {
        } catch (Exception e2) {
            Log.w(TAG, e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public WindowManager.LayoutParams createLayoutParams() {
        WindowManager.LayoutParams params = new WindowManager.LayoutParams(0, 0, 0, 0, 4, 40, -3);
        params.gravity = 51;
        OverlayUtils.disableAnimations(params);
        return params;
    }

    private void updateParams() {
        int width = this.mViewSize.x;
        int height = this.mViewSize.y;
        this.mLayoutParams.x = this.mViewPoint.x;
        this.mLayoutParams.y = this.mViewPoint.y;
        WindowManager.LayoutParams layoutParams = this.mLayoutParams;
        layoutParams.width = width;
        layoutParams.height = height;
        String str = TAG;
        Log.i(str, "updateParams; mLayoutParams: " + this.mLayoutParams);
    }

    public String toString() {
        return this.mPrefKeyPrefix;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public class ViewTouchListener implements View.OnTouchListener {
        private long mActionDownTimestamp;
        private int mDragThreshold;
        private final Handler mHandler = new Handler();
        private Point mOriginalPoint;
        private Float mX;
        private Float mY;

        ViewTouchListener(Context context) {
            this.mDragThreshold = Utils.dp2px(context, 8.0f);
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(final View v, MotionEvent event) {
            Float f;
            long now = System.currentTimeMillis();
            int action = event.getAction();
            if (action == 0 || action == 5) {
                this.mX = Float.valueOf(event.getRawX());
                this.mY = Float.valueOf(event.getRawY());
                this.mOriginalPoint = FloatingActivityView.this.getViewPoint();
                this.mActionDownTimestamp = now;
                this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.util.-$$Lambda$FloatingActivityView$ViewTouchListener$oD7ifwyvxbMVXLYOCTufbQgTMNU
                    @Override // java.lang.Runnable
                    public final void run() {
                        FloatingActivityView.ViewTouchListener.this.lambda$onTouch$0$FloatingActivityView$ViewTouchListener(v);
                    }
                }, ViewConfiguration.getLongPressTimeout());
            } else if (action == 3 || action == 1 || action == 6) {
                this.mHandler.removeCallbacksAndMessages(null);
                if (now - this.mActionDownTimestamp < 200) {
                    onClick();
                    return true;
                } else if (this.mX != null && this.mY != null) {
                    setPoint(event, false);
                    this.mX = null;
                    this.mY = null;
                }
            } else if (action == 2 && (f = this.mX) != null && this.mY != null) {
                float dx = Math.abs(f.floatValue() - event.getRawX());
                float dy = Math.abs(this.mY.floatValue() - event.getRawY());
                int i = this.mDragThreshold;
                if (dx > i || dy > i) {
                    this.mHandler.removeCallbacksAndMessages(null);
                    setPoint(event, true);
                }
            }
            return true;
        }

        public /* synthetic */ void lambda$onTouch$0$FloatingActivityView$ViewTouchListener(View v) {
            onLongClick();
            try {
                v.performHapticFeedback(0, 3);
            } catch (Exception e) {
                Log.w(FloatingActivityView.TAG, e);
            }
        }

        private void setPoint(MotionEvent event, boolean moving) {
            float x = event.getRawX();
            float y = event.getRawY();
            float dx = x - this.mX.floatValue();
            float dy = y - this.mY.floatValue();
            Point point = new Point(Math.round(this.mOriginalPoint.x + dx), Math.round(this.mOriginalPoint.y + dy));
            FloatingActivityView.this.setViewPoint(point, moving);
        }

        private void onClick() {
            Log.i(FloatingActivityView.TAG, "onClick; ");
            if (FloatingActivityView.this.mOnClickListener != null) {
                FloatingActivityView.this.mOnClickListener.onClick(FloatingActivityView.this.mView);
            }
        }

        private void onLongClick() {
            Log.i(FloatingActivityView.TAG, "onLongClick; ");
            if (FloatingActivityView.this.mOnLongClickListener != null) {
                FloatingActivityView.this.mOnLongClickListener.onLongClick(FloatingActivityView.this.mView);
            }
        }
    }
}
