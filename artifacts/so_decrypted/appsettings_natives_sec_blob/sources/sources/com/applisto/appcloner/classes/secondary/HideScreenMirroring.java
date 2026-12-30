package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.media.MediaRouter;
import android.view.Display;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class HideScreenMirroring {
    private static final String TAG = HideScreenMirroring.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        try {
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook1.class);
            Hooking.addHookClass(Hook2.class);
            Log.i(TAG, "install; hooks installed");
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    @HookClass(DisplayManager.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @HookMethodBackup("getDisplays")
        static Method getDisplaysBackup;

        @HookMethod("getDisplays")
        public static Display[] getDisplaysHook(DisplayManager thiz) throws Throwable {
            Log.i(HideScreenMirroring.TAG, "getDisplaysHook; ");
            Display[] displays = (Display[]) Hooking.callInstanceOrigin(getDisplaysBackup, thiz, new Object[0]);
            try {
                Display[] newDisplays = new Display[1];
                System.arraycopy(displays, 0, newDisplays, 0, 1);
                return newDisplays;
            } catch (Exception e) {
                Log.w(HideScreenMirroring.TAG, e);
                return displays;
            }
        }
    }

    @HookClass(MediaRouter.RouteInfo.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @HookMethod("getPresentationDisplay")
        public static Display getPresentationDisplayHook(MediaRouter.RouteInfo thiz) {
            Log.i(HideScreenMirroring.TAG, "getPresentationDisplayHook; ");
            return null;
        }
    }
}
