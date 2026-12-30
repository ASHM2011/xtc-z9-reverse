package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.applisto.appcloner.classes.secondary.util.IActivityManagerHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.SystemExitHook;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class NoKill {
    private static final String TAG = NoKill.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        new SystemExitHook() { // from class: com.applisto.appcloner.classes.secondary.NoKill.1
            @Override // com.applisto.appcloner.classes.secondary.util.SystemExitHook
            protected boolean onSystemExit(int status) {
                String str = NoKill.TAG;
                Log.i(str, "onSystemExit; status: " + status);
                return false;
            }
        }.install(context);
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                new IActivityManagerHook() { // from class: com.applisto.appcloner.classes.secondary.NoKill.2
                    @Override // com.applisto.appcloner.classes.secondary.util.GenericProxy, java.lang.reflect.InvocationHandler
                    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                        String name = method.getName();
                        if ("clearApplicationUserData".equals(name)) {
                            return true;
                        }
                        return method.invoke(this.mOriginalInstance, args);
                    }
                }.install();
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
    }

    @HookClass(Process.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("killProcess")
        @MethodParams({int.class})
        static Method killProcessBackup;

        @MethodParams({int.class})
        @HookMethod("killProcess")
        public static void killProcessHook(int pid) throws Throwable {
            String str = NoKill.TAG;
            Log.i(str, "killProcessHook; pid: " + pid);
            if (Log.getStackTraceString(new Exception()).contains("com.applisto.appcloner.classes.secondary.util.Utils.killAppProcesses")) {
                Hooking.callStaticOrigin(killProcessBackup, new Object[]{Integer.valueOf(pid)});
            }
        }

        public static void killProcessHook(Class clazz, int pid) throws Throwable {
            killProcessHook(pid);
        }
    }
}
