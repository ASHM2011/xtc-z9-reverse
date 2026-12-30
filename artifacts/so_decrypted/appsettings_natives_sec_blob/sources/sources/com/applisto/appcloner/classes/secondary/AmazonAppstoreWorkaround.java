package com.applisto.appcloner.classes.secondary;

import android.app.Dialog;
import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.ShowDialogHook;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class AmazonAppstoreWorkaround {
    private static final String TAG = AmazonAppstoreWorkaround.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        new ShowDialogHook() { // from class: com.applisto.appcloner.classes.secondary.AmazonAppstoreWorkaround.1
            @Override // com.applisto.appcloner.classes.secondary.util.ShowDialogHook
            protected Boolean handleShowDialog(Dialog dialog) {
                StackTraceElement[] stackTraceElements = new Exception().getStackTrace();
                for (int i = 0; i < stackTraceElements.length && i < 10; i++) {
                    StackTraceElement stackTraceElement = stackTraceElements[i];
                    String className = stackTraceElement.getClassName();
                    if (className.contains("com.amazon.android.framework.prompt.Prompt")) {
                        Log.i(AmazonAppstoreWorkaround.TAG, "handleShowDialog; skipping show dialog");
                        return false;
                    }
                }
                return null;
            }
        }.install(context);
    }
}
