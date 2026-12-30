package com.applisto.appcloner.classes.secondary.floating;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Base64;
import android.view.View;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class OverlayView extends View {
    private static final Bitmap BITMAP_CLOSE_WHITE;
    private static final Bitmap BITMAP_MAXIMIZE_WHITE;
    public static final int HEADER_COLOR_HAS_FOCUS = -14575885;
    public static final int HEADER_COLOR_HAS_NO_FOCUS = -6710887;
    private Bitmap mAppIcon;
    private Paint mAppIconPaint;
    private String mAppName;
    private int mAppNameOffsetX;
    private int mAppNameOffsetY;
    private Paint mAppNamePaint;
    private ColorFilter mBlackIconColorFilter;
    private Paint mButtonsPaint;
    private RectF mDst;
    private FloatingWindowManager mFloatingWindowManager;
    private int mHeaderBottomOffsetY;
    private Integer mHeaderColor;
    private boolean mHeaderColorBright;
    private int mHeaderHeight;
    private Paint mHeaderPaint;
    private Bitmap mShadowBitmap;
    private float mShadowFixOffset;
    private float mShadowMargin;
    private Paint mShadowPaint;
    private Rect mTextBounds;
    private Paint mTransparentPaint;
    private static final String TAG = OverlayView.class.getSimpleName();
    private static final byte[] BYTES_IC_MAXIMIZE_WHITE = Base64.decode("iVBORw0KGgoAAAANSUhEUgAAAFQAAABUCAYAAAAcaxDBAAAABGdBTUEAALGPC/xhBQAAACBjSFJNAAB6JgAAgIQAAPoAAACA6AAAdTAAAOpgAAA6mAAAF3CculE8AAAABmJLR0QAAAAAAAD5Q7t/AAAACXBIWXMAAAsSAAALEgHS3X78AAAApElEQVR42u3bQQpCIRRA0W+0/y3bvEEEXjM+5yzggRcHonhdAAAAAAAA8NlYHTDnnKcXURpjLDV5nF7A3QgaEzQmaEzQmKCx587hq0eQXXYe9ezQmKAxQWOCxgSNCRoTNCZoTNCYoDFBY4LGBI0JGhM0tvU+9G5PzN+wQ2OCxgSNCRoTNCYoAAAn+LTwxqeFPyNoTNCYoDFBY4ICAAAAAADAj70AJTAQST2Ymn0AAAAASUVORK5CYII=", 0);
    private static final byte[] BYTES_IC_CLOSE_WHITE = Base64.decode("iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAQAAABIkb+zAAABe0lEQVR42u2a0ZGDMAwF\n3cCRcgidQwPkyglp4OWHD4Y7HIMlWcq8LSCzywDBGqVECCGEEEIIIYSQInDDhF7llweM\n+NHX/wXwlE/AgBeAGZ2+PuQTVn0AeKglbPSFEzb6egk7fcGEnb5WAib8ZalP+EcfACb5\ngB6LfMKB/lPlPSefYKovn2CuL5vQRF8uoZl+NuEeQj+llHCvSWiuX5fgQv96ghv9awmu\n9LMJQwj9VaowwaV+eYJb/bIE1/qfE9zr5xNC6Geu8yuIfiYhin5xgl/9ogTf+h8T/Otn\nE2Lohw8IfgsFf4iDv0aD/5EdfvMsOjNVK/1eZ6Zqpq8zUzXVd59Q9r3vNqH8uOIy4dxp\nq36m2lS/fqbaXN9VwvWjuouEuklD84T6Qcm5mao7/XMzVZf6zRJkp2zmCfJDQtMEnRmn\nYQJGnbPVwYUZ5QM6PMzWbWaV1bNdgt7C06y2ObdJ0Fs5m1UX/9CpL/0Z7C1GXrskhBBC\nCCGEEEK+hjcOigvTdYGzEwAAAABJRU5ErkJggg==", 0);

    static {
        byte[] bArr = BYTES_IC_MAXIMIZE_WHITE;
        BITMAP_MAXIMIZE_WHITE = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        byte[] bArr2 = BYTES_IC_CLOSE_WHITE;
        BITMAP_CLOSE_WHITE = BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length);
    }

    public OverlayView(Context context, FloatingWindowManager floatingWindowManager) {
        super(context);
        this.mDst = new RectF();
        this.mTextBounds = new Rect();
        this.mBlackIconColorFilter = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
        this.mFloatingWindowManager = floatingWindowManager;
        this.mHeaderHeight = this.mFloatingWindowManager.getHeaderHeight();
        this.mHeaderColor = this.mFloatingWindowManager.getHeaderColor();
        this.mHeaderPaint = new Paint();
        this.mAppIconPaint = new Paint();
        this.mAppIconPaint.setAntiAlias(true);
        this.mAppIconPaint.setFilterBitmap(true);
        this.mAppIconPaint.setDither(true);
        this.mAppNamePaint = new Paint();
        this.mAppNamePaint.setAntiAlias(true);
        this.mAppNamePaint.setTextSize(this.mHeaderHeight / 2);
        this.mButtonsPaint = new Paint();
        this.mButtonsPaint.setAntiAlias(true);
        this.mButtonsPaint.setFilterBitmap(true);
        this.mButtonsPaint.setDither(true);
        Integer num = this.mHeaderColor;
        if (num != null) {
            float l = luminance(num.intValue());
            if (l > 0.5f) {
                this.mHeaderColorBright = true;
            }
        }
        this.mAppNameOffsetX = this.mFloatingWindowManager.dp2px(8.0f);
        this.mAppNameOffsetY = this.mFloatingWindowManager.dp2px(1.0f);
        this.mHeaderBottomOffsetY = this.mFloatingWindowManager.dp2px(2.0f);
        this.mShadowPaint = new Paint();
        this.mShadowPaint.setColor(-16777216);
        this.mTransparentPaint = new Paint();
        this.mTransparentPaint.setColor(0);
        this.mTransparentPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.mShadowMargin = this.mFloatingWindowManager.dp2px(64.0f);
        this.mShadowFixOffset = -this.mFloatingWindowManager.dp2px(1.0f);
        try {
            PackageManager pm = context.getPackageManager();
            PackageInfo pi = pm.getPackageInfo(context.getPackageName(), 0);
            this.mAppIcon = Utils.drawableToBitmap(pi.applicationInfo.loadIcon(pm));
            this.mAppName = Utils.getAppName(context);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        Rect rect = this.mFloatingWindowManager.getRect();
        Bitmap bitmap = getShadowBitmap(rect);
        this.mDst.left = rect.left - this.mShadowMargin;
        this.mDst.top = (rect.top - this.mHeaderHeight) - this.mShadowMargin;
        this.mDst.right = rect.right + this.mShadowMargin;
        this.mDst.bottom = rect.bottom + this.mShadowMargin;
        this.mDst.right += this.mShadowFixOffset;
        this.mDst.bottom += this.mShadowFixOffset;
        ColorFilter colorFilter = null;
        canvas.drawBitmap(bitmap, (Rect) null, this.mDst, (Paint) null);
        boolean hasWindowFocus = this.mFloatingWindowManager.hasWindowFocus();
        this.mAppNamePaint.setColor((hasWindowFocus && this.mHeaderColorBright) ? -16777216 : -1);
        Paint paint = this.mButtonsPaint;
        if (hasWindowFocus && this.mHeaderColorBright) {
            colorFilter = this.mBlackIconColorFilter;
        }
        paint.setColorFilter(colorFilter);
        Paint paint2 = this.mHeaderPaint;
        if (hasWindowFocus) {
            Integer num = this.mHeaderColor;
            i = num != null ? num.intValue() : HEADER_COLOR_HAS_FOCUS;
        } else {
            i = HEADER_COLOR_HAS_NO_FOCUS;
        }
        paint2.setColor(i);
        canvas.drawRect(rect.left, rect.top - this.mHeaderHeight, rect.right, rect.top + this.mHeaderBottomOffsetY, this.mHeaderPaint);
        drawAppIcon(canvas, this.mAppIcon, rect);
        int buttonLeft = drawMaximizeButton(canvas, BITMAP_MAXIMIZE_WHITE, rect);
        drawCloseButton(canvas, BITMAP_CLOSE_WHITE, rect);
        drawAppName(canvas, this.mAppName, rect, buttonLeft);
    }

    private void drawAppIcon(Canvas canvas, Bitmap bitmap, Rect rect) {
        int size = (this.mHeaderHeight * 3) / 5;
        int baseX = rect.left;
        int i = rect.top;
        int i2 = this.mHeaderHeight;
        int baseY = i - i2;
        int x = (i2 - size) / 2;
        int y = (i2 - size) / 2;
        Rect dstRect = new Rect(baseX + x, baseY + y, baseX + x + size, baseY + y + size);
        canvas.drawBitmap(bitmap, (Rect) null, dstRect, this.mAppIconPaint);
    }

    private void drawAppName(Canvas canvas, String appName, Rect rect, int buttonLeft) {
        int i = rect.top;
        int i2 = this.mHeaderHeight;
        int baseY = i - i2;
        int centerY = (i2 / 2) + baseY;
        this.mAppNamePaint.getTextBounds(appName, 0, appName.length(), this.mTextBounds);
        canvas.clipRect(0, 0, buttonLeft - this.mAppNameOffsetX, 100000);
        canvas.drawText(appName, rect.left + this.mHeaderHeight + this.mAppNameOffsetX, (centerY - this.mTextBounds.centerY()) + this.mAppNameOffsetY, this.mAppNamePaint);
    }

    private int drawMaximizeButton(Canvas canvas, Bitmap bitmap, Rect rect) {
        int size = (this.mHeaderHeight * 3) / 5;
        int baseX = (rect.right - this.mHeaderHeight) - ((size * 4) / 3);
        int i = rect.top;
        int i2 = this.mHeaderHeight;
        int baseY = i - i2;
        int x = (i2 - size) / 2;
        int y = (i2 - size) / 2;
        Rect dstRect = new Rect(baseX + x, baseY + y, baseX + x + size, baseY + y + size);
        canvas.drawBitmap(bitmap, (Rect) null, dstRect, this.mButtonsPaint);
        return dstRect.left;
    }

    private void drawCloseButton(Canvas canvas, Bitmap bitmap, Rect rect) {
        int size = (this.mHeaderHeight * 3) / 5;
        int baseX = rect.right - this.mHeaderHeight;
        int i = rect.top;
        int i2 = this.mHeaderHeight;
        int baseY = i - i2;
        int x = (i2 - size) / 2;
        int y = (i2 - size) / 2;
        Rect dstRect = new Rect(baseX + x, baseY + y, baseX + x + size, baseY + y + size);
        canvas.drawBitmap(bitmap, (Rect) null, dstRect, this.mButtonsPaint);
    }

    private Bitmap getShadowBitmap(Rect rect) {
        float shadowMargin = this.mShadowMargin;
        float w = rect.width();
        float h = rect.height() + this.mHeaderHeight;
        float shadowMargin2 = shadowMargin / 3.0f;
        int bw = Math.round((shadowMargin2 * 2.0f) + (w / 3.0f));
        int bh = Math.round((shadowMargin2 * 2.0f) + (h / 3.0f));
        Bitmap bitmap = this.mShadowBitmap;
        if (bitmap != null && (bitmap.getWidth() != bw || this.mShadowBitmap.getHeight() != bh)) {
            this.mShadowBitmap.recycle();
            this.mShadowBitmap = null;
        }
        if (this.mShadowBitmap == null) {
            this.mShadowPaint.setShadowLayer(shadowMargin2 / 2.0f, shadowMargin2 / 8.0f, shadowMargin2 / 8.0f, 1610612736);
            this.mShadowBitmap = Bitmap.createBitmap(bw, bh, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.mShadowBitmap);
            canvas.drawRect(shadowMargin2, shadowMargin2, bw - shadowMargin2, bh - shadowMargin2, this.mShadowPaint);
            canvas.drawRect(shadowMargin2, shadowMargin2, bw - shadowMargin2, bh - shadowMargin2, this.mTransparentPaint);
        }
        return this.mShadowBitmap;
    }

    public static float luminance(int color) {
        double red = Color.red(color);
        Double.isNaN(red);
        double red2 = red / 255.0d;
        double red3 = red2 < 0.03928d ? red2 / 12.92d : Math.pow((red2 + 0.055d) / 1.055d, 2.4d);
        double green = Color.green(color);
        Double.isNaN(green);
        double green2 = green / 255.0d;
        double green3 = green2 < 0.03928d ? green2 / 12.92d : Math.pow((green2 + 0.055d) / 1.055d, 2.4d);
        double blue = Color.blue(color);
        Double.isNaN(blue);
        double blue2 = blue / 255.0d;
        return (float) ((0.2126d * red3) + (0.7152d * green3) + (0.0722d * (blue2 < 0.03928d ? blue2 / 12.92d : Math.pow((0.055d + blue2) / 1.055d, 2.4d))));
    }
}
