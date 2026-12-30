package io.github.controlwear.virtual.joystick.android;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class JoystickView extends View implements Runnable {
    public static int BUTTON_DIRECTION_BOTH = 0;
    private static final int DEFAULT_ALPHA_BORDER = 255;
    private static final boolean DEFAULT_AUTO_RECENTER_BUTTON = true;
    private static final int DEFAULT_BACKGROUND_COLOR = 0;
    private static final boolean DEFAULT_BUTTON_STICK_TO_BORDER = false;
    private static final int DEFAULT_COLOR_BORDER = 0;
    private static final int DEFAULT_COLOR_BUTTON = -16777216;
    private static final boolean DEFAULT_FIXED_CENTER = true;
    private static final int DEFAULT_LOOP_INTERVAL = 50;
    private static final int DEFAULT_SIZE = 200;
    private static final int DEFAULT_WIDTH_BORDER = 3;
    private static final int MOVE_TOLERANCE = 10;
    private boolean mAutoReCenterButton;
    private float mBackgroundRadius;
    private float mBackgroundSizeRatio;
    private int mBorderAlpha;
    private int mBorderRadius;
    private Bitmap mButtonBitmap;
    private int mButtonDirection;
    private int mButtonRadius;
    private float mButtonSizeRatio;
    private boolean mButtonStickToBorder;
    private OnMoveListener mCallback;
    private int mCenterX;
    private int mCenterY;
    private boolean mEnabled;
    private boolean mFixedCenter;
    private int mFixedCenterX;
    private int mFixedCenterY;
    private final Handler mHandlerMultipleLongPress;
    private long mLoopInterval;
    private int mMoveTolerance;
    private OnMultipleLongPressListener mOnMultipleLongPressListener;
    private Paint mPaintBackground;
    private Paint mPaintBitmapButton;
    private Paint mPaintCircleBorder;
    private Paint mPaintCircleButton;
    private int mPosX;
    private int mPosY;
    private Runnable mRunnableMultipleLongPress;
    private Thread mThread;

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public interface OnMoveListener {
        void onMove(int i, int i2);
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public interface OnMultipleLongPressListener {
        void onMultipleLongPress();
    }

    public JoystickView(Context context) {
        this(context, null);
    }

    public JoystickView(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs);
    }

    public JoystickView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Throwable th;
        this.mPosX = 0;
        this.mPosY = 0;
        this.mCenterX = 0;
        this.mCenterY = 0;
        this.mFixedCenterX = 0;
        this.mFixedCenterY = 0;
        this.mLoopInterval = 50L;
        this.mThread = new Thread(this);
        this.mHandlerMultipleLongPress = new Handler();
        this.mButtonDirection = 0;
        TypedArray styledAttributes = context.getTheme().obtainStyledAttributes(attrs, R.styleable.JoystickView, 0, 0);
        try {
            int buttonColor = styledAttributes.getColor(R.styleable.JoystickView_JV_buttonColor, DEFAULT_COLOR_BUTTON);
            try {
                int borderColor = styledAttributes.getColor(R.styleable.JoystickView_JV_borderColor, 0);
                try {
                    this.mBorderAlpha = styledAttributes.getInt(R.styleable.JoystickView_JV_borderAlpha, DEFAULT_ALPHA_BORDER);
                    int backgroundColor = styledAttributes.getColor(R.styleable.JoystickView_JV_backgroundColor, 0);
                    try {
                        int borderWidth = styledAttributes.getDimensionPixelSize(R.styleable.JoystickView_JV_borderWidth, 3);
                        try {
                            this.mFixedCenter = styledAttributes.getBoolean(R.styleable.JoystickView_JV_fixedCenter, true);
                            this.mAutoReCenterButton = styledAttributes.getBoolean(R.styleable.JoystickView_JV_autoReCenterButton, true);
                            this.mButtonStickToBorder = styledAttributes.getBoolean(R.styleable.JoystickView_JV_buttonStickToBorder, false);
                            Drawable buttonDrawable = styledAttributes.getDrawable(R.styleable.JoystickView_JV_buttonImage);
                            try {
                                this.mEnabled = styledAttributes.getBoolean(R.styleable.JoystickView_JV_enabled, true);
                                this.mButtonSizeRatio = styledAttributes.getFraction(R.styleable.JoystickView_JV_buttonSizeRatio, 1, 1, 0.25f);
                                this.mBackgroundSizeRatio = styledAttributes.getFraction(R.styleable.JoystickView_JV_backgroundSizeRatio, 1, 1, 0.75f);
                                this.mButtonDirection = styledAttributes.getInteger(R.styleable.JoystickView_JV_buttonDirection, BUTTON_DIRECTION_BOTH);
                                styledAttributes.recycle();
                                this.mPaintCircleButton = new Paint();
                                this.mPaintCircleButton.setAntiAlias(true);
                                this.mPaintCircleButton.setColor(buttonColor);
                                this.mPaintCircleButton.setStyle(Paint.Style.FILL);
                                if (buttonDrawable != null && (buttonDrawable instanceof BitmapDrawable)) {
                                    this.mButtonBitmap = ((BitmapDrawable) buttonDrawable).getBitmap();
                                    this.mPaintBitmapButton = new Paint();
                                }
                                this.mPaintCircleBorder = new Paint();
                                this.mPaintCircleBorder.setAntiAlias(true);
                                this.mPaintCircleBorder.setColor(borderColor);
                                this.mPaintCircleBorder.setStyle(Paint.Style.STROKE);
                                this.mPaintCircleBorder.setStrokeWidth(borderWidth);
                                if (borderColor != 0) {
                                    this.mPaintCircleBorder.setAlpha(this.mBorderAlpha);
                                }
                                this.mPaintBackground = new Paint();
                                this.mPaintBackground.setAntiAlias(true);
                                this.mPaintBackground.setColor(backgroundColor);
                                this.mPaintBackground.setStyle(Paint.Style.FILL);
                                this.mRunnableMultipleLongPress = new Runnable() { // from class: io.github.controlwear.virtual.joystick.android.JoystickView.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (JoystickView.this.mOnMultipleLongPressListener != null) {
                                            JoystickView.this.mOnMultipleLongPressListener.onMultipleLongPress();
                                        }
                                    }
                                };
                            } catch (Throwable th2) {
                                th = th2;
                                styledAttributes.recycle();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    private void initPosition() {
        int width = getWidth() / 2;
        this.mPosX = width;
        this.mCenterX = width;
        this.mFixedCenterX = width;
        int width2 = getWidth() / 2;
        this.mPosY = width2;
        this.mCenterY = width2;
        this.mFixedCenterY = width2;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.drawCircle(this.mFixedCenterX, this.mFixedCenterY, this.mBackgroundRadius, this.mPaintBackground);
        canvas.drawCircle(this.mFixedCenterX, this.mFixedCenterY, this.mBorderRadius, this.mPaintCircleBorder);
        Bitmap bitmap = this.mButtonBitmap;
        if (bitmap != null) {
            int i = (this.mPosX + this.mFixedCenterX) - this.mCenterX;
            int i2 = this.mButtonRadius;
            canvas.drawBitmap(bitmap, i - i2, ((this.mPosY + this.mFixedCenterY) - this.mCenterY) - i2, this.mPaintBitmapButton);
            return;
        }
        canvas.drawCircle((this.mPosX + this.mFixedCenterX) - this.mCenterX, (this.mPosY + this.mFixedCenterY) - this.mCenterY, this.mButtonRadius, this.mPaintCircleButton);
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldW, int oldH) {
        super.onSizeChanged(w, h, oldW, oldH);
        initPosition();
        int d = Math.min(w, h);
        this.mButtonRadius = (int) ((d / 2) * this.mButtonSizeRatio);
        this.mBorderRadius = (int) ((d / 2) * this.mBackgroundSizeRatio);
        this.mBackgroundRadius = this.mBorderRadius - (this.mPaintCircleBorder.getStrokeWidth() / 2.0f);
        Bitmap bitmap = this.mButtonBitmap;
        if (bitmap != null) {
            int i = this.mButtonRadius;
            this.mButtonBitmap = Bitmap.createScaledBitmap(bitmap, i * 2, i * 2, true);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int d = Math.min(measure(widthMeasureSpec), measure(heightMeasureSpec));
        setMeasuredDimension(d, d);
    }

    private int measure(int measureSpec) {
        if (View.MeasureSpec.getMode(measureSpec) == 0) {
            return DEFAULT_SIZE;
        }
        return View.MeasureSpec.getSize(measureSpec);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        OnMoveListener onMoveListener;
        if (this.mEnabled) {
            this.mPosY = this.mButtonDirection < 0 ? this.mCenterY : (int) event.getY();
            this.mPosX = this.mButtonDirection > 0 ? this.mCenterX : (int) event.getX();
            if (event.getAction() == 1) {
                this.mThread.interrupt();
                if (this.mAutoReCenterButton) {
                    resetButtonPosition();
                    OnMoveListener onMoveListener2 = this.mCallback;
                    if (onMoveListener2 != null) {
                        onMoveListener2.onMove(getAngle(), getStrength());
                    }
                }
            }
            if (event.getAction() == 0) {
                Thread thread = this.mThread;
                if (thread != null && thread.isAlive()) {
                    this.mThread.interrupt();
                }
                this.mThread = new Thread(this);
                this.mThread.start();
                OnMoveListener onMoveListener3 = this.mCallback;
                if (onMoveListener3 != null) {
                    onMoveListener3.onMove(getAngle(), getStrength());
                }
            }
            int actionMasked = event.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 2) {
                    this.mMoveTolerance--;
                    if (this.mMoveTolerance == 0) {
                        this.mHandlerMultipleLongPress.removeCallbacks(this.mRunnableMultipleLongPress);
                    }
                } else if (actionMasked == 5) {
                    if (event.getPointerCount() == 2) {
                        this.mHandlerMultipleLongPress.postDelayed(this.mRunnableMultipleLongPress, ViewConfiguration.getLongPressTimeout() * 2);
                        this.mMoveTolerance = 10;
                    }
                } else if (actionMasked == 6 && event.getPointerCount() == 2) {
                    this.mHandlerMultipleLongPress.removeCallbacks(this.mRunnableMultipleLongPress);
                }
            } else if (!this.mFixedCenter) {
                this.mCenterX = this.mPosX;
                this.mCenterY = this.mPosY;
            }
            int i = this.mPosX;
            int i2 = this.mCenterX;
            int i3 = (i - i2) * (i - i2);
            int i4 = this.mPosY;
            int i5 = this.mCenterY;
            double abs = Math.sqrt(i3 + ((i4 - i5) * (i4 - i5)));
            if (abs > this.mBorderRadius || (this.mButtonStickToBorder && abs != 0.0d)) {
                int i6 = this.mPosX;
                int i7 = this.mCenterX;
                int i8 = this.mBorderRadius;
                double d = (i6 - i7) * i8;
                Double.isNaN(d);
                double d2 = i7;
                Double.isNaN(d2);
                this.mPosX = (int) ((d / abs) + d2);
                int i9 = this.mPosY;
                int i10 = this.mCenterY;
                double d3 = (i9 - i10) * i8;
                Double.isNaN(d3);
                double d4 = i10;
                Double.isNaN(d4);
                this.mPosY = (int) ((d3 / abs) + d4);
            }
            if (!this.mAutoReCenterButton && (onMoveListener = this.mCallback) != null) {
                onMoveListener.onMove(getAngle(), getStrength());
            }
            invalidate();
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getAngle() {
        int angle = (int) Math.toDegrees(Math.atan2(this.mCenterY - this.mPosY, this.mPosX - this.mCenterX));
        return angle < 0 ? angle + 360 : angle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getStrength() {
        int i = this.mPosX;
        int i2 = this.mCenterX;
        int i3 = (i - i2) * (i - i2);
        int i4 = this.mPosY;
        int i5 = this.mCenterY;
        double d = this.mBorderRadius;
        Double.isNaN(d);
        return (int) ((Math.sqrt(i3 + ((i4 - i5) * (i4 - i5))) * 100.0d) / d);
    }

    public void resetButtonPosition() {
        this.mPosX = this.mCenterX;
        this.mPosY = this.mCenterY;
    }

    public int getButtonDirection() {
        return this.mButtonDirection;
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return this.mEnabled;
    }

    public float getButtonSizeRatio() {
        return this.mButtonSizeRatio;
    }

    public float getmBackgroundSizeRatio() {
        return this.mBackgroundSizeRatio;
    }

    public boolean isAutoReCenterButton() {
        return this.mAutoReCenterButton;
    }

    public boolean isButtonStickToBorder() {
        return this.mButtonStickToBorder;
    }

    public int getNormalizedX() {
        if (getWidth() == 0) {
            return DEFAULT_LOOP_INTERVAL;
        }
        return Math.round(((this.mPosX - this.mButtonRadius) * 100.0f) / (getWidth() - (this.mButtonRadius * 2)));
    }

    public int getNormalizedY() {
        if (getHeight() == 0) {
            return DEFAULT_LOOP_INTERVAL;
        }
        return Math.round(((this.mPosY - this.mButtonRadius) * 100.0f) / (getHeight() - (this.mButtonRadius * 2)));
    }

    public int getBorderAlpha() {
        return this.mBorderAlpha;
    }

    public void setButtonDrawable(Drawable d) {
        if (d != null && (d instanceof BitmapDrawable)) {
            this.mButtonBitmap = ((BitmapDrawable) d).getBitmap();
            int i = this.mButtonRadius;
            if (i != 0) {
                this.mButtonBitmap = Bitmap.createScaledBitmap(this.mButtonBitmap, i * 2, i * 2, true);
            }
            if (this.mPaintBitmapButton != null) {
                this.mPaintBitmapButton = new Paint();
            }
        }
    }

    public void setButtonColor(int color) {
        this.mPaintCircleButton.setColor(color);
        invalidate();
    }

    public void setBorderColor(int color) {
        this.mPaintCircleBorder.setColor(color);
        if (color != 0) {
            this.mPaintCircleBorder.setAlpha(this.mBorderAlpha);
        }
        invalidate();
    }

    public void setBorderAlpha(int alpha) {
        this.mBorderAlpha = alpha;
        this.mPaintCircleBorder.setAlpha(alpha);
        invalidate();
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        this.mPaintBackground.setColor(color);
        invalidate();
    }

    public void setBorderWidth(int width) {
        this.mPaintCircleBorder.setStrokeWidth(width);
        this.mBackgroundRadius = this.mBorderRadius - (width / 2.0f);
        invalidate();
    }

    public void setOnMoveListener(OnMoveListener l) {
        setOnMoveListener(l, DEFAULT_LOOP_INTERVAL);
    }

    public void setOnMoveListener(OnMoveListener l, int loopInterval) {
        this.mCallback = l;
        this.mLoopInterval = loopInterval;
    }

    public void setOnMultiLongPressListener(OnMultipleLongPressListener l) {
        this.mOnMultipleLongPressListener = l;
    }

    public void setFixedCenter(boolean fixedCenter) {
        if (fixedCenter) {
            initPosition();
        }
        this.mFixedCenter = fixedCenter;
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        this.mEnabled = enabled;
    }

    public void setButtonSizeRatio(float newRatio) {
        if ((newRatio <= 1.0f) & (newRatio > 0.0f)) {
            this.mButtonSizeRatio = newRatio;
        }
    }

    public void setBackgroundSizeRatio(float newRatio) {
        if ((newRatio <= 1.0f) & (newRatio > 0.0f)) {
            this.mBackgroundSizeRatio = newRatio;
        }
    }

    public void setAutoReCenterButton(boolean b) {
        this.mAutoReCenterButton = b;
    }

    public void setButtonStickToBorder(boolean b) {
        this.mButtonStickToBorder = b;
    }

    public void setButtonDirection(int direction) {
        this.mButtonDirection = direction;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (!Thread.interrupted()) {
            post(new Runnable() { // from class: io.github.controlwear.virtual.joystick.android.JoystickView.2
                @Override // java.lang.Runnable
                public void run() {
                    if (JoystickView.this.mCallback != null) {
                        JoystickView.this.mCallback.onMove(JoystickView.this.getAngle(), JoystickView.this.getStrength());
                    }
                }
            });
            try {
                Thread.sleep(this.mLoopInterval);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}
