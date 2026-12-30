package com.applisto.appcloner.classes.secondary;

import android.app.Application;
import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class FlickrSupport {
    private static final String TAG = FlickrSupport.class.getSimpleName();
    private static Class<?> sFlickrClass;

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        try {
            sFlickrClass = Class.forName("com.yahoo.mobile.client.android.share.flickr.Flickr");
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook.class);
            Log.i(TAG, "install; hooks installed");
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    @HookReflectClass("com.yahoo.mobile.client.android.share.flickr.Flickr")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("preconnect")
        @MethodParams({int.class, int.class})
        static Method preconnectBackup;

        @MethodParams({int.class, int.class})
        @HookMethod("preconnect")
        public static void preconnectHook(Object thiz, int i1, int i2) throws Throwable {
            Log.i(FlickrSupport.TAG, "preconnectHook; ");
            try {
                Method m = FlickrSupport.sFlickrClass.getMethod("setAppContext", Context.class);
                Application application = Utils.getApplication();
                m.invoke(thiz, application);
                String str = FlickrSupport.TAG;
                Log.i(str, "preconnectHook; setAppContext -> application: " + application);
            } catch (Throwable t) {
                Log.w(FlickrSupport.TAG, t);
            }
            Hooking.callInstanceOrigin(preconnectBackup, thiz, new Object[]{Integer.valueOf(i1), Integer.valueOf(i2)});
        }
    }
}
