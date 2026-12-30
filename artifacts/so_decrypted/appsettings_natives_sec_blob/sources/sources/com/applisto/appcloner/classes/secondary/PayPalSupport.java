package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.WindowManager;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.WindowManagerGlobalHook;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class PayPalSupport {
    private static final String TAG = PayPalSupport.class.getSimpleName();

    public void init(final Context context) {
        Log.i(TAG, "init; ");
        new WindowManagerGlobalHook() { // from class: com.applisto.appcloner.classes.secondary.PayPalSupport.1
            @Override // com.applisto.appcloner.classes.secondary.util.WindowManagerGlobalHook, com.applisto.appcloner.classes.secondary.util.GenericProxy, java.lang.reflect.InvocationHandler
            public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                String name = method.getName();
                if ("addToDisplay".equals(name)) {
                    try {
                        WindowManager.LayoutParams params = (WindowManager.LayoutParams) args[2];
                        if (params != null) {
                            String s = Log.getStackTraceString(new Exception());
                            if (s.contains("android.app.Dialog.show") && s.contains("com.paypal.android.p2pmobilf.common.activities.BaseActivity.onResume")) {
                                Log.i(PayPalSupport.TAG, "invoke; skipping dialog");
                                params.gravity = 51;
                                params.width = 0;
                                params.height = 0;
                                params.flags |= 8;
                                params.flags |= 16;
                                params.flags &= -3;
                                params.flags &= -5;
                                params.windowAnimations = 0;
                            }
                        }
                    } catch (Exception e) {
                        Log.w(PayPalSupport.TAG, e);
                    }
                }
                return method.invoke(this.mOriginalInstance, args);
            }
        }.install();
        new ActivityLifecycleListener() { // from class: com.applisto.appcloner.classes.secondary.PayPalSupport.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
            public void onActivityCreated(Activity activity) {
                if (activity.getClass().getName().contains("AppUpgradeActivity")) {
                    try {
                        Intent i = new Intent(activity, Class.forName(context.getPackageName() + ".home.activities.HomeActivity"));
                        activity.startActivity(i);
                        activity.finish();
                    } catch (Exception e) {
                        Log.w(PayPalSupport.TAG, e);
                    }
                }
            }
        }.init();
    }
}
