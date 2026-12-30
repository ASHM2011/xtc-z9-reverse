package com.applisto.appcloner.classes.secondary.floating;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.applisto.appcloner.classes.secondary.util.Log;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class AbstractTouchListener implements View.OnTouchListener {
    private static final String TAG = AbstractTouchListener.class.getSimpleName();
    private long mActionDownTimestamp;
    final Context mContext;
    private int mDragThreshold;
    final FloatingWindowManager mFloatingWindowManager;
    private final Handler mHandler = new Handler();
    private boolean mIgnoreNextClick;
    Rect mOriginalRect;
    Float mX;
    Float mY;

    protected abstract void setRect(MotionEvent motionEvent, boolean z);

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractTouchListener(Context context, FloatingWindowManager floatingWindowManager) {
        this.mContext = context;
        this.mFloatingWindowManager = floatingWindowManager;
        this.mDragThreshold = this.mFloatingWindowManager.dp2px(8.0f);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(final View v, MotionEvent event) {
        Float f;
        long now = System.currentTimeMillis();
        int action = event.getAction();
        if (action == 0 || action == 5) {
            final float x = event.getX();
            final float y = event.getY();
            if (isTargetTouch(x, y)) {
                this.mX = Float.valueOf(x);
                this.mY = Float.valueOf(y);
                this.mOriginalRect = this.mFloatingWindowManager.getRect();
            }
            this.mActionDownTimestamp = now;
            this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.floating.-$$Lambda$AbstractTouchListener$218Eh5DjV02U3yajaOiX7yuIduU
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractTouchListener.this.lambda$onTouch$0$AbstractTouchListener(v, x, y);
                }
            }, ViewConfiguration.getLongPressTimeout());
        } else if (action == 3 || action == 1 || action == 6) {
            this.mHandler.removeCallbacksAndMessages(null);
            Float f2 = this.mX;
            if (f2 != null && this.mY != null) {
                float dx = Math.abs(f2.floatValue() - event.getX());
                float dy = Math.abs(this.mY.floatValue() - event.getY());
                int i = this.mDragThreshold;
                if (dx > i || dy > i) {
                    setRect(event, false);
                }
                if (now - this.mActionDownTimestamp < 200) {
                    maybeCallOnClick(this.mX.floatValue(), this.mY.floatValue());
                }
                this.mX = null;
                this.mY = null;
            } else {
                maybeCallOnClick(event.getX(), event.getY());
            }
        } else if (action == 2 && (f = this.mX) != null && this.mY != null) {
            float dx2 = Math.abs(f.floatValue() - event.getX());
            float dy2 = Math.abs(this.mY.floatValue() - event.getY());
            int i2 = this.mDragThreshold;
            if (dx2 > i2 || dy2 > i2) {
                this.mHandler.removeCallbacksAndMessages(null);
                setRect(event, true);
            }
        }
        return true;
    }

    public /* synthetic */ void lambda$onTouch$0$AbstractTouchListener(View v, float x, float y) {
        this.mIgnoreNextClick = true;
        try {
            v.performHapticFeedback(0, 3);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
        onLongClick(x, y);
    }

    private void maybeCallOnClick(float x, float y) {
        if (!this.mIgnoreNextClick) {
            onClick(x, y);
        } else {
            this.mIgnoreNextClick = false;
        }
    }

    protected boolean isTargetTouch(float x, float y) {
        return true;
    }

    protected void onClick(float x, float y) {
    }

    protected void onLongClick(float x, float y) {
    }
}
