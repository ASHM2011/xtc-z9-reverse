package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import org.json.JSONObject;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ShowIpInfo extends OnAppExitListener {
    private static final int NOTIFICATION_ID = 12013;
    private static final String TAG = ShowIpInfo.class.getSimpleName();
    private Context mContext;
    private boolean mIpShown;
    private BroadcastReceiver mReceiver;
    private Properties mStringsProperties;

    public void install(Context context, Properties stringsProperties) {
        Log.i(TAG, "install; ");
        this.mContext = context;
        this.mStringsProperties = stringsProperties;
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener, com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(Activity activity) {
        super.onActivityCreated(activity);
        if (!this.mIpShown) {
            this.mIpShown = true;
            showIpInfo(true);
            registerReceiver();
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected void onActivityTimer(Activity activity) {
        showIpInfo(false);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected int getActivityTimerInitialDelayMillis() {
        return 180000;
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected int getActivityTimerDelayMillis() {
        return 180000;
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener
    protected void onAppExit(Context context) {
        hideNotification();
        unregisterReceiver();
        this.mIpShown = false;
    }

    private void registerReceiver() {
        Log.i(TAG, "registerReceiver; ");
        unregisterReceiver();
        this.mReceiver = new BroadcastReceiver() { // from class: com.applisto.appcloner.classes.secondary.ShowIpInfo.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                String str = ShowIpInfo.TAG;
                Log.i(str, "onReceive; intent: " + intent);
                ShowIpInfo.this.showIpInfo(false);
            }
        };
        this.mContext.registerReceiver(this.mReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.applisto.appcloner.classes.secondary.ShowIpInfo$2] */
    public void showIpInfo(final boolean highImportance) {
        String str = TAG;
        Log.i(str, "showIpInfo; highImportance: " + highImportance);
        new Thread() { // from class: com.applisto.appcloner.classes.secondary.ShowIpInfo.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(1000L);
                    URL url = new URL("http://ip-api.com/json/");
                    URLConnection connection = url.openConnection();
                    String json = Utils.toString(connection.getInputStream(), true);
                    String str2 = ShowIpInfo.TAG;
                    Log.i(str2, "run; json: " + json);
                    JSONObject object = new JSONObject(json);
                    if (!TaskerIntent.EXTRA_SUCCESS_FLAG.equals(object.getString("status"))) {
                        throw new IllegalStateException("IP address lookup failed.");
                    }
                    String title = ShowIpInfo.this.mStringsProperties.getProperty("show_ip_info_your_ip_message").replace("%s", object.getString("query"));
                    List<String> list = new ArrayList<>();
                    try {
                        list.add(object.getString("city"));
                    } catch (Exception e) {
                    }
                    try {
                        list.add(object.getString("regionName"));
                    } catch (Exception e2) {
                    }
                    try {
                        list.add(object.getString("country"));
                    } catch (Exception e3) {
                    }
                    String text = TextUtils.join(", ", list);
                    ShowIpInfo.this.showNotification(title, text, highImportance);
                } catch (Exception e4) {
                    Log.w(ShowIpInfo.TAG, e4);
                    ShowIpInfo showIpInfo = ShowIpInfo.this;
                    showIpInfo.showNotification(showIpInfo.mStringsProperties.getProperty("show_ip_info_your_ip_error_message"), null, highImportance);
                }
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showNotification(String title, String text, boolean highImportance) {
        try {
            NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService("notification");
            if (notificationManager != null) {
                Notification.Builder builder = new Notification.Builder(this.mContext).setContentTitle(title);
                if (text != null) {
                    builder.setContentText(text);
                }
                if (Build.VERSION.SDK_INT >= 21) {
                    builder.setVisibility(-1);
                }
                Utils.setSmallNotificationIcon(builder, highImportance);
                Notification notification = builder.getNotification();
                notification.sound = null;
                notification.defaults &= -2;
                notificationManager.notify(NOTIFICATION_ID, notification);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void hideNotification() {
        Log.i(TAG, "hideNotification; ");
        try {
            NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(NOTIFICATION_ID);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
