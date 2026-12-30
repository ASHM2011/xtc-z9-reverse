package com.applisto.appcloner.classes.secondary;

import android.app.Dialog;
import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.ShowDialogHook;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DismissableDialogs {
    private static final String TAG = DismissableDialogs.class.getSimpleName();

    public static void install(Context context, final boolean dismissable) {
        String str = TAG;
        Log.i(str, "install; dismissable: " + dismissable);
        new ShowDialogHook() { // from class: com.applisto.appcloner.classes.secondary.DismissableDialogs.1
            @Override // com.applisto.appcloner.classes.secondary.util.ShowDialogHook
            protected Boolean handleShowDialog(Dialog dialog) {
                String str2 = DismissableDialogs.TAG;
                Log.i(str2, "handleShowDialog; dismissable: " + dismissable);
                dialog.setCancelable(dismissable);
                return null;
            }
        }.install(context);
    }
}
