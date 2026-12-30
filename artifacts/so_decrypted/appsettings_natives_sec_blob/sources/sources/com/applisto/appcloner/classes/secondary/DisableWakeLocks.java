package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.PowerManagerHook;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisableWakeLocks {
    private static final String TAG = DisableWakeLocks.class.getSimpleName();

    public void init(Context context) {
        new PowerManagerHook() { // from class: com.applisto.appcloner.classes.secondary.DisableWakeLocks.1
            @Override // com.applisto.appcloner.classes.secondary.util.GenericProxy, java.lang.reflect.InvocationHandler
            public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                String name = method.getName();
                if ("acquireWakeLock".equals(name) || "acquireWakeLockWithUid".equals(name)) {
                    Log.i(DisableWakeLocks.TAG, "invoke; ignoring acquireWakeLock/acquireWakeLockWithUid");
                    return null;
                } else if ("releaseWakeLock".equals(name) || "updateWakeLockUids".equals(name)) {
                    Log.i(DisableWakeLocks.TAG, "invoke; ignoring releaseWakeLock acquireWakeLock/updateWakeLockUids");
                    return null;
                } else {
                    return super.invoke(proxy, method, args);
                }
            }
        }.install(context);
        Log.i(TAG, "init; power manager hook installed");
    }
}
