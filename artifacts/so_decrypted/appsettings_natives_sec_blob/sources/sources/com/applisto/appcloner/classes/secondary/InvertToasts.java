package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.WindowManagerHook;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class InvertToasts {
    private static final String TAG = InvertToasts.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        ColorMatrix inverted = new ColorMatrix(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        final Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(inverted));
        new WindowManagerHook() { // from class: com.applisto.appcloner.classes.secondary.InvertToasts.1
            @Override // com.applisto.appcloner.classes.secondary.util.WindowManagerHook
            protected void onAddView(WindowManager windowManager, View view, ViewGroup.LayoutParams params) {
                if ((params instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) params).type == 2005) {
                    view.setLayerType(2, paint);
                    Log.i(InvertToasts.TAG, "onAddView; inverted toast view");
                }
            }
        }.install(context);
        Log.i(TAG, "install; WindowManagerHook installed");
    }
}
