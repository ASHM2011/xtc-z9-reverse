package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ShowAppInfoNotification extends StartStopActivityLifecycleListener {
    private static final int NOTIFICATION_ID = 26482911;
    private static final String TAG = ShowAppInfoNotification.class.getSimpleName();
    private Properties mStringsProperties;

    public void install(Context context, Properties stringsProperties) {
        Log.i(TAG, "install; ");
        this.mStringsProperties = stringsProperties;
        try {
            init();
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener
    protected void onStarted(Activity activity) {
        Log.i(TAG, "onStarted; ");
        showNotification(activity);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener
    protected void onStopped(Context context) {
        Log.i(TAG, "onStopped; ");
        hideNotification(context);
    }

    private void showNotification(Context context) {
        Log.i(TAG, "showNotification; ");
        hideNotification(context);
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                Intent i = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                i.setData(Uri.fromParts("package", context.getPackageName(), null));
                i.addFlags(268435456);
                PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, i, 0);
                Notification.Builder builder = new Notification.Builder(context).setContentTitle(Utils.getAppName(context)).setContentText(this.mStringsProperties.getProperty("label_show_app_info")).setContentIntent(pendingIntent).setOngoing(true).setWhen(0L);
                if (Build.VERSION.SDK_INT >= 21) {
                    builder.setVisibility(-1);
                }
                Utils.setSmallNotificationIcon(builder);
                Notification notification = builder.getNotification();
                notification.sound = null;
                notification.defaults &= -2;
                notificationManager.notify(NOTIFICATION_ID, notification);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void hideNotification(Context context) {
        Log.i(TAG, "hideNotification; ");
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(NOTIFICATION_ID);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
