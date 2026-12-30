package com.applisto.appcloner.classes.secondary.floating;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class TouchListenerRight extends AbstractTouchListener {
    /* JADX INFO: Access modifiers changed from: package-private */
    public TouchListenerRight(Context context, FloatingWindowManager floatingWindowManager) {
        super(context, floatingWindowManager);
    }

    @Override // com.applisto.appcloner.classes.secondary.floating.AbstractTouchListener
    protected void setRect(MotionEvent event, boolean moving) {
        float x = event.getX();
        float dx = x - this.mX.floatValue();
        Rect rect = new Rect(this.mOriginalRect);
        rect.right = (int) (rect.right + dx);
        this.mFloatingWindowManager.setRect(rect, moving);
    }
}
