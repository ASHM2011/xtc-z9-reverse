package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener;
import com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class BringAppToFrontNotification {
    private static final String ACTION_BRING_APP_TO_FRONT = "com.applisto.appcloner.action.BRING_APP_TO_FRONT";
    private static final int NOTIFICATION_ID = 21482911;
    private static final String TAG = BringAppToFrontNotification.class.getSimpleName();
    private Activity mLastActivity;
    private Properties mStringsProperties;

    public void install(Context context, Properties stringsProperties) {
        Log.i(TAG, "install; ");
        this.mStringsProperties = stringsProperties;
        try {
            new StartStopActivityLifecycleListener() { // from class: com.applisto.appcloner.classes.secondary.BringAppToFrontNotification.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
                public void onActivityResumed(Activity activity) {
                    BringAppToFrontNotification.this.mLastActivity = activity;
                }

                @Override // com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener
                protected void onStarted(Activity activity) {
                    BringAppToFrontNotification.this.hideNotification(activity);
                }

                @Override // com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener
                protected void onStopped(Context context2) {
                    BringAppToFrontNotification.this.showNotification(context2);
                }
            }.init();
            new OnAppExitListener() { // from class: com.applisto.appcloner.classes.secondary.BringAppToFrontNotification.2
                @Override // com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener
                protected void onAppExit(Context context2) {
                    BringAppToFrontNotification.this.hideNotification(context2);
                }
            }.init();
            context.registerReceiver(new BroadcastReceiver() { // from class: com.applisto.appcloner.classes.secondary.BringAppToFrontNotification.3
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    String str = BringAppToFrontNotification.TAG;
                    Log.i(str, "onReceive; intent: " + intent);
                    BringAppToFrontNotification.this.bringAppToFront();
                }
            }, new IntentFilter(ACTION_BRING_APP_TO_FRONT));
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bringAppToFront() {
        Log.i(TAG, "bringAppToFront; ");
        try {
            if (this.mLastActivity != null) {
                Intent i = this.mLastActivity.getIntent();
                i.addFlags(268435456);
                i.addFlags(67108864);
                String str = TAG;
                Log.i(str, "onReceive; i: " + i);
                this.mLastActivity.startActivity(i);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showNotification(Context context) {
        Log.i(TAG, "showNotification; ");
        hideNotification(context);
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                Intent i = new Intent(ACTION_BRING_APP_TO_FRONT);
                i.setPackage(context.getPackageName());
                PendingIntent pendingIntent = PendingIntent.getBroadcast(context, 0, i, 0);
                Notification.Builder builder = new Notification.Builder(context).setContentTitle(Utils.getAppName(context)).setContentText(this.mStringsProperties.getProperty("bring_app_to_front_label")).setContentIntent(pendingIntent).setWhen(0L);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void hideNotification(Context context) {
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
