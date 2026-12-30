package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Handler;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import java.util.ArrayList;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class RequestAllPermissions extends ActivityLifecycleListener {
    private static final String TAG = RequestAllPermissions.class.getSimpleName();
    private boolean mRequestPermissions = true;
    private Handler mHandler = new Handler();

    public void install() {
        Log.i(TAG, "install; ");
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(final Activity activity) {
        String[] strArr;
        if (Build.VERSION.SDK_INT >= 23 && Utils.getTargetSdkVersion(activity) >= 23) {
            if (this.mRequestPermissions) {
                this.mHandler.removeCallbacksAndMessages(null);
                this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$RequestAllPermissions$jmu5iuAAm3qhXvY4GiAWtEkYOU0
                    @Override // java.lang.Runnable
                    public final void run() {
                        RequestAllPermissions.this.lambda$onActivityCreated$0$RequestAllPermissions();
                    }
                }, 10000L);
                try {
                    PackageInfo packageInfo = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 4096);
                    final List<String> requestPermissions = new ArrayList<>();
                    for (String permission : packageInfo.requestedPermissions) {
                        if (permission != null && permission.startsWith("android.permission.")) {
                            if (activity.checkSelfPermission(permission) != 0) {
                                Log.i(TAG, "onActivityCreated; permission not granted; permission: " + permission);
                                requestPermissions.add(permission);
                            } else {
                                Log.i(TAG, "onActivityCreated; permission granted; permission: " + permission);
                            }
                        } else {
                            Log.i(TAG, "onActivityCreated; permission ignored; permission: " + permission);
                        }
                    }
                    if (!requestPermissions.isEmpty()) {
                        this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$RequestAllPermissions$GrdbqCt4cl2ZLjoVAenzUOnFzZs
                            @Override // java.lang.Runnable
                            public final void run() {
                                RequestAllPermissions.lambda$onActivityCreated$1(requestPermissions, activity);
                            }
                        }, 500L);
                        return;
                    } else {
                        this.mRequestPermissions = false;
                        return;
                    }
                } catch (Throwable t) {
                    Log.w(TAG, t);
                    return;
                }
            }
            Log.i(TAG, "onActivityCreated; not targeting Marshmallow");
        }
    }

    public /* synthetic */ void lambda$onActivityCreated$0$RequestAllPermissions() {
        Log.i(TAG, "run; setting mRequestPermissions to false");
        this.mRequestPermissions = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$onActivityCreated$1(List requestPermissions, Activity activity) {
        try {
            String str = TAG;
            Log.i(str, "run; requestPermissions: " + requestPermissions);
            activity.requestPermissions((String[]) requestPermissions.toArray(new String[0]), 992999919);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
