package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Handler;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.NoBackgroundServices;
import com.applisto.appcloner.classes.secondary.util.IActivityManagerHook;
import com.applisto.appcloner.classes.secondary.util.KillProcessHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.SystemExitHook;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class NoBackgroundServices extends CreateDestroyActivityLifecycleListener {
    private static final String TAG = NoBackgroundServices.class.getSimpleName();
    private static boolean sAllowExit;
    private Context mContext;
    private boolean mRunning;
    private Properties mStringsProperties;
    private final Set<Intent> mServicesToStart = Collections.synchronizedSet(new HashSet());
    private Handler mCheckRunningServicesHandler = new Handler();
    private Runnable mCheckRunningServicesRunnable = new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$NoBackgroundServices$_xdP8hVqZyfQ7DUA9se4wEpuLR4
        @Override // java.lang.Runnable
        public final void run() {
            NoBackgroundServices.this.checkRunningServices();
        }
    };

    public void install(Context context, Properties stringsProperties) {
        Log.i(TAG, "install; ");
        this.mContext = context;
        this.mStringsProperties = stringsProperties;
        try {
            init();
            new AnonymousClass1().install(context);
            new AnonymousClass2().install(context);
            scheduleCheckRunningServices(3000);
            new IActivityManagerHook() { // from class: com.applisto.appcloner.classes.secondary.NoBackgroundServices.3
                @Override // com.applisto.appcloner.classes.secondary.util.GenericProxy, java.lang.reflect.InvocationHandler
                public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                    try {
                        String name = method.getName();
                        if ("startService".equals(name)) {
                            if (!NoBackgroundServices.this.mRunning) {
                                Intent service = (Intent) args[1];
                                if (NoBackgroundServices.this.mServicesToStart.add(service)) {
                                    String str = NoBackgroundServices.TAG;
                                    Log.i(str, "invoke; added mServicesToStart; service: " + service);
                                }
                            }
                        } else if ("stopService".equals(name)) {
                            Intent service2 = (Intent) args[1];
                            if (NoBackgroundServices.this.mServicesToStart.remove(service2)) {
                                String str2 = NoBackgroundServices.TAG;
                                Log.i(str2, "invoke; removed mServicesToStart; service: " + service2);
                            }
                        }
                    } catch (Throwable t) {
                        Log.w(NoBackgroundServices.TAG, t);
                    }
                    return method.invoke(this.mOriginalInstance, args);
                }
            }.install();
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.applisto.appcloner.classes.secondary.NoBackgroundServices$1  reason: invalid class name */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public class AnonymousClass1 extends KillProcessHook {
        AnonymousClass1() {
        }

        @Override // com.applisto.appcloner.classes.secondary.util.KillProcessHook
        protected boolean onKillProcess(int pid) {
            String str = NoBackgroundServices.TAG;
            Log.i(str, "onKillProcess; pid: " + pid + ", sAllowExit: " + NoBackgroundServices.sAllowExit);
            if (NoBackgroundServices.sAllowExit) {
                return true;
            }
            boolean unused = NoBackgroundServices.sAllowExit = true;
            NoBackgroundServices.this.disableServices();
            if (NoBackgroundServices.this.stopServices()) {
                NoBackgroundServices.this.showToast();
            }
            new Handler().postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$NoBackgroundServices$1$xGtaY4Z3_LtuT9_H_hReEWhjPSI
                @Override // java.lang.Runnable
                public final void run() {
                    NoBackgroundServices.AnonymousClass1.this.lambda$onKillProcess$0$NoBackgroundServices$1();
                }
            }, 3000L);
            return false;
        }

        public /* synthetic */ void lambda$onKillProcess$0$NoBackgroundServices$1() {
            Utils.killAppProcesses(NoBackgroundServices.this.mContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.applisto.appcloner.classes.secondary.NoBackgroundServices$2  reason: invalid class name */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public class AnonymousClass2 extends SystemExitHook {
        AnonymousClass2() {
        }

        @Override // com.applisto.appcloner.classes.secondary.util.SystemExitHook
        protected boolean onSystemExit(int status) {
            String str = NoBackgroundServices.TAG;
            Log.i(str, "onSystemExit; status: " + status + ", sAllowExit: " + NoBackgroundServices.sAllowExit);
            if (NoBackgroundServices.sAllowExit) {
                return true;
            }
            boolean unused = NoBackgroundServices.sAllowExit = true;
            NoBackgroundServices.this.disableServices();
            if (NoBackgroundServices.this.stopServices()) {
                NoBackgroundServices.this.showToast();
            }
            new Handler().postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$NoBackgroundServices$2$IUYxEnMU942VDPOz2OdA1wNyqhE
                @Override // java.lang.Runnable
                public final void run() {
                    NoBackgroundServices.AnonymousClass2.this.lambda$onSystemExit$0$NoBackgroundServices$2();
                }
            }, 3000L);
            return false;
        }

        public /* synthetic */ void lambda$onSystemExit$0$NoBackgroundServices$2() {
            Utils.killAppProcesses(NoBackgroundServices.this.mContext);
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener
    protected void onCreated(Activity activity) {
        Set<Intent> servicesToStart;
        Log.i(TAG, "onCreated; ");
        this.mRunning = true;
        enableServices();
        synchronized (this.mServicesToStart) {
            servicesToStart = new HashSet<>(this.mServicesToStart);
            this.mServicesToStart.clear();
        }
        for (Intent serviceToStart : servicesToStart) {
            String str = TAG;
            Log.i(str, "onCreated; serviceToStart: " + serviceToStart);
            this.mContext.startService(serviceToStart);
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener
    protected void onDestroyed(Context context) {
        Log.i(TAG, "onDestroyed; ");
        this.mRunning = false;
        disableServices();
        if (stopServices()) {
            showToast();
            new Handler().postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$NoBackgroundServices$TNnwKoAvEjhDY1GR8smtbib_lHc
                @Override // java.lang.Runnable
                public final void run() {
                    NoBackgroundServices.this.lambda$onDestroyed$0$NoBackgroundServices();
                }
            }, 3000L);
        }
    }

    public /* synthetic */ void lambda$onDestroyed$0$NoBackgroundServices() {
        Utils.killAppProcesses(this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showToast() {
        Log.i(TAG, "showToast; ");
        String message = this.mStringsProperties.getProperty("no_background_services_stopped_message").replace("%s", Utils.getAppName(this.mContext));
        Toast.makeText(this.mContext, message, 0).show();
    }

    private void scheduleCheckRunningServices() {
        scheduleCheckRunningServices(30000);
    }

    private void scheduleCheckRunningServices(int delay) {
        this.mCheckRunningServicesHandler.removeCallbacks(this.mCheckRunningServicesRunnable);
        this.mCheckRunningServicesHandler.postDelayed(this.mCheckRunningServicesRunnable, delay);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkRunningServices() {
        String str = TAG;
        Log.i(str, "checkRunningServices; mRunning: " + this.mRunning);
        try {
            if (!this.mRunning) {
                disableServices();
                stopServices();
                scheduleCheckRunningServices();
            }
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean stopServices() {
        Log.i(TAG, "stopServices; ");
        boolean b = false;
        try {
            ActivityManager activityManager = (ActivityManager) this.mContext.getSystemService("activity");
            if (activityManager != null) {
                for (ActivityManager.RunningServiceInfo serviceInfo : activityManager.getRunningServices(Integer.MAX_VALUE)) {
                    try {
                        if (serviceInfo.started) {
                            ComponentName service = serviceInfo.service;
                            if (this.mContext.getPackageName().equals(service.getPackageName())) {
                                Intent i = new Intent();
                                i.setComponent(service);
                                this.mContext.stopService(i);
                                String str = TAG;
                                Log.i(str, "stopServices; stopped service; service: " + service);
                                b = true;
                            }
                        }
                    } catch (Exception e) {
                        Log.w(TAG, e);
                    }
                }
            }
        } catch (Exception e2) {
            Log.w(TAG, e2);
        }
        return b;
    }

    private void enableServices() {
        Log.i(TAG, "enableServices; ");
        try {
            PackageManager pm = this.mContext.getPackageManager();
            PackageInfo packageInfo = pm.getPackageInfo(this.mContext.getPackageName(), 516);
            ServiceInfo[] services = packageInfo.services;
            if (services != null) {
                for (ServiceInfo serviceInfo : services) {
                    if (serviceInfo != null) {
                        enableService(new ComponentName(serviceInfo.packageName, serviceInfo.name));
                    }
                }
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void enableService(ComponentName service) {
        String str = TAG;
        Log.i(str, "enableService; service: " + service);
        try {
            PackageManager pm = this.mContext.getPackageManager();
            pm.setComponentEnabledSetting(service, 1, 1);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disableServices() {
        Log.i(TAG, "disableServices; ");
        try {
            PackageManager pm = this.mContext.getPackageManager();
            PackageInfo packageInfo = pm.getPackageInfo(this.mContext.getPackageName(), 4);
            ServiceInfo[] services = packageInfo.services;
            if (services != null) {
                for (ServiceInfo serviceInfo : services) {
                    if (serviceInfo != null) {
                        disableService(new ComponentName(serviceInfo.packageName, serviceInfo.name));
                    }
                }
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void disableService(ComponentName service) {
        String str = TAG;
        Log.i(str, "disableService; service: " + service);
        try {
            PackageManager pm = this.mContext.getPackageManager();
            pm.setComponentEnabledSetting(service, 2, 1);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
