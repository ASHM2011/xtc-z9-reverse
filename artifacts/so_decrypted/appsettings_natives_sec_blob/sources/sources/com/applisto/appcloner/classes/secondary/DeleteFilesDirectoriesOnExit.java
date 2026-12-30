package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener;
import java.io.File;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DeleteFilesDirectoriesOnExit extends OnAppExitListener {
    private static final String TAG = DeleteFilesDirectoriesOnExit.class.getSimpleName();
    private static List<String> sPaths;

    public void install(List<String> paths) {
        String str = TAG;
        Log.i(str, "install; paths: " + paths);
        sPaths = paths;
        init();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.applisto.appcloner.classes.secondary.DeleteFilesDirectoriesOnExit$1] */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener
    protected void onAppExit(final Context context) {
        Log.i(TAG, "onAppExit; ");
        new Thread() { // from class: com.applisto.appcloner.classes.secondary.DeleteFilesDirectoriesOnExit.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                DeleteFilesDirectoriesOnExit.deleteFiles(context);
            }
        }.start();
    }

    public static void deleteFiles(final Context context) {
        try {
            if (sPaths != null) {
                int countFiles = 0;
                int countDirectories = 0;
                for (String path : sPaths) {
                    try {
                        File file = new File(path);
                        if (file.exists()) {
                            if (file.isFile()) {
                                if (Utils.deleteFile(file)) {
                                    countFiles++;
                                }
                            } else if (file.isDirectory() && Utils.deleteDirectory(file)) {
                                countDirectories++;
                            }
                        }
                    } catch (Exception e) {
                        Log.w(TAG, e);
                    }
                }
                String str = TAG;
                Log.i(str, "deleteFiles; countFiles: " + countFiles + ", countDirectories: " + countDirectories);
                if (countFiles > 0 || countDirectories > 0) {
                    final StringBuilder b = new StringBuilder();
                    if (countFiles > 0) {
                        b.append(countFiles);
                        b.append(countFiles == 1 ? " file" : " files");
                    }
                    if (countDirectories > 0) {
                        if (b.length() > 0) {
                            b.append(" and ");
                        }
                        b.append(countDirectories);
                        b.append(countDirectories == 1 ? " directory" : " directories");
                    }
                    b.append(" deleted.");
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$DeleteFilesDirectoriesOnExit$N_1xURPj-BJRizlW680kgDlMo2o
                        @Override // java.lang.Runnable
                        public final void run() {
                            DeleteFilesDirectoriesOnExit.lambda$deleteFiles$0(context, b);
                        }
                    });
                }
            }
        } catch (Exception e2) {
            Log.w(TAG, e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$deleteFiles$0(Context context, StringBuilder b) {
        try {
            Toast.makeText(context, b.toString(), 1).show();
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
