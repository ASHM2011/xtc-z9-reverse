package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Environment;
import android.os.UserHandle;
import android.system.ErrnoException;
import android.system.StructStat;
import android.system.StructStatVfs;
import android.text.TextUtils;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import java.io.File;
import java.io.FileDescriptor;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import libcore.io.ForwardingOs;
import libcore.io.Libcore;
import libcore.io.Os;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class SandboxExternalStorage {
    private static final String TAG = SandboxExternalStorage.class.getSimpleName();

    public void init(Context context) {
        try {
            Libcore.os = new MyOs(context, Libcore.os);
            Log.i(TAG, "install; SandboxExternalStorage installed");
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    private class MyOs extends ForwardingOs {
        private static final String ENV_EXTERNAL_STORAGE = "EXTERNAL_STORAGE";
        private List<String> mExcludedPaths;
        private boolean mIgnoreReplacePath;
        private File mMkDir;
        private File mMkDir2;
        private String mNewPath;
        private String mNewPath2;
        private String mOldPath;
        private String mOldPath2;
        private String mPackageName;

        MyOs(Context context, Os os) {
            super(os);
            this.mExcludedPaths = new ArrayList();
            this.mPackageName = context.getPackageName();
            File dir = Environment.getExternalStorageDirectory();
            this.mOldPath = dir.getPath();
            this.mOldPath2 = "/sdcard";
            File newDir = new File(dir, this.mPackageName);
            this.mNewPath = newDir.getPath();
            this.mNewPath2 = "/sdcard/" + this.mPackageName;
            this.mMkDir = new File(this.mNewPath);
            this.mMkDir2 = new File(this.mNewPath2);
            mkdirs();
            addExcludedPath(Environment.DIRECTORY_MUSIC);
            addExcludedPath(Environment.DIRECTORY_PODCASTS);
            addExcludedPath(Environment.DIRECTORY_RINGTONES);
            addExcludedPath(Environment.DIRECTORY_ALARMS);
            addExcludedPath(Environment.DIRECTORY_NOTIFICATIONS);
            addExcludedPath(Environment.DIRECTORY_PICTURES);
            addExcludedPath(Environment.DIRECTORY_MOVIES);
            addExcludedPath(Environment.DIRECTORY_DOWNLOADS);
            addExcludedPath(Environment.DIRECTORY_DCIM);
            if (Build.VERSION.SDK_INT >= 19) {
                addExcludedPath(Environment.DIRECTORY_DOCUMENTS);
            }
            String str = SandboxExternalStorage.TAG;
            Log.i(str, "SandboxExternalStorageOs; mPackageName: " + this.mPackageName + ", mOldPath: " + this.mOldPath + ", mNewPath: " + this.mNewPath + ", mOldPath2: " + this.mOldPath2 + ", mNewPath2: " + this.mNewPath2 + ", mMkDir: " + this.mMkDir + ", mMkDir2: " + this.mMkDir2 + ", mExcludedPaths: " + this.mExcludedPaths);
            hookIntoEnvironmentGetExternalStorageDirectory();
            updateExternalDirs(context);
        }

        private void hookIntoEnvironmentGetExternalStorageDirectory() {
            try {
                int myUserId = ((Integer) UserHandle.class.getMethod("myUserId", new Class[0]).invoke(null, new Object[0])).intValue();
                String str = SandboxExternalStorage.TAG;
                Log.i(str, "hookIntoEnvironmentGetExternalStorageDirectory; myUserId: " + myUserId);
                Field currentUserField = Environment.class.getDeclaredField("sCurrentUser");
                currentUserField.setAccessible(true);
                final Environment.UserEnvironment originalUserEnvironment = (Environment.UserEnvironment) currentUserField.get(null);
                String str2 = SandboxExternalStorage.TAG;
                Log.i(str2, "hookIntoEnvironmentGetExternalStorageDirectory; originalUserEnvironment: " + originalUserEnvironment);
                Object newUserEnvironment = new Environment.UserEnvironment(myUserId) { // from class: com.applisto.appcloner.classes.secondary.SandboxExternalStorage.MyOs.1
                    @Override // android.os.Environment.UserEnvironment
                    public File[] getExternalDirs() {
                        File[] files = originalUserEnvironment.getExternalDirs();
                        for (int n = 0; n < files.length; n++) {
                            files[n] = new File(MyOs.this.replacePath(files[n].getPath()));
                        }
                        return files;
                    }
                };
                currentUserField.set(null, newUserEnvironment);
            } catch (Exception e) {
                Log.w(SandboxExternalStorage.TAG, e);
            }
        }

        private void updateExternalDirs(Context context) {
            try {
                try {
                    File[] obbDirs = context.getObbDirs();
                    String str = SandboxExternalStorage.TAG;
                    Log.i(str, "updateExternalDirs; obbDirs: " + Arrays.asList(obbDirs));
                } catch (Exception e) {
                    Log.w(SandboxExternalStorage.TAG, e);
                } catch (NoSuchMethodError e2) {
                }
                try {
                    File[] externalFilesDirs = context.getExternalFilesDirs(null);
                    String str2 = SandboxExternalStorage.TAG;
                    Log.i(str2, "updateExternalDirs; externalFilesDirs: " + Arrays.asList(externalFilesDirs));
                } catch (Exception e3) {
                    Log.w(SandboxExternalStorage.TAG, e3);
                } catch (NoSuchMethodError e4) {
                }
                try {
                    File[] externalCacheDirs = context.getExternalCacheDirs();
                    String str3 = SandboxExternalStorage.TAG;
                    Log.i(str3, "updateExternalDirs; externalCacheDirs: " + Arrays.asList(externalCacheDirs));
                } catch (Exception e5) {
                    Log.w(SandboxExternalStorage.TAG, e5);
                } catch (NoSuchMethodError e6) {
                }
                if (Build.VERSION.SDK_INT >= 21) {
                    File[] externalMediaDirs = context.getExternalMediaDirs();
                    String str4 = SandboxExternalStorage.TAG;
                    Log.i(str4, "updateExternalDirs; externalMediaDirs: " + Arrays.asList(externalMediaDirs));
                }
                Context application = context.getApplicationContext();
                Field baseField = ContextWrapper.class.getDeclaredField("mBase");
                baseField.setAccessible(true);
                Object contextImpl = baseField.get(application);
                updateExternalDirs(contextImpl, "mExternalObbDirs");
                updateExternalDirs(contextImpl, "mExternalFilesDirs");
                updateExternalDirs(contextImpl, "mExternalCacheDirs");
                updateExternalDirs(contextImpl, "mExternalMediaDirs");
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                String str5 = SandboxExternalStorage.TAG;
                Log.i(str5, "updateExternalDirs; externalStorageDirectory: " + externalStorageDirectory);
                File androidDir = new File(externalStorageDirectory, "Android");
                String str6 = SandboxExternalStorage.TAG;
                Log.i(str6, "updateExternalDirs; androidDir: " + androidDir);
                if (androidDir.getPath().contains(this.mPackageName) && !Utils.deleteDirectory(androidDir)) {
                    String str7 = SandboxExternalStorage.TAG;
                    Log.i(str7, "updateExternalDirs; failed to delete androidDir: " + androidDir);
                }
            } catch (Exception e7) {
                Log.w(SandboxExternalStorage.TAG, e7);
            }
        }

        private void updateExternalDirs(Object contextImpl, String fieldName) {
            try {
                Field filesField = contextImpl.getClass().getDeclaredField(fieldName);
                filesField.setAccessible(true);
                File[] files = (File[]) filesField.get(contextImpl);
                if (files != null) {
                    for (int n = 0; n < files.length; n++) {
                        String path = files[n].getPath();
                        String str = SandboxExternalStorage.TAG;
                        Log.i(str, "updateExternalDirs; path: " + path);
                        String newPath = path.replace("/" + this.mPackageName + "/Android/", "/Android/");
                        String str2 = SandboxExternalStorage.TAG;
                        Log.i(str2, "updateExternalDirs; newPath: " + newPath);
                        files[n] = new File(newPath);
                    }
                }
            } catch (NoSuchFieldException e) {
            } catch (Exception e2) {
                Log.w(SandboxExternalStorage.TAG, e2);
            }
        }

        private void addExcludedPath(String type) {
            try {
                String path = Environment.getExternalStoragePublicDirectory(type).getPath();
                if (!TextUtils.isEmpty(path)) {
                    this.mExcludedPaths.add(path);
                }
            } catch (Exception e) {
                Log.w(SandboxExternalStorage.TAG, e);
            }
        }

        private void mkdirs() {
            File file = this.mMkDir;
            if (file != null && mkdir(file)) {
                this.mMkDir = null;
            }
            File file2 = this.mMkDir2;
            if (file2 != null && mkdir(file2)) {
                this.mMkDir2 = null;
            }
        }

        private boolean mkdir(File mkDir) {
            try {
                if ((mkDir.exists() && mkDir.isDirectory()) || mkDir.mkdirs()) {
                    String str = SandboxExternalStorage.TAG;
                    Log.i(str, "mkdir; directory exists/created; mkDir: " + mkDir);
                    return true;
                }
            } catch (Exception e) {
                Log.w(SandboxExternalStorage.TAG, e);
            }
            String str2 = SandboxExternalStorage.TAG;
            Log.i(str2, "mkdir; directory NOT created; mMkDir: " + mkDir);
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String replacePath(String path) {
            if (this.mOldPath == null || this.mNewPath == null || path == null || this.mIgnoreReplacePath) {
                return path;
            }
            if (path.startsWith("/acct/") || path.startsWith("/vendor/")) {
                return path;
            }
            if (path.contains(this.mPackageName)) {
                return path.replace("/" + this.mPackageName + "/Android/", "/Android/");
            }
            for (String excludedPath : this.mExcludedPaths) {
                if (path.startsWith(excludedPath)) {
                    return path;
                }
            }
            this.mIgnoreReplacePath = true;
            try {
                mkdirs();
                this.mIgnoreReplacePath = false;
                String newPath = path.replace(this.mOldPath, this.mNewPath);
                if (newPath.equals(path)) {
                    newPath = newPath.replace(this.mOldPath2, this.mNewPath2);
                }
                if (!newPath.equals(path)) {
                    String str = SandboxExternalStorage.TAG;
                    Log.i(str, "replacePath; path: " + path + ", newPath: " + newPath);
                }
                return newPath;
            } catch (Throwable th) {
                this.mIgnoreReplacePath = false;
                throw th;
            }
        }

        @Override // libcore.io.ForwardingOs
        public boolean access(String path, int mode) throws ErrnoException {
            return super.access(replacePath(path), mode);
        }

        @Override // libcore.io.ForwardingOs
        public void chmod(String path, int mode) throws ErrnoException {
            super.chmod(replacePath(path), mode);
        }

        @Override // libcore.io.ForwardingOs
        public void chown(String path, int uid, int gid) throws ErrnoException {
            super.chown(replacePath(path), uid, gid);
        }

        @Override // libcore.io.ForwardingOs
        public String getenv(String name) {
            String value = super.getenv(name);
            if (ENV_EXTERNAL_STORAGE.equals(name)) {
                return value + "/" + this.mPackageName;
            }
            return value;
        }

        @Override // libcore.io.ForwardingOs
        public int getxattr(String path, String name, byte[] outValue) throws ErrnoException {
            return super.getxattr(replacePath(path), name, outValue);
        }

        @Override // libcore.io.ForwardingOs
        public void lchown(String path, int uid, int gid) throws ErrnoException {
            super.lchown(replacePath(path), uid, gid);
        }

        @Override // libcore.io.ForwardingOs
        public void link(String oldPath, String newPath) throws ErrnoException {
            super.link(replacePath(oldPath), replacePath(newPath));
        }

        @Override // libcore.io.ForwardingOs
        public StructStat lstat(String path) throws ErrnoException {
            return super.lstat(replacePath(path));
        }

        @Override // libcore.io.ForwardingOs
        public void mkdir(String path, int mode) throws ErrnoException {
            super.mkdir(replacePath(path), mode);
        }

        @Override // libcore.io.ForwardingOs
        public void mkfifo(String path, int mode) throws ErrnoException {
            super.mkfifo(replacePath(path), mode);
        }

        @Override // libcore.io.ForwardingOs
        public FileDescriptor open(String path, int flags, int mode) throws ErrnoException {
            return super.open(replacePath(path), flags, mode);
        }

        @Override // libcore.io.ForwardingOs
        public String readlink(String path) throws ErrnoException {
            return super.readlink(replacePath(path));
        }

        @Override // libcore.io.ForwardingOs
        public void remove(String path) throws ErrnoException {
            super.remove(replacePath(path));
        }

        @Override // libcore.io.ForwardingOs
        public void removexattr(String path, String name) throws ErrnoException {
            super.removexattr(replacePath(path), name);
        }

        @Override // libcore.io.ForwardingOs
        public void rename(String oldPath, String newPath) throws ErrnoException {
            super.rename(replacePath(oldPath), replacePath(newPath));
        }

        @Override // libcore.io.ForwardingOs
        public void setxattr(String path, String name, byte[] value, int flags) throws ErrnoException {
            super.setxattr(replacePath(path), name, value, flags);
        }

        @Override // libcore.io.ForwardingOs
        public StructStat stat(String path) throws ErrnoException {
            return super.stat(replacePath(path));
        }

        @Override // libcore.io.ForwardingOs
        public StructStatVfs statvfs(String path) throws ErrnoException {
            return super.statvfs(replacePath(path));
        }

        @Override // libcore.io.ForwardingOs
        public void symlink(String oldPath, String newPath) throws ErrnoException {
            super.symlink(replacePath(oldPath), replacePath(newPath));
        }

        @Override // libcore.io.ForwardingOs
        public void unlink(String pathname) throws ErrnoException {
            super.unlink(replacePath(pathname));
        }
    }
}
