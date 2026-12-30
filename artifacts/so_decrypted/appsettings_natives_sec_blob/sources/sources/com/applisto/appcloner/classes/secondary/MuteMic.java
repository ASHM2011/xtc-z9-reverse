package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class MuteMic extends OnAppExitListener {
    private static final String TAG = MuteMic.class.getSimpleName();
    private int mOldMode = -2;
    private Properties mStringsProperties;

    public void install(Properties stringsProperties) {
        Log.i(TAG, "install; ");
        this.mStringsProperties = stringsProperties;
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener, com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(Activity activity) {
        super.onActivityCreated(activity);
        mute(activity);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected void onActivityTimer(Activity activity) {
        mute(activity);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener
    protected void onAppExit(Context context) {
        unmute(context);
    }

    private void mute(Context context) {
        CharSequence text;
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager != null) {
                if (this.mOldMode == -2) {
                    this.mOldMode = audioManager.getMode();
                }
                audioManager.setMode(3);
                if (!audioManager.isMicrophoneMute()) {
                    audioManager.setMicrophoneMute(true);
                    if (audioManager.isMicrophoneMute()) {
                        text = this.mStringsProperties.getProperty("mic_mute_success_message");
                    } else {
                        text = this.mStringsProperties.getProperty("mic_mute_error_message");
                    }
                    Toast.makeText(context, text, 0).show();
                }
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void unmute(Context context) {
        CharSequence text;
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager != null) {
                if (this.mOldMode != -2) {
                    audioManager.setMode(this.mOldMode);
                }
                if (audioManager.isMicrophoneMute()) {
                    audioManager.setMicrophoneMute(false);
                    if (audioManager.isMicrophoneMute()) {
                        text = this.mStringsProperties.getProperty("mic_unmute_error_message");
                    } else {
                        text = this.mStringsProperties.getProperty("mic_unmute_success_message");
                    }
                    Toast.makeText(context, text, 0).show();
                }
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
