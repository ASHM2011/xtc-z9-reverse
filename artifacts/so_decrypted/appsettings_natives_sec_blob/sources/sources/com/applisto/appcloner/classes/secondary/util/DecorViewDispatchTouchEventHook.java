package com.applisto.appcloner.classes.secondary.util;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class DecorViewDispatchTouchEventHook {
    private static final String TAG = DecorViewDispatchTouchEventHook.class.getSimpleName();
    private static List<DecorViewDispatchTouchEventHook> sHooks = new ArrayList();
    private static boolean sInstalled;

    protected abstract Boolean dispatchTouchEventHook(View view, MotionEvent motionEvent);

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
        Log.i(str, "install; installed DecorViewDispatchTouchEventHook: " + getClass());
    }

    @HookReflectClass("com.android.internal.policy.DecorView")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("dispatchTouchEvent")
        @MethodParams({MotionEvent.class})
        static Method dispatchTouchEventBackup;

        @MethodParams({MotionEvent.class})
        @HookMethod("dispatchTouchEvent")
        public static boolean dispatchTouchEventHook(View thiz, MotionEvent ev) throws Throwable {
            for (DecorViewDispatchTouchEventHook hook : DecorViewDispatchTouchEventHook.sHooks) {
                Boolean b = hook.dispatchTouchEventHook(thiz, ev);
                if (b != null) {
                    return b.booleanValue();
                }
            }
            return ((Boolean) Hooking.callInstanceOrigin(dispatchTouchEventBackup, thiz, new Object[]{ev})).booleanValue();
        }
    }
}
