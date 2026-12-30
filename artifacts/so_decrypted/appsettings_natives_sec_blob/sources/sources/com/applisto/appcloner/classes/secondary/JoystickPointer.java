package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.applisto.appcloner.classes.secondary.util.FloatingActivityView;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.WindowCallbackWrapper;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import java.util.HashMap;
import java.util.Map;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class JoystickPointer extends ActivityLifecycleListener {
    private static final String PREF_KEY_PREFIX_VIEW_POINT = "app_cloner_joystick_pointer_view_point_";
    private static final String TAG = JoystickPointer.class.getSimpleName();
    private int mJoystickPointerColor;
    private float mJoystickPointerOpacity;
    private boolean mJoystickPointerShowInitially;
    private String mJoystickPointerSize;
    private int mJoystickPointerToggleKeyCode;
    private boolean mJoystickPointerToggleLongPress;
    private Handler mHandler = new Handler();
    private Map<Activity, FloatingActivityView> mFloatingActivityViews = new HashMap();

    public void init(Context context, String joystickPointerSize, int joystickPointerColor, float joystickPointerOpacity, int joystickPointerToggleKeyCode, boolean joystickPointerToggleLongPress, boolean joystickPointerShowInitially) {
        String str = TAG;
        Log.i(str, "init; joystickPointerSize: " + joystickPointerSize + ", joystickPointerColor: " + joystickPointerColor + ", joystickPointerOpacity: " + joystickPointerOpacity + ", joystickPointerToggleKeyCode: " + joystickPointerToggleKeyCode + ", joystickPointerToggleLongPress: " + joystickPointerToggleLongPress + ", joystickPointerShowInitially: " + joystickPointerShowInitially);
        this.mJoystickPointerSize = joystickPointerSize;
        this.mJoystickPointerColor = joystickPointerColor;
        this.mJoystickPointerOpacity = joystickPointerOpacity;
        this.mJoystickPointerToggleKeyCode = joystickPointerToggleKeyCode;
        this.mJoystickPointerToggleLongPress = joystickPointerToggleLongPress;
        this.mJoystickPointerShowInitially = joystickPointerShowInitially;
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(final Activity activity) {
        int size;
        String str = TAG;
        Log.i(str, "onActivityCreated; activity: " + activity);
        try {
            lambda$onActivityCreated$0$JoystickPointer(activity);
            this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$JoystickPointer$o_iHp0O8ayo_XEibK1hT2e3YX9o
                @Override // java.lang.Runnable
                public final void run() {
                    JoystickPointer.this.lambda$onActivityCreated$0$JoystickPointer(activity);
                }
            }, 1000L);
            if (!this.mFloatingActivityViews.containsKey(activity)) {
                if ("HUGE".equals(this.mJoystickPointerSize)) {
                    size = Utils.dp2px(activity, 112.0f);
                } else if ("LARGE".equals(this.mJoystickPointerSize)) {
                    size = Utils.dp2px(activity, 64.0f);
                } else if ("MEDIUM".equals(this.mJoystickPointerSize)) {
                    size = Utils.dp2px(activity, 48.0f);
                } else {
                    size = Utils.dp2px(activity, 32.0f);
                }
                Point viewSize = new Point(size, size);
                FloatingActivityView floatingActivityView = new FloatingActivityView(activity, new CrossHairView(activity, viewSize), viewSize, PREF_KEY_PREFIX_VIEW_POINT, PREF_KEY_PREFIX_VIEW_POINT) { // from class: com.applisto.appcloner.classes.secondary.JoystickPointer.1
                    @Override // com.applisto.appcloner.classes.secondary.util.FloatingActivityView
                    protected Point getDefaultViewPoint(int screenWidth, int screenHeight, Point viewSize2) {
                        return new Point(screenWidth - viewSize2.x, screenHeight / 2);
                    }
                };
                floatingActivityView.addView();
                floatingActivityView.setOnClickListener(new View.OnClickListener() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$JoystickPointer$dp14JAMfrZWKUbuIzf1OHKVTLx8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        JoystickPointer.this.lambda$onActivityCreated$1$JoystickPointer(activity, view);
                    }
                });
                this.mFloatingActivityViews.put(activity, floatingActivityView);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: install */
    public void lambda$onActivityCreated$0$JoystickPointer(final Activity activity) {
        String str = TAG;
        Log.i(str, "install; activity: " + activity);
        Window window = activity.getWindow();
        Window.Callback originalCallback = window.getCallback();
        final int d = Utils.dp2px(activity, 8.0f);
        final Display display = activity.getWindowManager().getDefaultDisplay();
        WindowCallbackWrapper callback = new WindowCallbackWrapper(originalCallback) { // from class: com.applisto.appcloner.classes.secondary.JoystickPointer.2
            private boolean mActionUpResetFlag;
            private int mDx;
            private int mDy;
            private boolean mHandleNextActionUp;
            private Point mSize = new Point();

            @Override // com.applisto.appcloner.classes.secondary.util.WindowCallbackWrapper, android.view.Window.Callback
            public boolean dispatchKeyEvent(KeyEvent event) {
                FloatingActivityView floatingActivityView = (FloatingActivityView) JoystickPointer.this.mFloatingActivityViews.get(activity);
                if (floatingActivityView != null) {
                    View view = floatingActivityView.getView();
                    int keyCode = event.getKeyCode();
                    int action = event.getAction();
                    boolean actionDown = action == 0;
                    boolean actionUp = action == 1;
                    boolean longPress = event.isLongPress();
                    if (actionUp) {
                        this.mActionUpResetFlag = false;
                    }
                    String str2 = JoystickPointer.TAG;
                    Log.i(str2, "dispatchKeyEvent; mHandleNextActionUp: " + this.mHandleNextActionUp);
                    String str3 = JoystickPointer.TAG;
                    Log.i(str3, "dispatchKeyEvent; keyCode: " + keyCode + ", actionDown: " + actionDown + ", actionUp: " + actionUp + ", longPress: " + longPress);
                    if (!this.mHandleNextActionUp || !actionUp) {
                        if (keyCode == JoystickPointer.this.mJoystickPointerToggleKeyCode && actionDown && (!JoystickPointer.this.mJoystickPointerToggleLongPress || longPress)) {
                            onToggle(floatingActivityView);
                            this.mHandleNextActionUp = true;
                            return true;
                        }
                        boolean viewVisible = floatingActivityView.isViewVisible();
                        if (!viewVisible) {
                            return false;
                        }
                        if (keyCode == 21) {
                            if (actionDown) {
                                this.mDx = -d;
                            } else {
                                this.mDx = 0;
                            }
                        } else if (keyCode == 19) {
                            if (actionDown) {
                                this.mDy = -d;
                            } else {
                                this.mDy = 0;
                            }
                        } else if (keyCode == 22) {
                            if (actionDown) {
                                this.mDx = d;
                            } else {
                                this.mDx = 0;
                            }
                        } else if (keyCode == 20) {
                            if (actionDown) {
                                this.mDy = d;
                            } else {
                                this.mDy = 0;
                            }
                        } else if ((keyCode == 23 || keyCode == 62) && actionDown && !this.mActionUpResetFlag) {
                            JoystickPointer.this.lambda$onActivityCreated$1$JoystickPointer(activity, view);
                            this.mActionUpResetFlag = true;
                        }
                        if (actionDown && (this.mDx != 0 || this.mDy != 0)) {
                            Point viewPoint = floatingActivityView.getViewPoint();
                            int x = viewPoint.x + this.mDx;
                            int y = viewPoint.y + this.mDy;
                            if (x < 0) {
                                x = 0;
                            }
                            if (y < 0) {
                                y = 0;
                            }
                            display.getSize(this.mSize);
                            int width = view.getWidth();
                            if (x > this.mSize.x - width) {
                                x = this.mSize.x - width;
                            }
                            int height = view.getHeight();
                            if (y > this.mSize.y - height) {
                                y = this.mSize.y - height;
                            }
                            floatingActivityView.setViewPoint(new Point(x, y));
                            return true;
                        }
                    } else {
                        this.mHandleNextActionUp = false;
                        return true;
                    }
                }
                return super.dispatchKeyEvent(event);
            }

            private void onToggle(FloatingActivityView floatingActivityView) {
                if (floatingActivityView.isViewVisible()) {
                    floatingActivityView.hideView();
                    JoystickPointer.this.mJoystickPointerShowInitially = false;
                    return;
                }
                floatingActivityView.showView();
                JoystickPointer.this.mJoystickPointerShowInitially = true;
                this.mActionUpResetFlag = true;
            }
        };
        if (!callback.getClass().equals(originalCallback.getClass())) {
            window.setCallback(callback);
            Log.i(TAG, "install; installed");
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
                if (this.mJoystickPointerShowInitially) {
                    floatingActivityView.showView();
                } else {
                    floatingActivityView.hideView();
                }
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
    /* renamed from: performClick */
    public void lambda$onActivityCreated$1$JoystickPointer(final Activity activity, View v) {
        final long time;
        int[] location = new int[2];
        v.getLocationOnScreen(location);
        final int x = location[0] + (v.getWidth() / 2);
        final int y = location[1] + (v.getHeight() / 2);
        String str = TAG;
        Log.i(str, "performClick; activity: " + activity + ", x: " + x + ", y: " + y);
        try {
            time = SystemClock.uptimeMillis();
            MotionEvent ev = MotionEvent.obtain(time, time, 0, x, y, 0);
            activity.dispatchTouchEvent(ev);
        } catch (Exception e) {
            e = e;
        }
        try {
            this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$JoystickPointer$hkqlwZbi9ElkBFkPh8YzSx09iu0
                @Override // java.lang.Runnable
                public final void run() {
                    JoystickPointer.lambda$performClick$2(time, x, y, activity);
                }
            }, 80L);
        } catch (Exception e2) {
            e = e2;
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$performClick$2(long time, int x, int y, Activity activity) {
        try {
            long newTime = SystemClock.uptimeMillis();
            MotionEvent ev1 = MotionEvent.obtain(time, newTime, 1, x, y, 0);
            activity.dispatchTouchEvent(ev1);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public class CrossHairView extends View {
        private float mCx;
        private float mCy;
        private float mD;
        private Paint mPaint;

        public CrossHairView(Context context, Point viewSize) {
            super(context);
            this.mPaint = new Paint(1);
            this.mPaint.setColor((JoystickPointer.this.mJoystickPointerColor & 16777215) | (Math.round(JoystickPointer.this.mJoystickPointerOpacity * 255.0f) << 24));
            this.mCx = viewSize.x / 2.0f;
            this.mCy = viewSize.y / 2.0f;
            float f = this.mCx;
            float f2 = this.mCy;
            this.mD = (f + f2) / 6.0f;
            float strokeWidth = (f + f2) / 16.0f;
            this.mPaint.setStrokeWidth(strokeWidth);
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            float f = this.mCx;
            canvas.drawLine(f, 0.0f, f, this.mCy - this.mD, this.mPaint);
            float f2 = this.mCx;
            float f3 = this.mCy;
            canvas.drawLine(f2, f3 + this.mD, f2, f3 * 2.0f, this.mPaint);
            float f4 = this.mCy;
            canvas.drawLine(0.0f, f4, this.mCx - this.mD, f4, this.mPaint);
            float f5 = this.mCx;
            float f6 = this.mCy;
            canvas.drawLine(f5 + this.mD, f6, f5 * 2.0f, f6, this.mPaint);
        }
    }
}
