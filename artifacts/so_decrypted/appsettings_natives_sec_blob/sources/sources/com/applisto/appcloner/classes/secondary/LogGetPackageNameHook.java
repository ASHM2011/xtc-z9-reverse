package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.SkipParamCheck;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class LogGetPackageNameHook {
    private static final String TAG = LogGetPackageNameHook.class.getSimpleName();

    static /* synthetic */ String access$000() {
        return logGetPackageName();
    }

    public static void install(Context context) {
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookReflectClass("android.app.ContextImpl")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("getBasePackageName")
        @SkipParamCheck
        static Method getBasePackageNameBackup;
        @HookMethodBackup("getOpPackageName")
        @SkipParamCheck
        static Method getOpPackageNameBackup;
        @HookMethodBackup("getPackageName")
        @SkipParamCheck
        static Method getPackageNameBackup;

        @HookMethod("getPackageName")
        public static String getPackageNameHook(Object thiz) throws Throwable {
            String newPackageName = LogGetPackageNameHook.access$000();
            if (newPackageName != null) {
                return newPackageName;
            }
            return (String) Hooking.callInstanceOrigin(getPackageNameBackup, thiz, new Object[0]);
        }

        @HookMethod("getBasePackageName")
        public static String getBasePackageNameHook(Object thiz) throws Throwable {
            String newPackageName = LogGetPackageNameHook.access$000();
            if (newPackageName != null) {
                return newPackageName;
            }
            return (String) Hooking.callInstanceOrigin(getBasePackageNameBackup, thiz, new Object[0]);
        }

        @HookMethod("getOpPackageName")
        public static String getOpPackageNameHook(Object thiz) throws Throwable {
            String newPackageName = LogGetPackageNameHook.access$000();
            if (newPackageName != null) {
                return newPackageName;
            }
            return (String) Hooking.callInstanceOrigin(getOpPackageNameBackup, thiz, new Object[0]);
        }
    }

    private static String logGetPackageName() {
        String s = Log.getStackTraceString(new Exception());
        if (!s.contains("onInitializeAccessibilityNodeInfoInternal") && !s.contains("PopupWindow.invokePopup") && !s.contains("NotificationManager.areNotificationsEnabled") && !s.contains("PhoneWindow.installDecor") && !s.contains("FragmentActivity.onCreate") && !s.contains("FragmentActivity.startActivityForResult") && !s.contains("Window.adjustLayoutParamsForSubWindow") && !s.contains("View.onInitializeAccessibilityEventInternal") && !s.contains("DecorView.dispatchPopulateAccessibilityEventInternal") && !s.contains("android.view.inputmethod.InputMethodManager") && !s.contains("Activity.onApplyThemeResource") && !s.contains("org.chromium.base.BuildInfo") && !s.contains("android.app.NotificationManager.cancel") && !s.contains("android.app.NotificationManager.notify") && !s.contains("ContextImpl.getSharedPreferencesCacheLocked") && !s.contains("android.view.View.invalidateInternal") && !s.contains("ActivityThread.installProvider") && !s.contains("ContextImpl.bindServiceCommon") && !s.contains("ContextImpl$ApplicationContentResolver.<init>") && !s.contains("com.android.internal.policy.PhoneWindow.<init>") && !s.contains("android.opengl.GLSurfaceView$GLThread.guardedRun") && !s.contains("android.view.WindowManagerImpl.addView") && !s.contains("android.view.ViewRootImpl.enableHardwareAcceleration") && !s.contains("com.android.internal.policy.DecorView.onAttachedToWindow") && !s.contains("android.view.ViewRootImpl$ViewRootHandler.handleMessage") && !s.contains("android.view.ViewRootImpl$TraversalRunnable.run") && !s.contains("widget.EditText.onFocusChanged") && !s.contains("android.view.LayoutInflater.createView") && !s.contains("android.view.ViewRootImpl.<init>") && !s.contains("android.widget.Toast") && !s.contains("android.app.ContextImpl.getSystemService") && !s.contains("android.os.Environment.getExternalStorageDirectory") && !s.contains("android.app.Service.stopSelf") && !s.contains("android.app.ContextImpl.createActivityContext") && !s.contains("android.hardware.SensorManager.registerListener") && !s.contains("com.google.android.gms.common.GooglePlayServicesUtil.isGooglePlayServicesAvailable") && !s.contains("com.samsung.android.content.clipboard.SemClipboardManager")) {
            String str = TAG;
            Log.i(str, "logGetPackageName; s: " + s);
            return null;
        }
        return null;
    }
}
