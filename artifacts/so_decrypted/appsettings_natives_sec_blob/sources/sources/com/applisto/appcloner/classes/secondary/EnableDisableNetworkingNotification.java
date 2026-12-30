package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.preference.PreferenceManager;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.NetworkUtils;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class EnableDisableNetworkingNotification extends StartStopActivityLifecycleListener {
    private static final String ACTION_DISABLE_NETWORKING = "com.applisto.appcloner.action.DISABLE_NETWORKING";
    private static final String ACTION_ENABLE_NETWORKING = "com.applisto.appcloner.action.ENABLE_NETWORKING";
    private static final String KEY_DISABLE_NETWORKING = "disable_networking";
    private static final int NOTIFICATION_ID = 976711457;
    private static final String PREF_KEY_NETWORKING_DISABLED = "app_cloner_networking_disabled";
    private static final String TAG = EnableDisableNetworkingNotification.class.getSimpleName();
    private static Properties sStringsProperties;

    public void install(Context context, Properties stringsProperties) {
        Log.i(TAG, "install; ");
        sStringsProperties = stringsProperties;
        try {
            init();
            context.registerReceiver(new EnableNetworking(), new IntentFilter(ACTION_ENABLE_NETWORKING));
            context.registerReceiver(new DisableNetworking(), new IntentFilter(ACTION_DISABLE_NETWORKING));
            if (isNetworkingDisabled(context)) {
                disableNetworking(context);
            }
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

    /* JADX INFO: Access modifiers changed from: private */
    public static void showNotification(Context context) {
        hideNotification(context);
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                Intent enableNetworkingIntent = new Intent(ACTION_ENABLE_NETWORKING);
                enableNetworkingIntent.setPackage(context.getPackageName());
                PendingIntent enableNetworkingPendingIntent = PendingIntent.getBroadcast(context, 0, enableNetworkingIntent, 0);
                Intent disableNetworkingIntent = new Intent(ACTION_DISABLE_NETWORKING);
                disableNetworkingIntent.setPackage(context.getPackageName());
                PendingIntent disableNetworkingPendingIntent = PendingIntent.getBroadcast(context, 0, disableNetworkingIntent, 0);
                Notification.Builder builder = new Notification.Builder(context).setWhen(0L);
                boolean networkingDisabled = isNetworkingDisabled(context);
                String str = TAG;
                Log.i(str, "showNotification; networkingDisabled: " + networkingDisabled);
                if (networkingDisabled) {
                    builder.setContentTitle(Utils.getAppName(context)).setContentText("Touch to enable networking.").setContentIntent(enableNetworkingPendingIntent);
                } else {
                    builder.setContentTitle(Utils.getAppName(context)).setContentText("Touch to disable networking.").setContentIntent(disableNetworkingPendingIntent);
                }
                Utils.setSmallNotificationIcon(builder);
                notificationManager.notify(NOTIFICATION_ID, builder.getNotification());
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private static void hideNotification(Context context) {
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(NOTIFICATION_ID);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class EnableNetworking extends BroadcastReceiver {
        private static final String TAG = EnableNetworking.class.getSimpleName();

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String str = TAG;
            Log.i(str, "onReceive; start; intent: " + intent);
            EnableDisableNetworkingNotification.enableNetworking(context);
            Toast.makeText(context, EnableDisableNetworkingNotification.sStringsProperties.getProperty("disable_all_networking_enabled_message"), 0).show();
            EnableDisableNetworkingNotification.showNotification(context);
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class DisableNetworking extends BroadcastReceiver {
        private static final String TAG = DisableNetworking.class.getSimpleName();

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String str = TAG;
            Log.i(str, "onReceive; stop; intent: " + intent);
            EnableDisableNetworkingNotification.disableNetworking(context);
            Toast.makeText(context, EnableDisableNetworkingNotification.sStringsProperties.getProperty("disable_all_networking_disabled_message"), 0).show();
            EnableDisableNetworkingNotification.showNotification(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void enableNetworking(Context context) {
        Log.i(TAG, "enableNetworking; ");
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkUtils.enableNetworking(KEY_DISABLE_NETWORKING, connectivityManager);
            SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(context);
            preferences.edit().putBoolean(PREF_KEY_NETWORKING_DISABLED, false).apply();
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void disableNetworking(Context context) {
        Log.i(TAG, "disableNetworking; ");
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkUtils.disableNetworking(KEY_DISABLE_NETWORKING, connectivityManager);
            SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(context);
            preferences.edit().putBoolean(PREF_KEY_NETWORKING_DISABLED, true).apply();
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private static boolean isNetworkingDisabled(Context context) {
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(context);
        return preferences.getBoolean(PREF_KEY_NETWORKING_DISABLED, false);
    }
}
