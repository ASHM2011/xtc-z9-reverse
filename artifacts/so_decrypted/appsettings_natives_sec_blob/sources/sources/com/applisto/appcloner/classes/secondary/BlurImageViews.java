package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class BlurImageViews extends ActivityViewVisitorLifecycleListener {
    private static final int KEY_TAG_BLURRED_DRAWABLE = 346548929;
    private static final int KEY_TAG_ORIGINAL_DRAWABLE = 346548928;
    private static long sDownTimestamp;
    private static boolean sTapMode;
    private static final String TAG = BlurImageViews.class.getSimpleName();
    private static int sPixels = 1;
    private static boolean sHook = true;
    private static View.OnLongClickListener sOnLongClickListener = new View.OnLongClickListener() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$BlurImageViews$ud-RpuJpCyFAj_TS0NsXjFMv7lo
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            return BlurImageViews.lambda$static$0(view);
        }
    };
    private static View.OnTouchListener sOnTouchListener = new View.OnTouchListener() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$BlurImageViews$XtAc5Dl_e_mqhQGjQ7jHVN1DIns
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return BlurImageViews.lambda$static$2(view, motionEvent);
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$static$0(View v) {
        try {
            if (!sTapMode && setOriginalDrawable(v)) {
                v.setTag(KEY_TAG_ORIGINAL_DRAWABLE, null);
                v.setTag(KEY_TAG_BLURRED_DRAWABLE, null);
                v.setOnLongClickListener(null);
                v.setLongClickable(false);
                if (sTapMode) {
                    v.setOnTouchListener(null);
                }
                v.performHapticFeedback(0, 3);
                return true;
            }
            return true;
        } catch (Exception e) {
            Log.w(TAG, e);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$static$2(final View v, MotionEvent event) {
        try {
            int action = event.getAction();
            if (action == 0) {
                if (setOriginalDrawable(v)) {
                    long now = System.currentTimeMillis();
                    if (now - sDownTimestamp < 250) {
                        v.setTag(KEY_TAG_ORIGINAL_DRAWABLE, null);
                        v.setTag(KEY_TAG_BLURRED_DRAWABLE, null);
                        v.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$BlurImageViews$d5mWN6Mu4u5sap3kvpVlEaE3wJE
                            @Override // java.lang.Runnable
                            public final void run() {
                                BlurImageViews.lambda$null$1(v);
                            }
                        }, 50L);
                    } else {
                        sDownTimestamp = now;
                    }
                    return false;
                }
                return false;
            } else if (action == 1 || action == 3) {
                setBlurredDrawable(v);
                return false;
            } else {
                return false;
            }
        } catch (Exception e) {
            Log.w(TAG, e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$null$1(View v) {
        try {
            v.setOnLongClickListener(null);
            v.setLongClickable(false);
            v.setOnTouchListener(null);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    public void install(Context context, String strength, String mode) {
        String str = TAG;
        Log.i(str, "install; strength: " + strength + ", mode: " + mode);
        if ("LOW".equals(strength)) {
            sPixels = 30;
        } else if ("MEDIUM".equals(strength)) {
            sPixels = 15;
        } else if ("HIGH".equals(strength)) {
            sPixels = 5;
        }
        if ("TAP".equals(mode)) {
            sTapMode = true;
        }
        init();
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener
    protected boolean processView(View v) {
        if ((v instanceof ImageView) && v.getTag(KEY_TAG_ORIGINAL_DRAWABLE) != null) {
            v.setOnLongClickListener(sOnLongClickListener);
            if (sTapMode) {
                v.setOnTouchListener(sOnTouchListener);
                return true;
            }
            return true;
        }
        return true;
    }

    private static boolean setOriginalDrawable(View v) {
        Drawable drawable = (Drawable) v.getTag(KEY_TAG_ORIGINAL_DRAWABLE);
        if (drawable == null) {
            return false;
        }
        sHook = false;
        try {
            ((ImageView) v).setImageDrawable(drawable);
            return true;
        } finally {
            sHook = true;
        }
    }

    private static void setBlurredDrawable(View v) {
        Drawable drawable = (Drawable) v.getTag(KEY_TAG_BLURRED_DRAWABLE);
        if (drawable != null) {
            sHook = false;
            try {
                ((ImageView) v).setImageDrawable(drawable);
            } finally {
                sHook = true;
            }
        }
    }

    @HookClass(ImageView.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("setImageDrawable")
        @MethodParams({Drawable.class})
        static Method backup;

        @MethodParams({Drawable.class})
        @HookMethod("setImageDrawable")
        public static void hook(ImageView thiz, Drawable drawable) throws Throwable {
            if (drawable != null && BlurImageViews.sHook && thiz.getTag(147548924) == null) {
                thiz.setTag(BlurImageViews.KEY_TAG_ORIGINAL_DRAWABLE, drawable);
                drawable = BlurImageViews.blurDrawable(drawable);
                thiz.setTag(BlurImageViews.KEY_TAG_BLURRED_DRAWABLE, drawable);
            }
            Hooking.callInstanceOrigin(backup, thiz, new Object[]{drawable});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Drawable blurDrawable(Drawable drawable) {
        float w = drawable.getIntrinsicWidth();
        float h = drawable.getIntrinsicHeight();
        if (w <= 0.0f) {
            w = sPixels;
        }
        if (h <= 0.0f) {
            h = sPixels;
        }
        float r = sPixels / w;
        return new BitmapDrawable(drawableToBitmap(drawable, Math.round(w * r), Math.round(h * r)));
    }

    private static Bitmap drawableToBitmap(Drawable drawable, int width, int height) {
        if (drawable == null) {
            return null;
        }
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, width, height);
        drawable.draw(canvas);
        return bitmap;
    }
}
