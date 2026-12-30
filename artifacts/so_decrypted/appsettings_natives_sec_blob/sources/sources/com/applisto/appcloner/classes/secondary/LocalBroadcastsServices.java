package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.content.Intent;
import com.applisto.appcloner.classes.secondary.util.IActivityManagerHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class LocalBroadcastsServices {
    private static final String TAG = LocalBroadcastsServices.class.getSimpleName();

    public static void install(final Context context, final String originalPackageName) {
        String str = TAG;
        Log.i(str, "install; originalPackageName: " + originalPackageName);
        try {
            final String packageName = context.getPackageName();
            new IActivityManagerHook() { // from class: com.applisto.appcloner.classes.secondary.LocalBroadcastsServices.1
                @Override // com.applisto.appcloner.classes.secondary.util.GenericProxy, java.lang.reflect.InvocationHandler
                public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                    try {
                        String name = method.getName();
                        if ("broadcastIntent".equals(name) || "unbroadcastIntent".equals(name) || "startService".equals(name) || "stopService".equals(name)) {
                            Intent intent = (Intent) args[1];
                            LocalActivities.handleIntent(context, name, intent, originalPackageName, packageName, false);
                        }
                    } catch (Exception e) {
                        Log.w(LocalBroadcastsServices.TAG, e);
                    }
                    return method.invoke(this.mOriginalInstance, args);
                }
            }.install();
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
