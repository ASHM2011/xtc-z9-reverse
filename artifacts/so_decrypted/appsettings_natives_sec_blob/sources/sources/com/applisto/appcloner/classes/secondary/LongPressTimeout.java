package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.view.GestureDetector;
import android.view.ViewConfiguration;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import java.lang.reflect.Field;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class LongPressTimeout {
    private static final String TAG = LongPressTimeout.class.getSimpleName();
    private static int sLongPressTimeoutMillis;

    public static void install(Context context, int longPressTimeoutMillis) {
        String str = TAG;
        Log.i(str, "install; longPressTimeoutMillis: " + longPressTimeoutMillis);
        sLongPressTimeoutMillis = longPressTimeoutMillis;
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
        try {
            Field f = GestureDetector.class.getDeclaredField("LONGPRESS_TIMEOUT");
            f.setAccessible(true);
            f.set(null, Integer.valueOf(longPressTimeoutMillis));
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
        try {
            Field f2 = Class.forName("android.support.v4.view.GestureDetectorCompat$GestureDetectorCompatImplBase").getDeclaredField("LONGPRESS_TIMEOUT");
            f2.setAccessible(true);
            f2.set(null, Integer.valueOf(longPressTimeoutMillis));
        } catch (ClassNotFoundException e) {
        } catch (Throwable t2) {
            Log.w(TAG, t2);
        }
        try {
            Field f3 = Class.forName("androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImplBase").getDeclaredField("LONGPRESS_TIMEOUT");
            f3.setAccessible(true);
            f3.set(null, Integer.valueOf(longPressTimeoutMillis));
        } catch (ClassNotFoundException e2) {
        } catch (Throwable t3) {
            Log.w(TAG, t3);
        }
    }

    @HookClass(ViewConfiguration.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethod("getLongPressTimeout")
        public static int getLongPressTimeoutHook() {
            Log.i(LongPressTimeout.TAG, "getLongPressTimeoutHook; ");
            return LongPressTimeout.sLongPressTimeoutMillis;
        }

        public static int getLongPressTimeoutHook(Class clazz) {
            return getLongPressTimeoutHook();
        }
    }
}
