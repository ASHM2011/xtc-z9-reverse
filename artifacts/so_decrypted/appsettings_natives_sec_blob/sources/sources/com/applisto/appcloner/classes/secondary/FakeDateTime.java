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
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.SkipParamCheck;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class FakeDateTime {
    private static final int NOTIFICATION_ID = 996771417;
    private static int sDay;
    private static Integer sHour;
    private static Integer sMinute;
    private static int sMonth;
    private static int sSecond;
    private static Properties sStringsProperties;
    private static boolean sTimeFrozen;
    private static int sYear;
    private static final String TAG = FakeDateTime.class.getSimpleName();
    private static final Handler sHandler = new Handler();
    private static ThreadLocal<AtomicBoolean> sRecursion = new ThreadLocal<AtomicBoolean>() { // from class: com.applisto.appcloner.classes.secondary.FakeDateTime.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public AtomicBoolean initialValue() {
            return new AtomicBoolean();
        }
    };

    public static void install(final Context context, int year, int month, int day, Integer hour, Integer minute, boolean freezeTime, Properties stringsProperties) {
        String str = TAG;
        Log.i(str, "install; year: " + year + ", month: " + month + ", day: " + day + ", hour: " + hour + ", minute: " + minute + ", freezeTime: " + freezeTime);
        sYear = year;
        sMonth = month;
        sDay = day;
        sHour = hour;
        sMinute = minute;
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
        sStringsProperties = stringsProperties;
        if (freezeTime) {
            new ResumePauseActivityLifecycleListener() { // from class: com.applisto.appcloner.classes.secondary.FakeDateTime.2
                @Override // com.applisto.appcloner.classes.secondary.util.activity.ResumePauseActivityLifecycleListener
                protected void onResumed(Activity activity) {
                    FakeDateTime.showNotification(context);
                }

                @Override // com.applisto.appcloner.classes.secondary.util.activity.ResumePauseActivityLifecycleListener
                protected void onPaused(Context context2) {
                    FakeDateTime.hideNotification(context2);
                }
            }.init();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showNotification(Context context) {
        String property;
        String str = TAG;
        Log.i(str, "showNotification; sTimeFrozen: " + sTimeFrozen);
        final NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            PendingIntent pendingIntent = Utils.getSecondaryStaticMethodPendingIntent(context, FakeDateTime.class.getSimpleName(), "onToggleTimeFrozen");
            Notification.Builder builder = new Notification.Builder(context);
            if (sTimeFrozen) {
                property = sStringsProperties.getProperty("freeze_time_unfreeze_notification_title");
            } else {
                property = sStringsProperties.getProperty("freeze_time_freeze_notification_title");
            }
            final Notification.Builder builder2 = builder.setContentTitle(property).setContentIntent(pendingIntent).setWhen(0L);
            Utils.setSmallNotificationIcon(builder2);
            sHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$FakeDateTime$ifOZ-INjGBN5XHquiBVjWGjnemo
                @Override // java.lang.Runnable
                public final void run() {
                    notificationManager.notify(FakeDateTime.NOTIFICATION_ID, builder2.getNotification());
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

    public static void onToggleTimeFrozen(Context context, Intent intent) {
        Log.i(TAG, "onToggleTimeFrozen; ");
        if (!sTimeFrozen) {
            Calendar c = Calendar.getInstance();
            sYear = c.get(1);
            sMonth = c.get(2);
            sDay = c.get(5);
            sHour = Integer.valueOf(c.get(11));
            sMinute = Integer.valueOf(c.get(12));
            sSecond = c.get(13);
            sTimeFrozen = true;
        } else {
            sYear = 0;
            sMonth = 0;
            sDay = 0;
            sHour = null;
            sMinute = null;
            sSecond = 0;
            sTimeFrozen = false;
        }
        showNotification(context);
    }

    @HookReflectClass("java.lang.System")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("currentTimeMillis")
        @SkipParamCheck
        static Method currentTimeMillisBackup;

        @HookMethod("currentTimeMillis")
        public static long currentTimeMillisHook() throws Throwable {
            long currentTimeMillis = ((Long) Hooking.callStaticOrigin(currentTimeMillisBackup, new Object[0])).longValue();
            if (FakeDateTime.sYear != 0 || (FakeDateTime.sHour != null && FakeDateTime.sMinute != null)) {
                AtomicBoolean b = (AtomicBoolean) FakeDateTime.sRecursion.get();
                if (!b.get()) {
                    b.set(true);
                    try {
                        Date d = new Date(currentTimeMillis);
                        if (FakeDateTime.sYear != 0) {
                            d.setYear(FakeDateTime.sYear - 1900);
                            d.setMonth(FakeDateTime.sMonth - 1);
                            d.setDate(FakeDateTime.sDay);
                        }
                        if (FakeDateTime.sHour != null && FakeDateTime.sMinute != null) {
                            d.setHours(FakeDateTime.sHour.intValue());
                            d.setMinutes(FakeDateTime.sMinute.intValue());
                            d.setSeconds(FakeDateTime.sSecond);
                        }
                        currentTimeMillis = d.getTime();
                        if (FakeDateTime.sHour != null && FakeDateTime.sMinute != null) {
                            currentTimeMillis = (currentTimeMillis / 1000) * 1000;
                        }
                    } finally {
                        b.set(false);
                    }
                }
            }
            return currentTimeMillis;
        }

        public static long currentTimeMillisHook(Class clazz) throws Throwable {
            return currentTimeMillisHook();
        }
    }
}
