package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.content.Intent;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class MessengerLiteSupport {
    private static final String TAG = MessengerLiteSupport.class.getSimpleName();
    private static Method sMethod;
    private static String sPackageName;

    public static void install(Context context) {
        Method[] methods;
        Log.i(TAG, "install; ");
        sPackageName = context.getPackageName();
        try {
            Class<?> clazz = Class.forName(sPackageName + ".coreui.base.MLiteBaseFragment");
            for (Method method : clazz.getMethods()) {
                Class<?>[] params = method.getParameterTypes();
                if (params.length == 2 && Intent.class.equals(params[0]) && Integer.TYPE.equals(params[1])) {
                    sMethod = method;
                    Log.i(TAG, "install; sMethod: " + sMethod);
                }
            }
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook1.class);
            Hooking.addHookClass(Hook2.class);
            Log.i(TAG, "install; hooks installed");
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    @HookReflectClass(".coreui.base.MLiteBaseFragment")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @HookMethodBackup("")
        @MethodParams({Intent.class, int.class})
        static Method backup;

        @MethodParams({Intent.class, int.class})
        @HookMethod("")
        public static void hook(Object thiz, Intent intent, int i) throws Throwable {
            String str = MessengerLiteSupport.TAG;
            Log.i(str, "hook; intent: " + intent + ", i: " + i);
            StringBuilder sb = new StringBuilder();
            sb.append(MessengerLiteSupport.sPackageName);
            sb.append(".util.context.MLiteSecureContext_alibi");
            intent.putExtra(sb.toString(), true);
            Hooking.callInstanceOrigin(backup, thiz, new Object[]{intent, Integer.valueOf(i)});
        }

        public static Method getHookMethod(Method targetMethod) {
            return MessengerLiteSupport.sMethod;
        }

        public static String getHookMethodBackupName(Method targetMethod) {
            return MessengerLiteSupport.sMethod.getName();
        }
    }

    @HookReflectClass(".util.litedextricks.LiteDexTricks")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @MethodParams({int.class})
        @HookMethod("statOpenFile")
        public static Object hook(int i) throws Throwable {
            String str = MessengerLiteSupport.TAG;
            Log.i(str, "hook; i: " + i);
            Class<?> clazz = Class.forName("com.facebook.mlite.util.litedextricks.LiteDexTricks");
            Method method = clazz.getMethod("statOpenFile", Integer.TYPE);
            return method.invoke(null, Integer.valueOf(i));
        }
    }
}
