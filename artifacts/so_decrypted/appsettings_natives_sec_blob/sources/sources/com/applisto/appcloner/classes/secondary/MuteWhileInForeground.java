package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ResumePauseActivityLifecycleListener;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class MuteWhileInForeground extends ResumePauseActivityLifecycleListener {
    private static final String TAG = MuteWhileInForeground.class.getSimpleName();
    private boolean mMediaVolumeSilenced;
    private Properties mStringsProperties;

    public void install(Properties stringsProperties) {
        Log.i(TAG, "install; ");
        this.mStringsProperties = stringsProperties;
        init();
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ResumePauseActivityLifecycleListener
    protected void onResumed(Activity activity) {
        if (!this.mMediaVolumeSilenced) {
            MuteOnStart.mute(activity, this.mStringsProperties, 0);
            this.mMediaVolumeSilenced = true;
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ResumePauseActivityLifecycleListener
    protected void onPaused(Context context) {
        if (this.mMediaVolumeSilenced) {
            MuteOnStart.unMute(context, this.mStringsProperties);
            this.mMediaVolumeSilenced = false;
        }
    }
}
