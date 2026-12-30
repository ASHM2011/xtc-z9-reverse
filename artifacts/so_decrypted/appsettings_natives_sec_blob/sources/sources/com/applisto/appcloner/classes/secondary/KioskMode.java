package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.view.KeyEvent;
import com.applisto.appcloner.classes.secondary.util.HomeKeyLocker;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.KeyEventActivityLifecycleListener;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Timer;
import java.util.TimerTask;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class KioskMode extends KeyEventActivityLifecycleListener {
    private static final String ACTION_START_KIOSK_MODE = "com.applisto.appcloner.action.START_KIOSK_MODE";
    private static final int NOTIFICATION_ID = 45445220;
    private static final String TAG = KioskMode.class.getSimpleName();
    private boolean mEnabled;
    private Properties mStringsProperties;
    private Timer mTimer;
    private boolean mShowNotification = true;
    private Map<Activity, HomeKeyLocker> mHomeKeyLockers = new HashMap();

    public void install(Context context, boolean startImmediately, Properties stringsProperties) {
        String str = TAG;
        Log.i(str, "install; startImmediately: " + startImmediately);
        this.mStringsProperties = stringsProperties;
        init();
        if (startImmediately) {
            try {
                this.mShowNotification = false;
                this.mEnabled = true;
            } catch (Throwable t) {
                Log.w(TAG, t);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityStarted(final Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityStarted; activity: " + activity);
        if (this.mShowNotification) {
            try {
                final NotificationManager notificationManager = (NotificationManager) activity.getSystemService("notification");
                if (notificationManager != null) {
                    Intent startProfilingIntent = new Intent(ACTION_START_KIOSK_MODE);
                    startProfilingIntent.setPackage(activity.getPackageName());
                    PendingIntent startKioskModePendingIntent = PendingIntent.getBroadcast(activity, 0, startProfilingIntent, 0);
                    Notification.Builder builder = new Notification.Builder(activity).setWhen(0L).setOngoing(true);
                    builder.setContentTitle(Utils.getAppName(activity)).setContentText(this.mStringsProperties.getProperty("kiosk_mode_notification_message")).setContentIntent(startKioskModePendingIntent);
                    Utils.setSmallNotificationIcon(builder);
                    notificationManager.notify(NOTIFICATION_ID, builder.getNotification());
                    activity.getApplicationContext().registerReceiver(new BroadcastReceiver() { // from class: com.applisto.appcloner.classes.secondary.KioskMode.1
                        @Override // android.content.BroadcastReceiver
                        public void onReceive(Context context, Intent intent) {
                            String str2 = KioskMode.TAG;
                            Log.i(str2, "onReceive; intent: " + intent);
                            try {
                                notificationManager.cancel(KioskMode.NOTIFICATION_ID);
                                KioskMode.this.mEnabled = true;
                                if (Utils.maybeRequestDrawOverlayPermission(activity)) {
                                    for (Activity activity2 : KioskMode.this.mHomeKeyLockers.keySet()) {
                                        HomeKeyLocker locker = (HomeKeyLocker) KioskMode.this.mHomeKeyLockers.get(activity2);
                                        if (locker != null) {
                                            locker.lock(activity2);
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                Log.w(KioskMode.TAG, e);
                            }
                        }
                    }, new IntentFilter(ACTION_START_KIOSK_MODE));
                }
                this.mShowNotification = false;
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
        HomeKeyLocker locker = this.mHomeKeyLockers.get(activity);
        if (locker == null) {
            locker = new HomeKeyLocker();
            this.mHomeKeyLockers.put(activity, locker);
        }
        if (this.mEnabled) {
            try {
                locker.lock(activity);
            } catch (Exception e2) {
                Log.w(TAG, e2);
            }
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected void onActivityStopped(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityStopped; activity: " + activity);
        HomeKeyLocker locker = this.mHomeKeyLockers.get(activity);
        if (locker != null) {
            try {
                locker.unlock();
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityResumed(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityResumed; activity: " + activity);
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
            this.mTimer = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityPaused(final Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityPaused; activity: " + activity);
        if (this.mEnabled && this.mTimer == null) {
            TimerTask timerTask = new TimerTask() { // from class: com.applisto.appcloner.classes.secondary.KioskMode.2
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    KioskMode.bringApplicationToFront(activity);
                }
            };
            this.mTimer = new Timer();
            this.mTimer.schedule(timerTask, 10L, 10L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void bringApplicationToFront(Activity activity) {
        Log.i(TAG, "bringApplicationToFront; ");
        KeyguardManager keyguardManager = (KeyguardManager) activity.getSystemService("keyguard");
        if (keyguardManager == null || !keyguardManager.inKeyguardRestrictedInputMode()) {
            Intent i = new Intent(activity, activity.getClass());
            i.setFlags(603979776);
            try {
                PendingIntent.getActivity(activity, 0, i, 0).send();
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.KeyEventActivityLifecycleListener
    protected boolean handleKeyEvent(Activity activity, KeyEvent event) {
        if (this.mEnabled) {
            Log.i(TAG, "handleKeyEvent; ignoring key event");
            return true;
        }
        return false;
    }
}
