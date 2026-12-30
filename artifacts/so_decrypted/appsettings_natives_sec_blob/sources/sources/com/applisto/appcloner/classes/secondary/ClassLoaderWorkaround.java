package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ClassLoaderWorkaround {
    private static final String TAG = ClassLoaderWorkaround.class.getSimpleName();
    private static String sOriginalPackageName;
    private static String sPackageName;

    public static void install(Context context, String originalPackageName) {
        sPackageName = context.getPackageName();
        sOriginalPackageName = originalPackageName;
        String str = TAG;
        Log.i(str, "install; sPackageName: " + sPackageName + ", sOriginalPackageName: " + sOriginalPackageName);
        Hooking.initHooking(context);
        if (!Utils.isX86()) {
            Hooking.addHookClass(Hook.class);
            Log.i(TAG, "install; hooks installed");
            return;
        }
        Log.w(TAG, "install; not installing hooks on x86");
    }

    @HookClass(Class.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("forName")
        @MethodParams({String.class, boolean.class, ClassLoader.class})
        static Method forNameBackup;

        @MethodParams({String.class, boolean.class, ClassLoader.class})
        @HookMethod("forName")
        public static Class<?> forNameHook(String name, boolean initialize, ClassLoader loader) throws Throwable {
            try {
                return (Class) Hooking.callStaticOrigin(forNameBackup, new Object[]{name, Boolean.valueOf(initialize), loader});
            } catch (ClassNotFoundException e) {
                if (name.contains(ClassLoaderWorkaround.sPackageName)) {
                    Log.w(ClassLoaderWorkaround.TAG, e.toString());
                    Class<?> clazz = (Class) Hooking.callStaticOrigin(forNameBackup, new Object[]{name.replace(ClassLoaderWorkaround.sPackageName, ClassLoaderWorkaround.sOriginalPackageName), Boolean.valueOf(initialize), loader});
                    String str = ClassLoaderWorkaround.TAG;
                    Log.i(str, "forNameHook; clazz: " + clazz);
                    return clazz;
                } else if (name.contains(ClassLoaderWorkaround.sOriginalPackageName)) {
                    Log.w(ClassLoaderWorkaround.TAG, e.toString());
                    Class<?> clazz2 = (Class) Hooking.callStaticOrigin(forNameBackup, new Object[]{name.replace(ClassLoaderWorkaround.sOriginalPackageName, ClassLoaderWorkaround.sPackageName), Boolean.valueOf(initialize), loader});
                    String str2 = ClassLoaderWorkaround.TAG;
                    Log.i(str2, "forNameHook; clazz: " + clazz2);
                    return clazz2;
                } else {
                    throw e;
                }
            } catch (Throwable t) {
                Log.w(ClassLoaderWorkaround.TAG, t);
                throw t;
            }
        }

        public static Class<?> forNameHook(Class clazz, String name, boolean initialize, ClassLoader loader) throws Throwable {
            return forNameHook(name, initialize, loader);
        }
    }
}
