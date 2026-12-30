package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.os.Build;
import android.util.Log;
import android.view.Window;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class StatusNavigationBarColor {
    private static final String TAG = StatusNavigationBarColor.class.getSimpleName();

    public static void install(final Integer statusBarColor, final Integer navigationBarColor) {
        String str = TAG;
        Log.i(str, "install; statusBarColor: " + statusBarColor + ", navigationBarColor: " + navigationBarColor);
        new ActivityLifecycleListener() { // from class: com.applisto.appcloner.classes.secondary.StatusNavigationBarColor.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
            public void onActivityCreated(Activity activity) {
                setColors(activity);
            }

            @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
            protected void onActivityTimer(Activity activity) {
                setColors(activity);
            }

            private void setColors(Activity activity) {
                Window window;
                try {
                    if (Build.VERSION.SDK_INT >= 21 && (window = activity.getWindow()) != null) {
                        window.addFlags(Integer.MIN_VALUE);
                        window.clearFlags(67108864);
                        if (statusBarColor != null) {
                            window.setStatusBarColor(InvertColorsDarkMode.maybeInvertColor(statusBarColor.intValue()));
                        }
                        if (navigationBarColor != null) {
                            window.setNavigationBarColor(InvertColorsDarkMode.maybeInvertColor(navigationBarColor.intValue()));
                        }
                    }
                } catch (Exception e) {
                    Log.w(StatusNavigationBarColor.TAG, e);
                }
            }
        }.init();
    }
}
