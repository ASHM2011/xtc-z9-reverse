package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener;
import java.util.concurrent.TimeUnit;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ClearCacheWhenNotUsed extends OnAppExitListener {
    private static final String TAG = ClearCacheWhenNotUsed.class.getSimpleName();
    private TimeUnit mTimeUnit;
    private int mValue;

    public void install(int value, TimeUnit timeUnit) {
        String str = TAG;
        Log.i(str, "install; value: " + value + ", timeUnit: " + timeUnit);
        this.mValue = value;
        this.mTimeUnit = timeUnit;
        try {
            init();
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener, com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(Activity activity) {
        super.onActivityCreated(activity);
        try {
            cancelAlarm(activity);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener
    protected void onAppExit(Context context) {
        try {
            setAlarm(context);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void setAlarm(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (alarmManager != null) {
            PendingIntent pendingIntent = getPendingIntent(context);
            long now = System.currentTimeMillis();
            long when = this.mTimeUnit.toMillis(this.mValue) + now;
            String str = TAG;
            Log.i(str, "setAlarm; pendingIntent: " + pendingIntent + ", now: " + now + ", when: " + when);
            if (Build.VERSION.SDK_INT >= 23) {
                alarmManager.setAndAllowWhileIdle(0, when, pendingIntent);
            } else if (Build.VERSION.SDK_INT >= 19) {
                alarmManager.setExact(0, when, pendingIntent);
            } else {
                alarmManager.set(0, when, pendingIntent);
            }
        }
    }

    private void cancelAlarm(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (alarmManager != null) {
            PendingIntent pendingIntent = getPendingIntent(context);
            String str = TAG;
            Log.i(str, "cancelAlarm; pendingIntent: " + pendingIntent);
            alarmManager.cancel(pendingIntent);
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.cancel(474329107);
        }
    }

    private PendingIntent getPendingIntent(Context context) {
        Intent i = new Intent();
        i.setClassName(context.getPackageName(), "com.applisto.appcloner.classes.ClearCacheReceiver");
        i.setPackage(context.getPackageName());
        return PendingIntent.getBroadcast(context, 1244321, i, 0);
    }
}
