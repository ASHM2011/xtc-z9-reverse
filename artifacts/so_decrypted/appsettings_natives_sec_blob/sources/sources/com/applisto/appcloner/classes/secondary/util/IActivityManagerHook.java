package com.applisto.appcloner.classes.secondary.util;

import java.lang.reflect.Field;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class IActivityManagerHook extends GenericProxy {
    private static final String TAG = IActivityManagerHook.class.getSimpleName();

    public void install() throws Exception {
        Object singleton;
        String str = TAG;
        Log.i(str, "install; getClass(): " + getClass());
        try {
            Class<?> activityManagerNativeClass = Class.forName("android.app.ActivityManagerNative");
            Field defaultField = activityManagerNativeClass.getDeclaredField("gDefault");
            defaultField.setAccessible(true);
            singleton = defaultField.get(null);
        } catch (Exception e) {
            Class<?> activityManagerClass = Class.forName("android.app.ActivityManager");
            Field f = activityManagerClass.getDeclaredField("IActivityManagerSingleton");
            f.setAccessible(true);
            singleton = f.get(null);
        }
        installField(Class.forName("android.util.Singleton"), "mInstance", singleton);
    }
}
