package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class BukalapakSupport {
    private static final String TAG = BukalapakSupport.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookReflectClass("android.view.ViewTreeObserver")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("dispatchOnGlobalLayout")
        static Method dispatchOnGlobalLayoutBackup;
        @HookMethodBackup("dispatchOnScrollChanged")
        static Method dispatchOnScrollChangedBackup;

        @HookMethod("dispatchOnGlobalLayout")
        public static void dispatchOnGlobalLayoutHook(Object thiz) {
            try {
                Hooking.callInstanceOrigin(dispatchOnGlobalLayoutBackup, thiz, new Object[0]);
            } catch (Throwable th) {
            }
        }

        @HookMethod("dispatchOnScrollChanged")
        public static void dispatchOnScrollChangedHook(Object thiz) {
            try {
                Hooking.callInstanceOrigin(dispatchOnScrollChangedBackup, thiz, new Object[0]);
            } catch (Throwable th) {
            }
        }
    }
}
