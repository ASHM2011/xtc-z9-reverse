package com.applisto.appcloner.classes.secondary;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class IgnoreCrashes {
    private static final String TAG = IgnoreCrashes.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook1.class);
        Hooking.addHookClass(Hook2.class);
        Hooking.addHookClass(Hook3.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookReflectClass("android.os.Handler")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @HookMethodBackup("dispatchMessage")
        @MethodParams({Message.class})
        static Method dispatchMessageBackup;
        @HookMethodBackup("handleCallback")
        @MethodParams({Message.class})
        static Method handleCallbackBackup;

        @MethodParams({Message.class})
        @HookMethod("dispatchMessage")
        public static void dispatchMessageHook(Handler thiz, Message msg) {
            try {
                Hooking.callInstanceOrigin(dispatchMessageBackup, thiz, new Object[]{msg});
            } catch (Throwable t) {
                Log.w(IgnoreCrashes.TAG, t);
            }
        }

        @MethodParams({Message.class})
        @HookMethod("handleCallback")
        public static void handleCallbackHook(Message msg) {
            try {
                Hooking.callStaticOrigin(handleCallbackBackup, new Object[]{msg});
            } catch (Throwable t) {
                Log.w(IgnoreCrashes.TAG, t);
            }
        }

        public static void handleCallbackHook(Class clazz, Message msg) {
            handleCallbackHook(msg);
        }
    }

    @HookReflectClass("android.app.ContextImpl$ApplicationContentResolver")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @HookMethodBackup("acquireProvider")
        @MethodParams({Context.class, String.class})
        static Method acquireProviderBackup;

        @MethodParams({Context.class, String.class})
        @HookMethod("acquireProvider")
        public static Object acquireProviderHook(Object thiz, Context context, String auth) {
            String str = IgnoreCrashes.TAG;
            Log.i(str, "acquireProviderHook; auth: " + auth);
            try {
                return Hooking.callInstanceOrigin(acquireProviderBackup, thiz, new Object[]{context, auth});
            } catch (Throwable t) {
                Log.w(IgnoreCrashes.TAG, t);
                return null;
            }
        }
    }

    @HookClass(ContentResolver.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook3 {
        @HookMethodBackup("insert")
        @MethodParams({Uri.class, ContentValues.class})
        static Method insertBackup;

        @MethodParams({Uri.class, ContentValues.class})
        @HookMethod("insert")
        public static Uri insertHook(Object thiz, Uri uri, ContentValues values) {
            Log.i(IgnoreCrashes.TAG, "insertHook; ");
            try {
                return (Uri) Hooking.callInstanceOrigin(insertBackup, thiz, new Object[]{uri, values});
            } catch (Throwable t) {
                Log.w(IgnoreCrashes.TAG, t);
                return null;
            }
        }
    }
}
