package com.applisto.appcloner.classes.secondary.util;

import android.content.Context;
import android.view.KeyEvent;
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
public abstract class DecorViewDispatchKeyEventHook {
    private static final String TAG = DecorViewDispatchKeyEventHook.class.getSimpleName();
    private static List<DecorViewDispatchKeyEventHook> sHooks = new ArrayList();
    private static boolean sInstalled;

    protected abstract Boolean dispatchKeyEventHook(View view, KeyEvent keyEvent);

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
        Log.i(str, "install; installed DecorViewDispatchKeyEventHook: " + getClass());
    }

    @HookReflectClass("com.android.internal.policy.DecorView")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("dispatchKeyEvent")
        @MethodParams({KeyEvent.class})
        static Method dispatchKeyEventBackup;

        @MethodParams({KeyEvent.class})
        @HookMethod("dispatchKeyEvent")
        public static boolean dispatchKeyEventHook(View thiz, KeyEvent event) throws Throwable {
            String str = DecorViewDispatchKeyEventHook.TAG;
            Log.i(str, "dispatchKeyEventHook; event: " + event);
            for (DecorViewDispatchKeyEventHook hook : DecorViewDispatchKeyEventHook.sHooks) {
                Boolean b = hook.dispatchKeyEventHook(thiz, event);
                if (b != null) {
                    return b.booleanValue();
                }
            }
            return ((Boolean) Hooking.callInstanceOrigin(dispatchKeyEventBackup, thiz, new Object[]{event})).booleanValue();
        }
    }
}
