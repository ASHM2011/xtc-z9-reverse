package com.applisto.appcloner.classes.secondary.floating;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class TouchListenerBottom extends AbstractTouchListener {
    private Boolean mAdjustWidthFlag;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TouchListenerBottom(Context context, FloatingWindowManager floatingWindowManager) {
        super(context, floatingWindowManager);
        if (floatingWindowManager.adjustWidthWhileResizingVertically()) {
            this.mAdjustWidthFlag = false;
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.floating.AbstractTouchListener
    protected void setRect(MotionEvent event, boolean moving) {
        Boolean bool;
        float y = event.getY();
        float dy = y - this.mY.floatValue();
        Rect rect = new Rect(this.mOriginalRect);
        rect.bottom = (int) (rect.bottom + dy);
        if (this.mAdjustWidthFlag != null) {
            this.mAdjustWidthFlag = Boolean.valueOf(!bool.booleanValue());
            if (this.mAdjustWidthFlag.booleanValue()) {
                rect.right++;
            }
        }
        this.mFloatingWindowManager.setRect(rect, moving);
    }
}
