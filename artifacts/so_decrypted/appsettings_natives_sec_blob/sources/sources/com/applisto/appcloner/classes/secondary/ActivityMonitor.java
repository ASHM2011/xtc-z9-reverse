package com.applisto.appcloner.classes.secondary;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.applisto.appcloner.classes.secondary.util.ExecStartActivityHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Properties;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ActivityMonitor {
    private static final int MAX_SIZE = 1000;
    private static final int NOTIFICATION_ID = 11253;
    private static final String TAG = ActivityMonitor.class.getSimpleName();
    private static final AtomicLong sIndex = new AtomicLong();
    private static TreeMap<Long, Map<String, Object>> sMap;
    private Properties mStringsProperties;

    public void install(final Context context, final String appClonerPackageName, Properties stringsProperties) {
        String str = TAG;
        Log.i(str, "install; appClonerPackageName: " + appClonerPackageName);
        this.mStringsProperties = stringsProperties;
        try {
            sMap = new TreeMap<>();
            context.getPackageName();
            new ExecStartActivityHook() { // from class: com.applisto.appcloner.classes.secondary.ActivityMonitor.1
                @Override // com.applisto.appcloner.classes.secondary.util.ExecStartActivityHook
                protected boolean onExecStartActivity(ExecStartActivityHook.ExecStartActivityArgs args) {
                    try {
                        Intent intent = args.intent;
                        if (intent != null) {
                            synchronized (ActivityMonitor.sMap) {
                                Map<String, Object> entry = ActivityMonitor.getEntry(intent);
                                String str2 = ActivityMonitor.TAG;
                                Log.i(str2, "onExecStartActivity; entry: " + entry);
                                long index = ActivityMonitor.sIndex.incrementAndGet();
                                ActivityMonitor.sMap.put(Long.valueOf(index), entry);
                                if (ActivityMonitor.sMap.size() > ActivityMonitor.MAX_SIZE) {
                                    ActivityMonitor.sMap.remove(ActivityMonitor.sMap.firstKey());
                                }
                                String title = ActivityMonitor.this.mStringsProperties.getProperty("block_activities_showing_message");
                                String actionTitle = ActivityMonitor.this.mStringsProperties.getProperty("label_show_all");
                                Intent i = new Intent();
                                String str3 = appClonerPackageName;
                                i.setComponent(new ComponentName(str3, appClonerPackageName + ".activity.ActivityMonitorActivity"));
                                i.setPackage(appClonerPackageName);
                                i.putExtra("package_name", context.getPackageName());
                                i.addFlags(403177472);
                                PendingIntent actionPendingIntent = PendingIntent.getActivity(context, 0, i, 134217728);
                                ActivityMonitor.showNotification(context, title, entry, actionTitle, actionPendingIntent);
                            }
                            return true;
                        }
                        return true;
                    } catch (Exception e) {
                        Log.w(ActivityMonitor.TAG, e);
                        return true;
                    }
                }
            }.install(context);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Map<String, Object> getEntry(Intent intent) {
        String extra;
        Map<String, Object> entry = new HashMap<>();
        entry.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        ComponentName component = intent.getComponent();
        if (component != null) {
            entry.put("component", component.flattenToString());
        }
        String action = intent.getAction();
        if (!TextUtils.isEmpty(action)) {
            entry.put("action", action);
        }
        Uri data = intent.getData();
        if (data != null) {
            entry.put("data", data.toString());
        }
        Bundle extras = intent.getExtras();
        if (extras != null && !extras.isEmpty()) {
            StringBuilder b = new StringBuilder();
            for (String key : extras.keySet()) {
                if (b.length() > 0) {
                    b.append(", ");
                }
                try {
                    extra = "" + extras.get(key);
                } catch (Throwable t) {
                    extra = "[" + t + "]";
                }
                b.append(key);
                b.append(" = ");
                b.append(extra);
            }
            entry.put("extras", b.toString());
        }
        return entry;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void showNotification(Context context, String title, Map<String, Object> entry) {
        showNotification(context, title, entry, null, null);
    }

    static void showNotification(Context context, String title, Map<String, Object> entry, String actionTitle, PendingIntent actionPendingIntent) {
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                StringBuilder b = new StringBuilder();
                String action = (String) entry.get("action");
                if (action != null) {
                    b.append(action);
                }
                String component = (String) entry.get("component");
                if (component != null) {
                    if (b.length() > 0) {
                        b.append(' ');
                    }
                    b.append(component);
                }
                String text = b.toString();
                Notification.Builder builder = new Notification.Builder(context).setContentTitle(title).setContentText(text);
                if (Build.VERSION.SDK_INT >= 21) {
                    builder.setVisibility(-1);
                }
                if (Build.VERSION.SDK_INT >= 16) {
                    builder.setStyle(new Notification.BigTextStyle().bigText(text));
                }
                if (actionTitle != null && actionPendingIntent != null) {
                    builder.addAction(0, actionTitle, actionPendingIntent);
                }
                Utils.setSmallNotificationIcon(builder);
                Notification notification = builder.getNotification();
                notification.sound = null;
                notification.defaults &= -2;
                notificationManager.notify(text.hashCode() + NOTIFICATION_ID, notification);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    public static Map<Long, Map<String, Object>> getActivityMonitorEntries(long afterIndex) {
        NavigableMap<Long, Map<String, Object>> tailMap;
        TreeMap<Long, Map<String, Object>> treeMap = sMap;
        if (treeMap != null) {
            synchronized (treeMap) {
                tailMap = sMap.tailMap(Long.valueOf(afterIndex), false);
            }
            return tailMap;
        }
        return null;
    }
}
