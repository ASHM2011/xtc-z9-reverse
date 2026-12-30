package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.ResumePauseActivityLifecycleListener;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class NewIdentity {
    private static final int NOTIFICATION_ID = 996771416;
    private static final String PREF_KEY_PREFIX = "com.applisto.appcloner.classes.";
    private static final String PREF_KEY_PREFIX_IDENTITY_INDEX = "com.applisto.appcloner.classes.identityIndex_";
    private static final String PREF_KEY_PREFIX_IDENTITY_SEED = "com.applisto.appcloner.classes.identitySeed_";
    private static String sAppClonerPackageName;
    private static boolean sNewIdentityClearCache;
    private static boolean sNewIdentityDeleteAppData;
    private static Properties sStringsProperties;
    private static final String TAG = NewIdentity.class.getSimpleName();
    private static final Handler sHandler = new Handler();

    public static void install(final Context context, boolean newIdentityClearCache, boolean newIdentityDeleteAppData, String appClonerPackageName, Properties stringsProperties) {
        String str = TAG;
        Log.i(str, "install; newIdentityClearCache: " + newIdentityClearCache + ", newIdentityDeleteAppData: " + newIdentityDeleteAppData + ", appClonerPackageName: " + appClonerPackageName);
        sNewIdentityClearCache = newIdentityClearCache;
        sNewIdentityDeleteAppData = newIdentityDeleteAppData;
        sAppClonerPackageName = appClonerPackageName;
        sStringsProperties = stringsProperties;
        new ResumePauseActivityLifecycleListener() { // from class: com.applisto.appcloner.classes.secondary.NewIdentity.1
            @Override // com.applisto.appcloner.classes.secondary.util.activity.ResumePauseActivityLifecycleListener
            protected void onResumed(Activity activity) {
                NewIdentity.showNotification(context);
            }

            @Override // com.applisto.appcloner.classes.secondary.util.activity.ResumePauseActivityLifecycleListener
            protected void onPaused(Context context2) {
                NewIdentity.hideNotification(context2);
            }
        }.init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showNotification(Context context) {
        Log.i(TAG, "showNotification; ");
        final NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            Intent i = new Intent(sAppClonerPackageName + ".api.action.NEW_IDENTITY");
            i.setPackage(sAppClonerPackageName);
            i.putExtra("package_name", context.getPackageName());
            i.putExtra("clear_cache", sNewIdentityClearCache);
            i.putExtra("delete_app_data", sNewIdentityDeleteAppData);
            i.putExtra("cloned_app", true);
            PendingIntent pendingIntent = PendingIntent.getBroadcast(context, 0, i, 134217728);
            Utils.getSecondaryStaticMethodPendingIntent(context, NewIdentity.class.getSimpleName(), "onNewIdentity");
            final Notification.Builder builder = new Notification.Builder(context).setContentTitle(sStringsProperties.getProperty("new_identity_title")).setContentText(sStringsProperties.getProperty("new_identity_notification_message")).setContentIntent(pendingIntent).setAutoCancel(true).setWhen(0L);
            Utils.setSmallNotificationIcon(builder);
            sHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$NewIdentity$Uw-Ar9tjqc5ePRLj1pQms0D9-0Y
                @Override // java.lang.Runnable
                public final void run() {
                    notificationManager.notify(NewIdentity.NOTIFICATION_ID, builder.getNotification());
                }
            }, 250L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void hideNotification(Context context) {
        Log.i(TAG, "hideNotification; ");
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.cancel(NOTIFICATION_ID);
        }
    }
}
