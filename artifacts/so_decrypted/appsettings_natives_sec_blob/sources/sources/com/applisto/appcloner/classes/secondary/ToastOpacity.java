package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.WindowManagerHook;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ToastOpacity {
    private static final String TAG = ToastOpacity.class.getSimpleName();

    public static void install(Context context, final float opacity) {
        String str = TAG;
        Log.i(str, "install; opacity: " + opacity);
        new WindowManagerHook() { // from class: com.applisto.appcloner.classes.secondary.ToastOpacity.1
            @Override // com.applisto.appcloner.classes.secondary.util.WindowManagerHook
            protected void onAddView(WindowManager windowManager, View view, ViewGroup.LayoutParams params) {
                if (params instanceof WindowManager.LayoutParams) {
                    WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) params;
                    if (layoutParams.type == 2005) {
                        layoutParams.alpha = opacity;
                    }
                }
            }
        }.install(context);
        Log.i(TAG, "install; WindowManagerHook installed");
    }
}
