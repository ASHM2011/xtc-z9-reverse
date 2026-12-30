package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.SuccessfulTask;
import com.applisto.appcloner.hooking.Hooking;
import com.google.android.gms.tasks.Task;
import com.google.firebase.appindexing.Indexable;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisableInAppSearch {
    private static final String TAG = DisableInAppSearch.class.getSimpleName();
    private static Class<?> sInstanceClass;

    public void init(Context context) {
        Log.i(TAG, "init; ");
        try {
            initAppIndex();
            initFirebaseAppIndex(context);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void initAppIndex() {
        Log.i(TAG, "initAppIndex; ");
        try {
            Class<?> appIndexApiClass = Class.forName("com.google.android.gms.appindexing.AppIndexApi");
            Object proxy = Proxy.newProxyInstance(getClass().getClassLoader(), new Class[]{appIndexApiClass}, new InvocationHandler() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$DisableInAppSearch$5Ss4-oPA4Uc-oDCmBq-t_F6UxjY
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    return DisableInAppSearch.lambda$initAppIndex$0(obj, method, objArr);
                }
            });
            Class<?> appIndexClazz = Class.forName("com.google.android.gms.appindexing.AppIndex");
            Field f = appIndexClazz.getField("AppIndexApi");
            f.setAccessible(true);
            f.set(null, proxy);
            Log.i(TAG, "initAppIndex; AppIndexApi proxy installed");
        } catch (ClassNotFoundException e) {
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Object lambda$initAppIndex$0(Object proxy1, Method method, Object[] args) throws Throwable {
        String str = TAG;
        Log.i(str, "invoke; method: " + method);
        if (args != null) {
            String str2 = TAG;
            Log.i(str2, "invoke; args: " + Arrays.asList(args));
            return null;
        }
        return null;
    }

    private void initFirebaseAppIndex(Context context) {
        Log.i(TAG, "initFirebaseAppIndex; ");
        try {
            Class<?> firebaseAppClass = Class.forName("com.google.firebase.FirebaseApp");
            Method m = firebaseAppClass.getMethod("initializeApp", Context.class);
            m.invoke(null, context);
            Class<?> firebaseAppIndexClass = Class.forName("com.google.firebase.appindexing.FirebaseAppIndex");
            Object instance = firebaseAppIndexClass.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            sInstanceClass = instance.getClass();
            String str = TAG;
            Log.i(str, "initFirebaseAppIndex; sInstanceClass: " + sInstanceClass);
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook.class);
            Log.i(TAG, "install; hooks installed");
            sInstanceClass.getMethod("removeAll", new Class[0]).invoke(instance, new Object[0]);
        } catch (ClassNotFoundException e) {
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        public static Class getHookClass() {
            return DisableInAppSearch.sInstanceClass;
        }

        @MethodParams({Indexable[].class})
        @HookMethod("update")
        public static Task<Void> updateHook(Object thiz, Indexable... indexables) {
            Log.i(DisableInAppSearch.TAG, "updateHook; skipping update of indexables");
            return new SuccessfulTask(null);
        }
    }
}
