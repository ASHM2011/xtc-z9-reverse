package com.applisto.appcloner.classes.secondary.util;

import android.content.Context;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class SystemExitHook {
    private static final String TAG = SystemExitHook.class.getSimpleName();
    private static final List<SystemExitHook> sHooks = new ArrayList();
    private static boolean sInstalled;

    protected abstract boolean onSystemExit(int i);

    public void install(Context context) {
        Log.i(TAG, "install; ");
        synchronized (SystemExitHook.class) {
            if (!sInstalled) {
                Hooking.initHooking(context);
                Hooking.addHookClass(Hook.class);
                Log.i(TAG, "install; hooks installed");
                sInstalled = true;
            }
            sHooks.add(this);
        }
    }

    @HookReflectClass("java.lang.System")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("exit")
        @MethodParams({int.class})
        static Method exitBackup;

        @MethodParams({int.class})
        @HookMethod("exit")
        public static void exitHook(int status) throws Throwable {
            String str = SystemExitHook.TAG;
            Log.i(str, "exitHook; status: " + status);
            boolean allow = true;
            synchronized (SystemExitHook.class) {
                for (SystemExitHook hooks : SystemExitHook.sHooks) {
                    allow &= hooks.onSystemExit(status);
                }
            }
            String str2 = SystemExitHook.TAG;
            Log.i(str2, "systemExitHook; allow: " + allow);
            if (allow) {
                Hooking.callStaticOrigin(exitBackup, new Object[]{Integer.valueOf(status)});
            }
        }

        public static void exitHook(Class clazz, int status) throws Throwable {
            exitHook(status);
        }
    }
}
