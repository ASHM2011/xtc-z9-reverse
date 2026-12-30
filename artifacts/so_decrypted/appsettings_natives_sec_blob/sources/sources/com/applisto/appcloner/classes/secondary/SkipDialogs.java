package com.applisto.appcloner.classes.secondary;

import android.app.Dialog;
import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.ShowDialogHook;
import java.util.List;
import java.util.Locale;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class SkipDialogs {
    private static final String TAG = SkipDialogs.class.getSimpleName();

    public static void install(Context context, final List<String> strings) {
        String str = TAG;
        Log.i(str, "install; strings: " + strings);
        new ShowDialogHook() { // from class: com.applisto.appcloner.classes.secondary.SkipDialogs.1
            @Override // com.applisto.appcloner.classes.secondary.util.ShowDialogHook
            protected Boolean handleShowDialog(Dialog dialog) {
                String text = getAlertDialogText(dialog);
                String str2 = SkipDialogs.TAG;
                Log.i(str2, "handleShowDialog; text: " + text);
                String text2 = text.toLowerCase(Locale.ENGLISH);
                for (String string : strings) {
                    if (text2.contains(string.toLowerCase(Locale.ENGLISH))) {
                        String str3 = SkipDialogs.TAG;
                        Log.i(str3, "handleShowDialog; text: " + text2 + ", string: " + string);
                        return false;
                    }
                }
                return null;
            }
        }.install(context);
    }
}
