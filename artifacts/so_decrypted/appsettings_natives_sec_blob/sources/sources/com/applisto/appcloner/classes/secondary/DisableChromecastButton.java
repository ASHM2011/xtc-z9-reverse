package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.media.MediaRouter;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.applisto.appcloner.classes.secondary.DisableChromecastButton;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import com.swift.sandhook.annotation.MethodReflectParams;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisableChromecastButton {
    private static final String TAG = DisableChromecastButton.class.getSimpleName();
    private static boolean sGetRouteAtHookCalled;
    private static MediaRouter.RouteInfo sRouteInfo;

    static /* synthetic */ MediaRouter.RouteInfo access$200() {
        return getRouteInfo();
    }

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook1.class);
        Hooking.addHookClass(Hook2.class);
        Hooking.addHookClass(Hook3.class);
        Hooking.addHookClass(Hook4.class);
        Hooking.addHookClass(Hook5.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookReflectClass("android.media.MediaRouter")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @MethodParams({int.class, int.class})
        @HookMethod("isRouteAvailable")
        public static boolean isRouteAvailableHook(Object thiz, int types, int flags) {
            String str = DisableChromecastButton.TAG;
            Log.i(str, "isRouteAvailableHook; types: " + types + ", flags: " + flags);
            return false;
        }

        @MethodParams({int.class, MediaRouter.Callback.class, int.class})
        @HookMethod("addCallback")
        public static void addCallbackHook(Object thiz, int types, MediaRouter.Callback cb, int flags) {
            String str = DisableChromecastButton.TAG;
            Log.i(str, "addCallbackHook; types: " + types + ", cb: " + cb + ", flags: " + flags);
        }

        @HookMethod("getRouteCount")
        public static int getRouteCountHook(Object thiz) {
            Log.i(DisableChromecastButton.TAG, "getRouteCountHook; ");
            return 1;
        }

        @MethodParams({int.class})
        @HookMethod("getRouteAt")
        public static MediaRouter.RouteInfo getRouteAtHook(Object thiz, int index) {
            String str = DisableChromecastButton.TAG;
            Log.i(str, "getRouteAtHook; index: " + index);
            boolean unused = DisableChromecastButton.sGetRouteAtHookCalled = true;
            String s = Log.getStackTraceString(new Exception());
            if (s.contains("com.google.android.gms.cast.framework") || s.contains("android.support.v7.app.MediaRouteActionProvider")) {
                Log.i(DisableChromecastButton.TAG, "getRouteAtHook; returning null route...");
                return null;
            }
            Log.i(DisableChromecastButton.TAG, "getRouteAtHook; returning dummy route...");
            return DisableChromecastButton.access$200();
        }
    }

    @HookReflectClass("androidx.mediarouter.media.MediaRouter")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @HookMethod("isRouteAvailable")
        @MethodReflectParams({"androidx.mediarouter.media.MediaRouteSelector", MethodReflectParams.INT})
        public static boolean isRouteAvailableHook(Object thiz, Object mediaRouteSelector, int i) {
            Log.i(DisableChromecastButton.TAG, "isRouteAvailableHook; ");
            return false;
        }

        @HookMethod("addCallback")
        @MethodReflectParams({"androidx.mediarouter.media.MediaRouteSelector", "androidx.mediarouter.media.MediaRouter$Callback", MethodReflectParams.INT})
        public static void addCallbackHook(Object thiz, Object mediaRouteSelector, Object cb, int i) {
            Log.i(DisableChromecastButton.TAG, "addCallbackHook; ");
        }

        @HookMethod("getRoutes")
        public static List getRoutesHook(Object thiz) {
            Log.i(DisableChromecastButton.TAG, "getRoutesHook; ");
            return new ArrayList();
        }
    }

    @HookReflectClass("android.support.v7.media.MediaRouter")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook3 {
        @HookMethod("isRouteAvailable")
        @MethodReflectParams({"android.support.v7.media.MediaRouteSelector", MethodReflectParams.INT})
        public static boolean isRouteAvailableHook(Object thiz, Object mediaRouteSelector, int i) {
            Log.i(DisableChromecastButton.TAG, "isRouteAvailableHook; ");
            return false;
        }

        @HookMethod("addCallback")
        @MethodReflectParams({"android.support.v7.media.MediaRouteSelector", "android.support.v7.media.MediaRouter$Callback", MethodReflectParams.INT})
        public static void addCallbackHook(Object thiz, Object mediaRouteSelector, Object cb, int i) {
            Log.i(DisableChromecastButton.TAG, "addCallbackHook; ");
        }

        @HookMethod("getRoutes")
        public static List getRoutesHook(Object thiz) {
            Log.i(DisableChromecastButton.TAG, "getRoutesHook; ");
            return new ArrayList();
        }
    }

    @HookReflectClass("android.media.MediaRouter$Static")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook4 {
        @MethodParams({Context.class})
        @HookMethod("startMonitoringRoutes")
        public static void startMonitoringRoutesHook(Object thiz, Context context) {
            String str = DisableChromecastButton.TAG;
            Log.i(str, "startMonitoringRoutesHook; context: " + context);
        }
    }

    @HookReflectClass("android.view.LayoutInflater")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook5 {
        @HookMethodBackup("createViewFromTag")
        @MethodParams({View.class, String.class, Context.class, AttributeSet.class, boolean.class})
        static Method createViewFromTagBackup;
        private static Set<String> sBlackList = new HashSet();

        @MethodParams({View.class, String.class, Context.class, AttributeSet.class, boolean.class})
        @HookMethod("createViewFromTag")
        public static View createViewFromTagHook(LayoutInflater thiz, View parent, String name, Context context, AttributeSet attrs, boolean ignoreThemeAttr) {
            try {
                boolean unused = DisableChromecastButton.sGetRouteAtHookCalled = false;
                final View view = (View) Hooking.callInstanceOrigin(createViewFromTagBackup, thiz, new Object[]{parent, name, context, attrs, Boolean.valueOf(ignoreThemeAttr)});
                if (DisableChromecastButton.sGetRouteAtHookCalled || sBlackList.contains(name) || name.contains("MediaRouteButton")) {
                    sBlackList.add(name);
                    view.setVisibility(8);
                    view.setClickable(false);
                    view.setAlpha(0.0f);
                    view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$DisableChromecastButton$Hook5$HAzWqmwfTb54wxY-ow-WKtqbhz4
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                            DisableChromecastButton.Hook5.lambda$createViewFromTagHook$0(view, view2, i, i2, i3, i4, i5, i6, i7, i8);
                        }
                    });
                    view.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$DisableChromecastButton$Hook5$C9EvKvpk5023X4hPUcg8Try3Aig
                        @Override // java.lang.Runnable
                        public final void run() {
                            DisableChromecastButton.Hook5.lambda$createViewFromTagHook$1(view);
                        }
                    });
                }
                return view;
            } catch (Throwable t) {
                Log.w(DisableChromecastButton.TAG, t);
                return new View(thiz.getContext());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$createViewFromTagHook$0(View view, View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            if (view.getVisibility() != 8) {
                view.setVisibility(8);
                view.setClickable(false);
                view.setAlpha(0.0f);
                view.requestLayout();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$createViewFromTagHook$1(View view) {
            view.setVisibility(8);
            view.setClickable(false);
            view.setAlpha(0.0f);
            view.requestLayout();
        }
    }

    private static MediaRouter.RouteInfo getRouteInfo() {
        if (sRouteInfo == null) {
            try {
                Field staticField = MediaRouter.class.getDeclaredField("sStatic");
                staticField.setAccessible(true);
                Object staticInstance = staticField.get(null);
                Field f = staticInstance.getClass().getDeclaredField("mSystemCategory");
                f.setAccessible(true);
                MediaRouter.RouteCategory systemCategory = (MediaRouter.RouteCategory) f.get(staticInstance);
                Constructor<MediaRouter.RouteInfo> c = MediaRouter.RouteInfo.class.getDeclaredConstructor(MediaRouter.RouteCategory.class);
                c.setAccessible(true);
                sRouteInfo = c.newInstance(systemCategory);
                Field supportedTypesField = MediaRouter.RouteInfo.class.getDeclaredField("mSupportedTypes");
                supportedTypesField.setAccessible(true);
                supportedTypesField.set(sRouteInfo, 3);
                Field nameField = MediaRouter.RouteInfo.class.getDeclaredField("mName");
                nameField.setAccessible(true);
                nameField.set(sRouteInfo, "Route");
                Field realStatusCodeField = MediaRouter.RouteInfo.class.getDeclaredField("mRealStatusCode");
                realStatusCodeField.setAccessible(true);
                realStatusCodeField.set(sRouteInfo, 3);
                Field resolvedStatusCodeField = MediaRouter.RouteInfo.class.getDeclaredField("mResolvedStatusCode");
                resolvedStatusCodeField.setAccessible(true);
                resolvedStatusCodeField.set(sRouteInfo, 3);
                Field selectedRouteField = staticInstance.getClass().getDeclaredField("mSelectedRoute");
                selectedRouteField.setAccessible(true);
                selectedRouteField.set(staticInstance, sRouteInfo);
                Field defaultAudioVideoField = staticInstance.getClass().getDeclaredField("mDefaultAudioVideo");
                defaultAudioVideoField.setAccessible(true);
                defaultAudioVideoField.set(staticInstance, sRouteInfo);
                Method updatePresentationDisplayMethod = MediaRouter.RouteInfo.class.getDeclaredMethod("updatePresentationDisplay", new Class[0]);
                updatePresentationDisplayMethod.setAccessible(true);
                updatePresentationDisplayMethod.invoke(sRouteInfo, new Object[0]);
            } catch (Throwable t) {
                Log.w(TAG, t);
            }
        }
        return sRouteInfo;
    }
}
