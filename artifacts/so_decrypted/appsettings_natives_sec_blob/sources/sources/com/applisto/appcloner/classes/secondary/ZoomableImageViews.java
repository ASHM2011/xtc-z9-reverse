package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.ZoomableImageViewHelper;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ZoomableImageViews extends ActivityViewVisitorLifecycleListener {
    private static final int KEY_TAG = 346548926;
    private static final String TAG = ZoomableImageViews.class.getSimpleName();
    private float mMaxScale;

    public void install(Context context, float maxScale) {
        String str = TAG;
        Log.i(str, "install; maxScale: " + maxScale);
        this.mMaxScale = maxScale;
        init();
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener
    protected boolean processView(View v) {
        if (v instanceof ImageView) {
            ImageView imageView = (ImageView) v;
            if (imageView.getTag(KEY_TAG) == null) {
                ZoomableImageViewHelper zoomableImageViewHelper = new ZoomableImageViewHelper(imageView);
                zoomableImageViewHelper.setMaxScale(this.mMaxScale);
                zoomableImageViewHelper.install();
                imageView.setTag(KEY_TAG, zoomableImageViewHelper);
                return true;
            }
            return true;
        }
        return true;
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
            Hooking.callInstanceOrigin(backup, thiz, new Object[]{drawable});
            ZoomableImageViewHelper zoomableImageViewHelper = (ZoomableImageViewHelper) thiz.getTag(ZoomableImageViews.KEY_TAG);
            if (zoomableImageViewHelper != null) {
                zoomableImageViewHelper.setCurrentScale(1.0f);
            }
        }
    }
}
