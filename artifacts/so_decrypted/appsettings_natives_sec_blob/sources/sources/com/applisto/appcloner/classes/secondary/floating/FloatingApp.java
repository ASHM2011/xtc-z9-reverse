package com.applisto.appcloner.classes.secondary.floating;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.applisto.appcloner.classes.secondary.util.DisableActivityPauseInstrumentationWrapper;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.WindowManagerGlobalHook;
import com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class FloatingApp extends OnAppExitListener {
    private static final String TAG = FloatingApp.class.getSimpleName();
    private FloatingWindowManager mFloatingWindowManager;
    private Handler mHandler = new Handler();

    public void install(Context context, Integer headerColor, float densityDpiScale, final float alpha, boolean notchMargin, Properties stringsProperties) {
        String str = TAG;
        Log.i(str, "install; headerColor: " + headerColor + ", densityDpiScale: " + densityDpiScale + ", alpha: " + alpha + ", notchMargin: " + notchMargin);
        try {
            this.mFloatingWindowManager = new FloatingWindowManager(context, headerColor, densityDpiScale, notchMargin, stringsProperties);
            init();
            new DisableActivityPauseInstrumentationWrapper() { // from class: com.applisto.appcloner.classes.secondary.floating.FloatingApp.1
                @Override // com.applisto.appcloner.classes.secondary.util.InstrumentationWrapper, android.app.Instrumentation
                public void callActivityOnCreate(Activity activity, Bundle icicle) {
                    String str2 = FloatingApp.TAG;
                    Log.i(str2, "callActivityOnCreate; activity: " + activity);
                    FloatingApp.fixTheme(activity);
                    super.callActivityOnCreate(activity, icicle);
                    try {
                        Log.i(FloatingApp.TAG, "callActivityOnCreate; overridePendingTransition");
                        activity.overridePendingTransition(0, 0);
                    } catch (Exception e) {
                        Log.w(FloatingApp.TAG, e);
                    }
                }

                @Override // com.applisto.appcloner.classes.secondary.util.InstrumentationWrapper, android.app.Instrumentation
                public void callActivityOnCreate(Activity activity, Bundle icicle, PersistableBundle persistentState) {
                    String str2 = FloatingApp.TAG;
                    Log.i(str2, "callActivityOnCreate; activity: " + activity);
                    FloatingApp.fixTheme(activity);
                    super.callActivityOnCreate(activity, icicle, persistentState);
                    try {
                        Log.i(FloatingApp.TAG, "callActivityOnCreate; overridePendingTransition");
                        activity.overridePendingTransition(0, 0);
                    } catch (Exception e) {
                        Log.w(FloatingApp.TAG, e);
                    }
                }

                @Override // com.applisto.appcloner.classes.secondary.util.InstrumentationWrapper, android.app.Instrumentation
                public void callActivityOnStart(Activity activity) {
                    super.callActivityOnStart(activity);
                    try {
                        Log.i(FloatingApp.TAG, "callActivityOnStart; overridePendingTransition");
                        activity.overridePendingTransition(0, 0);
                    } catch (Exception e) {
                        Log.w(FloatingApp.TAG, e);
                    }
                }

                @Override // com.applisto.appcloner.classes.secondary.util.InstrumentationWrapper, android.app.Instrumentation
                public void callActivityOnRestart(Activity activity) {
                    super.callActivityOnRestart(activity);
                    try {
                        Log.i(FloatingApp.TAG, "callActivityOnRestart; overridePendingTransition");
                        activity.overridePendingTransition(0, 0);
                    } catch (Exception e) {
                        Log.w(FloatingApp.TAG, e);
                    }
                }

                @Override // com.applisto.appcloner.classes.secondary.util.DisableActivityPauseInstrumentationWrapper, com.applisto.appcloner.classes.secondary.util.InstrumentationWrapper, android.app.Instrumentation
                public void callActivityOnPause(Activity activity) {
                    super.callActivityOnPause(activity);
                    FloatingApp.this.mFloatingWindowManager.onActivityPaused(activity);
                    try {
                        Log.i(FloatingApp.TAG, "callActivityOnPause; overridePendingTransition");
                        activity.overridePendingTransition(0, 0);
                    } catch (Exception e) {
                        Log.w(FloatingApp.TAG, e);
                    }
                }

                @Override // com.applisto.appcloner.classes.secondary.util.DisableActivityPauseInstrumentationWrapper, com.applisto.appcloner.classes.secondary.util.InstrumentationWrapper, android.app.Instrumentation
                public void callActivityOnResume(Activity activity) {
                    super.callActivityOnResume(activity);
                    FloatingApp.this.mFloatingWindowManager.onActivityResumed(activity);
                    try {
                        Log.i(FloatingApp.TAG, "callActivityOnResume; overridePendingTransition");
                        activity.overridePendingTransition(0, 0);
                    } catch (Exception e) {
                        Log.w(FloatingApp.TAG, e);
                    }
                }
            };
            Log.i(TAG, "init; InstrumentationWrapper installed");
            new WindowManagerGlobalHook() { // from class: com.applisto.appcloner.classes.secondary.floating.FloatingApp.2
                @Override // com.applisto.appcloner.classes.secondary.util.WindowManagerGlobalHook, com.applisto.appcloner.classes.secondary.util.GenericProxy, java.lang.reflect.InvocationHandler
                public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                    WindowManager.LayoutParams params;
                    String name = method.getName();
                    if (("add".equals(name) || "addToDisplay".equals(name) || "addWithoutInputChannel".equals(name) || "addToDisplayWithoutInputChannel".equals(name) || "relayout".equals(name)) && (params = (WindowManager.LayoutParams) args[2]) != null && params.type < 1999) {
                        params.flags |= 512;
                        params.flags &= -65537;
                        if (Build.VERSION.SDK_INT >= 18) {
                            params.flags &= -33554433;
                        }
                        params.flags &= -1025;
                        params.flags |= 2048;
                        if (Build.VERSION.SDK_INT >= 24) {
                            params.flags |= 1048576;
                        }
                        params.flags &= -3;
                        params.flags &= -5;
                        params.windowAnimations = 0;
                        if (params.type == 1 && params.gravity == 0 && params.width == -1 && params.height == -1) {
                            FloatingApp.this.mFloatingWindowManager.setActivityWindowParams(params, true);
                        }
                        if (Build.VERSION.SDK_INT >= 26 && params.type == 2) {
                            params.type = 2038;
                        }
                        params.alpha = alpha;
                    }
                    return method.invoke(this.mOriginalInstance, args);
                }
            }.install();
            Utils.maybeRequestDrawOverlayPermission(context);
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook.class);
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener, com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(Activity activity) {
        super.onActivityCreated(activity);
        this.mFloatingWindowManager.onActivityCreated(activity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityStarted(Activity activity) {
        super.onActivityStarted(activity);
        this.mFloatingWindowManager.onActivityStarted(activity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityPaused(Activity activity) {
        super.onActivityPaused(activity);
        this.mFloatingWindowManager.onActivityPaused(activity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityResumed(Activity activity) {
        this.mFloatingWindowManager.onActivityResumed(activity);
        updateActivityDelayed(activity);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected void onActivityStopped(Activity activity) {
        this.mFloatingWindowManager.onActivityStopped(activity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener, com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityDestroyed(Activity activity) {
        super.onActivityDestroyed(activity);
        this.mFloatingWindowManager.onActivityDestroyed(activity);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener
    protected void onAppExit(Context context) {
        String str = TAG;
        Log.i(str, "onAppExit; context: " + context);
        this.mFloatingWindowManager.hideFloating();
        this.mFloatingWindowManager.hideMinimized();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void fixTheme(Activity activity) {
        Bundle metaData;
        Window window = activity.getWindow();
        try {
            ComponentName componentName = activity.getComponentName();
            ActivityInfo activityInfo = activity.getPackageManager().getActivityInfo(componentName, 128);
            if (activityInfo.targetActivity != null) {
                ComponentName componentName2 = new ComponentName(componentName.getPackageName(), activityInfo.targetActivity);
                String str = TAG;
                Log.i(str, "fixTheme; activityInfo.targetActivity: " + activityInfo.targetActivity + ", componentName: " + componentName2);
                activityInfo = activity.getPackageManager().getActivityInfo(componentName2, 128);
            }
            String str2 = TAG;
            Log.i(str2, "fixTheme; activityInfo: " + activityInfo);
            metaData = activityInfo.metaData;
        } catch (Exception e) {
            Log.w(TAG, e);
        }
        if (metaData == null) {
            throw new IllegalStateException("No meta data");
        }
        Integer originalTheme = getInteger(metaData, "com.applisto.appcloner.originalTheme");
        String str3 = TAG;
        Log.i(str3, "fixTheme; originalTheme: " + originalTheme);
        if (originalTheme != null && originalTheme.intValue() != 0) {
            try {
                String resourceEntryName = activity.getResources().getResourceEntryName(originalTheme.intValue());
                String str4 = TAG;
                Log.i(str4, "fixTheme; resourceEntryName: " + resourceEntryName);
            } catch (Exception e2) {
                Log.w(TAG, e2);
            }
            activity.setTheme(originalTheme.intValue());
        } else {
            window.setBackgroundDrawable(new ColorDrawable(-16777216));
        }
        try {
            window.clearFlags(2);
            window.setDimAmount(0.0f);
        } catch (Exception e3) {
            Log.w(TAG, e3);
        }
    }

    private static Integer getInteger(Bundle bundle, String key) {
        try {
            String s = bundle.getString(key).trim();
            return Integer.valueOf(Integer.parseInt(s));
        } catch (Exception e) {
            try {
                return Integer.valueOf(bundle.getInt(key));
            } catch (Exception e2) {
                return null;
            }
        }
    }

    private void updateActivityDelayed(final Activity activity) {
        Runnable r = new Runnable() { // from class: com.applisto.appcloner.classes.secondary.floating.-$$Lambda$FloatingApp$UoPSZFNhPWJazRyFU79VwSQ9Wj4
            @Override // java.lang.Runnable
            public final void run() {
                FloatingApp.this.lambda$updateActivityDelayed$0$FloatingApp(activity);
            }
        };
        this.mHandler.postDelayed(r, 100L);
    }

    public /* synthetic */ void lambda$updateActivityDelayed$0$FloatingApp(Activity activity) {
        String str = TAG;
        Log.i(str, "updateActivityDelayed; run; activity: " + activity);
        Rect rect = this.mFloatingWindowManager.getRect();
        if (rect.isEmpty()) {
            FloatingWindowManager floatingWindowManager = this.mFloatingWindowManager;
            floatingWindowManager.setRect(floatingWindowManager.getDefaultRect(activity.getWindowManager().getDefaultDisplay()));
            return;
        }
        this.mFloatingWindowManager.updateActivity(activity, true);
    }

    @HookClass(View.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("sizeChange")
        @MethodParams({int.class, int.class, int.class, int.class})
        static Method sizeChangeBackup;

        @MethodParams({int.class, int.class, int.class, int.class})
        @HookMethod("sizeChange")
        public static void sizeChangeHook(View thiz, int newWidth, int newHeight, int oldWidth, int oldHeight) {
            try {
                Hooking.callInstanceOrigin(sizeChangeBackup, thiz, new Object[]{Integer.valueOf(newWidth), Integer.valueOf(newHeight), Integer.valueOf(oldWidth), Integer.valueOf(oldHeight)});
            } catch (Throwable t) {
                Log.w(FloatingApp.TAG, t);
            }
        }
    }
}
