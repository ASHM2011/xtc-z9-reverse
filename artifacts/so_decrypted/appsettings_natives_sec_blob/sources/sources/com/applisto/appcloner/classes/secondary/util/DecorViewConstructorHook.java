package com.applisto.appcloner.classes.secondary.util;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodReflectParams;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class DecorViewConstructorHook {
    private static final String TAG = DecorViewConstructorHook.class.getSimpleName();
    private static List<DecorViewConstructorHook> sHooks = new ArrayList();
    private static boolean sInstalled;

    protected abstract void onDecorViewConstructed(View view);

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
        Log.i(str, "install; installed DecorViewConstructorHook: " + getClass());
    }

    @HookReflectClass("com.android.internal.policy.DecorView")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup
        @MethodReflectParams({"android.content.Context", MethodReflectParams.INT, "com.android.internal.policy.PhoneWindow", "android.view.WindowManager$LayoutParams"})
        static Method constructorBackup;

        @HookMethod
        @MethodReflectParams({"android.content.Context", MethodReflectParams.INT, "com.android.internal.policy.PhoneWindow", "android.view.WindowManager$LayoutParams"})
        public static void constructorHook(Object thiz, Context context, int featureId, Object window, WindowManager.LayoutParams params) throws Throwable {
            Hooking.callInstanceOrigin(constructorBackup, thiz, new Object[]{context, Integer.valueOf(featureId), window, params});
            for (DecorViewConstructorHook hook : DecorViewConstructorHook.sHooks) {
                hook.onDecorViewConstructed((View) thiz);
            }
        }
    }
}
