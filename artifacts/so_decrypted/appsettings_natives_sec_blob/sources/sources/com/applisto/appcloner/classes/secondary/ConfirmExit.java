package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.DialogInterface;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.BackKeyHandler;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ConfirmExit extends BackKeyHandler {
    private static final String TAG = ConfirmExit.class.getSimpleName();
    private Properties mStringsProperties;

    public void install(Properties stringsProperties) {
        Log.i(TAG, "install; ");
        this.mStringsProperties = stringsProperties;
        init();
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.BackKeyHandler
    protected boolean handleBackPressed(final Activity activity) {
        if (activity != null) {
            String appName = Utils.getAppName(activity);
            Utils.getDialogBuilder(activity).setMessage(this.mStringsProperties.getProperty("confirm_exit_app_message").replace("%s", appName)).setPositiveButton(17039370, new DialogInterface.OnClickListener() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$ConfirmExit$tbgpUFqnJu3qS463LSdkwcuxNQs
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    activity.finish();
                }
            }).setNegativeButton(17039360, (DialogInterface.OnClickListener) null).show();
            return false;
        }
        return true;
    }
}
