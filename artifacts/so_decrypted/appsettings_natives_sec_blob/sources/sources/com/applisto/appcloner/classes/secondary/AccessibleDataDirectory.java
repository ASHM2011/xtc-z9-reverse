package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class AccessibleDataDirectory extends ActivityLifecycleListener {
    private static final String TAG = AccessibleDataDirectory.class.getSimpleName();
    private Context mContext;

    public void install(Context context) {
        this.mContext = context;
        Log.i(TAG, "install; ");
        init();
        makeAccessible();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityResumed(Activity activity) {
        makeAccessible();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityPaused(Activity activity) {
        makeAccessible();
    }

    private void makeAccessible() {
        Log.i(TAG, "makeAccessible; ");
        long ts = System.currentTimeMillis();
        List<File> excludedFiles = new ArrayList<>();
        try {
            File file = this.mContext.getFilesDir().getParentFile();
            makeAccessible(file, excludedFiles);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
        try {
            File file2 = this.mContext.getFilesDir().getParentFile();
            chmod(true, "777", file2.getCanonicalPath());
        } catch (Exception e2) {
            Log.w(TAG, e2);
        }
        try {
            StringBuilder b = new StringBuilder();
            for (File excludedFile : excludedFiles) {
                if (b.length() > 0) {
                    b.append(' ');
                }
                b.append(excludedFile.getCanonicalPath());
            }
            chmod(false, "600", b.toString());
        } catch (Exception e3) {
            Log.w(TAG, e3);
        }
        String str = TAG;
        Log.i(str, "makeAccessible; took: " + (System.currentTimeMillis() - ts) + " millis");
    }

    private void chmod(boolean recursive, String mode, String path) throws IOException, InterruptedException {
        StringBuilder sb = new StringBuilder();
        sb.append("chmod ");
        sb.append(recursive ? "-R " : "");
        sb.append(mode);
        sb.append(" ");
        sb.append(path);
        String cmd = sb.toString();
        String str = TAG;
        Log.i(str, "makeAccessible; cmd: " + cmd);
        Process exec = Runtime.getRuntime().exec(cmd);
        String errorStream = Utils.toString(exec.getErrorStream(), true);
        if (!TextUtils.isEmpty(errorStream)) {
            String str2 = TAG;
            Log.w(str2, "makeAccessible: " + errorStream);
        }
        int exitCode = exec.waitFor();
        exec.destroy();
        String str3 = TAG;
        Log.i(str3, "makeAccessible; exitCode: " + exitCode);
    }

    private static void makeAccessible(File file, List<File> excludedFiles) {
        File[] files;
        if (file != null) {
            if (file.getName().startsWith("cloneSettings_")) {
                excludedFiles.add(file);
                return;
            }
            Log.i(TAG, "makeAccessible; file: " + file);
            if (!file.setReadable(true, false)) {
                Log.i(TAG, "makeAccessible; failed to make readable; file: " + file);
            }
            if (!file.setWritable(true, false)) {
                Log.i(TAG, "makeAccessible; failed to make writable; file: " + file);
            }
            if (file.isDirectory() && (files = file.listFiles()) != null) {
                for (File f : files) {
                    makeAccessible(f, excludedFiles);
                }
            }
        }
    }
}
