package com.applisto.appcloner.classes.secondary.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.Application;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.TextView;
import com.applisto.appcloner.classes.secondary.DeleteFilesDirectoriesOnExit;
import com.applisto.appcloner.classes.secondary.TaskerIntent;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class Utils {
    private static Boolean sDevDevice;
    private static SharedPreferences sPreferences;
    private static long sRequestDrawOverlayPermissionTimestamp;
    private static final String TAG = Utils.class.getSimpleName();
    private static List<Runnable> sShutdownHooks = new ArrayList();
    private static final char[] HEX_ARRAY = "0123456789ABCDEF".toCharArray();

    public static void addShutdownHook(Runnable runnable) {
        sShutdownHooks.add(runnable);
    }

    public static Application getApplication() {
        Class<?> activityThreadClass;
        Method[] methods;
        Method[] methods2;
        try {
            activityThreadClass = Class.forName("android.app.ActivityThread");
        } catch (Exception e) {
            Log.w(TAG, e);
        }
        if (Build.VERSION.SDK_INT >= 9) {
            Method m1 = activityThreadClass.getMethod("currentApplication", new Class[0]);
            return (Application) m1.invoke(null, new Object[0]);
        }
        for (Method method : activityThreadClass.getMethods()) {
            if ("currentActivityThread".equals(method.getName())) {
                Object currentActivityThread = method.invoke(null, new Object[0]);
                for (Method m2 : activityThreadClass.getMethods()) {
                    if ("getApplication".equals(m2.getName())) {
                        return (Application) m2.invoke(currentActivityThread, new Object[0]);
                    }
                }
                continue;
            }
        }
        return null;
    }

    public static Activity getRunningActivity() {
        try {
            Class<?> activityThreadClass = Class.forName("android.app.ActivityThread");
            Object activityThread = activityThreadClass.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            Field activitiesField = activityThreadClass.getDeclaredField("mActivities");
            activitiesField.setAccessible(true);
            Map activities = (Map) activitiesField.get(activityThread);
            for (Object activityRecord : activities.values()) {
                Class activityRecordClass = activityRecord.getClass();
                Field pausedField = activityRecordClass.getDeclaredField("paused");
                pausedField.setAccessible(true);
                if (!pausedField.getBoolean(activityRecord)) {
                    Field activityField = activityRecordClass.getDeclaredField("activity");
                    activityField.setAccessible(true);
                    return (Activity) activityField.get(activityRecord);
                }
            }
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
        return null;
    }

    public static String getAppName(Context context) {
        String name = "app";
        try {
            name = context.getApplicationInfo().packageName;
        } catch (Exception e) {
            Log.w(TAG, e);
        }
        try {
            CharSequence label = context.getApplicationInfo().loadLabel(context.getPackageManager());
            if (!TextUtils.isEmpty(label)) {
                String name2 = label.toString();
                return name2;
            }
            return name;
        } catch (Exception e2) {
            Log.w(TAG, e2);
            return name;
        }
    }

    public static int getAppIcon(Context context) {
        try {
            return context.getApplicationInfo().icon;
        } catch (Exception e) {
            Log.w(TAG, e);
            return 0;
        }
    }

    public static AlertDialog.Builder getDialogBuilder(Context context) {
        Context context2;
        if (!(context instanceof Activity)) {
            Activity runningActivity = getRunningActivity();
            String str = TAG;
            Log.i(str, "getDialogBuilder; runningActivity: " + runningActivity);
            if (runningActivity != null) {
                context = runningActivity;
            } else {
                context = context.getApplicationContext();
            }
        }
        String str2 = TAG;
        Log.i(str2, "getDialogBuilder; context: " + context);
        final boolean isActivity = getActivityContext(context) instanceof Activity;
        if (Build.VERSION.SDK_INT >= 21) {
            context2 = new ContextThemeWrapper(context, 16974123);
        } else {
            context2 = new ContextThemeWrapper(context, 16974120);
        }
        return new AlertDialog.Builder(context2) { // from class: com.applisto.appcloner.classes.secondary.util.Utils.1
            @Override // android.app.AlertDialog.Builder
            public AlertDialog create() {
                AlertDialog dialog = super.create();
                if (!isActivity) {
                    Log.i(Utils.TAG, "create; setting TYPE_SYSTEM_ALERT");
                    dialog.getWindow().setType(2003);
                } else {
                    Log.i(Utils.TAG, "create; not setting TYPE_SYSTEM_ALERT");
                }
                return dialog;
            }
        };
    }

    public static int getTargetSdkVersion(Context context) {
        return getTargetSdkVersion(context, context.getPackageName());
    }

    public static int getTargetSdkVersion(Context context, String packageName) {
        try {
            ApplicationInfo ai = context.getPackageManager().getApplicationInfo(packageName, 0);
            return ai.targetSdkVersion;
        } catch (Exception e) {
            Log.w(TAG, e);
            return -1;
        }
    }

    public static String getApplicationVersionName(Context context, String packageName) {
        try {
            PackageInfo pi = context.getPackageManager().getPackageInfo(packageName, 0);
            return pi.versionName;
        } catch (Exception e) {
            return null;
        }
    }

    public static int getVersionCode(Context context) {
        try {
            PackageInfo pi = context.getPackageManager().getPackageInfo(context.getPackageName(), 128);
            Bundle metaData = pi.applicationInfo.metaData;
            if (metaData != null) {
                return metaData.getInt("com.applisto.appcloner.versionCode", -1);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
        return -1;
    }

    public static int getApplicationVersionCode(Context context, String packageName) {
        try {
            PackageInfo pi = context.getPackageManager().getPackageInfo(packageName, 0);
            return pi.versionCode;
        } catch (Exception e) {
            return -1;
        }
    }

    public static Context getActivityContext(Context context) {
        if (!(context instanceof Activity) && (context instanceof ContextThemeWrapper)) {
            return getActivityContext(((ContextThemeWrapper) context).getBaseContext());
        }
        return context;
    }

    public static int dp2px(Context context, float dp) {
        return dp2px(context.getResources().getDisplayMetrics(), dp);
    }

    public static int dp2px(DisplayMetrics displayMetrics, float dp) {
        return (int) ((displayMetrics.densityDpi / 160.0f) * dp);
    }

    public static Point getRealScreenSize(Activity activity) {
        return getRealScreenSize(activity.getWindowManager().getDefaultDisplay());
    }

    public static Point getRealScreenSize(Display d) {
        DisplayMetrics metrics = new DisplayMetrics();
        d.getMetrics(metrics);
        int widthPixels = metrics.widthPixels;
        int heightPixels = metrics.heightPixels;
        if (Build.VERSION.SDK_INT >= 14 && Build.VERSION.SDK_INT < 17) {
            try {
                widthPixels = ((Integer) Display.class.getMethod("getRawWidth", new Class[0]).invoke(d, new Object[0])).intValue();
                heightPixels = ((Integer) Display.class.getMethod("getRawHeight", new Class[0]).invoke(d, new Object[0])).intValue();
            } catch (Exception e) {
            }
        }
        if (Build.VERSION.SDK_INT >= 17) {
            try {
                Point realSize = new Point();
                Display.class.getMethod("getRealSize", Point.class).invoke(d, realSize);
                widthPixels = realSize.x;
                heightPixels = realSize.y;
            } catch (Exception e2) {
            }
        }
        return new Point(widthPixels, heightPixels);
    }

    public static int getStatusBarHeight(Context context) {
        Resources resources = context.getResources();
        int resourceId = resources.getIdentifier("status_bar_height", "dimen", "android");
        if (resourceId <= 0) {
            return 0;
        }
        int result = resources.getDimensionPixelSize(resourceId);
        return result;
    }

    public static boolean maybeRequestDrawOverlayPermission(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                if (!Settings.canDrawOverlays(context)) {
                    if (System.currentTimeMillis() - sRequestDrawOverlayPermissionTimestamp > 3000) {
                        Log.i(TAG, "maybeRequestDrawOverlayPermission; requesting permission to draw overlays");
                        sRequestDrawOverlayPermissionTimestamp = System.currentTimeMillis();
                        Intent i = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName()));
                        i.addFlags(268435456);
                        try {
                            getApplication().getBaseContext().startActivity(i);
                        } catch (Exception e) {
                            context.startActivity(i);
                        }
                        return true;
                    }
                    Log.i(TAG, "maybeRequestDrawOverlayPermission; requested a short while ago...");
                    return true;
                }
                return false;
            } catch (Exception e2) {
                Log.w(TAG, e2);
                return false;
            }
        }
        return false;
    }

    public static Bitmap drawableToBitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Bitmap bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmap;
    }

    public static void clearAppDataAndExit(Context context) {
        ActivityManager activityManager;
        Log.i(TAG, "clearAppDataAndExit; ");
        long ts = System.currentTimeMillis();
        deleteAppFiles(context);
        String str = TAG;
        Log.i(str, "clearAppDataAndExit; took: " + (System.currentTimeMillis() - ts) + " millis");
        DeleteFilesDirectoriesOnExit.deleteFiles(context);
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancelAll();
            }
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
        try {
            if (Build.VERSION.SDK_INT >= 19 && (activityManager = (ActivityManager) context.getSystemService("activity")) != null) {
                runShutdownHooks();
                if (!activityManager.clearApplicationUserData()) {
                    Log.w(TAG, "clearAppDataAndExit; failed to clear user data via ActivityManager");
                }
            }
        } catch (Throwable t2) {
            Log.w(TAG, t2);
        }
        killAppProcesses(context);
    }

    public static synchronized void deleteAppFiles(Context context) {
        synchronized (Utils.class) {
            Log.i(TAG, "deleteAppFiles; ");
            clearCache(context);
            File filesDir = context.getFilesDir();
            if (filesDir != null) {
                File sharedPrefsDir = new File(filesDir.getParent() + File.separator + "shared_prefs");
                if (deleteDirectory(filesDir) && deleteDirectory(sharedPrefsDir)) {
                    Log.i(TAG, "deleteAppFiles; all internal app files deleted.");
                } else {
                    Log.w(TAG, "deleteAppFiles; not all internal app files deleted.");
                }
            }
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir != null) {
                if (deleteDirectory(externalFilesDir)) {
                    Log.i(TAG, "deleteAppFiles; all external app files deleted.");
                } else {
                    Log.w(TAG, "deleteAppFiles; not all external app files deleted.");
                }
            }
        }
    }

    public static synchronized void clearCache(Context context) {
        File[] externalCacheDirs;
        synchronized (Utils.class) {
            Log.i(TAG, "clearCache; ");
            new WebView(context).clearCache(true);
            context.deleteDatabase("webview.db");
            context.deleteDatabase("webviewCache.db");
            File cacheDir = context.getCacheDir();
            Log.i(TAG, "clearCache; cacheDir: " + cacheDir);
            if (deleteDirectory(cacheDir)) {
                Log.i(TAG, "clearCache; all internal cache files deleted.");
            } else {
                Log.w(TAG, "clearCache; not all internal cache files deleted.");
            }
            if (Build.VERSION.SDK_INT >= 19 && (externalCacheDirs = context.getExternalCacheDirs()) != null) {
                for (File externalCacheDir : externalCacheDirs) {
                    if (deleteDirectory(externalCacheDir)) {
                        Log.i(TAG, "clearCache; all external cache files deleted.");
                    } else {
                        Log.w(TAG, "clearCache; not all external cache files deleted.");
                    }
                }
            }
        }
    }

    public static boolean deleteDirectory(File directory) {
        File[] files;
        File[] files2;
        boolean res = true;
        if (!directory.getPath().contains("/cache/oat/")) {
            if (directory.exists() && directory.isDirectory() && (files2 = directory.listFiles()) != null) {
                boolean res2 = true;
                for (File file : files2) {
                    if (file.isDirectory()) {
                        if (!deleteDirectory(file)) {
                            res2 = false;
                        }
                    } else if (!deleteFile(file)) {
                        res2 = false;
                    }
                }
                res = res2;
            }
            if (!directory.delete() && (files = directory.listFiles()) != null && files.length > 0) {
                for (File file2 : files) {
                    file2.deleteOnExit();
                }
                return false;
            }
            return res;
        }
        Log.w(TAG, "deleteDirectory; excluded directory: " + directory);
        return true;
    }

    public static boolean deleteFile(File file) {
        try {
            RandomAccessFile raf = new RandomAccessFile(file, "rws");
            byte[] buffer = new byte[102400];
            for (int length = (int) file.length(); length > 0; length -= buffer.length) {
                int size = Math.min(buffer.length, length);
                raf.write(buffer, 0, size);
            }
            raf.close();
        } catch (Exception e) {
            Log.w(TAG, e);
        }
        int length2 = file.getName().length();
        StringBuilder b = new StringBuilder();
        for (int n = 0; n < length2; n++) {
            b.append('A');
        }
        File renamedFile = new File(file.getParent(), b.toString());
        if (file.renameTo(renamedFile)) {
            return renamedFile.delete();
        }
        return file.delete();
    }

    public static void copy(InputStream from, OutputStream to) throws IOException {
        byte[] buf = new byte[4096];
        while (true) {
            int r = from.read(buf);
            if (r != -1) {
                to.write(buf, 0, r);
            } else {
                return;
            }
        }
    }

    public static void sendTaskerBroadcast(Context context, String taskName) {
        String str = TAG;
        Log.i(str, "sendTaskerBroadcast; taskName: " + taskName);
        if (!TextUtils.isEmpty(taskName)) {
            Context context2 = context.getApplicationContext();
            TaskerIntent intent = new TaskerIntent(taskName);
            intent.addLocalVariable("%name", getAppName(context2));
            intent.addLocalVariable("%package", context2.getPackageName());
            context2.sendBroadcast(intent);
        }
    }

    public static AlertDialog showDialog(Context context, CharSequence title, CharSequence message) {
        try {
            Class<?> clazz = Class.forName("com.applisto.appcloner.classes.Utils");
            Method m = clazz.getMethod("showDialog", Context.class, CharSequence.class, CharSequence.class);
            return (AlertDialog) m.invoke(null, context, title, message);
        } catch (Exception e) {
            Log.w(TAG, e);
            return null;
        }
    }

    public static Intent getLaunchIntent(Context context, String packageName) {
        try {
            Class<?> clazz = Class.forName("com.applisto.appcloner.classes.Utils");
            Method m = clazz.getMethod("getLaunchIntent", Context.class, String.class);
            return (Intent) m.invoke(null, context, packageName);
        } catch (Exception e) {
            Log.w(TAG, e);
            return null;
        }
    }

    public static String getBuildSerial() {
        String buildSerial = Build.SERIAL;
        if ("unknown".equals(buildSerial)) {
            try {
                return Settings.Secure.getString(getApplication().getContentResolver(), "android_id");
            } catch (Exception e) {
                return buildSerial;
            }
        }
        return buildSerial;
    }

    public static synchronized boolean isDevDevice() {
        boolean booleanValue;
        synchronized (Utils.class) {
            if (sDevDevice == null) {
                try {
                    Class<?> clazz = Class.forName("com.applisto.appcloner.classes.Utils");
                    Method method = clazz.getMethod("isDevDevice", new Class[0]);
                    sDevDevice = Boolean.valueOf(((Boolean) method.invoke(null, new Object[0])).booleanValue());
                } catch (Exception e) {
                    sDevDevice = true;
                }
            }
            booleanValue = sDevDevice.booleanValue();
        }
        return booleanValue;
    }

    public static boolean isEmulator() {
        return Build.FINGERPRINT.startsWith("generic") || Build.FINGERPRINT.startsWith("unknown") || Build.MODEL.contains("google_sdk") || Build.MODEL.contains("Emulator") || Build.MODEL.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion") || (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) || "google_sdk".equals(Build.PRODUCT);
    }

    public static boolean isAndroidTv(Context context) {
        try {
            UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
            if (uiModeManager != null) {
                return uiModeManager.getCurrentModeType() == 4;
            }
            return false;
        } catch (Exception e) {
            android.util.Log.w(TAG, e);
            return false;
        }
    }

    public static boolean isAndroidWear(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
    }

    public static void setSmallNotificationIcon(Notification.Builder b) {
        setSmallNotificationIcon(b, false);
    }

    public static void setSmallNotificationIcon(Notification.Builder b, boolean highImportance) {
        try {
            Class<?> clazz = Class.forName("com.applisto.appcloner.classes.Utils");
            Method m = clazz.getMethod("setSmallNotificationIcon", Notification.Builder.class, Boolean.TYPE);
            m.invoke(null, b, Boolean.valueOf(highImportance));
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException)) {
                Log.w(TAG, e);
            }
            b.setSmallIcon(17301569);
        }
    }

    public static void killAppProcesses(Context context) {
        List<ActivityManager.RunningAppProcessInfo> processInfos;
        Log.i(TAG, "killAppProcesses; ");
        runShutdownHooks();
        int myPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null && (processInfos = activityManager.getRunningAppProcesses()) != null) {
            String packageName = context.getPackageName();
            for (ActivityManager.RunningAppProcessInfo processInfo : processInfos) {
                if (processInfo.pid != myPid && processInfo.pkgList != null) {
                    List<String> packageNames = Arrays.asList(processInfo.pkgList);
                    if (packageNames.contains(packageName)) {
                        String str = TAG;
                        Log.i(str, "killAppProcesses; killing process: " + processInfo.pid);
                        Process.killProcess(processInfo.pid);
                    }
                }
            }
        }
        String str2 = TAG;
        Log.i(str2, "killAppProcesses; killing my process: " + myPid);
        Process.killProcess(myPid);
    }

    private static void runShutdownHooks() {
        Log.i(TAG, "runShutdownHooks; ");
        Iterator<Runnable> it = sShutdownHooks.iterator();
        while (it.hasNext()) {
            Runnable shutdownHook = it.next();
            try {
                shutdownHook.run();
                it.remove();
            } catch (Throwable t) {
                Log.w(TAG, t);
            }
        }
    }

    public static PendingIntent getSecondaryStaticMethodPendingIntent(Context context, String className, String methodName) {
        Intent i = new Intent("com.applisto.appcloner.INVOKE_SECONDARY_STATIC");
        i.setComponent(new ComponentName(context.getPackageName(), "com.applisto.appcloner.classes.DefaultProvider$DefaultReceiver"));
        i.setPackage(context.getPackageName());
        i.putExtra("class_name", className);
        i.putExtra("method_name", methodName);
        return PendingIntent.getBroadcast(context, i.hashCode(), i, 134217728);
    }

    public static PendingIntent getSecondaryInstanceMethodPendingIntent(Context context, String className, String methodName) {
        Intent i = new Intent("com.applisto.appcloner.INVOKE_SECONDARY_INSTANCE");
        i.setComponent(new ComponentName(context.getPackageName(), "com.applisto.appcloner.classes.DefaultProvider$DefaultReceiver"));
        i.setPackage(context.getPackageName());
        i.putExtra("class_name", className);
        i.putExtra("method_name", methodName);
        return PendingIntent.getBroadcast(context, i.hashCode(), i, 134217728);
    }

    public static void keepDialogOpenOnOrientationChange(Dialog dialog) {
        try {
            Window window = dialog.getWindow();
            if (window != null) {
                WindowManager.LayoutParams params = new WindowManager.LayoutParams();
                params.copyFrom(window.getAttributes());
                params.width = -2;
                params.height = -2;
                window.setAttributes(params);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    public static TextView getTextView(Dialog dialog) {
        try {
            Window window = dialog.getWindow();
            if (window != null) {
                return (TextView) window.findViewById(16908299);
            }
            return null;
        } catch (Exception e) {
            android.util.Log.w(TAG, e);
            return null;
        }
    }

    public static void enableLinks(Dialog dialog) {
        enableLinks(dialog, true);
    }

    public static void enableLinks(Dialog dialog, boolean setAutoLinkMask) {
        try {
            TextView textView = getTextView(dialog);
            if (textView != null) {
                if (setAutoLinkMask) {
                    textView.setAutoLinkMask(1);
                }
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
        } catch (Throwable t) {
            android.util.Log.w(TAG, t);
        }
    }

    public static String getSizeString(long length) {
        if (length > 1073741824) {
            String s = String.format(Locale.ENGLISH, "%.2f", Float.valueOf(((((float) length) / 1024.0f) / 1024.0f) / 1024.0f)) + " GB";
            return s.replace(".00", "");
        } else if (length > 1048576) {
            String s2 = String.format(Locale.ENGLISH, "%.2f", Float.valueOf((((float) length) / 1024.0f) / 1024.0f)) + " MB";
            return s2.replace(".00", "");
        } else if (length > 1024) {
            String s3 = String.format(Locale.ENGLISH, "%.2f", Float.valueOf(((float) length) / 1024.0f)) + " KB";
            return s3.replace(".00", "");
        } else {
            return length + " B";
        }
    }

    public static String getViewHierarchy(View v) {
        StringBuilder b = new StringBuilder();
        getViewHierarchy(v, b, 0);
        return b.toString();
    }

    private static void getViewHierarchy(View v, StringBuilder b, int level) {
        b.append(getViewMessage(v, level));
        if (v instanceof ViewGroup) {
            int level2 = level + 1;
            ViewGroup vg = (ViewGroup) v;
            for (int i = 0; i < vg.getChildCount(); i++) {
                getViewHierarchy(vg.getChildAt(i), b, level2);
            }
        }
    }

    private static String getViewMessage(View v, int level) {
        String indent = new String(new char[level]).replace("\u0000", "  ");
        String resourceId = v.getId() > 0 ? v.getResources().getResourceName(v.getId()) : "";
        String text = "";
        if (v instanceof TextView) {
            text = " \"" + ((Object) ((TextView) v).getText()) + "\"";
        }
        return indent + "[" + v.getClass().getSimpleName() + "] " + resourceId + text + "\n";
    }

    public static String toString(InputStream inputStream) throws IOException {
        return new String(readFully(inputStream, false), Charset.defaultCharset());
    }

    public static String toString(InputStream inputStream, String encoding) throws IOException {
        return new String(readFully(inputStream, false), encoding);
    }

    public static String toString(InputStream inputStream, boolean close) throws IOException {
        return new String(readFully(inputStream, close), Charset.defaultCharset());
    }

    public static String toString(InputStream inputStream, String encoding, boolean close) throws IOException {
        return new String(readFully(inputStream, close), encoding);
    }

    public static byte[] readFully(InputStream inputStream, boolean close) throws IOException {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            while (true) {
                int length = inputStream.read(buffer);
                if (length == -1) {
                    break;
                }
                baos.write(buffer, 0, length);
            }
            return baos.toByteArray();
        } finally {
            if (close) {
                try {
                    inputStream.close();
                } catch (Exception e) {
                }
            }
        }
    }

    public static byte[] generateMd5(byte[] bytes) {
        try {
            MessageDigest digest = MessageDigest.getInstance("MD5");
            digest.update(bytes);
            return digest.digest();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public static String bytesToHex(byte[] bytes) {
        char[] hexChars = new char[bytes.length * 2];
        for (int j = 0; j < bytes.length; j++) {
            int v = bytes[j] & 255;
            char[] cArr = HEX_ARRAY;
            hexChars[j * 2] = cArr[v >>> 4];
            hexChars[(j * 2) + 1] = cArr[v & 15];
        }
        return new String(hexChars);
    }

    public static synchronized SharedPreferences getAppClonerClassesPreferences(Context context) {
        SharedPreferences sharedPreferences;
        synchronized (Utils.class) {
            if (sPreferences == null) {
                sPreferences = context.getSharedPreferences("com.applisto.appcloner.classes", 0);
            }
            sharedPreferences = sPreferences;
        }
        return sharedPreferences;
    }

    public static String substituteCloneNumber(Context context, String value) {
        if (value != null) {
            try {
                if (value.contains("#")) {
                    PackageManager packageManager = context.getPackageManager();
                    ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128);
                    Bundle bundle = applicationInfo.metaData;
                    int i = applicationInfo.metaData.getInt("com.applisto.appcloner.cloneNumber");
                    String str = TAG;
                    Log.i(str, "substituteCloneNumber; i: " + i);
                    StringBuffer b = new StringBuffer();
                    Matcher m = Pattern.compile("(#+)").matcher(value);
                    while (m.find()) {
                        int digits = m.group().length();
                        String s = String.format("%0" + digits + "d", Integer.valueOf(i));
                        m.appendReplacement(b, s.substring(s.length() - digits));
                    }
                    m.appendTail(b);
                    value = b.toString();
                    String str2 = TAG;
                    Log.i(str2, "substituteCloneNumber; value: " + value);
                    return value;
                }
                return value;
            } catch (Exception e) {
                Log.w(TAG, e);
                return value;
            }
        }
        return value;
    }

    public static String substituteRandomNumber(String value, int randomSeed) {
        if (value != null) {
            try {
                if (value.contains("*")) {
                    Random random = new Random(randomSeed);
                    int i = random.nextInt();
                    String str = TAG;
                    Log.i(str, "substituteRandomNumber; i: " + i);
                    StringBuffer b = new StringBuffer();
                    Matcher m = Pattern.compile("(\\*+)").matcher(value);
                    while (m.find()) {
                        int digits = m.group().length();
                        String s = String.format("%0" + digits + "d", Integer.valueOf(i));
                        m.appendReplacement(b, s.substring(s.length() - digits));
                    }
                    m.appendTail(b);
                    value = b.toString();
                    String str2 = TAG;
                    Log.i(str2, "substituteRandomNumber; value: " + value);
                    return value;
                }
                return value;
            } catch (Exception e) {
                Log.w(TAG, e);
                return value;
            }
        }
        return value;
    }

    public static <T> List<T> findViewsByClass(View view, Class<T> clazz) {
        List<T> views = new ArrayList<>();
        if (view != null) {
            if (clazz.isAssignableFrom(view.getClass())) {
                views.add(view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int n = 0; n < viewGroup.getChildCount(); n++) {
                    views.addAll(findViewsByClass(viewGroup.getChildAt(n), clazz));
                }
            }
        }
        return views;
    }

    public static SharedPreferences getPublicSharedPreferences(Context context) {
        try {
            Class<?> clazz = Class.forName("com.applisto.appcloner.classes.Utils");
            Method m = clazz.getMethod("getPublicSharedPreferences", Context.class);
            return (SharedPreferences) m.invoke(null, context);
        } catch (Exception e) {
            Log.w(TAG, e);
            return null;
        }
    }

    public static List<String> getAbis() {
        if (Build.VERSION.SDK_INT >= 21) {
            return Arrays.asList(Build.SUPPORTED_ABIS);
        }
        return Collections.singletonList(Build.CPU_ABI);
    }

    public static String getPrimaryAbi() {
        List<String> abis = getAbis();
        if (abis.size() > 0) {
            return abis.get(0);
        }
        return null;
    }

    public static boolean isX86() {
        String primaryAbi = getPrimaryAbi();
        return "x86".equals(primaryAbi) || "x86_64".equals(primaryAbi);
    }
}
