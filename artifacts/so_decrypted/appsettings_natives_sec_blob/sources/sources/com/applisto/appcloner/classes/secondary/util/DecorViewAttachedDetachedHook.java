package com.applisto.appcloner.classes.secondary.util;

import android.content.Context;
import android.view.View;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class DecorViewAttachedDetachedHook {
    private static final String TAG = DecorViewAttachedDetachedHook.class.getSimpleName();
    private static List<DecorViewAttachedDetachedHook> sHooks = new ArrayList();
    private static boolean sInstalled;

    protected abstract void onDecorViewAttached(View view);

    protected abstract void onDecorViewDetached(View view);

    public void install(Context context) {
        Log.i(TAG, "install; ");
        if (!sInstalled) {
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook.class);
            Log.i(TAG, "install; hooks installed");
            sInstalled = true;
        }
        sHooks.add(this);
        String str = TAG;
        Log.i(str, "install; installed DecorViewAttachedDetachedHook: " + getClass());
    }

    @HookReflectClass("com.android.internal.policy.DecorView")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("onAttachedToWindow")
        static Method onAttachedToWindowBackup;
        @HookMethodBackup("onDetachedFromWindow")
        static Method onDetachedFromWindowBackup;

        @HookMethod("onAttachedToWindow")
        public static void onAttachedToWindowHook(Object thiz) throws Throwable {
            Hooking.callInstanceOrigin(onAttachedToWindowBackup, thiz, new Object[0]);
            for (DecorViewAttachedDetachedHook hook : DecorViewAttachedDetachedHook.sHooks) {
                hook.onDecorViewAttached((View) thiz);
            }
        }

        @HookMethod("onDetachedFromWindow")
        public static void onDetachedFromWindowHook(Object thiz) throws Throwable {
            Hooking.callInstanceOrigin(onDetachedFromWindowBackup, thiz, new Object[0]);
            for (DecorViewAttachedDetachedHook hook : DecorViewAttachedDetachedHook.sHooks) {
                hook.onDecorViewDetached((View) thiz);
            }
        }
    }
}
