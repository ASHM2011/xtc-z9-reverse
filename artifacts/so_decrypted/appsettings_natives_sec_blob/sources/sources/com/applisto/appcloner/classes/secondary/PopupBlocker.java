package com.applisto.appcloner.classes.secondary;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.applisto.appcloner.classes.secondary.util.ExecStartActivityHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class PopupBlocker {
    private static final int NOTIFICATION_ID = 12012;
    private static final String TAG = PopupBlocker.class.getSimpleName();
    private Properties mStringsProperties;

    public void install(final Context context, Properties stringsProperties) {
        this.mStringsProperties = stringsProperties;
        try {
            new ExecStartActivityHook() { // from class: com.applisto.appcloner.classes.secondary.PopupBlocker.1
                @Override // com.applisto.appcloner.classes.secondary.util.ExecStartActivityHook
                protected boolean onExecStartActivity(ExecStartActivityHook.ExecStartActivityArgs args) {
                    Uri uri;
                    try {
                        Intent intent = args.intent;
                        if (intent != null && "android.intent.action.VIEW".equals(intent.getAction()) && (uri = intent.getData()) != null) {
                            String scheme = uri.getScheme();
                            if ("http".equals(scheme) || "https".equals(scheme)) {
                                String str = PopupBlocker.TAG;
                                Log.i(str, "invoke; blocked intent: " + intent);
                                PopupBlocker.this.showNotification(context, intent);
                                return false;
                            }
                            return true;
                        }
                        return true;
                    } catch (Exception e) {
                        Log.w(PopupBlocker.TAG, e);
                        return true;
                    }
                }
            }.install(context);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showNotification(Context context, Intent intent) {
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                Uri uri = intent.getData();
                PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, intent, 0);
                Notification.Builder builder = new Notification.Builder(context).setContentTitle(this.mStringsProperties.getProperty("popup_blocker_popup_blocked_title")).setContentText(this.mStringsProperties.getProperty("popup_blocker_popup_blocked_message").replace("%s", uri.getHost())).setContentIntent(pendingIntent).setAutoCancel(true);
                if (Build.VERSION.SDK_INT >= 21) {
                    builder.setVisibility(-1);
                }
                Utils.setSmallNotificationIcon(builder, true);
                Notification notification = builder.getNotification();
                notification.sound = null;
                notification.defaults &= -2;
                notificationManager.notify(uri.hashCode() + NOTIFICATION_ID, notification);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
