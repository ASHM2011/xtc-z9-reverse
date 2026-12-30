package com.applisto.appcloner.classes.secondary.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class RegisterReceiverHook {
    private static final String TAG = RegisterReceiverHook.class.getSimpleName();
    private static final List<RegisterReceiverHook> sHooks = new ArrayList();
    private static boolean sInstalled;

    protected abstract boolean onInterceptRegisterReceiver(AtomicReference<BroadcastReceiver> atomicReference, AtomicReference<IntentFilter> atomicReference2, AtomicReference<Intent> atomicReference3);

    public void install(Context context) {
        Log.i(TAG, "install; ");
        synchronized (RegisterReceiverHook.class) {
            if (!sInstalled) {
                Hooking.initHooking(context);
                Hooking.addHookClass(Hook.class);
                Log.i(TAG, "install; hooks installed");
                sInstalled = true;
            }
            sHooks.add(this);
        }
    }

    @HookReflectClass("android.app.ContextImpl")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("registerReceiverInternal")
        @MethodParams({BroadcastReceiver.class, int.class, IntentFilter.class, String.class, Handler.class, Context.class, int.class})
        static Method registerReceiverInternalBackup;
        @HookMethodBackup("unregisterReceiver")
        @MethodParams({BroadcastReceiver.class})
        static Method unregisterReceiverBackup;

        @MethodParams({BroadcastReceiver.class, int.class, IntentFilter.class, String.class, Handler.class, Context.class, int.class})
        @HookMethod("registerReceiverInternal")
        public static Intent registerReceiverInternalHook(Object thiz, BroadcastReceiver receiver, int userId, IntentFilter filter, String broadcastPermission, Handler scheduler, Context context, int flags) throws Throwable {
            AtomicReference<BroadcastReceiver> receiverRef = new AtomicReference<>(receiver);
            AtomicReference<IntentFilter> filterRef = new AtomicReference<>(filter);
            AtomicReference<Intent> intentRef = new AtomicReference<>();
            for (RegisterReceiverHook hook : RegisterReceiverHook.sHooks) {
                if (hook.onInterceptRegisterReceiver(receiverRef, filterRef, intentRef)) {
                    return intentRef.get();
                }
            }
            return (Intent) Hooking.callInstanceOrigin(registerReceiverInternalBackup, thiz, new Object[]{receiverRef.get(), Integer.valueOf(userId), filterRef.get(), broadcastPermission, scheduler, context, Integer.valueOf(flags)});
        }

        @MethodParams({BroadcastReceiver.class})
        @HookMethod("unregisterReceiver")
        public static void unregisterReceiverHook(Object thiz, BroadcastReceiver receiver) {
            try {
                Hooking.callInstanceOrigin(unregisterReceiverBackup, thiz, new Object[]{receiver});
            } catch (Throwable th) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void disableActions(IntentFilter filter, Collection<String> actionsToDisable) {
        try {
            Field f = IntentFilter.class.getDeclaredField("mActions");
            f.setAccessible(true);
            ArrayList<String> actions = (ArrayList) f.get(filter);
            if (actions != null) {
                for (int n = 0; n < actions.size(); n++) {
                    String action = actions.get(n);
                    if (actionsToDisable.contains(action)) {
                        actions.set(n, "_______NULL_______");
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
