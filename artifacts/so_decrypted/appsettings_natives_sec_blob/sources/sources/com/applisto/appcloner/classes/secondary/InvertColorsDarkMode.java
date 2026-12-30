package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.TextureView;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import com.applisto.appcloner.classes.secondary.util.DecorViewConstructorHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener;
import com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class InvertColorsDarkMode extends ActivityViewVisitorLifecycleListener {
    private static final int KEY_TAG = 346548924;
    private static final int KEY_TAG_LAYER_PAINT = 346548925;
    private static final int KEY_TAG_LAYOUT_LISTENER = 346548927;
    private static Boolean sEnabled;
    private static Paint sPaint;
    private static int sSizeThreshold;
    private int mEndHour;
    private int mEndMinute;
    private boolean mExcludeWebViews;
    private boolean mSchedule;
    private int mStartHour;
    private int mStartMinute;
    private static final String TAG = InvertColorsDarkMode.class.getSimpleName();
    private static final Handler sHandler = new Handler();
    private static final Set<Canvas> sDrawBitmapCanvases = Collections.newSetFromMap(new WeakHashMap());

    public void install(Context context, boolean excludeWebViews, boolean schedule, String startTime, String endTime) {
        String str = TAG;
        Log.i(str, "install; excludeWebViews: " + excludeWebViews + ", schedule: " + schedule + ", startTime: " + startTime + ", endTime: " + endTime);
        this.mExcludeWebViews = excludeWebViews;
        this.mSchedule = schedule;
        if (schedule) {
            try {
                String[] arr = startTime.split(":");
                this.mStartHour = Integer.parseInt(arr[0]);
                this.mStartMinute = Integer.parseInt(arr[1]);
                String[] arr2 = endTime.split(":");
                this.mEndHour = Integer.parseInt(arr2[0]);
                this.mEndMinute = Integer.parseInt(arr2[1]);
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
        ColorMatrix inverted = new ColorMatrix(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        sPaint = new Paint();
        sPaint.setColorFilter(new ColorMatrixColorFilter(inverted));
        sSizeThreshold = Utils.dp2px(context, 64.0f);
        String str2 = TAG;
        Log.i(str2, "install; sSizeThreshold: " + sSizeThreshold);
        new DecorViewConstructorHook() { // from class: com.applisto.appcloner.classes.secondary.InvertColorsDarkMode.1
            @Override // com.applisto.appcloner.classes.secondary.util.DecorViewConstructorHook
            protected void onDecorViewConstructed(View decorView) {
                String str3 = InvertColorsDarkMode.TAG;
                Log.i(str3, "onDecorViewConstructed; decorView: " + decorView + ", sSchedule: " + InvertColorsDarkMode.this.mSchedule);
                InvertColorsDarkMode.invertColors(decorView);
            }
        }.install(context);
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook1.class);
        Hooking.addHookClass(Hook2.class);
        Hooking.addHookClass(Hook4.class);
        Log.i(TAG, "install; hooks installed");
        init();
        new OnAppExitListener() { // from class: com.applisto.appcloner.classes.secondary.InvertColorsDarkMode.2
            @Override // com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener
            protected void onAppExit(Context context2) {
                Log.i(InvertColorsDarkMode.TAG, "onAppExit; ");
                Boolean unused = InvertColorsDarkMode.sEnabled = null;
            }
        }.init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(Activity activity) {
        super.onActivityCreated(activity);
        if (this.mSchedule) {
            Calendar start = Calendar.getInstance();
            start.set(11, this.mStartHour);
            start.set(12, this.mStartMinute);
            start.set(13, 0);
            start.set(14, 0);
            Calendar end = Calendar.getInstance();
            end.set(11, this.mEndHour);
            end.set(12, this.mEndMinute);
            end.set(13, 0);
            end.set(14, 0);
            if (end.before(start)) {
                end.add(5, 1);
            }
            Calendar c1 = Calendar.getInstance();
            Calendar c2 = Calendar.getInstance();
            c2.add(5, 1);
            if ((start.before(c1) && end.after(c1)) || (start.before(c2) && end.after(c2))) {
                sEnabled = true;
                Log.i(TAG, "onActivityCreated; enabled");
                return;
            }
            sEnabled = false;
            Log.i(TAG, "onActivityCreated; disabled");
            return;
        }
        sEnabled = true;
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener
    protected boolean processView(View v) {
        if (!(v instanceof ImageView)) {
            if (v instanceof TextureView) {
                invertColors(v);
                return true;
            } else if (this.mExcludeWebViews && (v instanceof WebView)) {
                invertColors(v);
                return true;
            } else if (v.getClass().getName().endsWith("ImageView")) {
                invertColors(v);
                return true;
            } else {
                return true;
            }
        }
        ImageView imageView = (ImageView) v;
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            if (bitmap != null && bitmap.getWidth() >= sSizeThreshold && bitmap.getHeight() >= sSizeThreshold) {
                invertColors(v);
                return true;
            }
            return true;
        } else if (v.getClass().getName().endsWith("ImageView")) {
            invertColors(v);
            return true;
        } else {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void invertColors(View view) {
        if (sEnabled != null) {
            Boolean b = (Boolean) view.getTag(KEY_TAG_LAYER_PAINT);
            if (sEnabled.booleanValue()) {
                if (b == null || !b.booleanValue()) {
                    view.setLayerType(2, sPaint);
                    view.setTag(KEY_TAG_LAYER_PAINT, true);
                    return;
                }
                return;
            } else if (b != null && b.booleanValue()) {
                view.setLayerType(2, null);
                view.setTag(KEY_TAG_LAYER_PAINT, false);
                return;
            } else {
                return;
            }
        }
        Log.w(TAG, "invertColors; sEnabled == null");
    }

    @HookClass(View.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @HookMethodBackup("draw")
        @MethodParams({Canvas.class})
        static Method drawBackup;

        @MethodParams({Canvas.class})
        @HookMethod("draw")
        public static void drawHook(final View thiz, Canvas canvas) throws Throwable {
            InvertColorsDarkMode.sDrawBitmapCanvases.remove(canvas);
            Hooking.callInstanceOrigin(drawBackup, thiz, new Object[]{canvas});
            if (InvertColorsDarkMode.sDrawBitmapCanvases.contains(canvas) && thiz.getTag(InvertColorsDarkMode.KEY_TAG) == null) {
                thiz.setTag(InvertColorsDarkMode.KEY_TAG, true);
                InvertColorsDarkMode.sHandler.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$InvertColorsDarkMode$Hook1$dVys4YuQzfBFStHC_A7Us2LHN9Q
                    @Override // java.lang.Runnable
                    public final void run() {
                        InvertColorsDarkMode.invertColors(thiz);
                    }
                });
            }
        }
    }

    @HookClass(Canvas.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @HookMethodBackup("drawBitmap")
        @MethodParams({Bitmap.class, float.class, float.class, Paint.class})
        static Method drawBitmap1Backup;
        @HookMethodBackup("drawBitmap")
        @MethodParams({Bitmap.class, Rect.class, RectF.class, Paint.class})
        static Method drawBitmap2Backup;
        @HookMethodBackup("drawBitmap")
        @MethodParams({Bitmap.class, Rect.class, Rect.class, Paint.class})
        static Method drawBitmap3Backup;
        @HookMethodBackup("drawBitmap")
        @MethodParams({int[].class, int.class, int.class, float.class, float.class, int.class, int.class, boolean.class, Paint.class})
        static Method drawBitmap4Backup;
        @HookMethodBackup("drawBitmap")
        @MethodParams({int[].class, int.class, int.class, int.class, int.class, int.class, int.class, boolean.class, Paint.class})
        static Method drawBitmap5Backup;
        @HookMethodBackup("drawBitmap")
        @MethodParams({Bitmap.class, Matrix.class, Paint.class})
        static Method drawBitmap6Backup;
        @HookMethodBackup("drawBitmapMesh")
        @MethodParams({Bitmap.class, int.class, int.class, float[].class, int.class, int[].class, int.class, Paint.class})
        static Method drawBitmapMeshBackup;
        @HookMethodBackup("drawPicture")
        @MethodParams({Picture.class})
        static Method drawPictureBackup;

        @MethodParams({Bitmap.class, float.class, float.class, Paint.class})
        @HookMethod("drawBitmap")
        public static void drawBitmap1Hook(Canvas thiz, Bitmap bitmap, float left, float top, Paint paint) throws Throwable {
            InvertColorsDarkMode.sDrawBitmapCanvases.add(thiz);
            Hooking.callInstanceOrigin(drawBitmap1Backup, thiz, new Object[]{bitmap, Float.valueOf(left), Float.valueOf(top), paint});
        }

        @MethodParams({Bitmap.class, Rect.class, RectF.class, Paint.class})
        @HookMethod("drawBitmap")
        public static void drawBitmap2Hook(Canvas thiz, Bitmap bitmap, Rect src, RectF dst, Paint paint) throws Throwable {
            InvertColorsDarkMode.sDrawBitmapCanvases.add(thiz);
            Hooking.callInstanceOrigin(drawBitmap2Backup, thiz, new Object[]{bitmap, src, dst, paint});
        }

        @MethodParams({Bitmap.class, Rect.class, Rect.class, Paint.class})
        @HookMethod("drawBitmap")
        public static void drawBitmap3Hook(Canvas thiz, Bitmap bitmap, Rect src, Rect dst, Paint paint) throws Throwable {
            InvertColorsDarkMode.sDrawBitmapCanvases.add(thiz);
            Hooking.callInstanceOrigin(drawBitmap3Backup, thiz, new Object[]{bitmap, src, dst, paint});
        }

        @MethodParams({int[].class, int.class, int.class, float.class, float.class, int.class, int.class, boolean.class, Paint.class})
        @HookMethod("drawBitmap")
        public static void drawBitmap4Hook(Canvas thiz, int[] colors, int offset, int stride, float x, float y, int width, int height, boolean hasAlpha, Paint paint) throws Throwable {
            InvertColorsDarkMode.sDrawBitmapCanvases.add(thiz);
            Hooking.callInstanceOrigin(drawBitmap4Backup, thiz, new Object[]{colors, Integer.valueOf(offset), Integer.valueOf(stride), Float.valueOf(x), Float.valueOf(y), Integer.valueOf(width), Integer.valueOf(height), Boolean.valueOf(hasAlpha), paint});
        }

        @MethodParams({int[].class, int.class, int.class, int.class, int.class, int.class, int.class, boolean.class, Paint.class})
        @HookMethod("drawBitmap")
        public static void drawBitmap5Hook(Canvas thiz, int[] colors, int offset, int stride, int x, int y, int width, int height, boolean hasAlpha, Paint paint) throws Throwable {
            InvertColorsDarkMode.sDrawBitmapCanvases.add(thiz);
            Hooking.callInstanceOrigin(drawBitmap5Backup, thiz, new Object[]{colors, Integer.valueOf(offset), Integer.valueOf(stride), Integer.valueOf(x), Integer.valueOf(y), Integer.valueOf(width), Integer.valueOf(height), Boolean.valueOf(hasAlpha), paint});
        }

        @MethodParams({Bitmap.class, Matrix.class, Paint.class})
        @HookMethod("drawBitmap")
        public static void drawBitmap6Hook(Canvas thiz, Bitmap bitmap, Matrix matrix, Paint paint) throws Throwable {
            InvertColorsDarkMode.sDrawBitmapCanvases.add(thiz);
            Hooking.callInstanceOrigin(drawBitmap6Backup, thiz, new Object[]{bitmap, matrix, paint});
        }

        @MethodParams({Bitmap.class, int.class, int.class, float[].class, int.class, int[].class, int.class, Paint.class})
        @HookMethod("drawBitmapMesh")
        public static void drawBitmapMeshHook(Canvas thiz, Bitmap bitmap, int meshWidth, int meshHeight, float[] verts, int vertOffset, int[] colors, int colorOffset, Paint paint) throws Throwable {
            InvertColorsDarkMode.sDrawBitmapCanvases.add(thiz);
            Hooking.callInstanceOrigin(drawBitmapMeshBackup, thiz, new Object[]{bitmap, Integer.valueOf(meshWidth), Integer.valueOf(meshHeight), verts, Integer.valueOf(vertOffset), colors, Integer.valueOf(colorOffset), paint});
        }

        @MethodParams({Picture.class})
        @HookMethod("drawPicture")
        public static void drawPictureHook(Canvas thiz, Picture picture) throws Throwable {
            InvertColorsDarkMode.sDrawBitmapCanvases.add(thiz);
            Hooking.callInstanceOrigin(drawPictureBackup, thiz, new Object[]{picture});
        }
    }

    @HookClass(BitmapDrawable.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook4 {
        @HookMethodBackup("draw")
        @MethodParams({Canvas.class})
        static Method drawBackup;

        @MethodParams({Canvas.class})
        @HookMethod("draw")
        public static void drawHook(BitmapDrawable thiz, Canvas canvas) throws Throwable {
            Bitmap bitmap = thiz.getBitmap();
            if (bitmap != null && bitmap.getWidth() >= InvertColorsDarkMode.sSizeThreshold && bitmap.getHeight() >= InvertColorsDarkMode.sSizeThreshold) {
                InvertColorsDarkMode.sDrawBitmapCanvases.add(canvas);
            }
            Hooking.callInstanceOrigin(drawBackup, thiz, new Object[]{canvas});
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int maybeInvertColor(int c) {
        Boolean bool = sEnabled;
        return (bool == null || !bool.booleanValue()) ? c : Color.rgb(255 - Color.red(c), 255 - Color.green(c), 255 - Color.blue(c));
    }
}
