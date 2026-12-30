package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Debug;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class MakeDebuggable extends ActivityLifecycleListener {
    private static final String TAG = MakeDebuggable.class.getSimpleName();

    public void install(Context context, boolean waitForDebugger) {
        init();
        if (waitForDebugger) {
            Log.i(TAG, "install; waiting for debugger...");
            Debug.waitForDebugger();
        }
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(Activity activity) {
        try {
            ApplicationInfo applicationInfo = activity.getApplicationInfo();
            applicationInfo.flags &= -3;
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    @HookClass(Debug.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethod("isDebuggerConnected")
        public static boolean isDebuggerConnectedHook() {
            Log.i(MakeDebuggable.TAG, "isDebuggerConnected; ");
            return false;
        }

        public static boolean isDebuggerConnectedHook(Class clazz) {
            return isDebuggerConnectedHook();
        }

        @HookMethod("waitingForDebugger")
        public static boolean waitingForDebuggerHook() {
            Log.i(MakeDebuggable.TAG, "waitingForDebuggerHook; ");
            return false;
        }

        public static boolean waitingForDebuggerHook(Class clazz) {
            return waitingForDebuggerHook();
        }
    }
}
