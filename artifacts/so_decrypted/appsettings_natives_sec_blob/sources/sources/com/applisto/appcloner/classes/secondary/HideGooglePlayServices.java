package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import com.applisto.appcloner.classes.secondary.HideGooglePlayServices;
import com.applisto.appcloner.classes.secondary.util.IPackageManagerHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class HideGooglePlayServices {
    private static final String TAG = HideGooglePlayServices.class.getSimpleName();

    public void init(Context context) {
        Log.i(TAG, "init; ");
        try {
            new AnonymousClass1().install(context);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* renamed from: com.applisto.appcloner.classes.secondary.HideGooglePlayServices$1  reason: invalid class name */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    class AnonymousClass1 extends IPackageManagerHook {
        AnonymousClass1() {
        }

        @Override // com.applisto.appcloner.classes.secondary.util.IPackageManagerHook
        protected InvocationHandler getInvocationHandler(final Object originalPackageManager) {
            return new InvocationHandler() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$HideGooglePlayServices$1$bfOqTlgIMVX9kjzFVkPY8FlOB0U
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    return HideGooglePlayServices.AnonymousClass1.lambda$getInvocationHandler$0(originalPackageManager, obj, method, objArr);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ Object lambda$getInvocationHandler$0(Object originalPackageManager, Object proxy, Method method, Object[] args) throws Throwable {
            Object res = method.invoke(originalPackageManager, args);
            try {
                String name = method.getName();
                if ("getPackageInfo".equals(name)) {
                    if (res != null) {
                        PackageInfo packageInfo = (PackageInfo) res;
                        if ("com.google.android.gms".equals(packageInfo.packageName)) {
                            Log.i(HideGooglePlayServices.TAG, "invoke; getPackageInfo; returning null for Google Play Service package");
                            return null;
                        }
                    }
                } else if ("getApplicationInfo".equals(name) && res != null) {
                    ApplicationInfo applicationInfo = (ApplicationInfo) res;
                    if ("com.google.android.gms".equals(applicationInfo.packageName)) {
                        Log.i(HideGooglePlayServices.TAG, "invoke; getApplicationInfo; returning null for Google Play Service package");
                        return null;
                    }
                }
            } catch (Exception e) {
                Log.w(HideGooglePlayServices.TAG, e);
            }
            return res;
        }
    }
}
