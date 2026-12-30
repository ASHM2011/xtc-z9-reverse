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
import com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class PictureInPictureNotification extends StartStopActivityLifecycleListener {
    private static final String ACTION_START_PICTURE_IN_PICTURE_MODE = "com.applisto.appcloner.action.START_PICTURE_IN_PICTURE_MODE";
    private static final int NOTIFICATION_ID = 687362361;
    private static final String TAG = PictureInPictureNotification.class.getSimpleName();
    private Activity mActivity;
    private Context mContext;
    private boolean mNotificationVisible;
    private BroadcastReceiver mReceiver;
    private Properties mStringsProperties;

    public void install(Context context, Properties stringsProperties) {
        Log.i(TAG, "install; ");
        this.mContext = context;
        this.mStringsProperties = stringsProperties;
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener, com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityStarted(Activity activity) {
        super.onActivityStarted(activity);
        try {
            this.mActivity = activity;
            onActivityTimer(this.mActivity);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener
    protected void onStarted(Activity activity) {
        Log.i(TAG, "onStarted; ");
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected void onActivityTimer(Activity activity) {
        boolean isInPictureInPictureMode = false;
        try {
            isInPictureInPictureMode = activity.isInPictureInPictureMode();
        } catch (Exception e) {
        }
        String str = TAG;
        Log.i(str, "onActivityTimer; isInPictureInPictureMode: " + isInPictureInPictureMode);
        if (isInPictureInPictureMode) {
            hideNotification();
        } else {
            showNotification();
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener
    protected void onStopped(Context context) {
        Log.i(TAG, "onStopped; ");
        hideNotification();
    }

    private void showNotification() {
        if (!this.mNotificationVisible) {
            this.mNotificationVisible = true;
            Log.i(TAG, "showNotification; ");
            try {
                NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService("notification");
                if (notificationManager != null) {
                    Intent i = new Intent(ACTION_START_PICTURE_IN_PICTURE_MODE);
                    i.setPackage(this.mContext.getPackageName());
                    PendingIntent contentIntent = PendingIntent.getBroadcast(this.mContext, 0, i, 0);
                    Notification.Builder builder = new Notification.Builder(this.mContext).setContentTitle(Utils.getAppName(this.mContext)).setContentText(this.mStringsProperties.getProperty("picture_in_picture_support_start_notification_message")).setContentIntent(contentIntent).setOngoing(true).setWhen(0L);
                    if (Build.VERSION.SDK_INT >= 16) {
                        builder.setPriority(-2);
                    }
                    if (Build.VERSION.SDK_INT >= 21) {
                        builder.setVisibility(-1);
                    }
                    Utils.setSmallNotificationIcon(builder);
                    notificationManager.notify(NOTIFICATION_ID, builder.getNotification());
                    registerReceiver();
                }
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideNotification() {
        if (this.mNotificationVisible) {
            this.mNotificationVisible = false;
            Log.i(TAG, "hideNotification; ");
            try {
                NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService("notification");
                if (notificationManager != null) {
                    notificationManager.cancel(NOTIFICATION_ID);
                }
                unregisterReceiver();
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
    }

    private void registerReceiver() {
        Log.i(TAG, "registerReceiver; ");
        this.mReceiver = new BroadcastReceiver() { // from class: com.applisto.appcloner.classes.secondary.PictureInPictureNotification.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                String str = PictureInPictureNotification.TAG;
                Log.i(str, "onReceive; intent: " + intent + ", mActivity: " + PictureInPictureNotification.this.mActivity);
                try {
                    PictureInPictureNotification.this.mActivity.enterPictureInPictureMode();
                    PictureInPictureNotification.this.hideNotification();
                } catch (Exception e) {
                    Log.w(PictureInPictureNotification.TAG, e);
                }
            }
        };
        this.mContext.registerReceiver(this.mReceiver, new IntentFilter(ACTION_START_PICTURE_IN_PICTURE_MODE));
    }

    private void unregisterReceiver() {
        Log.i(TAG, "unregisterReceiver; ");
        BroadcastReceiver broadcastReceiver = this.mReceiver;
        if (broadcastReceiver != null) {
            try {
                this.mContext.unregisterReceiver(broadcastReceiver);
            } catch (Exception e) {
            }
            this.mReceiver = null;
        }
    }
}
