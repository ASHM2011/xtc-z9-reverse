package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.os.Build;
import android.webkit.WebView;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.MethodParams;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class MakeWebViewsDebuggable {
    private static final String TAG = MakeWebViewsDebuggable.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                WebView.setWebContentsDebuggingEnabled(true);
                Hooking.initHooking(context);
                Hooking.addHookClass(Hook.class);
                Log.i(TAG, "install; hooks installed");
            } catch (Throwable t) {
                Log.w(TAG, t);
            }
        }
    }

    @HookClass(WebView.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @MethodParams({boolean.class})
        @HookMethod("setWebContentsDebuggingEnabled")
        public static void setWebContentsDebuggingEnabledHook(boolean enabled) {
            Log.i(MakeWebViewsDebuggable.TAG, "setWebContentsDebuggingEnabledHook; ");
        }
    }
}
