package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Handler;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.OverlayUtils;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class AppClonerBranding extends OnAppExitListener {
    static final int KEY_TAG = 147548924;
    private static final String TAG = AppClonerBranding.class.getSimpleName();
    private static boolean sBrandingShown;

    public void install() {
        Log.i(TAG, "install; ");
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityStarted(Activity activity) {
        if (!sBrandingShown) {
            sBrandingShown = true;
            try {
                int width = Utils.dp2px(activity, 140.0f);
                final int height = Utils.dp2px(activity, 54.0f);
                Bitmap bitmap = BitmapFactory.decodeStream(activity.getResources().getAssets().open("app_cloner_branding.png"));
                Bitmap bitmap2 = resizeBitmap(bitmap, width, height);
                final int padding = Utils.dp2px(activity, 8.0f);
                final ImageView imageView = new ImageView(activity);
                imageView.setTag(KEY_TAG, true);
                imageView.setImageBitmap(bitmap2);
                Animation inAnim = new TranslateAnimation(0.0f, 0.0f, height + padding, 0.0f);
                inAnim.setStartOffset(500L);
                inAnim.setDuration(1000L);
                inAnim.setFillAfter(true);
                final MyBounceInterpolator interpolator = new MyBounceInterpolator(0.1d, 15.0d);
                inAnim.setInterpolator(interpolator);
                imageView.startAnimation(inAnim);
                final FrameLayout frameLayout = new FrameLayout(activity);
                frameLayout.setClipToPadding(false);
                frameLayout.setPadding(0, padding, 0, padding);
                frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
                WindowManager.LayoutParams params = new WindowManager.LayoutParams(width, height + (padding * 2), 0, 0, 4, 40, -3);
                params.gravity = 81;
                OverlayUtils.disableAnimations(params);
                final WindowManager windowManager = activity.getWindowManager();
                windowManager.addView(frameLayout, params);
                final Handler handler = new Handler();
                handler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AppClonerBranding$SnHqhPos4Qiz2C4HaJrGkcIhUaY
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppClonerBranding.lambda$onActivityStarted$1(height, padding, interpolator, imageView, handler, windowManager, frameLayout);
                    }
                }, 3000L);
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$onActivityStarted$1(int height, int padding, MyBounceInterpolator interpolator, ImageView imageView, Handler handler, final WindowManager windowManager, final FrameLayout frameLayout) {
        try {
            Animation outAnim = new TranslateAnimation(0.0f, 0.0f, 0.0f, height + padding);
            outAnim.setDuration(750L);
            outAnim.setFillAfter(true);
            outAnim.setInterpolator(interpolator);
            imageView.startAnimation(outAnim);
            handler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AppClonerBranding$wpgpVINY0Ip-iKdDPojgLNta3us
                @Override // java.lang.Runnable
                public final void run() {
                    AppClonerBranding.lambda$null$0(windowManager, frameLayout);
                }
            }, 760L);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$null$0(WindowManager windowManager, FrameLayout frameLayout) {
        try {
            windowManager.removeViewImmediate(frameLayout);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener
    protected void onAppExit(Context context) {
        sBrandingShown = false;
    }

    private static Bitmap resizeBitmap(Bitmap bitmap, int newWidth, int newHeight) {
        Bitmap scaledBitmap = Bitmap.createBitmap(newWidth, newHeight, Bitmap.Config.ARGB_8888);
        float ratioX = newWidth / bitmap.getWidth();
        float ratioY = newHeight / bitmap.getHeight();
        float middleX = newWidth / 2.0f;
        float middleY = newHeight / 2.0f;
        Matrix scaleMatrix = new Matrix();
        scaleMatrix.setScale(ratioX, ratioY, middleX, middleY);
        Canvas canvas = new Canvas(scaledBitmap);
        canvas.setMatrix(scaleMatrix);
        canvas.drawBitmap(bitmap, middleX - (bitmap.getWidth() / 2.0f), middleY - (bitmap.getHeight() / 2.0f), new Paint(2));
        return scaledBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class MyBounceInterpolator implements Interpolator {
        private final double mAmplitude;
        private final double mFrequency;

        private MyBounceInterpolator(double amplitude, double frequency) {
            this.mAmplitude = amplitude;
            this.mFrequency = frequency;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float time) {
            double d = -time;
            double d2 = this.mAmplitude;
            Double.isNaN(d);
            double d3 = this.mFrequency;
            double d4 = time;
            Double.isNaN(d4);
            return (float) ((Math.pow(2.718281828459045d, d / d2) * (-1.0d) * Math.cos(d3 * d4)) + 1.0d);
        }
    }
}
