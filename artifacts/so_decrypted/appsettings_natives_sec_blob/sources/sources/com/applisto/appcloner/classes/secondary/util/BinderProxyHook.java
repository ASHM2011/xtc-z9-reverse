package com.applisto.appcloner.classes.secondary.util;

import android.content.Context;
import android.os.Parcel;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class BinderProxyHook {
    private static Method sGetInterfaceDescriptorMethod;
    private static boolean sInstalled;
    private static final String TAG = BinderProxyHook.class.getSimpleName();
    private static final List<BinderProxyHook> sHooks = new ArrayList();

    public void install(Context context) {
        Log.i(TAG, "install; ");
        synchronized (BinderProxyHook.class) {
            if (!sInstalled) {
                sGetInterfaceDescriptorMethod = Class.forName("android.os.BinderProxy").getMethod("getInterfaceDescriptor", new Class[0]);
                Hooking.initHooking(context);
                Hooking.addHookClass(Hook.class);
                Log.i(TAG, "install; hooks installed");
                sInstalled = true;
            }
            sHooks.add(this);
        }
    }

    protected void onBeforeTransact(String descriptor, int code, Parcel data, Parcel reply, int flags) {
    }

    protected void onAfterTransact(String descriptor, boolean result, Parcel reply) {
    }

    @HookReflectClass("android.os.BinderProxy")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("transact")
        @MethodParams({int.class, Parcel.class, Parcel.class, int.class})
        static Method transactBackup;

        @MethodParams({int.class, Parcel.class, Parcel.class, int.class})
        @HookMethod("transact")
        public static boolean transactHook(Object thiz, int code, Parcel data, Parcel reply, int flags) throws Throwable {
            String descriptor = (String) BinderProxyHook.sGetInterfaceDescriptorMethod.invoke(thiz, new Object[0]);
            for (BinderProxyHook hook : BinderProxyHook.sHooks) {
                hook.onBeforeTransact(descriptor, code, data, reply, flags);
            }
            boolean result = ((Boolean) Hooking.callInstanceOrigin(transactBackup, thiz, new Object[]{Integer.valueOf(code), data, reply, Integer.valueOf(flags)})).booleanValue();
            for (BinderProxyHook hook2 : BinderProxyHook.sHooks) {
                hook2.onAfterTransact(descriptor, result, reply);
            }
            return result;
        }
    }
}
