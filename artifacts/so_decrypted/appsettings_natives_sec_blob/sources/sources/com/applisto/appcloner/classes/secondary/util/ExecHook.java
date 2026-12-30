package com.applisto.appcloner.classes.secondary.util;

import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class ExecHook {
    private static final String TAG = ExecHook.class.getSimpleName();
    private static final List<ExecHook> sExecHooks = new ArrayList();
    private static boolean sInstalled;

    protected abstract String[] handleExec(String[] strArr);

    public synchronized void install() {
        Log.i(TAG, "install; ");
        if (!sInstalled) {
            Hooking.initHooking(Utils.getApplication());
            Hooking.addHookClass(Hook.class);
            Log.i(TAG, "install; hooks installed");
            sInstalled = true;
        }
        sExecHooks.add(this);
    }

    @HookReflectClass("java.lang.Runtime")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("exec")
        @MethodParams({String[].class, String[].class, File.class})
        static Method execBackup;

        @MethodParams({String[].class, String[].class, File.class})
        @HookMethod("exec")
        public static Process execHook(Runtime thiz, String[] cmdarray, String[] envp, File dir) throws Throwable {
            String str = ExecHook.TAG;
            Log.i(str, "execHook; cmdarray: " + Arrays.toString(cmdarray));
            for (ExecHook execHook : ExecHook.sExecHooks) {
                if (cmdarray != null) {
                    try {
                        cmdarray = execHook.handleExec(cmdarray);
                    } catch (Exception e) {
                        Log.w(ExecHook.TAG, e);
                    }
                }
            }
            return (Process) Hooking.callInstanceOrigin(execBackup, thiz, new Object[]{cmdarray, envp, dir});
        }
    }
}
