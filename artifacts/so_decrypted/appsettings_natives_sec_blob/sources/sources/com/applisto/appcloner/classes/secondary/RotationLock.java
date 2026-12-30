package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.view.WindowManager;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.WindowManagerGlobalHook;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class RotationLock {
    private static final String TAG = RotationLock.class.getSimpleName();
    private static String sRotationLock;

    public static void install(Context context, final String rotationLock) {
        String str = TAG;
        Log.i(str, "install; rotationLock: " + rotationLock);
        sRotationLock = rotationLock;
        try {
            new WindowManagerGlobalHook() { // from class: com.applisto.appcloner.classes.secondary.RotationLock.1
                @Override // com.applisto.appcloner.classes.secondary.util.WindowManagerGlobalHook, com.applisto.appcloner.classes.secondary.util.GenericProxy, java.lang.reflect.InvocationHandler
                public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                    WindowManager.LayoutParams params;
                    String name = method.getName();
                    if (("add".equals(name) || "addToDisplay".equals(name) || "addWithoutInputChannel".equals(name) || "addToDisplayWithoutInputChannel".equals(name) || "relayout".equals(name)) && (params = (WindowManager.LayoutParams) args[2]) != null) {
                        if ("LANDSCAPE".equals(rotationLock)) {
                            params.screenOrientation = 0;
                        } else if ("PORTRAIT".equals(rotationLock)) {
                            params.screenOrientation = 1;
                        }
                    }
                    return method.invoke(this.mOriginalInstance, args);
                }
            }.install();
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook.class);
            Log.i(TAG, "install; hooks installed");
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    @HookReflectClass("android.app.Activity")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("setRequestedOrientation")
        @MethodParams({int.class})
        static Method setRequestedOrientationBackup;

        @MethodParams({int.class})
        @HookMethod("setRequestedOrientation")
        public static void setRequestedOrientationHook(Activity thiz, int requestedOrientation) throws Throwable {
            String str = RotationLock.TAG;
            Log.i(str, "setRequestedOrientationHook; requestedOrientation: " + requestedOrientation);
            if (!"LANDSCAPE".equals(RotationLock.sRotationLock)) {
                if ("PORTRAIT".equals(RotationLock.sRotationLock)) {
                    requestedOrientation = 1;
                }
            } else {
                requestedOrientation = 0;
            }
            Hooking.callInstanceOrigin(setRequestedOrientationBackup, thiz, new Object[]{Integer.valueOf(requestedOrientation)});
        }
    }
}
