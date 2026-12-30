package com.applisto.appcloner.classes.secondary.floating;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class TouchViewMinimized extends View {
    private static final String TAG = TouchViewMinimized.class.getSimpleName();
    private int mAlpha;
    private Bitmap mAppIcon;
    private Paint mAppIconPaint;
    private Paint mCirclePaint;
    private RectF mDstRect;
    private FloatingWindowManager mFloatingWindowManager;

    public TouchViewMinimized(Context context, FloatingWindowManager floatingWindowManager) {
        super(context);
        this.mDstRect = new RectF();
        try {
            setLayerType(1, null);
            this.mFloatingWindowManager = floatingWindowManager;
            this.mCirclePaint = new Paint();
            this.mCirclePaint.setAntiAlias(true);
            this.mCirclePaint.setColor(-1);
            this.mCirclePaint.setStyle(Paint.Style.FILL);
            int shadowMargin = floatingWindowManager.dp2px(8.0f);
            this.mCirclePaint.setShadowLayer(shadowMargin / 2.0f, shadowMargin / 8.0f, shadowMargin / 8.0f, 1610612736);
            this.mAppIconPaint = new Paint();
            this.mAppIconPaint.setAntiAlias(true);
            this.mAppIconPaint.setFilterBitmap(true);
            this.mAppIconPaint.setDither(true);
            PackageManager pm = context.getPackageManager();
            PackageInfo pi = pm.getPackageInfo(context.getPackageName(), 0);
            this.mAppIcon = Utils.drawableToBitmap(pi.applicationInfo.loadIcon(pm));
            setOnTouchListener(new TouchListenerMinimized(context, floatingWindowManager));
            post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.floating.TouchViewMinimized.1
                @Override // java.lang.Runnable
                public void run() {
                    TouchViewMinimized.this.mAlpha += 10;
                    TouchViewMinimized.this.invalidate();
                    if (TouchViewMinimized.this.mAlpha < 255) {
                        TouchViewMinimized.this.postDelayed(this, 1L);
                    }
                }
            });
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.mAppIcon != null) {
            int w = getWidth();
            int padding = this.mFloatingWindowManager.mMinimizedPadding;
            int circleSize = w - (padding * 2);
            canvas.drawCircle((circleSize / 2) + padding, (circleSize / 2) + padding, circleSize / 2, this.mCirclePaint);
            float iconSize = w - (padding * 4.5f);
            RectF rectF = this.mDstRect;
            rectF.left = (w - iconSize) / 2.0f;
            rectF.top = (w - iconSize) / 2.0f;
            rectF.right = rectF.left + iconSize;
            RectF rectF2 = this.mDstRect;
            rectF2.bottom = rectF2.top + iconSize;
            Paint paint = this.mAppIconPaint;
            int i = this.mAlpha;
            if (i > 255) {
                i = 255;
            }
            paint.setAlpha(i);
            canvas.drawBitmap(this.mAppIcon, (Rect) null, this.mDstRect, this.mAppIconPaint);
        }
    }
}
