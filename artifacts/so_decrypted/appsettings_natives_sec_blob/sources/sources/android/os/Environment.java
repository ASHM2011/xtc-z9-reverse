package android.os;

import java.io.File;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class Environment {
    public static String DIRECTORY_MUSIC = "Music";
    public static String DIRECTORY_PODCASTS = "Podcasts";
    public static String DIRECTORY_RINGTONES = "Ringtones";
    public static String DIRECTORY_ALARMS = "Alarms";
    public static String DIRECTORY_NOTIFICATIONS = "Notifications";
    public static String DIRECTORY_PICTURES = "Pictures";
    public static String DIRECTORY_MOVIES = "Movies";
    public static String DIRECTORY_DOWNLOADS = "Download";
    public static String DIRECTORY_DCIM = "DCIM";
    public static String DIRECTORY_DOCUMENTS = "Documents";

    public static File getDataDirectory() {
        return null;
    }

    public static File getDownloadCacheDirectory() {
        return null;
    }

    public static File getExternalStorageDirectory() {
        return null;
    }

    public static File getExternalStoragePublicDirectory(String type) {
        return null;
    }

    public static String getExternalStorageState() {
        return null;
    }

    public static String getExternalStorageState(File path) {
        return null;
    }

    public static File getRootDirectory() {
        return null;
    }

    public static String getStorageState(File path) {
        return null;
    }

    public static boolean isExternalStorageEmulated() {
        return false;
    }

    public static boolean isExternalStorageEmulated(File path) {
        return false;
    }

    public static boolean isExternalStorageRemovable() {
        return false;
    }

    public static boolean isExternalStorageRemovable(File path) {
        return false;
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class UserEnvironment {
        public UserEnvironment(int userId) {
        }

        public File[] getExternalDirs() {
            return null;
        }

        @Deprecated
        public File getExternalStorageDirectory() {
            return null;
        }

        @Deprecated
        public File getExternalStoragePublicDirectory(String type) {
            return null;
        }

        public File[] buildExternalStoragePublicDirs(String type) {
            return null;
        }

        public File[] buildExternalStorageAndroidDataDirs() {
            return null;
        }

        public File[] buildExternalStorageAndroidObbDirs() {
            return null;
        }

        public File[] buildExternalStorageAppDataDirs(String packageName) {
            return null;
        }

        public File[] buildExternalStorageAppMediaDirs(String packageName) {
            return null;
        }

        public File[] buildExternalStorageAppObbDirs(String packageName) {
            return null;
        }

        public File[] buildExternalStorageAppFilesDirs(String packageName) {
            return null;
        }

        public File[] buildExternalStorageAppCacheDirs(String packageName) {
            return null;
        }
    }
}
