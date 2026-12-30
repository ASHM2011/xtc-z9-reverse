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
public abstract class KillProcessHook {
    private static final String TAG = KillProcessHook.class.getSimpleName();
    private static final List<KillProcessHook> sHooks = new ArrayList();
    private static boolean sInstalled;

    protected abstract boolean onKillProcess(int i);

    public void install(Context context) {
        synchronized (KillProcessHook.class) {
            if (!sInstalled) {
                Hooking.initHooking(context);
                Hooking.addHookClass(Hook.class);
                Log.i(TAG, "install; hooks installed");
                sInstalled = true;
            }
            sHooks.add(this);
        }
    }

    @HookReflectClass("android.os.Process")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("killProcess")
        @MethodParams({int.class})
        static Method killProcessBackup;

        @MethodParams({int.class})
        @HookMethod("killProcess")
        public static void killProcessHook(int pid) throws Throwable {
            String str = KillProcessHook.TAG;
            Log.i(str, "killProcessHook; pid: " + pid);
            boolean allow = true;
            synchronized (KillProcessHook.class) {
                for (KillProcessHook hook : KillProcessHook.sHooks) {
                    allow &= hook.onKillProcess(pid);
                }
            }
            String str2 = KillProcessHook.TAG;
            Log.i(str2, "killProcessHook; allow: " + allow);
            if (allow) {
                Hooking.callStaticOrigin(killProcessBackup, new Object[]{Integer.valueOf(pid)});
            }
        }

        public static void killProcessHook(Class clazz, int pid) throws Throwable {
            killProcessHook(pid);
        }
    }
}
