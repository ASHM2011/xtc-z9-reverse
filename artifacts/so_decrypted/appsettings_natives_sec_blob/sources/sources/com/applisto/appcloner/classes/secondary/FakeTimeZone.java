package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.os.Build;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Field;
import java.util.TimeZone;
import java.util.function.Supplier;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class FakeTimeZone {
    private static final String TAG = FakeTimeZone.class.getSimpleName();
    private static TimeZone sTimeZone;

    public static void install(Context context, final String timeZoneId) {
        String str = TAG;
        Log.i(str, "install; timeZoneId: " + timeZoneId);
        sTimeZone = TimeZone.getTimeZone(timeZoneId);
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                Class<?> clazz = Class.forName("dalvik.system.RuntimeHooks");
                Field f = clazz.getDeclaredField("zoneIdSupplier");
                f.setAccessible(true);
                f.set(null, new Supplier() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$FakeTimeZone$_BU-A3I0VtmWDCglP5vWsMaoPe4
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return FakeTimeZone.lambda$install$0(timeZoneId);
                    }
                });
                TimeZone.setDefault(null);
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        } else {
            TimeZone.setDefault(sTimeZone);
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook.class);
        }
        Log.i(TAG, "install; hooks installed");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ String lambda$install$0(String timeZoneId) {
        return timeZoneId;
    }

    @HookClass(TimeZone.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethod("getDefault")
        public static TimeZone getDefaultHook() {
            Log.i(FakeTimeZone.TAG, "getDefaultHook; ");
            return (TimeZone) FakeTimeZone.sTimeZone.clone();
        }

        public static TimeZone getDefaultHook(Class clazz) {
            return getDefaultHook();
        }

        @MethodParams({TimeZone.class})
        @HookMethod("setDefault")
        public static void setDefaultHook(TimeZone timeZone) {
            String str = FakeTimeZone.TAG;
            Log.i(str, "setDefaultHook; timeZone: " + timeZone);
        }

        public static void setDefaultHook(Class clazz, TimeZone timeZone) {
            setDefaultHook(timeZone);
        }
    }
}
