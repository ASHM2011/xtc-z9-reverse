package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import android.view.WindowManager;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import java.util.HashMap;
import java.util.Map;
import me.zhanghai.android.systemuihelper.SystemUiHelper;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ImmersiveMode extends ActivityLifecycleListener {
    private static final String TAG = ImmersiveMode.class.getSimpleName();
    private boolean mImmersiveMode;
    private boolean mImmersiveModeIgnoreNotch;
    private boolean mPreventImmersiveMode;
    private Map<Activity, SystemUiHelper> mSystemUiHelpers = new HashMap();
    private boolean mTransparentNavigationBar;

    public void install(boolean immersiveMode, boolean immersiveModeIgnoreNotch, boolean transparentNavigationBar, boolean preventImmersiveMode) {
        String str = TAG;
        Log.i(str, "install; immersiveMode: " + immersiveMode + ", immersiveModeIgnoreNotch: " + immersiveModeIgnoreNotch + ", transparentNavigationBar: " + transparentNavigationBar + ", preventImmersiveMode: " + preventImmersiveMode);
        this.mImmersiveMode = immersiveMode;
        this.mImmersiveModeIgnoreNotch = immersiveModeIgnoreNotch;
        this.mTransparentNavigationBar = transparentNavigationBar;
        this.mPreventImmersiveMode = preventImmersiveMode;
        if (this.mImmersiveMode || this.mPreventImmersiveMode) {
            init();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityCreated; activity: " + activity);
        SystemUiHelper systemUiHelper = new SystemUiHelper(activity, this.mTransparentNavigationBar ? 1 : 3, 2, new SystemUiHelper.OnVisibilityChangeListener() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$ImmersiveMode$fgKyPGJ1gItsIaRMIoA7GHV_oD0
            @Override // me.zhanghai.android.systemuihelper.SystemUiHelper.OnVisibilityChangeListener
            public final void onVisibilityChange(boolean z) {
                ImmersiveMode.lambda$onActivityCreated$0(z);
            }
        });
        this.mSystemUiHelpers.put(activity, systemUiHelper);
        onActivityTimer(activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$onActivityCreated$0(boolean visible) {
        String str = TAG;
        Log.i(str, "onVisibilityChange; visible: " + visible);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected void onActivityTimer(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityTimer; activity: " + activity);
        try {
            if (this.mImmersiveMode) {
                Window window = activity.getWindow();
                window.getDecorView().setSystemUiVisibility(5894);
                if (Build.VERSION.SDK_INT >= 21) {
                    window.setFlags(512, 512);
                    window.addFlags(Integer.MIN_VALUE);
                }
                if (this.mImmersiveModeIgnoreNotch && Build.VERSION.SDK_INT >= 28) {
                    WindowManager.LayoutParams params = window.getAttributes();
                    params.layoutInDisplayCutoutMode = 1;
                    window.setAttributes(params);
                }
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
        SystemUiHelper systemUiHelper = this.mSystemUiHelpers.get(activity);
        if (systemUiHelper != null) {
            if (this.mImmersiveMode) {
                systemUiHelper.hide();
            } else if (this.mPreventImmersiveMode) {
                systemUiHelper.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityDestroyed(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityDestroyed; activity: " + activity);
        this.mSystemUiHelpers.remove(activity);
    }
}
