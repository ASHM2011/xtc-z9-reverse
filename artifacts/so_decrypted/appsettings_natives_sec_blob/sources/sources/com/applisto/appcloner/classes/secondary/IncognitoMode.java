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
import com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class IncognitoMode extends CreateDestroyActivityLifecycleListener {
    private static final String ACTION_INCOGNITO_MODE = "com.applisto.appcloner.action.INCOGNITO_MODE";
    private static final int INCOGNITO_MODE_NOTIFICATION_ID = 6427919;
    private static final String TAG = IncognitoMode.class.getSimpleName();
    private boolean mAutoIncognitoMode;
    private Context mContext;
    private BroadcastReceiver mReceiver;
    private Properties mStringsProperties;

    public void install(Context context, boolean autoIncognitoMode, Properties stringsProperties) {
        String str = TAG;
        Log.i(str, "install; autoIncognitoMode: " + autoIncognitoMode);
        this.mContext = context;
        this.mAutoIncognitoMode = autoIncognitoMode;
        this.mStringsProperties = stringsProperties;
        try {
            init();
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener
    protected void onCreated(Activity activity) {
        Log.i(TAG, "onCreated; ");
        showNotification();
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener
    protected void onDestroyed(Context context) {
        Log.i(TAG, "onDestroyed; ");
        hideNotification();
        if (this.mAutoIncognitoMode) {
            Utils.clearAppDataAndExit(context);
        }
    }

    private void showNotification() {
        Log.i(TAG, "showNotification; ");
        hideNotification();
        try {
            NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService("notification");
            if (notificationManager != null) {
                this.mReceiver = new BroadcastReceiver() { // from class: com.applisto.appcloner.classes.secondary.IncognitoMode.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        String str = IncognitoMode.TAG;
                        Log.i(str, "onReceive; intent: " + intent);
                        IncognitoMode.this.hideNotification();
                        Utils.clearAppDataAndExit(context);
                    }
                };
                this.mContext.registerReceiver(this.mReceiver, new IntentFilter(ACTION_INCOGNITO_MODE));
                Intent i = new Intent(ACTION_INCOGNITO_MODE);
                i.setPackage(this.mContext.getPackageName());
                PendingIntent pendingIntent = PendingIntent.getBroadcast(this.mContext, 0, i, 0);
                Notification.Builder builder = new Notification.Builder(this.mContext).setContentTitle(Utils.getAppName(this.mContext)).setContentText(this.mStringsProperties.getProperty("incognito_mode_notification_message")).setContentIntent(pendingIntent).setAutoCancel(true).setOngoing(true).setWhen(0L);
                if (Build.VERSION.SDK_INT >= 16) {
                    builder.setPriority(-2);
                }
                if (Build.VERSION.SDK_INT >= 21) {
                    builder.setVisibility(-1);
                }
                Utils.setSmallNotificationIcon(builder);
                notificationManager.notify(INCOGNITO_MODE_NOTIFICATION_ID, builder.getNotification());
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideNotification() {
        Log.i(TAG, "hideNotification; ");
        try {
            NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(INCOGNITO_MODE_NOTIFICATION_ID);
            }
            if (this.mReceiver != null) {
                try {
                    this.mContext.unregisterReceiver(this.mReceiver);
                    this.mReceiver = null;
                } catch (Exception e) {
                    this.mReceiver = null;
                }
            }
        } catch (Exception e2) {
            Log.w(TAG, e2);
        }
    }
}
