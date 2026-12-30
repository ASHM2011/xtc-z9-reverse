package com.applisto.appcloner.classes.secondary;

import android.os.Build;
import android.os.Environment;
import com.applisto.appcloner.classes.secondary.util.Log;
import java.io.File;
import java.io.FilenameFilter;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisablePhotoMediaAccess {
    private static String sExternalStoragePath;
    private static final String TAG = DisablePhotoMediaAccess.class.getSimpleName();
    public static final String[] STANDARD_DIRECTORIES = {Environment.DIRECTORY_MUSIC, Environment.DIRECTORY_PODCASTS, Environment.DIRECTORY_RINGTONES, Environment.DIRECTORY_ALARMS, Environment.DIRECTORY_NOTIFICATIONS, Environment.DIRECTORY_PICTURES, Environment.DIRECTORY_MOVIES, Environment.DIRECTORY_DOWNLOADS, Environment.DIRECTORY_DCIM, "Documents"};

    public static void install() {
        Log.i(TAG, "install; ");
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                String str = TAG;
                Log.i(str, "install; externalStorageDirectory: " + externalStorageDirectory);
                if (externalStorageDirectory != null) {
                    String externalStoragePath = externalStorageDirectory.getPath();
                    if (!externalStoragePath.startsWith("/sdcard") && !externalStoragePath.startsWith("/mnt/sdcard") && !externalStoragePath.startsWith("/storage/emulated/0")) {
                        sExternalStoragePath = externalStoragePath + "/";
                    }
                }
                String externalStoragePath2 = TAG;
                Log.i(externalStoragePath2, "install; sExternalStoragePath: " + sExternalStoragePath);
                FilenameFilter filenameFilter = new FilenameFilter() { // from class: com.applisto.appcloner.classes.secondary.DisablePhotoMediaAccess.1
                    @Override // java.io.FilenameFilter
                    public boolean accept(File dir, String name) {
                        String name2;
                        int pos;
                        if (name != null) {
                            if (name.startsWith("/sdcard/")) {
                                return accept(name.substring(8));
                            }
                            if (name.startsWith("/mnt/sdcard/")) {
                                return accept(name.substring(12));
                            }
                            if (!name.startsWith("/storage/emulated/0/")) {
                                if (DisablePhotoMediaAccess.sExternalStoragePath != null && name.startsWith(DisablePhotoMediaAccess.sExternalStoragePath)) {
                                    return accept(name.substring(DisablePhotoMediaAccess.sExternalStoragePath.length()));
                                }
                                if (name.startsWith("/storage/") && (pos = (name2 = name.substring(9)).indexOf(47)) != -1) {
                                    return accept(name2.substring(pos + 1));
                                }
                                return true;
                            }
                            return accept(name.substring(20));
                        }
                        return true;
                    }

                    private boolean accept(String name) {
                        String[] strArr;
                        for (String dir : DisablePhotoMediaAccess.STANDARD_DIRECTORIES) {
                            if (name.startsWith(dir)) {
                                return false;
                            }
                        }
                        return true;
                    }
                };
                Class<?> clazz = Class.forName("com.applisto.appcloner.classes.AppClonerNative");
                Method m = clazz.getMethod("registerFilenameFilter", FilenameFilter.class);
                m.invoke(null, filenameFilter);
            }
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }
}
