package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.BackKeyHandler;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class PressBackAgainToExit extends BackKeyHandler {
    private static final String TAG = PressBackAgainToExit.class.getSimpleName();
    private Context mContext;
    private Properties mStringsProperties;
    private long mTimestamp;
    private Toast mToast;

    public void install(Context context, Properties stringsProperties) {
        Log.i(TAG, "install; ");
        this.mContext = context;
        this.mStringsProperties = stringsProperties;
        init();
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.BackKeyHandler
    protected boolean handleBackPressed(Activity activity) {
        long timestamp = System.currentTimeMillis();
        try {
            if (timestamp - this.mTimestamp > 1000) {
                Log.i(TAG, "invoke; intercept finishActivity");
                showToast();
                return false;
            }
            this.mTimestamp = timestamp;
            return true;
        } finally {
            this.mTimestamp = timestamp;
        }
    }

    private void showToast() {
        Toast toast = this.mToast;
        if (toast != null) {
            try {
                toast.cancel();
            } catch (Throwable th) {
            }
        }
        try {
            this.mToast = Toast.makeText(this.mContext, this.mStringsProperties.getProperty("press_back_again_to_exit_toast_message"), 0);
            this.mToast.show();
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }
}
