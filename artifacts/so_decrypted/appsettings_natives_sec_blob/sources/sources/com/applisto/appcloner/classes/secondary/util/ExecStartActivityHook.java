package com.applisto.appcloner.classes.secondary.util;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class ExecStartActivityHook {
    private static final String TAG = ExecStartActivityHook.class.getSimpleName();
    private static final List<ExecStartActivityHook> sHooks = new ArrayList();
    private static boolean sInstalled;

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class ExecStartActivityArgs {
        public IBinder contextThread;
        public Intent intent;
        public Bundle options;
        public int requestCode;
        public Activity target;
        public IBinder token;
        public Context who;
    }

    protected abstract boolean onExecStartActivity(ExecStartActivityArgs execStartActivityArgs);

    public void install(Context context) {
        Log.i(TAG, "install; ");
        if (!sInstalled) {
            new InstrumentationWrapper() { // from class: com.applisto.appcloner.classes.secondary.util.ExecStartActivityHook.1
                public Instrumentation.ActivityResult execStartActivity(Context who, IBinder contextThread, IBinder token, Activity target, Intent intent, int requestCode, Bundle options) {
                    String str = ExecStartActivityHook.TAG;
                    Log.i(str, "execStartActivity; intent: " + intent);
                    ExecStartActivityArgs args = new ExecStartActivityArgs();
                    args.who = who;
                    args.contextThread = contextThread;
                    args.token = token;
                    args.target = target;
                    args.intent = intent;
                    args.requestCode = requestCode;
                    args.options = options;
                    for (ExecStartActivityHook hook : ExecStartActivityHook.sHooks) {
                        if (!hook.onExecStartActivity(args)) {
                            return null;
                        }
                    }
                    try {
                        Method m = Instrumentation.class.getMethod("execStartActivity", Context.class, IBinder.class, IBinder.class, Activity.class, Intent.class, Integer.TYPE, Bundle.class);
                        try {
                            return (Instrumentation.ActivityResult) m.invoke(this.mOriginalInstrumentation, args.who, args.contextThread, args.token, args.target, args.intent, Integer.valueOf(args.requestCode), args.options);
                        } catch (RuntimeException e) {
                            throw e;
                        } catch (Exception e2) {
                            e = e2;
                            Log.w(ExecStartActivityHook.TAG, e);
                            throw new RuntimeException(e);
                        }
                    } catch (RuntimeException e3) {
                        throw e3;
                    } catch (Exception e4) {
                        e = e4;
                    }
                }
            };
            sInstalled = true;
        }
        sHooks.add(this);
        String str = TAG;
        Log.i(str, "install; installed ExecStartActivityHook: " + getClass());
    }
}
