package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class LightStatusBar extends ActivityLifecycleListener {
    private static final String TAG = LightStatusBar.class.getSimpleName();
    private static boolean sLightStatusBar;

    public void install(Context context, boolean lightStatusBar) {
        String str = TAG;
        Log.i(str, "install; lightStatusBar: " + lightStatusBar);
        if (Build.VERSION.SDK_INT >= 23) {
            sLightStatusBar = lightStatusBar;
            init();
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook.class);
            Log.i(TAG, "install; hooks installed");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityResumed(Activity activity) {
        setSystemUiVisibility(activity);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected void onActivityTimer(Activity activity) {
        setSystemUiVisibility(activity);
    }

    private void setSystemUiVisibility(Activity activity) {
        try {
            Window window = activity.getWindow();
            int visibility = window.getDecorView().getSystemUiVisibility();
            window.getDecorView().setSystemUiVisibility(updateVisibility(visibility));
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int updateVisibility(int visibility) {
        String str = TAG;
        Log.i(str, "updateVisibility; visibility: " + visibility);
        if (sLightStatusBar) {
            return visibility | 8192;
        }
        return visibility & (-8193);
    }

    @HookClass(View.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("setSystemUiVisibility")
        @MethodParams({int.class})
        static Method setSystemUiVisibilityBackup;

        @MethodParams({int.class})
        @HookMethod("setSystemUiVisibility")
        public static void setSystemUiVisibilityHook(View thiz, int visibility) throws Throwable {
            String str = LightStatusBar.TAG;
            Log.i(str, "setSystemUiVisibilityHook; visibility: " + visibility);
            Hooking.callInstanceOrigin(setSystemUiVisibilityBackup, thiz, new Object[]{Integer.valueOf(LightStatusBar.updateVisibility(visibility))});
        }
    }
}
