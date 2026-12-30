package com.applisto.appcloner.classes.secondary.floating;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.Utils;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class TouchListenerTop extends AbstractTouchListener {
    private static boolean sLongPressMessageShown;
    private Boolean mAdjustWidthFlag;
    private final int mCloseButtonX;
    private final int mHeaderHeight;
    private final int mMaximizeButtonX;
    private boolean mResizing;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TouchListenerTop(Context context, FloatingWindowManager floatingWindowManager) {
        super(context, floatingWindowManager);
        this.mHeaderHeight = this.mFloatingWindowManager.getHeaderHeight();
        int i = this.mHeaderHeight;
        this.mCloseButtonX = i;
        int size = (i * 3) / 5;
        this.mMaximizeButtonX = i + ((size * 4) / 3);
        if (floatingWindowManager.adjustWidthWhileResizingVertically()) {
            this.mAdjustWidthFlag = false;
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.floating.AbstractTouchListener
    protected boolean isTargetTouch(float x, float y) {
        Rect rect = this.mFloatingWindowManager.getRect();
        if (x < rect.width() - this.mMaximizeButtonX) {
            this.mResizing = y < ((float) this.mFloatingWindowManager.getResizeTouchMargin());
            return true;
        }
        return false;
    }

    @Override // com.applisto.appcloner.classes.secondary.floating.AbstractTouchListener
    protected void setRect(MotionEvent event, boolean moving) {
        if (this.mResizing) {
            setRectResize(event, moving);
        } else {
            setRectMove(event, moving);
        }
    }

    private void setRectResize(MotionEvent event, boolean moving) {
        Boolean bool;
        float y = event.getY();
        float dy = y - this.mY.floatValue();
        Rect rect = new Rect(this.mOriginalRect);
        rect.top = (int) (rect.top + dy);
        if (this.mAdjustWidthFlag != null) {
            this.mAdjustWidthFlag = Boolean.valueOf(!bool.booleanValue());
            if (this.mAdjustWidthFlag.booleanValue()) {
                rect.right++;
            }
        }
        this.mFloatingWindowManager.setRect(rect, moving);
    }

    private void setRectMove(MotionEvent event, boolean moving) {
        float x = event.getX();
        float y = event.getY();
        float dx = x - this.mX.floatValue();
        float dy = y - this.mY.floatValue();
        Rect rect = new Rect(this.mOriginalRect);
        rect.left = (int) (rect.left + dx);
        rect.top = (int) (rect.top + dy);
        rect.right = (int) (rect.right + dx);
        rect.bottom = (int) (rect.bottom + dy);
        this.mFloatingWindowManager.setRect(rect, moving);
    }

    @Override // com.applisto.appcloner.classes.secondary.floating.AbstractTouchListener
    protected void onClick(float x, float y) {
        handleEvent(x, y, false);
    }

    @Override // com.applisto.appcloner.classes.secondary.floating.AbstractTouchListener
    protected void onLongClick(float x, float y) {
        handleEvent(x, y, true);
    }

    private void handleEvent(float x, float y, boolean longClick) {
        Rect rect = this.mFloatingWindowManager.getRect();
        int width = rect.width();
        int resizeTouchMargin = this.mFloatingWindowManager.getResizeTouchMargin();
        if (y > resizeTouchMargin && y < this.mHeaderHeight + resizeTouchMargin) {
            if (x > width - this.mMaximizeButtonX && x < width - this.mCloseButtonX) {
                this.mFloatingWindowManager.onMaximize();
            } else if (x > width - this.mCloseButtonX && x < width) {
                if (longClick) {
                    this.mFloatingWindowManager.onExit();
                    return;
                }
                this.mFloatingWindowManager.onMinimize();
                if (!sLongPressMessageShown) {
                    String message = this.mFloatingWindowManager.mStringsProperties.getProperty("floating_app_long_press_exit_message").replace("%s", Utils.getAppName(this.mContext));
                    Toast.makeText(this.mContext, message, 1).show();
                    sLongPressMessageShown = true;
                }
            } else {
                this.mFloatingWindowManager.onRestoreIfPaused();
            }
        }
    }
}
