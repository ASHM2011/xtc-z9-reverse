package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.view.SurfaceView;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.MethodParams;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class AllowPreventScreenshots extends ActivityLifecycleListener {
    private static final String TAG = AllowPreventScreenshots.class.getSimpleName();
    private boolean mAllowScreenshots;
    private boolean mPreventScreenshots;

    public void install(Context context, boolean allowScreenshots, boolean preventScreenshots) {
        String str = TAG;
        Log.i(str, "install; allowScreenshots: " + allowScreenshots + ", preventScreenshots: " + preventScreenshots);
        this.mAllowScreenshots = allowScreenshots;
        this.mPreventScreenshots = preventScreenshots;
        try {
            if (this.mAllowScreenshots) {
                Hooking.initHooking(context);
                Hooking.addHookClass(Hook.class);
                Log.i(TAG, "install; hooks installed");
            }
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityResumed(Activity activity) {
        setFlag(activity);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected void onActivityTimer(Activity activity) {
        setFlag(activity);
    }

    private void setFlag(Activity activity) {
        try {
            if (this.mAllowScreenshots) {
                activity.getWindow().clearFlags(8192);
            } else if (this.mPreventScreenshots) {
                activity.getWindow().setFlags(8192, 8192);
            }
        } catch (Throwable th) {
        }
    }

    @HookClass(SurfaceView.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @MethodParams({boolean.class})
        @HookMethod("setSecure")
        public static void setSecureHook(SurfaceView thiz, boolean isSecure) {
            String str = AllowPreventScreenshots.TAG;
            Log.i(str, "setSecureHook; isSecure: " + isSecure);
        }
    }
}
