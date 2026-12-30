package com.applisto.appcloner.classes.secondary.util;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ZoomableImageViewHelper {
    private float mAfterScaleDrawableHeight;
    private float mAfterScaleDrawableWidth;
    private GestureDetector mDoubleTapDetector;
    private final ImageView mImageView;
    private ScaleGestureDetector mScaleDetector;
    private int mViewHeight;
    private int mViewWidth;
    private float mMaxScale = 5.0f;
    private float mMinScale = 1.0f;
    private float mCurrentScale = 1.0f;
    private State mState = State.INIT;
    private Matrix mMatrix = new Matrix();
    private float[] mFinalTransformation = new float[9];
    private PointF mLast = new PointF();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public enum State {
        INIT,
        DRAG,
        ZOOM
    }

    public ZoomableImageViewHelper(ImageView imageView) {
        this.mImageView = imageView;
    }

    public void install() {
        this.mImageView.setClickable(false);
        this.mImageView.setScaleType(ImageView.ScaleType.MATRIX);
        this.mScaleDetector = new ScaleGestureDetector(this.mImageView.getContext(), new ScaleListener());
        this.mDoubleTapDetector = new GestureDetector(this.mImageView.getContext(), new GestureListener());
        this.mImageView.setOnTouchListener(new View.OnTouchListener() { // from class: com.applisto.appcloner.classes.secondary.util.-$$Lambda$ZoomableImageViewHelper$66hiQa1YiCgoNZi6O97WS0BcXxE
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ZoomableImageViewHelper.this.lambda$install$0$ZoomableImageViewHelper(view, motionEvent);
            }
        });
        this.mImageView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.applisto.appcloner.classes.secondary.util.-$$Lambda$ZoomableImageViewHelper$JssnMmUgbmh0AbanX82-6Bf-uv4
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                ZoomableImageViewHelper.this.lambda$install$1$ZoomableImageViewHelper(view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    public /* synthetic */ boolean lambda$install$0$ZoomableImageViewHelper(View v, MotionEvent event) {
        return onTouchEvent(event);
    }

    public /* synthetic */ void lambda$install$1$ZoomableImageViewHelper(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        this.mViewWidth = right - left;
        this.mViewHeight = bottom - top;
        if (hasDrawable()) {
            resetImage();
        }
    }

    private boolean onTouchEvent(MotionEvent event) {
        ViewParent parent = this.mImageView.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        this.mScaleDetector.onTouchEvent(event);
        this.mDoubleTapDetector.onTouchEvent(event);
        PointF current = new PointF(event.getX(), event.getY());
        int action = event.getAction();
        if (action != 0) {
            if (action == 1) {
                this.mState = State.INIT;
            } else if (action != 2) {
                if (action == 6) {
                    this.mState = State.INIT;
                }
            } else if (this.mState == State.DRAG) {
                drag(current);
                this.mLast.set(current);
            }
        } else {
            this.mLast.set(current);
            this.mState = State.DRAG;
        }
        this.mImageView.setImageMatrix(this.mMatrix);
        this.mImageView.invalidate();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetImage() {
        float scale = getScaleForDrawable();
        this.mMatrix.setScale(scale, scale);
        Drawable drawable = this.mImageView.getDrawable();
        float marginY = (this.mViewHeight - (drawable.getIntrinsicHeight() * scale)) / 2.0f;
        float marginX = (this.mViewWidth - (drawable.getIntrinsicWidth() * scale)) / 2.0f;
        this.mMatrix.postTranslate(marginX, marginY);
        this.mAfterScaleDrawableWidth = this.mViewWidth - (marginX * 2.0f);
        this.mAfterScaleDrawableHeight = this.mViewHeight - (2.0f * marginY);
        this.mImageView.setImageMatrix(this.mMatrix);
    }

    public float getMaxScale() {
        return this.mMaxScale;
    }

    public void setMaxScale(float maxScale) {
        this.mMaxScale = maxScale;
    }

    public float getMinScale() {
        return this.mMinScale;
    }

    public void setMinScale(float minScale) {
        this.mMinScale = minScale;
    }

    public float getCurrentScale() {
        return this.mCurrentScale;
    }

    public void setCurrentScale(float currentScale) {
        this.mCurrentScale = currentScale;
    }

    private void drag(PointF current) {
        float deltaX = getMoveDraggingDelta(current.x - this.mLast.x, this.mViewWidth, this.mAfterScaleDrawableWidth * this.mCurrentScale);
        float deltaY = getMoveDraggingDelta(current.y - this.mLast.y, this.mViewHeight, this.mAfterScaleDrawableHeight * this.mCurrentScale);
        this.mMatrix.postTranslate(deltaX, deltaY);
        limitDrag();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scale(float focusX, float focusY, float scaleFactor) {
        float lastScale = this.mCurrentScale;
        float newScale = lastScale * scaleFactor;
        float f = this.mMaxScale;
        if (newScale > f) {
            this.mCurrentScale = f;
            scaleFactor = f / lastScale;
        } else {
            float f2 = this.mMinScale;
            if (newScale < f2) {
                this.mCurrentScale = f2;
                scaleFactor = f2 / lastScale;
            } else {
                this.mCurrentScale = newScale;
            }
        }
        if (requireCentering()) {
            this.mMatrix.postScale(scaleFactor, scaleFactor, this.mViewWidth / 2.0f, this.mViewHeight / 2.0f);
        } else {
            this.mMatrix.postScale(scaleFactor, scaleFactor, focusX, focusY);
        }
        limitDrag();
    }

    private void limitDrag() {
        this.mMatrix.getValues(this.mFinalTransformation);
        float[] fArr = this.mFinalTransformation;
        float finalXTransformation = fArr[2];
        float finalYTransformation = fArr[5];
        float deltaX = getScaleDraggingDelta(finalXTransformation, this.mViewWidth, this.mAfterScaleDrawableWidth * this.mCurrentScale);
        float deltaY = getScaleDraggingDelta(finalYTransformation, this.mViewHeight, this.mAfterScaleDrawableHeight * this.mCurrentScale);
        this.mMatrix.postTranslate(deltaX, deltaY);
    }

    private float getScaleDraggingDelta(float delta, float viewSize, float contentSize) {
        float minTrans = 0.0f;
        float maxTrans = 0.0f;
        if (contentSize <= viewSize) {
            maxTrans = viewSize - contentSize;
        } else {
            minTrans = viewSize - contentSize;
        }
        if (delta < minTrans) {
            return minTrans - delta;
        }
        if (delta > maxTrans) {
            return maxTrans - delta;
        }
        return 0.0f;
    }

    private float getMoveDraggingDelta(float delta, float viewSize, float contentSize) {
        if (contentSize <= viewSize) {
            return 0.0f;
        }
        return delta;
    }

    private float getScaleForDrawable() {
        Drawable drawable = this.mImageView.getDrawable();
        float scaleX = this.mViewWidth / drawable.getIntrinsicWidth();
        float scaleY = this.mViewHeight / drawable.getIntrinsicHeight();
        return Math.min(scaleX, scaleY);
    }

    private boolean hasDrawable() {
        return (this.mImageView.getDrawable() == null || this.mImageView.getDrawable().getIntrinsicWidth() == 0 || this.mImageView.getDrawable().getIntrinsicHeight() == 0) ? false : true;
    }

    private boolean requireCentering() {
        float f = this.mAfterScaleDrawableWidth;
        float f2 = this.mCurrentScale;
        return f * f2 <= ((float) this.mViewWidth) || this.mAfterScaleDrawableHeight * f2 <= ((float) this.mViewHeight);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isZoom() {
        return this.mCurrentScale != 1.0f;
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    private class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private ScaleListener() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector detector) {
            ZoomableImageViewHelper.this.mState = State.ZOOM;
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            ZoomableImageViewHelper.this.scale(detector.getFocusX(), detector.getFocusY(), detector.getScaleFactor());
            return true;
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    private class GestureListener extends GestureDetector.SimpleOnGestureListener {
        private GestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e) {
            if (ZoomableImageViewHelper.this.isZoom()) {
                ZoomableImageViewHelper.this.resetImage();
                ZoomableImageViewHelper.this.mCurrentScale = 1.0f;
                ZoomableImageViewHelper.this.mState = State.INIT;
                return true;
            }
            ZoomableImageViewHelper.this.scale(e.getX(), e.getY(), ZoomableImageViewHelper.this.mMaxScale);
            return true;
        }
    }
}
