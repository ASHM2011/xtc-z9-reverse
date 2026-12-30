package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applisto.appcloner.classes.secondary.WebViewHooks;
import com.applisto.appcloner.classes.secondary.util.DecorViewConstructorHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class WebViewHooks {
    private static final int KEY_TAG = 346548930;
    private static final String RANDOM_USER_AGENT = "Mozilla/5.0 (Linux; Android) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/80.0.####.****** Mobile Safari/537.36";
    private static final String TAG = WebViewHooks.class.getSimpleName();
    private static final Handler sHandler = new Handler();
    private static Class<? extends WebSettings> sSettingClass;
    private static String sUserAgent;
    private static Boolean sWebViewSafeBrowsing;

    public static void install(final Context context, String changeWebViewUserAgent, String customWebViewUserAgent, int identitySeed, Boolean webViewSafeBrowsing) {
        String str = TAG;
        Log.i(str, "install; changeWebViewUserAgent: " + changeWebViewUserAgent + ", customWebViewUserAgent: " + customWebViewUserAgent + ", identitySeed: " + identitySeed + ", webViewSafeBrowsing: " + webViewSafeBrowsing);
        if ("RANDOM".equals(changeWebViewUserAgent)) {
            sUserAgent = RANDOM_USER_AGENT;
        } else if ("CUSTOM".equals(changeWebViewUserAgent)) {
            sUserAgent = customWebViewUserAgent;
        }
        if (identitySeed == 0) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                identitySeed = (int) packageInfo.firstInstallTime;
            } catch (PackageManager.NameNotFoundException e) {
                Log.w(TAG, e);
            }
        }
        sUserAgent = Utils.substituteCloneNumber(context, sUserAgent);
        sUserAgent = Utils.substituteRandomNumber(sUserAgent, identitySeed);
        String str2 = TAG;
        Log.i(str2, "install; sUserAgent: " + sUserAgent);
        sWebViewSafeBrowsing = webViewSafeBrowsing;
        sHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$WebViewHooks$qA_ZGeAWxQNVgsxL5vFgRKJwSSI
            @Override // java.lang.Runnable
            public final void run() {
                WebViewHooks.lambda$install$0(context);
            }
        }, 1000L);
        new AnonymousClass1().install(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$install$0(Context context) {
        try {
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook1.class);
            Log.i(TAG, "install; hooks installed");
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    /* renamed from: com.applisto.appcloner.classes.secondary.WebViewHooks$1  reason: invalid class name */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    static class AnonymousClass1 extends DecorViewConstructorHook {
        AnonymousClass1() {
        }

        @Override // com.applisto.appcloner.classes.secondary.util.DecorViewConstructorHook
        protected void onDecorViewConstructed(final View decorView) {
            decorView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$WebViewHooks$1$M2sGhAVIoDpmp_D3B7CavMWiQnQ
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    WebViewHooks.AnonymousClass1.lambda$onDecorViewConstructed$0(decorView);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onDecorViewConstructed$0(View decorView) {
            List<WebView> webViews = Utils.findViewsByClass(decorView, WebView.class);
            for (WebView webView : webViews) {
                WebViewHooks.initWebView(webView);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initWebView(final WebView webView) {
        try {
            if (webView.getTag(KEY_TAG) == null) {
                webView.setTag(KEY_TAG, true);
                String str = TAG;
                Log.i(str, "initWebView; webView: " + webView);
                webView.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$WebViewHooks$rX2iIqFgK1flPsmSgeXFi_IiJVw
                    @Override // java.lang.Runnable
                    public final void run() {
                        WebViewHooks.lambda$initWebView$1(webView);
                    }
                });
                webView.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$WebViewHooks$9ta2UT7bQmK-IFQnlzpZnTs8o7s
                    @Override // java.lang.Runnable
                    public final void run() {
                        WebViewHooks.lambda$initWebView$2(webView);
                    }
                }, 250L);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$initWebView$1(WebView webView) {
        try {
            initWebSettings(webView.getSettings());
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$initWebView$2(WebView webView) {
        try {
            initWebSettings(webView.getSettings());
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initWebSettings(WebSettings settings) {
        String str = TAG;
        Log.i(str, "initWebSettings; settings: " + settings);
        if (settings != null) {
            try {
                if (sUserAgent != null) {
                    settings.setUserAgentString(sUserAgent);
                }
                if (sWebViewSafeBrowsing != null && Build.VERSION.SDK_INT >= 26) {
                    settings.setSafeBrowsingEnabled(sWebViewSafeBrowsing.booleanValue());
                }
                synchronized (WebViewHooks.class) {
                    if (sSettingClass == null) {
                        sSettingClass = settings.getClass();
                        String str2 = TAG;
                        Log.i(str2, "initWebSettings; sSettingClass: " + sSettingClass);
                        try {
                            if (sUserAgent != null) {
                                Hooking.addHookClass(Hook2.class);
                            }
                            if (sWebViewSafeBrowsing != null && Build.VERSION.SDK_INT >= 26) {
                                Hooking.addHookClass(Hook3.class);
                            }
                        } catch (Throwable t) {
                            Log.w(TAG, t);
                        }
                    }
                }
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
    }

    @HookReflectClass("android.webkit.WebView")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @HookMethodBackup("ensureProviderCreated")
        static Method ensureProviderCreatedBackup;
        @HookMethodBackup("getSettings")
        static Method getSettingsBackup;

        @HookMethod("ensureProviderCreated")
        public static void ensureProviderCreatedHook(WebView thiz) throws Throwable {
            Log.i(WebViewHooks.TAG, "ensureProviderCreatedHook; ");
            Hooking.callInstanceOrigin(ensureProviderCreatedBackup, thiz, new Object[0]);
            WebViewHooks.initWebView(thiz);
        }

        @HookMethod("getSettings")
        public static WebSettings getSettingsHook(WebView thiz) throws Throwable {
            Log.i(WebViewHooks.TAG, "getSettingsHook; ");
            WebSettings settings = (WebSettings) Hooking.callInstanceOrigin(getSettingsBackup, thiz, new Object[0]);
            WebViewHooks.initWebSettings(settings);
            return settings;
        }
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @HookMethodBackup("setUserAgentString")
        @MethodParams({String.class})
        static Method setUserAgentStringBackup;

        public static Class getHookClass() {
            return WebViewHooks.sSettingClass;
        }

        @MethodParams({String.class})
        @HookMethod("setUserAgentString")
        public static void setUserAgentStringHook(WebSettings thiz, String ua) throws Throwable {
            String str = WebViewHooks.TAG;
            Log.i(str, "setUserAgentStringHook; ua: " + ua);
            Hooking.callInstanceOrigin(setUserAgentStringBackup, thiz, new Object[]{WebViewHooks.sUserAgent});
        }
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook3 {
        @HookMethodBackup("setSafeBrowsingEnabled")
        @MethodParams({boolean.class})
        static Method setSafeBrowsingEnabledBackup;

        public static Class getHookClass() {
            return WebViewHooks.sSettingClass;
        }

        @MethodParams({boolean.class})
        @HookMethod("setSafeBrowsingEnabled")
        public static void setSafeBrowsingEnabledHook(WebSettings thiz, boolean enabled) throws Throwable {
            String str = WebViewHooks.TAG;
            Log.i(str, "setSafeBrowsingEnabledHook; sWebViewSafeBrowsing: " + WebViewHooks.sWebViewSafeBrowsing);
            Hooking.callInstanceOrigin(setSafeBrowsingEnabledBackup, thiz, new Object[]{WebViewHooks.sWebViewSafeBrowsing});
        }
    }
}
