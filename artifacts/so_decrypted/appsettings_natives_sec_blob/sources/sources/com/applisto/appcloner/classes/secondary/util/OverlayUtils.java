package com.applisto.appcloner.classes.secondary.util;

import android.view.WindowManager;
import java.lang.reflect.Field;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class OverlayUtils {
    private static final String TAG = OverlayUtils.class.getSimpleName();
    private static Field mPrivateFlagsField;

    static {
        try {
            mPrivateFlagsField = WindowManager.LayoutParams.class.getField("privateFlags");
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    public static void disableAnimations(WindowManager.LayoutParams lp) {
        try {
            if (mPrivateFlagsField != null) {
                int flags = ((Integer) mPrivateFlagsField.get(lp)).intValue();
                mPrivateFlagsField.set(lp, Integer.valueOf(flags | 64));
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
