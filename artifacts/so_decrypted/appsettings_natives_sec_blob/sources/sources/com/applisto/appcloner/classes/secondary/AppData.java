package com.applisto.appcloner.classes.secondary;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.SimpleCrypt;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.XorInputStream;
import com.applisto.appcloner.classes.secondary.util.XorOutputStream;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import org.json.JSONObject;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class AppData {
    private static final String NOTIFICATION_CHANNEL_ID = "app_data_import_export";
    private static final String NOTIFICATION_CHANNEL_NAME = "App data import/export";
    private static final int NOTIFICATION_ID = 264823211;
    private static final String TAG = AppData.class.getSimpleName();
    private static boolean sExportedImported;
    private boolean mBundleAppData;
    private File mBundledAppDataFile;
    private CharSequence mExportingFilesText;
    private Handler mHandler = new Handler();
    private CharSequence mImportingFilesText;
    private long mLastUpdateTimestamp;
    private boolean mRestoreAppDataOnEveryStart;
    private Properties mStringsProperties;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public enum Type {
        INTERNAL,
        EXTERNAL
    }

    public void init(Context context, boolean bundleAppData, boolean restoreAppDataOnEveryStart, String originalPackageName, Properties stringsProperties) {
        String str = TAG;
        Log.i(str, "init; bundleAppData: " + bundleAppData + ", restoreAppDataOnEveryStart: " + restoreAppDataOnEveryStart);
        this.mBundleAppData = bundleAppData;
        this.mRestoreAppDataOnEveryStart = restoreAppDataOnEveryStart;
        this.mStringsProperties = stringsProperties;
        if (sExportedImported) {
            Log.i(TAG, "init; already exported/imported");
            return;
        }
        sExportedImported = true;
        if (bundleAppData) {
            this.mBundledAppDataFile = new File(context.getFilesDir(), ".bundledAppData");
            if (!this.mBundledAppDataFile.exists()) {
                try {
                    FileOutputStream out = new FileOutputStream(this.mBundledAppDataFile);
                    InputStream in = context.getAssets().open(".appDataFile");
                    Utils.copy(in, out);
                    in.close();
                    out.close();
                    Log.i(TAG, "init; importing bundled app data...");
                    setAppData(context, this.mBundledAppDataFile, originalPackageName);
                    if (restoreAppDataOnEveryStart) {
                        this.mBundledAppDataFile.delete();
                    } else {
                        new FileOutputStream(this.mBundledAppDataFile).close();
                    }
                } catch (Exception e) {
                    Log.w(TAG, e);
                }
            }
        }
        File exportAppDataFile = new File("/data/data/com.applisto.appcloner/cache/export-" + context.getPackageName() + ".data");
        String str2 = TAG;
        Log.i(str2, "init; exportAppDataFile: " + exportAppDataFile + ", exportAppDataFile.exists(): " + exportAppDataFile.exists());
        if (exportAppDataFile.exists()) {
            getAppData(context, exportAppDataFile, originalPackageName, true);
            return;
        }
        File importAppDataFile = new File("/data/data/com.applisto.appcloner/cache/import-" + context.getPackageName() + ".data");
        String str3 = TAG;
        Log.i(str3, "init; importAppDataFile: " + importAppDataFile + ", importAppDataFile.exists(): " + importAppDataFile.exists());
        if (importAppDataFile.exists()) {
            File parentFile = importAppDataFile.getParentFile();
            File currentImportAppDataFile = new File(parentFile, importAppDataFile.getName() + ".current");
            currentImportAppDataFile.delete();
            if (importAppDataFile.renameTo(currentImportAppDataFile)) {
                importAppDataFile = currentImportAppDataFile;
            }
            setAppData(context, importAppDataFile, originalPackageName);
        }
    }

    public void getAppData(final Context context, File appDataFile, String originalPackageName, boolean includeCachedFiles) {
        AtomicInteger count;
        String str;
        StringBuilder sb;
        XorOutputStream out;
        String str2 = TAG;
        Log.i(str2, "getAppData; appDataFile: " + appDataFile + ", originalPackageName: " + originalPackageName + ", includeCachedFiles: " + includeCachedFiles);
        createNotificationChannel(context);
        long ts = System.currentTimeMillis();
        AtomicInteger count2 = new AtomicInteger();
        this.mExportingFilesText = this.mStringsProperties.getProperty("app_data_status_exporting_files");
        showNotification(context, this.mExportingFilesText, null);
        Context context2 = context;
        try {
            try {
                getAppData(context2, includeCachedFiles, count2, 0, null);
                int totalCount = count2.get();
                try {
                    count2.set(0);
                    XorOutputStream out2 = new XorOutputStream(new BufferedOutputStream(new FileOutputStream(appDataFile)), getKey(originalPackageName));
                    try {
                        ZipOutputStream zos = new ZipOutputStream(out2);
                        out = out2;
                        try {
                            getAppData(context, includeCachedFiles, count2, totalCount, zos);
                            try {
                                zos.finish();
                                zos.flush();
                            } catch (Throwable th) {
                                th = th;
                                count = count2;
                                try {
                                    out.flush();
                                    out.close();
                                    throw th;
                                } catch (Exception e) {
                                    e = e;
                                    Log.w(TAG, e);
                                    this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AppData$_z5RtkrLBCV59USvpdyaf_X83tc
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            AppData.this.lambda$getAppData$1$AppData(context, e);
                                        }
                                    }, 250L);
                                    str = TAG;
                                    sb = new StringBuilder();
                                    sb.append("getAppData; took: ");
                                    sb.append(System.currentTimeMillis() - ts);
                                    sb.append(" millis; count: ");
                                    sb.append(count);
                                    Log.i(str, sb.toString());
                                }
                            }
                        } catch (Throwable th2) {
                            count = count2;
                            try {
                                zos.finish();
                                zos.flush();
                                throw th2;
                            } catch (Throwable th3) {
                                th = th3;
                                out.flush();
                                out.close();
                                throw th;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        out = out2;
                        count = count2;
                    }
                } catch (Exception e2) {
                    e = e2;
                    count = count2;
                } catch (Throwable th5) {
                    th = th5;
                    context2 = count2;
                }
            } catch (Throwable th6) {
                th = th6;
            }
            try {
                out.flush();
                out.close();
                String str3 = TAG;
                Log.i(str3, "getAppData; appDataFile.length(): " + appDataFile.length());
                this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AppData$_lEW42wfox1fBs_HHWadLH4WBYs
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppData.this.lambda$getAppData$0$AppData(context);
                    }
                }, 250L);
                str = TAG;
                sb = new StringBuilder();
                sb.append("getAppData; took: ");
                sb.append(System.currentTimeMillis() - ts);
                sb.append(" millis; count: ");
                count = count2;
            } catch (Exception e3) {
                e = e3;
                count = count2;
                Log.w(TAG, e);
                this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AppData$_z5RtkrLBCV59USvpdyaf_X83tc
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppData.this.lambda$getAppData$1$AppData(context, e);
                    }
                }, 250L);
                str = TAG;
                sb = new StringBuilder();
                sb.append("getAppData; took: ");
                sb.append(System.currentTimeMillis() - ts);
                sb.append(" millis; count: ");
                sb.append(count);
                Log.i(str, sb.toString());
            } catch (Throwable th7) {
                th = th7;
                context2 = count2;
                String str4 = TAG;
                Log.i(str4, "getAppData; took: " + (System.currentTimeMillis() - ts) + " millis; count: " + context2);
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            count = count2;
        } catch (Throwable th8) {
            th = th8;
            context2 = count2;
        }
        sb.append(count);
        Log.i(str, sb.toString());
    }

    public /* synthetic */ void lambda$getAppData$0$AppData(Context context) {
        showNotification(context, this.mStringsProperties.getProperty("app_data_export_label"), this.mStringsProperties.getProperty("app_data_export_success_message"));
        sendGetAppDataDone(context, null);
    }

    public /* synthetic */ void lambda$getAppData$1$AppData(Context context, Exception e) {
        showNotification(context, this.mStringsProperties.getProperty("app_data_export_error_message"), e.toString());
        sendGetAppDataDone(context, e.toString());
    }

    private void getAppData(Context context, boolean includeCachedFiles, AtomicInteger count, int totalCount, ZipOutputStream zos) {
        File internalDirectory = context.getFilesDir().getParentFile();
        String str = TAG;
        Log.i(str, "getAppDataSync; internalDirectory: " + internalDirectory);
        String internalBasePath = internalDirectory.getAbsolutePath();
        String str2 = TAG;
        Log.i(str2, "getAppDataSync; internalBasePath: " + internalBasePath);
        addDirectory(context, Type.INTERNAL, internalBasePath, internalDirectory, zos, includeCachedFiles, count, totalCount);
        try {
            File externalFilesDirectory = context.getExternalFilesDir(null);
            if (externalFilesDirectory != null) {
                File externalDirectory = externalFilesDirectory.getParentFile();
                String str3 = TAG;
                Log.i(str3, "getAppDataSync; externalDirectory: " + externalDirectory);
                String externalBasePath = externalDirectory.getAbsolutePath();
                String str4 = TAG;
                Log.i(str4, "getAppDataSync; externalBasePath: " + externalBasePath);
                addDirectory(context, Type.EXTERNAL, externalBasePath, externalDirectory, zos, includeCachedFiles, count, totalCount);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void addDirectory(Context context, Type type, String basePath, File directory, ZipOutputStream zos, boolean includeCachedFiles, AtomicInteger count, int totalCount) {
        if (zos != null) {
            Log.i(TAG, "addDirectory; directory: " + directory);
        }
        if (directory != null && directory.isDirectory() && directory.exists()) {
            String path = directory.getAbsolutePath();
            if (!path.equals(basePath + "/app_opt")) {
                if (!path.equals(basePath + "/cache") || includeCachedFiles) {
                    if (!path.equals(basePath + "/cache/oat")) {
                        if (!path.equals(basePath + "/lib")) {
                            if (!path.equals(basePath + "/shaders")) {
                                File[] files = directory.listFiles();
                                if (files != null) {
                                    for (File file : files) {
                                        if (file.isDirectory()) {
                                            addDirectory(context, type, basePath, file, zos, includeCachedFiles, count, totalCount);
                                        } else {
                                            addFile(context, type, basePath, file, zos, count, totalCount);
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            }
            Log.i(TAG, "addDirectory; skipping directory: " + directory);
        }
    }

    private void addFile(Context context, Type type, String basePath, File file, ZipOutputStream zos, AtomicInteger count, int totalCount) {
        String path;
        if (zos != null) {
            String str = TAG;
            Log.i(str, "addFile; file: " + file);
        }
        if (file != null) {
            try {
                if (file.exists()) {
                    String name = file.getName();
                    if (!name.contains(".get_app_data") && !name.contains(".set_app_data")) {
                        if (name.contains("natives_sec_blob")) {
                            return;
                        }
                        String absolutePath = file.getAbsolutePath();
                        try {
                            if (absolutePath.startsWith(basePath)) {
                                if (zos == null) {
                                    if (file.isFile()) {
                                        count.incrementAndGet();
                                        return;
                                    }
                                    return;
                                }
                                String path2 = absolutePath.substring(basePath.length());
                                if (!path2.startsWith("/")) {
                                    path = path2;
                                } else {
                                    path = path2.substring(1);
                                }
                                ZipEntry zipEntry = new ZipEntry(type.name() + "/" + path);
                                Map<String, Object> map = new HashMap<>();
                                map.put("version", 1);
                                map.put("isDirectory", Boolean.valueOf(file.isDirectory()));
                                map.put("canRead", Boolean.valueOf(file.canRead()));
                                map.put("canWrite", Boolean.valueOf(file.canWrite()));
                                map.put("canExecute", Boolean.valueOf(file.canExecute()));
                                map.put("lastModified", Long.valueOf(file.lastModified()));
                                String comment = new JSONObject(map).toString();
                                zipEntry.setComment(comment);
                                zos.putNextEntry(zipEntry);
                                try {
                                    try {
                                        if (file.isFile()) {
                                            FileInputStream fis = new FileInputStream(file);
                                            try {
                                                Utils.copy(fis, zos);
                                                count.incrementAndGet();
                                                long now = System.currentTimeMillis();
                                                try {
                                                    if (now - this.mLastUpdateTimestamp > 250) {
                                                        CharSequence charSequence = this.mExportingFilesText;
                                                        showNotification(context, charSequence, Math.min(count.get(), totalCount) + " / " + totalCount);
                                                        sendAppDataStatus(context, "exporting_files," + Math.min(count.get(), totalCount) + "/" + totalCount);
                                                        this.mLastUpdateTimestamp = now;
                                                    }
                                                    fis.close();
                                                } catch (Throwable th) {
                                                    th = th;
                                                    fis.close();
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        } else {
                                            String str2 = TAG;
                                            Log.i(str2, "addFile; added directory; file: " + file);
                                        }
                                        zos.closeEntry();
                                        zos.flush();
                                    } catch (Throwable th3) {
                                        th = th3;
                                        zos.closeEntry();
                                        zos.flush();
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            }
                        } catch (Exception e) {
                            e = e;
                            Log.w(TAG, e);
                        }
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
    }

    private void sendGetAppDataDone(Context context, String errorMessage) {
        try {
            Intent i = new Intent("com.applisto.appcloner.GET_APP_DATA_DONE");
            i.setPackage("com.applisto.appcloner");
            i.putExtra("package_name", context.getPackageName());
            if (!TextUtils.isEmpty(errorMessage)) {
                i.putExtra("error_message", errorMessage);
            }
            context.sendBroadcast(i);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02f8 A[Catch: all -> 0x035f, TryCatch #27 {all -> 0x035f, blocks: (B:52:0x01c3, B:58:0x01f0, B:59:0x01fd, B:61:0x020a, B:86:0x02a1, B:94:0x02cc, B:100:0x02da, B:102:0x02f8, B:104:0x0319, B:105:0x0337, B:87:0x02a9, B:93:0x02c8, B:111:0x035a, B:112:0x035e, B:84:0x0298, B:60:0x0204), top: B:201:0x01c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:225:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00fa A[Catch: all -> 0x0401, TRY_LEAVE, TryCatch #10 {all -> 0x0401, blocks: (B:24:0x00eb, B:26:0x00fa, B:23:0x00e6), top: B:186:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02a1 A[Catch: all -> 0x035f, TryCatch #27 {all -> 0x035f, blocks: (B:52:0x01c3, B:58:0x01f0, B:59:0x01fd, B:61:0x020a, B:86:0x02a1, B:94:0x02cc, B:100:0x02da, B:102:0x02f8, B:104:0x0319, B:105:0x0337, B:87:0x02a9, B:93:0x02c8, B:111:0x035a, B:112:0x035e, B:84:0x0298, B:60:0x0204), top: B:201:0x01c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02a9 A[Catch: all -> 0x035f, TRY_LEAVE, TryCatch #27 {all -> 0x035f, blocks: (B:52:0x01c3, B:58:0x01f0, B:59:0x01fd, B:61:0x020a, B:86:0x02a1, B:94:0x02cc, B:100:0x02da, B:102:0x02f8, B:104:0x0319, B:105:0x0337, B:87:0x02a9, B:93:0x02c8, B:111:0x035a, B:112:0x035e, B:84:0x0298, B:60:0x0204), top: B:201:0x01c3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void setAppData(final Context context, final File appDataFile, String originalPackageName) {
        long ts;
        String str;
        int count;
        ArrayList<? extends ZipEntry> zipEntries;
        String str2;
        File externalDirectory;
        File internalDirectory;
        String externalBasePath;
        Type type;
        String name;
        File file;
        boolean canRead;
        File internalDirectory2;
        boolean canWrite;
        long lastModified;
        boolean isDirectory;
        boolean isDirectory2;
        FileOutputStream fos;
        boolean z;
        long now;
        String str3 = "/";
        String str4 = " millis; count: ";
        Log.i(TAG, "setAppData; appDataFile: " + appDataFile + ", originalPackageName: " + originalPackageName);
        createNotificationChannel(context);
        long ts2 = System.currentTimeMillis();
        int count2 = 0;
        this.mImportingFilesText = this.mStringsProperties.getProperty("app_data_status_importing_files");
        showNotification(context, this.mImportingFilesText, null);
        try {
            try {
                ZipFile zipFile = decryptAppDataFile(context, appDataFile, originalPackageName, false);
                try {
                    File internalDirectory3 = context.getFilesDir().getParentFile();
                    String str5 = TAG;
                    StringBuilder sb = new StringBuilder();
                    sb.append("setAppData; internalDirectory: ");
                    File internalDirectory4 = internalDirectory3;
                    sb.append(internalDirectory4);
                    Log.i(str5, sb.toString());
                    String internalBasePath = internalDirectory4.getAbsolutePath();
                    Log.i(TAG, "setAppData; internalBasePath: " + internalBasePath);
                    File externalDirectory2 = null;
                    String externalBasePath2 = null;
                    try {
                        File externalFilesDirectory = context.getExternalFilesDir(null);
                        if (externalFilesDirectory != null) {
                            externalDirectory2 = externalFilesDirectory.getParentFile();
                            String str6 = TAG;
                            StringBuilder sb2 = new StringBuilder();
                            count = 0;
                            try {
                                sb2.append("setAppData; externalDirectory: ");
                                sb2.append(externalDirectory2);
                                Log.i(str6, sb2.toString());
                                externalBasePath2 = externalDirectory2.getAbsolutePath();
                                Log.i(TAG, "setAppData; externalBasePath: " + externalBasePath2);
                            } catch (Exception e) {
                                e = e;
                                try {
                                    Log.w(TAG, e);
                                    zipEntries = Collections.list(zipFile.entries());
                                    if (zipEntries.isEmpty()) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    str = " millis; count: ";
                                    ts = ts2;
                                    count2 = count;
                                }
                                zipFile.close();
                                throw th;
                            } catch (Throwable th2) {
                                th = th2;
                                str = " millis; count: ";
                                ts = ts2;
                                count2 = 0;
                            }
                        } else {
                            count = 0;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        count = 0;
                    } catch (Throwable th3) {
                        th = th3;
                        str = " millis; count: ";
                        ts = ts2;
                    }
                    zipEntries = Collections.list(zipFile.entries());
                    if (zipEntries.isEmpty()) {
                        deleteDirectory(internalBasePath, new File(zipFile.getName()), internalDirectory4);
                        deleteDirectory(externalBasePath2, new File(zipFile.getName()), externalDirectory2);
                        Iterator<? extends ZipEntry> it = zipEntries.iterator();
                        int count3 = count;
                        while (it.hasNext()) {
                            try {
                                try {
                                    ZipEntry zipEntry = (ZipEntry) it.next();
                                    String name2 = zipEntry.getName();
                                    Iterator<? extends ZipEntry> it2 = it;
                                    if (name2.contains(".get_app_data") || name2.contains(".set_app_data")) {
                                        str2 = str4;
                                        ts = ts2;
                                        externalDirectory = externalDirectory2;
                                        internalDirectory = internalDirectory4;
                                        externalBasePath = externalBasePath2;
                                    } else if (name2.contains("natives_sec_blob")) {
                                        str2 = str4;
                                        ts = ts2;
                                        externalDirectory = externalDirectory2;
                                        internalDirectory = internalDirectory4;
                                        externalBasePath = externalBasePath2;
                                    } else {
                                        StringBuilder sb3 = new StringBuilder();
                                        externalBasePath = externalBasePath2;
                                        sb3.append(Type.INTERNAL.name());
                                        sb3.append("/");
                                        if (name2.startsWith(sb3.toString())) {
                                            try {
                                                type = Type.INTERNAL;
                                                name = name2.substring(name2.indexOf(47) + 1);
                                            } catch (Throwable th4) {
                                                th = th4;
                                                str = str4;
                                                ts = ts2;
                                                count2 = count3;
                                            }
                                        } else {
                                            if (name2.startsWith(Type.EXTERNAL.name() + "/")) {
                                                type = Type.EXTERNAL;
                                                name = name2.substring(name2.indexOf(47) + 1);
                                            } else {
                                                type = Type.INTERNAL;
                                                name = name2;
                                            }
                                        }
                                        String name3 = TAG;
                                        str2 = str4;
                                        try {
                                            StringBuilder sb4 = new StringBuilder();
                                            ts = ts2;
                                            try {
                                                sb4.append("setAppData; type: ");
                                                sb4.append(type);
                                                sb4.append(", name: ");
                                                sb4.append(name);
                                                Log.v(name3, sb4.toString());
                                                int i = AnonymousClass2.$SwitchMap$com$applisto$appcloner$classes$secondary$AppData$Type[type.ordinal()];
                                                if (i == 1) {
                                                    File file2 = new File(internalDirectory4, name);
                                                    file = file2;
                                                } else if (i != 2) {
                                                    externalDirectory = externalDirectory2;
                                                    internalDirectory = internalDirectory4;
                                                } else if (externalDirectory2 == null) {
                                                    Log.w(TAG, "setAppData; no externalDirectory == null");
                                                    externalDirectory = externalDirectory2;
                                                    internalDirectory = internalDirectory4;
                                                } else {
                                                    File file3 = new File(externalDirectory2, name);
                                                    file = file3;
                                                }
                                                Log.v(TAG, "setAppData; file: " + file);
                                                boolean isDirectory3 = false;
                                                File externalDirectory3 = externalDirectory2;
                                                boolean canExecute = false;
                                                long lastModified2 = System.currentTimeMillis();
                                                try {
                                                    String comment = zipEntry.getComment();
                                                    internalDirectory2 = internalDirectory4;
                                                    try {
                                                        JSONObject object = new JSONObject(comment);
                                                        isDirectory3 = object.optBoolean("isDirectory", false);
                                                        boolean canRead2 = object.optBoolean("canRead", true);
                                                        try {
                                                            boolean canWrite2 = object.optBoolean("canWrite", true);
                                                            try {
                                                                canExecute = object.optBoolean("canExecute", false);
                                                                lastModified = lastModified2;
                                                                try {
                                                                    lastModified = object.optLong("lastModified", lastModified);
                                                                    canWrite = canWrite2;
                                                                    isDirectory = isDirectory3;
                                                                    isDirectory2 = canRead2;
                                                                } catch (Throwable th5) {
                                                                    t = th5;
                                                                    canRead = canRead2;
                                                                    canWrite = canWrite2;
                                                                    isDirectory = isDirectory3;
                                                                    Log.w(TAG, t);
                                                                    isDirectory2 = canRead;
                                                                    if (isDirectory) {
                                                                    }
                                                                    file.setReadable(isDirectory2);
                                                                    file.setWritable(canWrite);
                                                                    if (!canExecute) {
                                                                        z = false;
                                                                        file.setExecutable(z);
                                                                        file.setLastModified(lastModified);
                                                                        now = System.currentTimeMillis();
                                                                        if (now - this.mLastUpdateTimestamp > 250) {
                                                                        }
                                                                        it = it2;
                                                                        str4 = str2;
                                                                        externalBasePath2 = externalBasePath;
                                                                        ts2 = ts;
                                                                        externalDirectory2 = externalDirectory3;
                                                                        internalDirectory4 = internalDirectory2;
                                                                    }
                                                                    z = true;
                                                                    file.setExecutable(z);
                                                                    file.setLastModified(lastModified);
                                                                    now = System.currentTimeMillis();
                                                                    if (now - this.mLastUpdateTimestamp > 250) {
                                                                    }
                                                                    it = it2;
                                                                    str4 = str2;
                                                                    externalBasePath2 = externalBasePath;
                                                                    ts2 = ts;
                                                                    externalDirectory2 = externalDirectory3;
                                                                    internalDirectory4 = internalDirectory2;
                                                                }
                                                            } catch (Throwable th6) {
                                                                t = th6;
                                                                lastModified = lastModified2;
                                                                canRead = canRead2;
                                                                canWrite = canWrite2;
                                                            }
                                                        } catch (Throwable th7) {
                                                            t = th7;
                                                            canWrite = true;
                                                            lastModified = lastModified2;
                                                            canRead = canRead2;
                                                        }
                                                    } catch (Throwable th8) {
                                                        t = th8;
                                                        canRead = true;
                                                        canWrite = true;
                                                        lastModified = lastModified2;
                                                    }
                                                } catch (Throwable th9) {
                                                    t = th9;
                                                    canRead = true;
                                                    internalDirectory2 = internalDirectory4;
                                                    canWrite = true;
                                                    lastModified = lastModified2;
                                                }
                                                if (isDirectory) {
                                                    file.getParentFile().mkdirs();
                                                    FileOutputStream fos2 = new FileOutputStream(file);
                                                    try {
                                                        fos = fos2;
                                                        try {
                                                            Utils.copy(zipFile.getInputStream(zipEntry), fos);
                                                            count3++;
                                                            fos.close();
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                            fos.close();
                                                            throw th;
                                                        }
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        fos = fos2;
                                                    }
                                                } else {
                                                    file.mkdirs();
                                                    count3++;
                                                }
                                                file.setReadable(isDirectory2);
                                                file.setWritable(canWrite);
                                                if (!canExecute && !isDirectory) {
                                                    z = false;
                                                    file.setExecutable(z);
                                                    file.setLastModified(lastModified);
                                                    now = System.currentTimeMillis();
                                                    if (now - this.mLastUpdateTimestamp > 250) {
                                                        showNotification(context, this.mImportingFilesText, count3 + " / " + zipEntries.size());
                                                        if (appDataFile != this.mBundledAppDataFile) {
                                                            sendAppDataStatus(context, "importing_files," + count3 + "/" + zipEntries.size());
                                                        }
                                                        this.mLastUpdateTimestamp = now;
                                                    }
                                                    it = it2;
                                                    str4 = str2;
                                                    externalBasePath2 = externalBasePath;
                                                    ts2 = ts;
                                                    externalDirectory2 = externalDirectory3;
                                                    internalDirectory4 = internalDirectory2;
                                                }
                                                z = true;
                                                file.setExecutable(z);
                                                file.setLastModified(lastModified);
                                                now = System.currentTimeMillis();
                                                if (now - this.mLastUpdateTimestamp > 250) {
                                                }
                                                it = it2;
                                                str4 = str2;
                                                externalBasePath2 = externalBasePath;
                                                ts2 = ts;
                                                externalDirectory2 = externalDirectory3;
                                                internalDirectory4 = internalDirectory2;
                                            } catch (Throwable th12) {
                                                th = th12;
                                                count2 = count3;
                                                str = str2;
                                            }
                                        } catch (Throwable th13) {
                                            th = th13;
                                            ts = ts2;
                                            count2 = count3;
                                            str = str2;
                                        }
                                    }
                                    it = it2;
                                    str4 = str2;
                                    externalBasePath2 = externalBasePath;
                                    ts2 = ts;
                                    externalDirectory2 = externalDirectory;
                                    internalDirectory4 = internalDirectory;
                                } catch (Throwable th14) {
                                    th = th14;
                                    ts = ts2;
                                    str = str4;
                                    count2 = count3;
                                }
                            } catch (Throwable th15) {
                                th = th15;
                                str = str4;
                                ts = ts2;
                                count2 = count3;
                            }
                        }
                        String str7 = str4;
                        ts = ts2;
                        try {
                            zipFile.close();
                            this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AppData$3s_BtUzQFhF2Qy7ep-TkCsXMCzc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    AppData.this.lambda$setAppData$2$AppData(context, appDataFile);
                                }
                            }, 250L);
                            Log.i(TAG, "setAppData; took: " + (System.currentTimeMillis() - ts) + str7 + count3);
                            if (appDataFile != this.mBundledAppDataFile) {
                                appDataFile.delete();
                            }
                            return;
                        } catch (IOException e3) {
                            e = e3;
                            str = str7;
                            count2 = count3;
                            Log.w(TAG, e);
                            this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AppData$8IVBRi5FksYQWCts9iNQnBGsLnk
                                @Override // java.lang.Runnable
                                public final void run() {
                                    AppData.this.lambda$setAppData$3$AppData(context, appDataFile);
                                }
                            }, 250L);
                            Log.i(TAG, "setAppData; took: " + (System.currentTimeMillis() - ts) + str + count2);
                            if (appDataFile == this.mBundledAppDataFile) {
                            }
                            appDataFile.delete();
                        } catch (Exception e4) {
                            e = e4;
                            str = str7;
                            count2 = count3;
                            Log.w(TAG, e);
                            this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AppData$-e1liYZDGdimjGJhIclNSBWrieM
                                @Override // java.lang.Runnable
                                public final void run() {
                                    AppData.this.lambda$setAppData$4$AppData(context, e, appDataFile);
                                }
                            }, 250L);
                            Log.i(TAG, "setAppData; took: " + (System.currentTimeMillis() - ts) + str + count2);
                            if (appDataFile == this.mBundledAppDataFile) {
                            }
                            appDataFile.delete();
                        } catch (Throwable th16) {
                            th = th16;
                            str3 = str7;
                            count2 = count3;
                            Log.i(TAG, "setAppData; took: " + (System.currentTimeMillis() - ts) + str3 + count2);
                            if (appDataFile != this.mBundledAppDataFile) {
                                appDataFile.delete();
                            }
                            throw th;
                        }
                    }
                    str = " millis; count: ";
                    ts = ts2;
                    try {
                        throw new ZipException("No zip entries");
                    } catch (Throwable th17) {
                        th = th17;
                        count2 = count;
                    }
                } catch (Throwable th18) {
                    th = th18;
                    str = " millis; count: ";
                    ts = ts2;
                }
                try {
                    zipFile.close();
                    throw th;
                } catch (IOException e5) {
                    e = e5;
                    Log.w(TAG, e);
                    this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AppData$8IVBRi5FksYQWCts9iNQnBGsLnk
                        @Override // java.lang.Runnable
                        public final void run() {
                            AppData.this.lambda$setAppData$3$AppData(context, appDataFile);
                        }
                    }, 250L);
                    Log.i(TAG, "setAppData; took: " + (System.currentTimeMillis() - ts) + str + count2);
                    if (appDataFile == this.mBundledAppDataFile) {
                        return;
                    }
                    appDataFile.delete();
                } catch (Exception e6) {
                    e = e6;
                    Log.w(TAG, e);
                    this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AppData$-e1liYZDGdimjGJhIclNSBWrieM
                        @Override // java.lang.Runnable
                        public final void run() {
                            AppData.this.lambda$setAppData$4$AppData(context, e, appDataFile);
                        }
                    }, 250L);
                    Log.i(TAG, "setAppData; took: " + (System.currentTimeMillis() - ts) + str + count2);
                    if (appDataFile == this.mBundledAppDataFile) {
                        return;
                    }
                    appDataFile.delete();
                }
            } catch (Throwable th19) {
                th = th19;
            }
        } catch (IOException e7) {
            e = e7;
            str = " millis; count: ";
            ts = ts2;
        } catch (Exception e8) {
            e = e8;
            str = " millis; count: ";
            ts = ts2;
        } catch (Throwable th20) {
            th = th20;
            str3 = " millis; count: ";
            ts = ts2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.applisto.appcloner.classes.secondary.AppData$2  reason: invalid class name */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$applisto$appcloner$classes$secondary$AppData$Type = new int[Type.values().length];

        static {
            try {
                $SwitchMap$com$applisto$appcloner$classes$secondary$AppData$Type[Type.INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$applisto$appcloner$classes$secondary$AppData$Type[Type.EXTERNAL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    public /* synthetic */ void lambda$setAppData$2$AppData(Context context, File appDataFile) {
        showNotification(context, this.mStringsProperties.getProperty("app_data_import_label"), this.mStringsProperties.getProperty("app_data_import_success_message"));
        if (appDataFile != this.mBundledAppDataFile) {
            sendSetAppDataDone(context, null);
        }
    }

    public /* synthetic */ void lambda$setAppData$3$AppData(Context context, File appDataFile) {
        showNotification(context, this.mStringsProperties.getProperty("app_data_import_error_message"), "Corrupt or unsupported app data file.");
        if (appDataFile != this.mBundledAppDataFile) {
            sendSetAppDataDone(context, "Corrupt or unsupported app data file.");
        }
    }

    public /* synthetic */ void lambda$setAppData$4$AppData(Context context, Exception e, File appDataFile) {
        showNotification(context, this.mStringsProperties.getProperty("app_data_import_error_message"), e.toString());
        if (appDataFile != this.mBundledAppDataFile) {
            sendSetAppDataDone(context, e.toString());
        }
    }

    private ZipFile decryptAppDataFile(Context context, File appDataFile, String originalPackageName, boolean legacy) throws IOException {
        InputStream in;
        Throwable th;
        String str = TAG;
        Log.i(str, "decryptAppDataFile; appDataFile: " + appDataFile + ", originalPackageName: " + originalPackageName + ", legacy: " + legacy);
        long ts = System.currentTimeMillis();
        long totalLength = appDataFile.length();
        String str2 = TAG;
        Log.i(str2, "decryptAppDataFile; appDataFile: " + appDataFile + ", totalLength: " + totalLength);
        try {
            InputStream in2 = getAppDataFileInputStream(context, appDataFile, totalLength);
            if (legacy) {
                try {
                    in = new SimpleCrypt(getKeyLegacy(originalPackageName)).decrypt(in2);
                } catch (Throwable th2) {
                    th = th2;
                    String str3 = TAG;
                    Log.i(str3, "decryptAppDataFile; took: " + (System.currentTimeMillis() - ts) + " millis");
                    throw th;
                }
            } else {
                in = new XorInputStream(in2, getKey(originalPackageName));
            }
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            try {
                File appDataZipFile = new File(context.getCacheDir(), ".set_app_data.zip");
                String str4 = TAG;
                Log.i(str4, "decryptAppDataFile; appDataZipFile: " + appDataZipFile);
                FileOutputStream out = new FileOutputStream(appDataZipFile);
                try {
                    Utils.copy(in, out);
                    out.close();
                    try {
                        ZipFile zipFile = new ZipFile(appDataZipFile);
                        try {
                            in.close();
                        } catch (Exception e) {
                        }
                        String str5 = TAG;
                        Log.i(str5, "decryptAppDataFile; took: " + (System.currentTimeMillis() - ts) + " millis");
                        return zipFile;
                    } catch (ZipException e2) {
                        Log.w(TAG, e2);
                        if (legacy) {
                            throw e2;
                        }
                        ZipFile decryptAppDataFile = decryptAppDataFile(context, appDataFile, originalPackageName, true);
                        try {
                            in.close();
                        } catch (Exception e3) {
                        }
                        String str6 = TAG;
                        Log.i(str6, "decryptAppDataFile; took: " + (System.currentTimeMillis() - ts) + " millis");
                        return decryptAppDataFile;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    try {
                        in.close();
                    } catch (Exception e4) {
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            String str32 = TAG;
            Log.i(str32, "decryptAppDataFile; took: " + (System.currentTimeMillis() - ts) + " millis");
            throw th;
        }
    }

    private InputStream getAppDataFileInputStream(final Context context, final File appDataFile, final long totalLength) throws IOException {
        final CharSequence preparingFilesText = this.mStringsProperties.getProperty("app_data_status_preparing_files");
        return new BufferedInputStream(new FileInputStream(appDataFile)) { // from class: com.applisto.appcloner.classes.secondary.AppData.1
            private long i;
            private long readLength;

            @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
            public synchronized int read() throws IOException {
                int length;
                length = super.read();
                onRead(length);
                return length;
            }

            @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
            public synchronized int read(byte[] b, int off, int len) throws IOException {
                int length;
                length = super.read(b, off, len);
                onRead(length);
                return length;
            }

            private void onRead(int length) {
                this.readLength += length;
                long i = this.readLength / 107520;
                if (i > this.i) {
                    this.i = i;
                    AppData.this.showNotification(context, preparingFilesText, Utils.getSizeString(this.readLength) + " / " + Utils.getSizeString(totalLength));
                    if (appDataFile != AppData.this.mBundledAppDataFile) {
                        AppData.this.sendAppDataStatus(context, "preparing_files," + this.readLength + "/" + totalLength);
                    }
                }
            }
        };
    }

    private void deleteDirectory(String basePath, File appDataFile, File directory) {
        Log.v(TAG, "deleteDirectory; basePath: " + basePath + ", appDataFile: " + appDataFile + ", directory: " + directory);
        if (basePath == null || appDataFile == null || directory == null) {
            return;
        }
        if (directory.exists() && directory.isDirectory()) {
            String path = directory.getAbsolutePath();
            if (path.equals(basePath + "/lib")) {
                return;
            }
            if (path.equals(basePath + "/cache/oat")) {
                return;
            }
            File[] files = directory.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isDirectory()) {
                        deleteDirectory(basePath, appDataFile, file);
                    } else if (!file.equals(appDataFile) && !file.equals(this.mBundledAppDataFile)) {
                        Log.v(TAG, "deleteDirectory; delete file: " + file);
                        if (!file.delete()) {
                            Log.w(TAG, "deleteDirectory; failed to delete file: " + file);
                        }
                    }
                }
            }
        }
        if (!directory.delete()) {
            Log.i(TAG, "deleteDirectory; failed to delete directory: " + directory);
        }
    }

    private void createNotificationChannel(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                if (notificationManager != null) {
                    NotificationChannel channel = new NotificationChannel(NOTIFICATION_CHANNEL_ID, NOTIFICATION_CHANNEL_NAME, 4);
                    channel.setSound(null, null);
                    channel.setVibrationPattern(null);
                    channel.enableVibration(false);
                    channel.enableLights(false);
                    channel.setShowBadge(false);
                    notificationManager.createNotificationChannel(channel);
                }
            } catch (Throwable t) {
                Log.w(TAG, t);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showNotification(Context context, CharSequence title, CharSequence text) {
        NotificationManager notificationManager;
        try {
            if ((!this.mBundleAppData || !this.mRestoreAppDataOnEveryStart) && (notificationManager = (NotificationManager) context.getSystemService("notification")) != null) {
                Notification.Builder builder = new Notification.Builder(context).setContentTitle(title).setWhen(0L);
                if (text != null) {
                    builder.setContentText(text);
                }
                if (Build.VERSION.SDK_INT >= 21) {
                    builder.setVisibility(-1);
                }
                Utils.setSmallNotificationIcon(builder);
                if (Build.VERSION.SDK_INT >= 26) {
                    builder.setChannelId(NOTIFICATION_CHANNEL_ID);
                }
                Notification notification = builder.getNotification();
                notification.sound = null;
                notification.defaults &= -2;
                if (Build.VERSION.SDK_INT >= 21) {
                    notification.extras.putInt("headsup", 2);
                    notification.priority = 1;
                }
                notificationManager.notify(NOTIFICATION_ID, notification);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void sendSetAppDataDone(Context context, String errorMessage) {
        try {
            Intent i = new Intent("com.applisto.appcloner.SET_APP_DATA_DONE");
            i.setPackage("com.applisto.appcloner");
            i.putExtra("package_name", context.getPackageName());
            if (!TextUtils.isEmpty(errorMessage)) {
                i.putExtra("error_message", errorMessage);
            }
            context.sendBroadcast(i);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendAppDataStatus(Context context, String status) {
        try {
            Intent i = new Intent("com.applisto.appcloner.APP_DATA_STATUS");
            i.setPackage("com.applisto.appcloner");
            i.putExtra("status", status);
            context.sendBroadcast(i);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private static byte[] getKey(String originalPackageName) {
        try {
            return originalPackageName.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    private static String getKeyLegacy(String originalPackageName) {
        byte[] bytes = new byte[16];
        Arrays.fill(bytes, (byte) 95);
        System.arraycopy(originalPackageName.getBytes(), 0, bytes, 0, Math.min(originalPackageName.length(), 16));
        return new String(bytes);
    }
}
