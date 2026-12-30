package com.applisto.appcloner.classes.secondary.floating;

import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.applisto.appcloner.classes.secondary.util.Log;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class TouchListenerMinimized implements View.OnTouchListener {
    private static final String TAG = TouchListenerMinimized.class.getSimpleName();
    private long mActionDownTimestamp;
    private int mDragThreshold;
    private final FloatingWindowManager mFloatingWindowManager;
    private final Handler mHandler = new Handler();
    private boolean mLongClicking;
    private Point mOriginalPoint;
    private Float mX;
    private Float mY;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TouchListenerMinimized(Context context, FloatingWindowManager floatingWindowManager) {
        this.mFloatingWindowManager = floatingWindowManager;
        this.mDragThreshold = this.mFloatingWindowManager.dp2px(8.0f);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(final View v, MotionEvent event) {
        Float f;
        long now = System.currentTimeMillis();
        int action = event.getAction();
        if (action == 0 || action == 5) {
            this.mX = Float.valueOf(event.getRawX());
            this.mY = Float.valueOf(event.getRawY());
            this.mOriginalPoint = this.mFloatingWindowManager.getMinimizedPoint();
            this.mActionDownTimestamp = now;
            this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.floating.-$$Lambda$TouchListenerMinimized$WvfsNaW3-Htz7Gb-Ic8G1uZJrkg
                @Override // java.lang.Runnable
                public final void run() {
                    TouchListenerMinimized.this.lambda$onTouch$0$TouchListenerMinimized(v);
                }
            }, ViewConfiguration.getLongPressTimeout());
        } else if (action == 3 || action == 1 || action == 6) {
            this.mHandler.removeCallbacksAndMessages(null);
            if (this.mLongClicking) {
                onLongClick();
                this.mLongClicking = false;
                return true;
            } else if (now - this.mActionDownTimestamp < 200) {
                onClick();
                return true;
            } else if (this.mX != null && this.mY != null) {
                setPoint(event, false);
                this.mX = null;
                this.mY = null;
            }
        } else if (action == 2 && (f = this.mX) != null && this.mY != null && !this.mLongClicking) {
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

    public /* synthetic */ void lambda$onTouch$0$TouchListenerMinimized(View v) {
        this.mLongClicking = true;
        try {
            v.performHapticFeedback(0, 3);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void setPoint(MotionEvent event, boolean moving) {
        float x = event.getRawX();
        float y = event.getRawY();
        float dx = x - this.mX.floatValue();
        float dy = y - this.mY.floatValue();
        Point point = new Point(Math.round(this.mOriginalPoint.x + dx), Math.round(this.mOriginalPoint.y + dy));
        this.mFloatingWindowManager.setMinimizedPoint(point, moving);
    }

    private void onClick() {
        Log.i(TAG, "onClick; ");
        this.mFloatingWindowManager.onRestore(true);
    }

    private void onLongClick() {
        Log.i(TAG, "onLongClick; ");
        this.mFloatingWindowManager.onExit();
    }
}
