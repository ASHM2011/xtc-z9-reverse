package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.ResumePauseActivityLifecycleListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ExpansionFilesCopyWhenStarting {
    private static final int NOTIFICATION_ID_ERROR = 986771417;
    private static final int NOTIFICATION_ID_PERMISSION = 986771416;
    private static final int NOTIFICATION_ID_QUIT_AND_DELETE = 986771418;
    private static boolean sDeleting;
    private static long sSize;
    private static Properties sStringsProperties;
    private static final String TAG = ExpansionFilesCopyWhenStarting.class.getSimpleName();
    private static final Handler sHandler = new Handler();
    private static final Set<Activity> sActivities = new HashSet();

    /* JADX WARN: Can't wrap try/catch for region: R(14:23|(1:25)(1:48)|26|(2:28|(1:30)(3:45|46|40))(1:47)|31|32|33|34|35|36|37|38|39|40) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01a2, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01a3, code lost:
        com.applisto.appcloner.classes.secondary.util.Log.w(com.applisto.appcloner.classes.secondary.ExpansionFilesCopyWhenStarting.TAG, r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void install(final Context context, String originalPackageName, boolean preserveExpansionFiles, Properties stringsProperties) {
        String name;
        String packageName;
        String str = originalPackageName;
        sStringsProperties = stringsProperties;
        hidePermissionNotification(context);
        hideErrorNotification(context);
        try {
            String packageName2 = context.getPackageName();
            Log.i(TAG, "install; originalPackageName: " + str + ", packageName: " + packageName2);
            File originalObbDirectory = getPackageObbDirectory(originalPackageName);
            Log.i(TAG, "install; originalObbDirectory: " + originalObbDirectory);
            if (!originalObbDirectory.exists()) {
                showErrorNotification(context, sStringsProperties.getProperty("expansion_files_copy_error_message"));
                return;
            }
            int originalVersionCode = Utils.getApplicationVersionCode(context, originalPackageName);
            int versionCode = Utils.getVersionCode(context);
            Log.i(TAG, "install; originalVersionCode: " + originalVersionCode + ", versionCode: " + versionCode);
            if (originalVersionCode != versionCode) {
                showErrorNotification(context, sStringsProperties.getProperty("expansion_files_version_error_message"));
            } else if (Build.VERSION.SDK_INT >= 23 && context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                Intent i = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + context.getPackageName()));
                i.addCategory("android.intent.category.DEFAULT");
                i.addFlags(268435456);
                i.addFlags(1073741824);
                i.addFlags(8388608);
                context.startActivity(i);
                showPermissionNotification(context, i);
                Utils.killAppProcesses(context);
            } else {
                File obbDirectory = getPackageObbDirectory(packageName2);
                Log.i(TAG, "install; obbDirectory: " + obbDirectory);
                if (obbDirectory.mkdirs()) {
                    Log.i(TAG, "install; OBB directory created");
                } else {
                    Log.i(TAG, "install; OBB directory not created");
                }
                File[] files = originalObbDirectory.listFiles();
                if (files == null || files.length <= 0) {
                    showErrorNotification(context, sStringsProperties.getProperty("expansion_files_copy_error_message"));
                } else {
                    Set<File> outFiles = new HashSet<>();
                    int length = files.length;
                    int i2 = 0;
                    while (i2 < length) {
                        File inFile = files[i2];
                        String name2 = inFile.getName();
                        if (preserveExpansionFiles) {
                            name = name2;
                        } else {
                            name = name2.replace(str, packageName2);
                        }
                        File outFile = new File(obbDirectory, name);
                        Log.i(TAG, "install; inFile: " + inFile + ", outFile: " + outFile);
                        outFiles.add(outFile);
                        long length2 = inFile.length();
                        sSize = sSize + length2;
                        if (!outFile.exists()) {
                            packageName = packageName2;
                        } else if (outFile.length() != length2) {
                            packageName = packageName2;
                        } else {
                            String str2 = TAG;
                            StringBuilder sb = new StringBuilder();
                            packageName = packageName2;
                            sb.append("install; file already exists; outFile: ");
                            sb.append(outFile);
                            Log.i(str2, sb.toString());
                            i2++;
                            str = originalPackageName;
                            packageName2 = packageName;
                        }
                        FileInputStream in = new FileInputStream(inFile);
                        FileOutputStream out = new FileOutputStream(outFile);
                        Utils.copy(in, out);
                        out.close();
                        in.close();
                        i2++;
                        str = originalPackageName;
                        packageName2 = packageName;
                    }
                    File[] files2 = obbDirectory.listFiles();
                    if (files2 != null) {
                        for (File file : files2) {
                            if (!outFiles.contains(file) && !delete(file)) {
                                Log.w(TAG, "install; failed to delete file: " + file);
                                file.deleteOnExit();
                            }
                        }
                    }
                    new ResumePauseActivityLifecycleListener() { // from class: com.applisto.appcloner.classes.secondary.ExpansionFilesCopyWhenStarting.1
                        @Override // com.applisto.appcloner.classes.secondary.util.activity.ResumePauseActivityLifecycleListener
                        protected void onResumed(Activity activity) {
                            ExpansionFilesCopyWhenStarting.showQuitAndDeleteNotification(context);
                        }

                        @Override // com.applisto.appcloner.classes.secondary.util.activity.ResumePauseActivityLifecycleListener
                        protected void onPaused(Context context2) {
                        }

                        /* JADX INFO: Access modifiers changed from: protected */
                        @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
                        public void onActivityCreated(Activity activity) {
                            ExpansionFilesCopyWhenStarting.sActivities.add(activity);
                        }

                        /* JADX INFO: Access modifiers changed from: protected */
                        @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
                        public void onActivityDestroyed(Activity activity) {
                            ExpansionFilesCopyWhenStarting.sActivities.remove(activity);
                        }
                    }.init();
                    showQuitAndDeleteNotification(context);
                }
            }
        } catch (Exception e) {
            Log.w(TAG, e);
            showErrorNotification(context, sStringsProperties.getProperty("expansion_files_copy_error_message"));
        }
    }

    private static File getObbDirectory() {
        return new File(Environment.getExternalStorageDirectory(), "/Android/obb/");
    }

    private static File getPackageObbDirectory(String packageName) {
        return new File(getObbDirectory(), packageName);
    }

    private static void showPermissionNotification(Context context, Intent intent) {
        Log.i(TAG, "showPermissionNotification; ");
        final NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, intent, 0);
            final Notification.Builder builder = new Notification.Builder(context).setContentTitle(sStringsProperties.getProperty("obb_title")).setContentText("Please grant the Storage permission in Permissions.").setContentIntent(pendingIntent).setWhen(0L);
            Utils.setSmallNotificationIcon(builder, true);
            sHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$ExpansionFilesCopyWhenStarting$b6VBlKPHh7bbt8BVKTm-I2Jj_Io
                @Override // java.lang.Runnable
                public final void run() {
                    notificationManager.notify(ExpansionFilesCopyWhenStarting.NOTIFICATION_ID_PERMISSION, builder.getNotification());
                }
            }, 250L);
        }
    }

    private static void hidePermissionNotification(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.cancel(NOTIFICATION_ID_PERMISSION);
        }
    }

    private static void showErrorNotification(Context context, String message) {
        Log.i(TAG, "showErrorNotification; ");
        final NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            final Notification.Builder builder = new Notification.Builder(context).setContentTitle(sStringsProperties.getProperty("obb_title")).setContentText(message).setWhen(0L);
            Utils.setSmallNotificationIcon(builder, true);
            sHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$ExpansionFilesCopyWhenStarting$W9980P9jOU29gyloYtY9hz5i8_c
                @Override // java.lang.Runnable
                public final void run() {
                    notificationManager.notify(ExpansionFilesCopyWhenStarting.NOTIFICATION_ID_ERROR, builder.getNotification());
                }
            }, 250L);
        }
    }

    private static void hideErrorNotification(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.cancel(NOTIFICATION_ID_ERROR);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showQuitAndDeleteNotification(Context context) {
        String str = TAG;
        Log.i(str, "showQuitAndDeleteNotification; sDeleting: " + sDeleting);
        final NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            PendingIntent pendingIntent = Utils.getSecondaryStaticMethodPendingIntent(context, ExpansionFilesCopyWhenStarting.class.getSimpleName(), "onQuitDelete");
            final Notification.Builder builder = new Notification.Builder(context).setContentTitle(sStringsProperties.getProperty("obb_title")).setContentText(sStringsProperties.getProperty("expansion_files_quit_delete_message").replace("%s", Utils.getSizeString(sSize))).setContentIntent(pendingIntent).setWhen(0L);
            Utils.setSmallNotificationIcon(builder, true);
            sHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$ExpansionFilesCopyWhenStarting$hODY9VQrWOkuVAQqHmvNAdpF6Ck
                @Override // java.lang.Runnable
                public final void run() {
                    ExpansionFilesCopyWhenStarting.lambda$showQuitAndDeleteNotification$2(notificationManager, builder);
                }
            }, 250L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$showQuitAndDeleteNotification$2(NotificationManager notificationManager, Notification.Builder builder) {
        String str = TAG;
        Log.i(str, "showQuitAndDeleteNotification; sDeleting: " + sDeleting);
        if (!sDeleting) {
            notificationManager.notify(NOTIFICATION_ID_QUIT_AND_DELETE, builder.getNotification());
        }
    }

    private static void hideQuitAndDeleteNotification(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.cancel(NOTIFICATION_ID_QUIT_AND_DELETE);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.applisto.appcloner.classes.secondary.ExpansionFilesCopyWhenStarting$2] */
    public static void onQuitDelete(final Context context, Intent intent) {
        sDeleting = true;
        hideQuitAndDeleteNotification(context);
        for (Activity activity : sActivities) {
            try {
                activity.finish();
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
        File obbDirectory = getPackageObbDirectory(context.getPackageName());
        String str = TAG;
        Log.i(str, "onQuitDelete; obbDirectory: " + obbDirectory);
        if (delete(obbDirectory)) {
            Toast.makeText(context, sStringsProperties.getProperty("expansion_files_deleted_message"), 1).show();
        } else {
            Toast.makeText(context, sStringsProperties.getProperty("expansion_files_deleted_error_message"), 1).show();
        }
        new Thread() { // from class: com.applisto.appcloner.classes.secondary.ExpansionFilesCopyWhenStarting.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(3000L);
                } catch (InterruptedException e2) {
                }
                Utils.killAppProcesses(context);
            }
        }.start();
    }

    private static boolean delete(File file) {
        String[] children;
        Log.i(TAG, "delete; file: " + file);
        if (file.isDirectory() && (children = file.list()) != null) {
            for (String child : children) {
                boolean success = delete(new File(file, child));
                if (!success) {
                    return false;
                }
            }
        }
        return file.delete();
    }
}
