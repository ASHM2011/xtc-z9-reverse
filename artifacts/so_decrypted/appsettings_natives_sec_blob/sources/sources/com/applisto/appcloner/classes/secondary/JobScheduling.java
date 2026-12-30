package com.applisto.appcloner.classes.secondary;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.os.WorkSource;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class JobScheduling {
    private static final int NOTIFICATION_ID = 11252;
    private static final String TAG = JobScheduling.class.getSimpleName();
    private static Context sContext;
    private static boolean sJobSchedulingMonitor;
    private static float sJobSchedulingMultiplier;
    private static Properties sStringsProperties;

    public static void install(Context context, boolean jobSchedulingMonitor, float jobSchedulingMultiplier, Properties stringsProperties) {
        String str = TAG;
        Log.i(str, "install; jobSchedulingMonitor: " + jobSchedulingMonitor + ", jobSchedulingMultiplier: " + jobSchedulingMultiplier);
        sContext = context;
        sJobSchedulingMonitor = jobSchedulingMonitor;
        sJobSchedulingMultiplier = jobSchedulingMultiplier;
        sStringsProperties = stringsProperties;
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook1.class);
        Hooking.addHookClass(Hook2.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookClass(AlarmManager.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @HookMethodBackup("setImpl")
        @MethodParams({int.class, long.class, long.class, long.class, int.class, PendingIntent.class, AlarmManager.OnAlarmListener.class, String.class, Handler.class, WorkSource.class, AlarmManager.AlarmClockInfo.class})
        static Method setImplBackup;

        @MethodParams({int.class, long.class, long.class, long.class, int.class, PendingIntent.class, AlarmManager.OnAlarmListener.class, String.class, Handler.class, WorkSource.class, AlarmManager.AlarmClockInfo.class})
        @HookMethod("setImpl")
        public static void setImplHook(Object thiz, int type, long triggerAtMillis, long windowMillis, long intervalMillis, int flags, PendingIntent operation, AlarmManager.OnAlarmListener listener, String listenerTag, Handler targetHandler, WorkSource workSource, AlarmManager.AlarmClockInfo alarmClock) throws Throwable {
            long intervalMillis2;
            long now;
            long triggerAtMillis2 = triggerAtMillis;
            Log.i(JobScheduling.TAG, "setImplHook; type: " + type + ", triggerAtMillis: " + triggerAtMillis2 + ", windowMillis: " + windowMillis + ", intervalMillis: " + intervalMillis);
            if (JobScheduling.sJobSchedulingMultiplier != 0.0f) {
                if (JobScheduling.sJobSchedulingMultiplier != 1.0f) {
                    intervalMillis2 = Math.round(((float) intervalMillis) * JobScheduling.sJobSchedulingMultiplier);
                    Log.i(JobScheduling.TAG, "setImplHook; new intervalMillis: " + intervalMillis2);
                    if (type == 3 || type == 2) {
                        now = SystemClock.elapsedRealtime();
                    } else {
                        now = System.currentTimeMillis();
                    }
                    long delay = triggerAtMillis2 - now;
                    if (delay > 0) {
                        long delay2 = ((float) delay) * JobScheduling.sJobSchedulingMultiplier;
                        Log.i(JobScheduling.TAG, "setImplHook; new delay: " + delay2);
                        triggerAtMillis2 = now + delay2;
                    }
                } else {
                    intervalMillis2 = intervalMillis;
                }
                Hooking.callInstanceOrigin(setImplBackup, thiz, new Object[]{Integer.valueOf(type), Long.valueOf(triggerAtMillis2), Long.valueOf(windowMillis), Long.valueOf(intervalMillis2), Integer.valueOf(flags), operation, listener, listenerTag, targetHandler, workSource, alarmClock});
                if (JobScheduling.sJobSchedulingMonitor) {
                    JobScheduling.showNotification(JobScheduling.sContext, false, getDelay(type, triggerAtMillis2), intervalMillis2);
                    return;
                }
                return;
            }
            Log.i(JobScheduling.TAG, "setImplHook; not setting alarm...");
            if (JobScheduling.sJobSchedulingMonitor) {
                JobScheduling.showNotification(JobScheduling.sContext, true, getDelay(type, triggerAtMillis), intervalMillis);
            }
        }

        private static long getDelay(int type, long triggerAtMillis) {
            long now;
            if (type == 3 || type == 2) {
                now = SystemClock.elapsedRealtime();
            } else {
                now = System.currentTimeMillis();
            }
            return triggerAtMillis - now;
        }
    }

    @HookReflectClass("android.app.JobSchedulerImpl")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @HookMethodBackup("schedule")
        @MethodParams({JobInfo.class})
        static Method scheduleBackup;

        @MethodParams({JobInfo.class})
        @HookMethod("schedule")
        public static void scheduleHook(Object thiz, JobInfo job) throws Throwable {
            Log.i(JobScheduling.TAG, "scheduleHook; job: " + job);
            if (JobScheduling.sJobSchedulingMultiplier != 0.0f) {
                if (JobScheduling.sJobSchedulingMultiplier != 1.0f) {
                    long minLatencyMillis = Math.round(((float) job.getMinLatencyMillis()) * JobScheduling.sJobSchedulingMultiplier);
                    Field minLatencyMillisField = job.getClass().getDeclaredField("minLatencyMillis");
                    minLatencyMillisField.setAccessible(true);
                    minLatencyMillisField.set(job, Long.valueOf(minLatencyMillis));
                    Log.i(JobScheduling.TAG, "scheduleHook; minLatencyMillis: " + minLatencyMillis);
                    long maxExecutionDelayMillis = (long) Math.round(((float) job.getMaxExecutionDelayMillis()) * JobScheduling.sJobSchedulingMultiplier);
                    Field maxExecutionDelayMillisField = job.getClass().getDeclaredField("maxExecutionDelayMillis");
                    maxExecutionDelayMillisField.setAccessible(true);
                    maxExecutionDelayMillisField.set(job, Long.valueOf(maxExecutionDelayMillis));
                    Log.i(JobScheduling.TAG, "scheduleHook; maxExecutionDelayMillis: " + maxExecutionDelayMillis);
                    long intervalMillis = (long) Math.round(((float) job.getIntervalMillis()) * JobScheduling.sJobSchedulingMultiplier);
                    Field intervalMillisField = job.getClass().getDeclaredField("intervalMillis");
                    intervalMillisField.setAccessible(true);
                    intervalMillisField.set(job, Long.valueOf(intervalMillis));
                    Log.i(JobScheduling.TAG, "scheduleHook; intervalMillis: " + intervalMillis);
                    long initialBackoffMillis = (long) Math.round(((float) job.getInitialBackoffMillis()) * JobScheduling.sJobSchedulingMultiplier);
                    Field initialBackoffMillisField = job.getClass().getDeclaredField("initialBackoffMillis");
                    initialBackoffMillisField.setAccessible(true);
                    initialBackoffMillisField.set(job, Long.valueOf(initialBackoffMillis));
                    Log.i(JobScheduling.TAG, "scheduleHook; initialBackoffMillis: " + initialBackoffMillis);
                    if (Build.VERSION.SDK_INT >= 24) {
                        long flexMillis = Math.round(((float) job.getFlexMillis()) * JobScheduling.sJobSchedulingMultiplier);
                        Field flexMillisField = job.getClass().getDeclaredField("flexMillis");
                        flexMillisField.setAccessible(true);
                        flexMillisField.set(job, Long.valueOf(flexMillis));
                        Log.i(JobScheduling.TAG, "scheduleHook; flexMillis: " + flexMillis);
                    }
                }
                Hooking.callInstanceOrigin(scheduleBackup, thiz, new Object[]{job});
                if (JobScheduling.sJobSchedulingMonitor) {
                    JobScheduling.showNotification(JobScheduling.sContext, false, job.getMaxExecutionDelayMillis(), job.getIntervalMillis());
                    return;
                }
                return;
            }
            Log.i(JobScheduling.TAG, "scheduleHook; not scheduling job...");
            if (JobScheduling.sJobSchedulingMonitor) {
                JobScheduling.showNotification(JobScheduling.sContext, true, job.getMaxExecutionDelayMillis(), job.getIntervalMillis());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showNotification(Context context, boolean blocked, long delayMillis, long intervalMillis) {
        String property;
        String text;
        Log.i(TAG, "showNotification; blocked: " + blocked + ", delayMillis: " + delayMillis + ", intervalMillis: " + intervalMillis);
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                String text2 = null;
                if (delayMillis > 0 || intervalMillis == 0) {
                    String property2 = sStringsProperties.getProperty("job_scheduling_delay");
                    double d = delayMillis;
                    Double.isNaN(d);
                    text2 = property2.replace("%d", Long.toString(Math.round(d / 1000.0d)));
                }
                if (intervalMillis > 0) {
                    if (text2 == null) {
                        text = "";
                    } else {
                        text = text2 + ", ";
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(text);
                    String property3 = sStringsProperties.getProperty("job_scheduling_interval");
                    double d2 = intervalMillis;
                    Double.isNaN(d2);
                    sb.append(property3.replace("%d", Long.toString(Math.round(d2 / 1000.0d))));
                    text2 = sb.toString();
                }
                Notification.Builder builder = new Notification.Builder(context);
                if (blocked) {
                    property = sStringsProperties.getProperty("job_scheduling_blocked_notification_title");
                } else {
                    property = sStringsProperties.getProperty("job_scheduling_notification_title");
                }
                Notification.Builder builder2 = builder.setContentTitle(property).setContentText(text2);
                if (Build.VERSION.SDK_INT >= 21) {
                    builder2.setVisibility(-1);
                }
                if (text2 != null && Build.VERSION.SDK_INT >= 16) {
                    builder2.setStyle(new Notification.BigTextStyle().bigText(text2));
                }
                Utils.setSmallNotificationIcon(builder2);
                Notification notification = builder2.getNotification();
                notification.sound = null;
                notification.defaults &= -2;
                notificationManager.notify(Log.getStackTraceString(new Exception()).hashCode() + NOTIFICATION_ID, notification);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
