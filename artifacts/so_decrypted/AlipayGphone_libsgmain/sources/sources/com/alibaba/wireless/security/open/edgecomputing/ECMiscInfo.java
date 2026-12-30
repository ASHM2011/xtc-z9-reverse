package com.alibaba.wireless.security.open.edgecomputing;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.wireless.security.framework.IRouterComponent;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class ECMiscInfo {
    private static volatile boolean a = false;
    private static volatile boolean b = false;
    private static ActivityManager c;
    private static Context d;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
    public static class a implements Application.ActivityLifecycleCallbacks {
        Handler a;
        private int b = 0;

        a(Context context) {
            this.a = null;
            if (context != null) {
                this.a = new Handler(Looper.getMainLooper());
            }
        }

        public int a() {
            return this.b;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            this.b++;
            ECMiscInfo.b(0, this, this.a);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            if (this.b > 0) {
                this.b--;
            } else {
                this.b = 0;
            }
            if (!ECMiscInfo.b(ECMiscInfo.d)) {
                this.b = 0;
            }
            ECMiscInfo.b(1, this, this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final int i, final a aVar, Handler handler) {
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: com.alibaba.wireless.security.open.edgecomputing.ECMiscInfo.1
                @Override // java.lang.Runnable
                public void run() {
                    IRouterComponent b2;
                    try {
                        if (a.this != null) {
                            if (!((i == 1 && a.this.a() == 0) || (i == 0 && a.this.a() == 1)) || (b2 = com.alibaba.wireless.security.open.edgecomputing.a.b()) == null) {
                                return;
                            }
                            b2.doCommand(12605, new Object[]{Integer.valueOf(i)});
                        }
                    } catch (Exception unused) {
                    }
                }
            }, 2L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Context context) {
        try {
            ActivityManager activityManager = c;
            if (activityManager != null) {
                String packageName = context.getPackageName();
                List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
                if (runningTasks == null || runningTasks.size() <= 0) {
                    return false;
                }
                ComponentName componentName = runningTasks.get(0).topActivity;
                if (packageName.equals(componentName.getPackageName())) {
                    return context.getPackageManager().getActivityInfo(componentName, 0).processName.equals(context.getApplicationInfo().processName);
                }
                return false;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean getAppFirstRunState() {
        Context a2 = com.alibaba.wireless.security.open.edgecomputing.a.a();
        if (a2 != null) {
            return a2.getSharedPreferences("edge_computing_sp", 0).getBoolean("appFirstRun", true);
        }
        return false;
    }

    public static String getLastAppVersion() {
        Context a2 = com.alibaba.wireless.security.open.edgecomputing.a.a();
        if (a2 != null) {
            return a2.getSharedPreferences("edge_computing_sp", 0).getString("lastAppVersion", null);
        }
        return null;
    }

    public static void registerAppLifeCyCleCallBack() {
        Context applicationContext;
        d = com.alibaba.wireless.security.open.edgecomputing.a.a();
        c = (ActivityManager) d.getSystemService("activity");
        if (Build.VERSION.SDK_INT >= 14 && (applicationContext = com.alibaba.wireless.security.open.edgecomputing.a.a().getApplicationContext()) != null && (applicationContext instanceof Application)) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new a(applicationContext));
        }
    }

    public static void updateAppFirstRunState() {
        if (b) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = com.alibaba.wireless.security.open.edgecomputing.a.a().getSharedPreferences("edge_computing_sp", 0);
            boolean z = sharedPreferences.getBoolean("appRunOnce", false);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean("appFirstRun", !z);
            edit.putBoolean("appRunOnce", true);
            edit.apply();
        } catch (Exception unused) {
        }
    }

    public static void updateAppVersion(String str) {
        if (a) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = com.alibaba.wireless.security.open.edgecomputing.a.a().getSharedPreferences("edge_computing_sp", 0);
            String string = sharedPreferences.getString("appVersion", null);
            if (string != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putString("lastAppVersion", string);
                edit.apply();
            }
            if (str != null) {
                SharedPreferences.Editor edit2 = sharedPreferences.edit();
                edit2.putString("appVersion", str);
                edit2.apply();
            }
        } catch (Exception unused) {
        }
    }
}
