package com.applisto.appcloner.classes.secondary;

import android.accounts.Account;
import android.app.Activity;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Resources;
import android.os.Bundle;
import com.applisto.appcloner.classes.secondary.util.GenericProxy;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.ShowDialogHook;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class GooglePlayServicesWorkaround {
    private static final String TAG = GooglePlayServicesWorkaround.class.getSimpleName();
    private static String sNotificationTicker;
    private static String sNotificationTitle;

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        try {
            final String buttonTitle = context.getString(context.getResources().getIdentifier("common_google_play_services_install_title", "string", context.getPackageName()));
            String str = TAG;
            Log.i(str, "install; buttonTitle: " + buttonTitle);
            new ShowDialogHook() { // from class: com.applisto.appcloner.classes.secondary.GooglePlayServicesWorkaround.1
                @Override // com.applisto.appcloner.classes.secondary.util.ShowDialogHook
                protected Boolean handleShowDialog(Dialog dialog) {
                    String packageName = dialog.getContext().getPackageName();
                    if (packageName.startsWith("com.fiverr.")) {
                        StackTraceElement[] stackTraceElements = new Exception().getStackTrace();
                        for (int i = 0; i < stackTraceElements.length && i < 3; i++) {
                            StackTraceElement stackTraceElement = stackTraceElements[i];
                            String className = stackTraceElement.getClassName();
                            if (className.contains("FVRPlayServicesHelper")) {
                                Log.i(GooglePlayServicesWorkaround.TAG, "handleShowAlertDialog; skipping show dialog");
                                return false;
                            }
                        }
                    }
                    String alertDialogText = getAlertDialogText(dialog);
                    String str2 = GooglePlayServicesWorkaround.TAG;
                    Log.i(str2, "handleShowAlertDialog; alertDialogText: " + alertDialogText);
                    if (alertDialogText != null && alertDialogText.contains(buttonTitle)) {
                        Log.i(GooglePlayServicesWorkaround.TAG, "handleShowAlertDialog; skipping show dialog");
                        return false;
                    }
                    return null;
                }
            }.install(context);
        } catch (Resources.NotFoundException e) {
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
        try {
            sNotificationTitle = context.getString(context.getResources().getIdentifier("common_google_play_services_install_title", "string", context.getPackageName()));
            sNotificationTicker = context.getString(context.getResources().getIdentifier("common_google_play_services_notification_ticker", "string", context.getPackageName()));
            String str2 = TAG;
            Log.i(str2, "install; sNotificationTitle: " + sNotificationTitle);
            String str3 = TAG;
            Log.i(str3, "install; sNotificationTicker: " + sNotificationTicker);
            new GenericProxy() { // from class: com.applisto.appcloner.classes.secondary.GooglePlayServicesWorkaround.2
                @Override // com.applisto.appcloner.classes.secondary.util.GenericProxy
                protected void initOriginalInstance(Class clazz, Object instance) throws Exception {
                    NotificationManager.class.getMethod("getService", new Class[0]).invoke(null, new Object[0]);
                }

                @Override // com.applisto.appcloner.classes.secondary.util.GenericProxy, java.lang.reflect.InvocationHandler
                public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                    Notification notification;
                    try {
                        if ("enqueueNotificationWithTag".equals(method.getName())) {
                            try {
                                notification = (Notification) args[4];
                            } catch (ClassCastException e2) {
                                notification = (Notification) args[3];
                            }
                            if (notification.tickerText != null && notification.tickerText.toString().equals(GooglePlayServicesWorkaround.sNotificationTicker)) {
                                return null;
                            }
                            Bundle extras = notification.extras;
                            String title = extras.getString("android.title", "");
                            if (GooglePlayServicesWorkaround.sNotificationTitle.equals(title)) {
                                return null;
                            }
                        }
                    } catch (Exception e3) {
                        Log.w(GooglePlayServicesWorkaround.TAG, e3);
                    }
                    return super.invoke(proxy, method, args);
                }
            }.installStaticField(NotificationManager.class, "sService");
            Log.i(TAG, "install; installed NotificationManager proxy");
        } catch (Resources.NotFoundException e2) {
        } catch (Throwable t2) {
            Log.w(TAG, t2);
        }
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook1.class);
        Hooking.addHookClass(Hook2.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookClass(Activity.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @HookMethodBackup("startIntentSenderForResult")
        @MethodParams({IntentSender.class, int.class, Intent.class, int.class, int.class, int.class})
        static Method startIntentSenderForResultBackup;

        @MethodParams({IntentSender.class, int.class, Intent.class, int.class, int.class, int.class})
        @HookMethod("startIntentSenderForResult")
        public static void startIntentSenderForResultHook(Activity thiz, IntentSender intent, int requestCode, Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags) throws Throwable {
            try {
                String targetPackage = intent.getTargetPackage();
                if ("com.google.android.gms".equals(targetPackage)) {
                    Log.i(GooglePlayServicesWorkaround.TAG, "startIntentSenderForResultHook; ignoring startIntentSenderForResult");
                    return;
                }
            } catch (Exception e) {
                Log.w(GooglePlayServicesWorkaround.TAG, e);
            }
            Hooking.callInstanceOrigin(startIntentSenderForResultBackup, thiz, new Object[]{intent, Integer.valueOf(requestCode), fillInIntent, Integer.valueOf(flagsMask), Integer.valueOf(flagsValues), Integer.valueOf(extraFlags)});
        }
    }

    @HookReflectClass("com.google.android.gms.auth.GoogleAuthUtil")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @HookMethodBackup("getToken")
        @MethodParams({Context.class, Account.class, String.class})
        static Method getTokenBackup1;
        @HookMethodBackup("getToken")
        @MethodParams({Context.class, Account.class, String.class, Bundle.class})
        static Method getTokenBackup2;
        @HookMethodBackup("getToken")
        @MethodParams({Context.class, String.class, String.class})
        static Method getTokenBackup3;
        @HookMethodBackup("getToken")
        @MethodParams({Context.class, String.class, String.class, Bundle.class})
        static Method getTokenBackup4;

        @MethodParams({Context.class, Account.class, String.class})
        @HookMethod("getToken")
        public static String getTokenHook1(Context context, Account account, String scope) {
            String str = GooglePlayServicesWorkaround.TAG;
            Log.i(str, "getTokenHook1; account: " + account + ", scope " + scope);
            try {
                return (String) Hooking.callStaticOrigin(getTokenBackup1, new Object[]{context, account, scope});
            } catch (Throwable t) {
                Log.w(GooglePlayServicesWorkaround.TAG, t);
                return createToken(account.name);
            }
        }

        public static String getTokenHook1(Class clazz, Context context, Account account, String scope) {
            return getTokenHook1(context, account, scope);
        }

        @MethodParams({Context.class, Account.class, String.class, Bundle.class})
        @HookMethod("getToken")
        public static String getTokenHook2(Context context, Account account, String scope, Bundle bundle) {
            String str = GooglePlayServicesWorkaround.TAG;
            Log.i(str, "getTokenHook2; account: " + account + ", scope " + scope);
            try {
                return (String) Hooking.callStaticOrigin(getTokenBackup2, new Object[]{context, account, scope, bundle});
            } catch (Throwable t) {
                Log.w(GooglePlayServicesWorkaround.TAG, t);
                return createToken(account.name);
            }
        }

        public static String getTokenHook2(Class clazz, Context context, Account account, String scope, Bundle bundle) {
            return getTokenHook2(context, account, scope, bundle);
        }

        @MethodParams({Context.class, String.class, String.class})
        @HookMethod("getToken")
        public static String getTokenHook3(Context context, String accountName, String scope) {
            String str = GooglePlayServicesWorkaround.TAG;
            Log.i(str, "getTokenHook3 accountName: " + accountName + ", scope " + scope);
            try {
                return (String) Hooking.callStaticOrigin(getTokenBackup3, new Object[]{context, accountName, scope});
            } catch (Throwable t) {
                Log.w(GooglePlayServicesWorkaround.TAG, t);
                return createToken(accountName);
            }
        }

        public static String getTokenHook3(Class clazz, Context context, String accountName, String scope) {
            return getTokenHook3(context, accountName, scope);
        }

        @MethodParams({Context.class, String.class, String.class, Bundle.class})
        @HookMethod("getToken")
        public static String getTokenHook4(Context context, String accountName, String scope, Bundle bundle) {
            String str = GooglePlayServicesWorkaround.TAG;
            Log.i(str, "getTokenHook4 accountName: " + accountName + ", scope " + scope);
            try {
                return (String) Hooking.callStaticOrigin(getTokenBackup4, new Object[]{context, accountName, scope, bundle});
            } catch (Throwable t) {
                Log.w(GooglePlayServicesWorkaround.TAG, t);
                return createToken(accountName);
            }
        }

        public static String getTokenHook4(Class clazz, Context context, String accountName, String scope, Bundle bundle) {
            return getTokenHook4(context, accountName, scope, bundle);
        }

        private static String createToken(String accountName) {
            try {
                MessageDigest md = MessageDigest.getInstance("MD5");
                byte[] digest = md.digest(accountName.getBytes("UTF-8"));
                BigInteger i = new BigInteger(1, digest);
                String token = String.format("%1$032x", i);
                String str = GooglePlayServicesWorkaround.TAG;
                Log.i(str, "createToken; accountName: " + accountName + ", token: " + token);
                return token;
            } catch (Exception e) {
                Log.w(GooglePlayServicesWorkaround.TAG, e);
                return accountName;
            }
        }
    }
}
