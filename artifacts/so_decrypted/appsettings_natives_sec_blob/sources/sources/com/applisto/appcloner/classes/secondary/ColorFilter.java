package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import com.applisto.appcloner.classes.secondary.util.ColorFilterGenerator;
import com.applisto.appcloner.classes.secondary.util.DecorViewConstructorHook;
import com.applisto.appcloner.classes.secondary.util.Log;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ColorFilter {
    private static final String TAG = ColorFilter.class.getSimpleName();
    private static final Paint sPaint = new Paint();

    public static void install(Context context, int brightness, int contrast, int saturation, int hue, int red, int green, int blue, Integer blackWhite) {
        Integer blackWhite2 = blackWhite;
        String str = TAG;
        Log.i(str, "install; brightness: " + brightness + ", contrast: " + contrast + ", saturation: " + saturation + ", hue: " + hue + ", red: " + red + ", green: " + green + ", blue: " + blue + ", blackWhite: " + blackWhite2);
        int brightness2 = (brightness * 255) / 100;
        int red2 = (red * 255) / 100;
        int green2 = (green * 255) / 100;
        int blue2 = (blue * 255) / 100;
        if (blackWhite2 != null) {
            blackWhite2 = Integer.valueOf((blackWhite.intValue() / 2) + 50);
        }
        sPaint.setColorFilter(ColorFilterGenerator.adjustColor(brightness2, contrast, saturation, hue, red2, green2, blue2, blackWhite2));
        new DecorViewConstructorHook() { // from class: com.applisto.appcloner.classes.secondary.ColorFilter.1
            @Override // com.applisto.appcloner.classes.secondary.util.DecorViewConstructorHook
            protected void onDecorViewConstructed(View decorView) {
                String str2 = ColorFilter.TAG;
                Log.i(str2, "onDecorViewConstructed; decorView: " + decorView);
                decorView.setLayerType(2, ColorFilter.sPaint);
            }
        }.install(context);
    }
}
