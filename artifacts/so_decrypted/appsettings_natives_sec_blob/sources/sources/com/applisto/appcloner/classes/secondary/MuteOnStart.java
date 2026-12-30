package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class MuteOnStart extends OnAppExitListener {
    private static final String TAG = MuteOnStart.class.getSimpleName();
    private boolean mMediaVolumeSilenced;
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
        if (!this.mMediaVolumeSilenced) {
            mute(activity, this.mStringsProperties, 5);
            this.mMediaVolumeSilenced = true;
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener
    protected void onAppExit(Context context) {
        this.mMediaVolumeSilenced = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void mute(Context context, Properties stringsProperties, int repeatCount) {
        Log.i(TAG, "mute; ");
        try {
            final AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager != null) {
                audioManager.setStreamMute(3, true);
                Toast.makeText(context, stringsProperties.getProperty("mute_on_start_muted_message"), 0).show();
                Handler handler = new Handler();
                for (int n = 0; n < repeatCount; n++) {
                    handler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$MuteOnStart$doXpWy1tIfCY8UFBOC5MDV6lOt8
                        @Override // java.lang.Runnable
                        public final void run() {
                            MuteOnStart.lambda$mute$0(audioManager);
                        }
                    }, n * 1000);
                }
            }
        } catch (Exception e) {
            Log.w(TAG, e);
            Toast.makeText(context, stringsProperties.getProperty("mute_on_start_muted_error_message"), 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$mute$0(AudioManager audioManager) {
        try {
            audioManager.setStreamMute(3, true);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void unMute(Context context, Properties stringsProperties) {
        Log.i(TAG, "unMute; ");
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager != null) {
                audioManager.setStreamMute(3, false);
                Toast.makeText(context, stringsProperties.getProperty("mute_on_start_unmuted_message"), 0).show();
            }
        } catch (Exception e) {
            Log.w(TAG, e);
            Toast.makeText(context, stringsProperties.getProperty("mute_on_start_unmuted_error_message"), 1).show();
        }
    }
}
