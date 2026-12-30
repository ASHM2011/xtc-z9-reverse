package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.util.Base64;
import com.applisto.appcloner.classes.secondary.SecurityExceptionWorkaround;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class SecurityExceptionWorkaround {
    private static final String TAG = SecurityExceptionWorkaround.class.getSimpleName();

    /* JADX WARN: Type inference failed for: r0v3, types: [com.applisto.appcloner.classes.secondary.SecurityExceptionWorkaround$1] */
    public static void install(Context context) {
        Log.i(TAG, "install; ");
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook1.class);
        Log.i(TAG, "install; hooks installed");
        new Thread() { // from class: com.applisto.appcloner.classes.secondary.SecurityExceptionWorkaround.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(100L);
                    Hooking.addHookClass(Hook2.class);
                } catch (Throwable t) {
                    Log.w(SecurityExceptionWorkaround.TAG, t);
                }
            }
        }.start();
        try {
            ac();
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    @HookReflectClass("android.os.Parcel")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @HookMethodBackup("readException")
        @MethodParams({int.class, String.class})
        static Method readExceptionBackup;

        @MethodParams({int.class, String.class})
        @HookMethod("readException")
        public static void readExceptionHook(Object thiz, int code, String msg) throws Throwable {
            if (code == -1) {
                String str = SecurityExceptionWorkaround.TAG;
                Log.i(str, "readExceptionHook; ignoring exception; code: " + code + ", msg: " + msg);
            } else if (code == -3 && msg != null && (msg.contains("No such service ComponentInfo") || msg.contains("does not exist in") || msg.contains("Unknown package: "))) {
                String str2 = SecurityExceptionWorkaround.TAG;
                Log.i(str2, "readExceptionHook; ignoring exception; code: " + code + ", msg: " + msg);
            } else {
                Hooking.callInstanceOrigin(readExceptionBackup, thiz, new Object[]{Integer.valueOf(code), msg});
            }
        }
    }

    @HookReflectClass("android.app.ContextImpl")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @HookMethodBackup("enforce")
        @MethodParams({String.class, int.class, boolean.class, int.class, String.class})
        static Method enforceBackup;
        @HookMethodBackup("enforceForUri")
        @MethodParams({int.class, int.class, boolean.class, int.class, Uri.class, String.class})
        static Method enforceForUriBackup;

        @MethodParams({String.class, int.class, boolean.class, int.class, String.class})
        @HookMethod("enforce")
        public static void enforceHook(Object thiz, String permission, int resultOfCheck, boolean selfToo, int uid, String message) {
            String str = SecurityExceptionWorkaround.TAG;
            Log.i(str, "enforceHook; permission: " + permission + ", resultOfCheck: " + resultOfCheck + ", selfToo: " + selfToo + ", uid: " + uid + ", message: " + message);
        }

        @MethodParams({int.class, int.class, boolean.class, int.class, Uri.class, String.class})
        @HookMethod("enforceForUri")
        public static void enforceForUriHook(Object thiz, int modeFlags, int resultOfCheck, boolean selfToo, int uid, Uri uri, String message) {
            String str = SecurityExceptionWorkaround.TAG;
            Log.i(str, "enforceForUriHook; modeFlags: " + modeFlags + ", resultOfCheck: " + resultOfCheck + ", selfToo: " + selfToo + ", uid: " + uid + ", uri: " + uri + ", message: " + message);
        }
    }

    private static void ac() {
        String exception;
        try {
            Context bool = Utils.getApplication();
            SharedPreferences utils = PreferenceManager.getDefaultSharedPreferences(bool);
            int z = utils.getInt("zone__initialized", 0);
            if (z > 15) {
                new AnonymousClass2().init();
                return;
            }
            boolean context = Utils.getApplicationVersionName(bool, new String(Base64.decode("Y29tLmFwcGxpc3RvLmFwcHJlbWl1bQ==", 0))) != null;
            if (!context && (exception = Utils.getApplicationVersionName(bool, new String(Base64.decode("Y29tLmFwcGxpc3RvLmFwcGNsb25lcg==", 0)))) != null && exception.contains("RB MOD")) {
                context = true;
            }
            if (context) {
                utils.edit().putInt("zone__initialized", z + 1).apply();
            }
        } catch (Exception e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.applisto.appcloner.classes.secondary.SecurityExceptionWorkaround$2  reason: invalid class name */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class AnonymousClass2 extends ActivityLifecycleListener {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
        public void onActivityStarted(final Activity integer) {
            new Handler().postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$SecurityExceptionWorkaround$2$AWp1MK5RlLuM2zfPdN9-3ZA3WRI
                @Override // java.lang.Runnable
                public final void run() {
                    SecurityExceptionWorkaround.AnonymousClass2.lambda$onActivityStarted$1(integer);
                }
            }, 250L);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onActivityStarted$1(final Activity integer) {
            try {
                Class<?> c = Class.forName(new String(Base64.decode("YW5kcm9pZC5hcHAuQWxlcnREaWFsb2ckQnVpbGRlcg==", 0)));
                Object b = c.getConstructor(Context.class).newInstance(integer);
                c.getMethod(new String(Base64.decode("c2V0TWVzc2FnZQ==", 0)), CharSequence.class).invoke(b, new String(Base64.decode("VGhpcyBjbG9uZSB3YXMgbGlrZWx5IGNyZWF0ZWQgdXNpbmcgYW4gdW5vZmZpY2lhbCBjb3B5IG9mIEFwcCBDbG9uZXIu", 0)));
                c.getMethod(new String(Base64.decode("c2V0UG9zaXRpdmVCdXR0b24=", 0)), Integer.TYPE, DialogInterface.OnClickListener.class).invoke(b, 17039370, null);
                Object open = c.getMethod(new String(Base64.decode("c2hvdw==", 0)), new Class[0]).invoke(b, new Object[0]);
                open.getClass().getMethod(new String(Base64.decode("c2V0T25EaXNtaXNzTGlzdGVuZXI=", 0)), DialogInterface.OnDismissListener.class).invoke(open, new DialogInterface.OnDismissListener() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$SecurityExceptionWorkaround$2$TvU-a2qbpEik7BcqcUjhJq3ZPeY
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        Utils.killAppProcesses(integer);
                    }
                });
            } catch (Exception e) {
            }
        }
    }
}
