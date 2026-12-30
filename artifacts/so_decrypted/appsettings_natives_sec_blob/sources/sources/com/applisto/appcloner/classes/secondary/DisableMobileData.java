package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.NetworkUtils;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener;
import dalvik.system.BlockGuard;
import java.lang.reflect.Field;
import java.net.UnknownHostException;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisableMobileData extends StartStopActivityLifecycleListener implements BlockGuard.Policy {
    private static final String ACTION_ENABLE_MOBILE_DATA = "com.applisto.appcloner.action.ENABLE_MOBILE_DATA";
    private static final int NOTIFICATION_ID = 987213456;
    private static final String TAG = DisableMobileData.class.getSimpleName();
    private ConnectivityManager mConnectivityManager;
    private Context mContext;
    private Handler mHandler = new Handler();
    private boolean mJustStarted;
    private BroadcastReceiver mReceiver;
    private boolean mStarted;
    private Properties mStringsProperties;
    private Boolean mWifiConnected;

    public void install(Context context, Properties stringsProperties) {
        Log.i(TAG, "install; ");
        this.mContext = context;
        this.mStringsProperties = stringsProperties;
        try {
            this.mConnectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            Class<?> clazzBlockGuard = Class.forName("dalvik.system.BlockGuard");
            Field field = clazzBlockGuard.getDeclaredField("LAX_POLICY");
            field.setAccessible(true);
            field.set(clazzBlockGuard, this);
            this.mJustStarted = true;
            checkConnectivity();
            init();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.STATE_CHANGE");
            this.mContext.registerReceiver(new BroadcastReceiver() { // from class: com.applisto.appcloner.classes.secondary.DisableMobileData.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    try {
                        NetworkInfo info = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                        if (info != null) {
                            boolean wifiConnected = info.isConnected();
                            String str = DisableMobileData.TAG;
                            Log.i(str, "onReceive; wifiConnected: " + wifiConnected);
                            DisableMobileData.this.setWifiConnected(wifiConnected);
                        }
                    } catch (Exception e) {
                        Log.w(DisableMobileData.TAG, e);
                    }
                }
            }, intentFilter);
        } catch (Exception e) {
            Log.w(TAG, e);
            Toast.makeText(this.mContext, "Failed to install networking handler.", 1).show();
        }
    }

    private void checkConnectivity() {
        NetworkInfo info;
        Log.i(TAG, "checkConnectivity; ");
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.mContext.getSystemService("connectivity");
            if (connectivityManager != null && (info = connectivityManager.getNetworkInfo(1)) != null) {
                boolean wifiConnected = info.isConnected();
                String str = TAG;
                Log.i(str, "onCreate; wifiConnected: " + wifiConnected);
                setWifiConnected(wifiConnected);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener
    protected void onStarted(Activity activity) {
        Log.i(TAG, "onStarted; ");
        this.mStarted = true;
        this.mJustStarted = true;
        this.mWifiConnected = null;
        checkConnectivity();
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener
    protected void onStopped(Context context) {
        Log.i(TAG, "onStopped; ");
        this.mStarted = false;
        hideNotification();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void setWifiConnected(boolean wifiConnected) {
        if (this.mWifiConnected == null || this.mWifiConnected.booleanValue() != wifiConnected) {
            String str = TAG;
            Log.i(str, "setWifiConnected; wifiConnected: " + wifiConnected);
            this.mWifiConnected = Boolean.valueOf(wifiConnected);
            if (Build.VERSION.SDK_INT >= 21) {
                try {
                    if (wifiConnected) {
                        NetworkUtils.enableNetworking("disable_mobile_data", this.mConnectivityManager);
                    } else {
                        NetworkUtils.disableNetworking("disable_mobile_data", this.mConnectivityManager);
                    }
                } catch (Exception e) {
                    Log.w(TAG, e);
                }
            }
            if (wifiConnected) {
                hideNotification();
            } else {
                showNotification();
                if (this.mJustStarted) {
                    this.mJustStarted = false;
                    this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$DisableMobileData$w1yePWPKPId7h-5322PJI6J8Z2w
                        @Override // java.lang.Runnable
                        public final void run() {
                            DisableMobileData.this.showNotification();
                        }
                    }, 5000L);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showNotification() {
        String str = TAG;
        Log.i(str, "showNotification; mStarted: " + this.mStarted);
        if (!this.mStarted) {
            Log.i(TAG, "showNotification; not showing notification");
            return;
        }
        try {
            NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService("notification");
            if (notificationManager != null) {
                Intent i = new Intent(ACTION_ENABLE_MOBILE_DATA);
                i.setPackage(this.mContext.getPackageName());
                PendingIntent contentIntent = PendingIntent.getBroadcast(this.mContext, 0, i, 0);
                Notification.Builder builder = new Notification.Builder(this.mContext).setContentTitle(this.mStringsProperties.getProperty("disable_mobile_data_notification_title")).setContentText(this.mStringsProperties.getProperty("disable_mobile_data_notification_message").replace("%s", Utils.getAppName(this.mContext))).setContentIntent(contentIntent).setAutoCancel(true).setWhen(0L);
                Utils.setSmallNotificationIcon(builder);
                notificationManager.notify(NOTIFICATION_ID, builder.getNotification());
                registerReceiver();
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void hideNotification() {
        try {
            NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(NOTIFICATION_ID);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void registerReceiver() {
        Log.i(TAG, "registerReceiver; ");
        unregisterReceiver();
        this.mReceiver = new BroadcastReceiver() { // from class: com.applisto.appcloner.classes.secondary.DisableMobileData.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                DisableMobileData.this.setWifiConnected(true);
                Utils.showDialog(context, DisableMobileData.this.mStringsProperties.getProperty("disable_mobile_data_dialog_title"), DisableMobileData.this.mStringsProperties.getProperty("disable_mobile_data_dialog_message").replace("%s", Utils.getAppName(context)));
                DisableMobileData.this.unregisterReceiver();
            }
        };
        this.mContext.registerReceiver(this.mReceiver, new IntentFilter(ACTION_ENABLE_MOBILE_DATA));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterReceiver() {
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

    @Override // dalvik.system.BlockGuard.Policy
    public void onWriteToDisk() {
    }

    @Override // dalvik.system.BlockGuard.Policy
    public void onReadFromDisk() {
    }

    @Override // dalvik.system.BlockGuard.Policy
    public void onNetwork() throws Exception {
        Boolean bool = this.mWifiConnected;
        if (bool != null && !bool.booleanValue()) {
            throw new UnknownHostException("Wi-Fi not connected.");
        }
    }

    @Override // dalvik.system.BlockGuard.Policy
    public int getPolicyMask() {
        return 0;
    }
}
