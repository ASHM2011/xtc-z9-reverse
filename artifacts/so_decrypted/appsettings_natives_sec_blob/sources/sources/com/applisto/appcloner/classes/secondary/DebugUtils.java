package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Debug;
import android.os.Environment;
import android.text.TextUtils;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DebugUtils extends StartStopActivityLifecycleListener {
    private static final String ACTION_ANR = "com.applisto.appcloner.action.ANR";
    private static final String ACTION_START_PROFILING = "com.applisto.appcloner.action.START_PROFILING";
    private static final String ACTION_STOP_PROFILING = "com.applisto.appcloner.action.STOP_PROFILING";
    private static final String ACTION_TAKE_HEAP_DUMP = "com.applisto.appcloner.action.TAKE_HEAP_DUMP";
    private static final String ACTION_TAKE_THREAD_DUMP = "com.applisto.appcloner.action.TAKE_THREAD_DUMP";
    private static final int NOTIFICATION_ID = 986711456;
    private static final String TAG = DebugUtils.class.getSimpleName();
    private static boolean sAutoStartProfiling;
    private static boolean sProfiling;

    public void install(Context context, boolean autoStartProfiling) {
        String str = TAG;
        Log.i(str, "install; autoStartProfiling: " + autoStartProfiling);
        sAutoStartProfiling = autoStartProfiling;
        try {
            init();
            context.registerReceiver(new StartProfilingReceiver(), new IntentFilter(ACTION_START_PROFILING));
            context.registerReceiver(new StopProfilingReceiver(), new IntentFilter(ACTION_STOP_PROFILING));
            context.registerReceiver(new AnrReceiver(), new IntentFilter(ACTION_ANR));
            context.registerReceiver(new TakeHeapDumpReceiver(), new IntentFilter(ACTION_TAKE_HEAP_DUMP));
            context.registerReceiver(new TakeThreadDumpReceiver(), new IntentFilter(ACTION_TAKE_THREAD_DUMP));
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener
    protected void onStarted(Activity activity) {
        Log.i(TAG, "onStarted; ");
        showNotification(activity);
        if (sAutoStartProfiling) {
            sAutoStartProfiling = false;
            onStartProfiling(activity);
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener
    protected void onStopped(Context context) {
        Log.i(TAG, "onStopped; ");
        if (!sProfiling) {
            hideNotification(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onStartProfiling(Context context) {
        Log.i(TAG, "onStartProfiling; ");
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                if (context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    Intent i = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + context.getPackageName()));
                    i.addCategory("android.intent.category.DEFAULT");
                    i.addFlags(268435456);
                    i.addFlags(1073741824);
                    i.addFlags(8388608);
                    context.startActivity(i);
                    Toast.makeText(context, "Please grant the Storage permission in Permissions.", 1).show();
                    return;
                }
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        String str = TAG;
        Log.i(str, "onReceive; externalStorageDirectory: " + externalStorageDirectory);
        File file = new File(externalStorageDirectory, context.getPackageName() + ".trace");
        String str2 = TAG;
        Log.i(str2, "onReceive; file: " + file);
        try {
            Debug.startMethodTracing(file.getPath());
            sProfiling = true;
            Toast.makeText(context, "Profiling started.", 1).show();
            showNotification(context);
        } catch (Exception e2) {
            Log.w(TAG, e2);
            String message = e2.getMessage();
            if (TextUtils.isEmpty(message)) {
                message = e2.toString();
            }
            Toast.makeText(context, "Failed to start profiling. [" + message + "]", 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onStopProfiling(Context context) {
        Log.i(TAG, "onStopProfiling; ");
        Debug.stopMethodTracing();
        sProfiling = false;
        Toast.makeText(context, "Profiling stopped.", 1).show();
        showNotification(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showNotification(Context context) {
        Log.i(TAG, "showNotification; ");
        hideNotification(context);
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                Intent startProfilingIntent = new Intent(ACTION_START_PROFILING);
                startProfilingIntent.setPackage(context.getPackageName());
                PendingIntent startProfilingPendingIntent = PendingIntent.getBroadcast(context, 0, startProfilingIntent, 0);
                Intent stopProfilingIntent = new Intent(ACTION_STOP_PROFILING);
                stopProfilingIntent.setPackage(context.getPackageName());
                PendingIntent stopProfilingPendingIntent = PendingIntent.getBroadcast(context, 0, stopProfilingIntent, 0);
                Intent anrIntent = new Intent(ACTION_ANR);
                anrIntent.setPackage(context.getPackageName());
                PendingIntent anrPendingIntent = PendingIntent.getBroadcast(context, 0, anrIntent, 0);
                Intent takeHeapDumpIntent = new Intent(ACTION_TAKE_HEAP_DUMP);
                takeHeapDumpIntent.setPackage(context.getPackageName());
                PendingIntent takeHeapDumpPendingIntent = PendingIntent.getBroadcast(context, 0, takeHeapDumpIntent, 0);
                Intent takeThreadDumpIntent = new Intent(ACTION_TAKE_THREAD_DUMP);
                takeThreadDumpIntent.setPackage(context.getPackageName());
                PendingIntent takeThreadDumpPendingIntent = PendingIntent.getBroadcast(context, 0, takeThreadDumpIntent, 0);
                Notification.Builder builder = new Notification.Builder(context).setWhen(0L);
                if (sProfiling) {
                    builder.setContentTitle("Profiling " + Utils.getAppName(context)).setContentText("Touch to stop profiling.").setContentIntent(stopProfilingPendingIntent);
                } else {
                    builder.setContentTitle(Utils.getAppName(context)).setContentText("Touch to start profiling.").setContentIntent(startProfilingPendingIntent);
                }
                if (Build.VERSION.SDK_INT >= 16) {
                    builder.addAction(0, "ANR", anrPendingIntent);
                    builder.addAction(0, "Take heap dump", takeHeapDumpPendingIntent);
                    builder.addAction(0, "Take thread dump", takeThreadDumpPendingIntent);
                }
                Utils.setSmallNotificationIcon(builder);
                notificationManager.notify(NOTIFICATION_ID, builder.getNotification());
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private static void hideNotification(Context context) {
        Log.i(TAG, "hideNotification; ");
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
    public static class StartProfilingReceiver extends BroadcastReceiver {
        private static final String TAG = StartProfilingReceiver.class.getSimpleName();

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String str = TAG;
            Log.i(str, "onReceive; start; intent: " + intent);
            DebugUtils.onStartProfiling(context);
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class StopProfilingReceiver extends BroadcastReceiver {
        private static final String TAG = StopProfilingReceiver.class.getSimpleName();

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String str = TAG;
            Log.i(str, "onReceive; stop; intent: " + intent);
            DebugUtils.onStopProfiling(context);
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class AnrReceiver extends BroadcastReceiver {
        private static final String TAG = AnrReceiver.class.getSimpleName();

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String str = TAG;
            Log.i(str, "onReceive; intent: " + intent);
            while (true) {
                try {
                    Log.i(TAG, "onReceive; sleeping on main thread...");
                    Thread.sleep(1000L);
                } catch (InterruptedException e) {
                }
            }
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class TakeHeapDumpReceiver extends BroadcastReceiver {
        private static final String TAG = TakeHeapDumpReceiver.class.getSimpleName();

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String str = TAG;
            Log.i(str, "onReceive; intent: " + intent);
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            String str2 = TAG;
            Log.i(str2, "onReceive; externalStorageDirectory: " + externalStorageDirectory);
            File file = new File(externalStorageDirectory, context.getPackageName() + ".hprof");
            String str3 = TAG;
            Log.i(str3, "onReceive; file: " + file);
            try {
                Debug.dumpHprofData(file.getPath());
                Toast.makeText(context, "Heap dump taken.", 1).show();
            } catch (Exception e) {
                Log.w(TAG, e);
                String message = e.getMessage();
                if (TextUtils.isEmpty(message)) {
                    message = e.toString();
                }
                Toast.makeText(context, "Failed to take heap dump. [" + message + "]", 1).show();
            }
            DebugUtils.showNotification(context);
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class TakeThreadDumpReceiver extends BroadcastReceiver {
        private static final String TAG = TakeThreadDumpReceiver.class.getSimpleName();

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String str = TAG;
            Log.i(str, "onReceive; intent: " + intent);
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            String str2 = TAG;
            Log.i(str2, "onReceive; externalStorageDirectory: " + externalStorageDirectory);
            File file = new File(externalStorageDirectory, context.getPackageName() + ".txt");
            String str3 = TAG;
            Log.i(str3, "onReceive; file: " + file);
            try {
                DebugUtils.writeThreadDump(file);
                Toast.makeText(context, "Thread dump taken.", 1).show();
            } catch (Exception e) {
                Log.w(TAG, e);
                String message = e.getMessage();
                if (TextUtils.isEmpty(message)) {
                    message = e.toString();
                }
                Toast.makeText(context, "Failed to take thread dump. [" + message + "]", 1).show();
            }
            DebugUtils.showNotification(context);
        }
    }

    private static String getThreadDump() {
        StringBuilder b = new StringBuilder();
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        b.append("Full thread dump (");
        b.append(allStackTraces.size());
        b.append(" threads):\n");
        for (Thread thread : allStackTraces.keySet()) {
            b.append("\"");
            b.append(thread.getName());
            b.append("\"\n");
            b.append("   java.lang.Thread.State: ");
            b.append(thread.getState());
            b.append("\n");
            StackTraceElement[] stackTraceElements = allStackTraces.get(thread);
            if (stackTraceElements != null) {
                for (StackTraceElement stackTraceElement : stackTraceElements) {
                    b.append("        at ");
                    b.append(stackTraceElement);
                    b.append("\n");
                }
            }
            b.append("\n");
        }
        return b.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void writeThreadDump(File file) throws IOException {
        FileWriter writer = new FileWriter(file);
        writer.write(getThreadDump());
        writer.close();
    }
}
