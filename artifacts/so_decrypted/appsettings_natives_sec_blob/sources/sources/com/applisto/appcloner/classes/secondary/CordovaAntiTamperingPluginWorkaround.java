package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.ReflectionUtil;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookReflectClass;
import org.json.JSONObject;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class CordovaAntiTamperingPluginWorkaround {
    private static final String TAG = CordovaAntiTamperingPluginWorkaround.class.getSimpleName();

    static /* synthetic */ Object access$100() {
        return getOkPluginResult();
    }

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookReflectClass("com.duddu.antitampering.AntiTamperingPlugin")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethod("checkAndStopExecution")
        public static void checkAndStopExecutionHook(Object thiz) {
            Log.i(CordovaAntiTamperingPluginWorkaround.TAG, "checkAndStopExecutionHook; ");
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [com.applisto.appcloner.classes.secondary.CordovaAntiTamperingPluginWorkaround$Hook$1] */
        @HookMethod("execute")
        public static boolean executeHook(Object thiz, String action, Object args, final Object callbackContext) {
            String str = CordovaAntiTamperingPluginWorkaround.TAG;
            Log.i(str, "executeHook; action: " + action + ", callbackContext: " + callbackContext);
            if ("verify".equals(action)) {
                new Thread() { // from class: com.applisto.appcloner.classes.secondary.CordovaAntiTamperingPluginWorkaround.Hook.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            Object pluginResult = CordovaAntiTamperingPluginWorkaround.access$100();
                            String str2 = CordovaAntiTamperingPluginWorkaround.TAG;
                            Log.i(str2, "executeHook; run; pluginResult: " + pluginResult);
                            ReflectionUtil.invokeMethod(callbackContext, "sendPluginResult", pluginResult);
                        } catch (Throwable t) {
                            Log.w(CordovaAntiTamperingPluginWorkaround.TAG, t);
                        }
                    }
                }.start();
                return true;
            }
            return false;
        }
    }

    private static Object getOkPluginResult() {
        Object status = ReflectionUtil.getEnum("org.apache.cordova.PluginResult$Status", "OK");
        return ReflectionUtil.newInstance("org.apache.cordova.PluginResult", status, new JSONObject());
    }
}
