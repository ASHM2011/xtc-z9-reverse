package com.applisto.appcloner.classes.secondary.util;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class WindowManagerHook {
    private static final String TAG = WindowManagerHook.class.getSimpleName();
    private static final List<WindowManagerHook> sHooks = new ArrayList();
    private static boolean sInstalled;

    public void install(Context context) {
        Log.i(TAG, "install; ");
        if (!sInstalled) {
            sInstalled = true;
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook.class);
            Log.i(TAG, "install; hooks installed");
        }
        sHooks.add(this);
        String str = TAG;
        Log.i(str, "install; installed WindowManagerHook: " + getClass());
    }

    protected void onAddView(WindowManager windowManager, View view, ViewGroup.LayoutParams params) {
    }

    @HookReflectClass("android.view.WindowManagerImpl")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("addView")
        @MethodParams({View.class, ViewGroup.LayoutParams.class})
        static Method addViewBackup;

        @MethodParams({View.class, ViewGroup.LayoutParams.class})
        @HookMethod("addView")
        public static void addViewHook(WindowManager thiz, View view, ViewGroup.LayoutParams params) throws Throwable {
            String str = WindowManagerHook.TAG;
            Log.i(str, "addViewHook; view: " + view + ", params: " + params);
            for (WindowManagerHook hook : WindowManagerHook.sHooks) {
                try {
                    hook.onAddView(thiz, view, params);
                } catch (Exception e) {
                    Log.w(WindowManagerHook.TAG, e);
                }
            }
            Hooking.callInstanceOrigin(addViewBackup, thiz, new Object[]{view, params});
        }
    }
}
