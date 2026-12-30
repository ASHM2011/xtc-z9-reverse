package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.applisto.appcloner.classes.secondary.DisablePermissionPrompts;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.util.Arrays;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisablePermissionPrompts {
    private static final String TAG = DisablePermissionPrompts.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook1.class);
        Hooking.addHookClass(Hook2.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookClass(Activity.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @MethodParams({String[].class, int.class})
        @HookMethod("requestPermissions")
        public static void requestPermissionsHook(final Activity thiz, final String[] permissions, final int requestCode) {
            String str = DisablePermissionPrompts.TAG;
            Log.i(str, "requestPermissionsHook; permissions: " + Arrays.toString(permissions) + ", requestCode: " + requestCode);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$DisablePermissionPrompts$Hook1$okMzY3O3caSsD5iGxAzk6M1umoM
                @Override // java.lang.Runnable
                public final void run() {
                    DisablePermissionPrompts.Hook1.lambda$requestPermissionsHook$0(thiz, requestCode, permissions);
                }
            }, 250L);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$requestPermissionsHook$0(Activity thiz, int requestCode, String[] permissions) {
            try {
                thiz.onRequestPermissionsResult(requestCode, permissions, new int[permissions.length]);
            } catch (Throwable t) {
                Log.w(DisablePermissionPrompts.TAG, t);
            }
        }
    }

    @HookReflectClass("android.app.Fragment")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @MethodParams({String[].class, int.class})
        @HookMethod("requestPermissions")
        public static void requestPermissionsHook(final Fragment thiz, final String[] permissions, final int requestCode) {
            String str = DisablePermissionPrompts.TAG;
            Log.i(str, "requestPermissionsHook; permissions: " + Arrays.toString(permissions) + ", requestCode: " + requestCode);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$DisablePermissionPrompts$Hook2$R69KA32nb_SaYCym4ieHTuCmxmw
                @Override // java.lang.Runnable
                public final void run() {
                    DisablePermissionPrompts.Hook2.lambda$requestPermissionsHook$0(thiz, requestCode, permissions);
                }
            }, 250L);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$requestPermissionsHook$0(Fragment thiz, int requestCode, String[] permissions) {
            try {
                thiz.onRequestPermissionsResult(requestCode, permissions, new int[permissions.length]);
            } catch (Throwable t) {
                Log.w(DisablePermissionPrompts.TAG, t);
            }
        }
    }
}
