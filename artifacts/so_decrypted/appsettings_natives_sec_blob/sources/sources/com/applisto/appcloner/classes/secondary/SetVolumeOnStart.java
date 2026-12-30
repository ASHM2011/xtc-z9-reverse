package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class SetVolumeOnStart extends OnAppExitListener {
    private static final String TAG = SetVolumeOnStart.class.getSimpleName();
    private int mLevel;
    private boolean mVolumeSet;

    public void install(int level) {
        String str = TAG;
        Log.i(str, "install; level: " + level);
        this.mLevel = level;
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener, com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(Activity activity) {
        super.onActivityCreated(activity);
        if (!this.mVolumeSet) {
            setVolume(activity);
            this.mVolumeSet = true;
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener
    protected void onAppExit(Context context) {
        this.mVolumeSet = false;
    }

    private void setVolume(Context context) {
        Log.i(TAG, "setVolume; ");
        try {
            final AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager != null) {
                audioManager.setStreamMute(3, false);
                audioManager.setStreamVolume(3, this.mLevel, 0);
                Handler handler = new Handler();
                for (int n = 0; n < 5; n++) {
                    handler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$SetVolumeOnStart$nk3gnjAzcQzxzoNWueFuFCO68Ts
                        @Override // java.lang.Runnable
                        public final void run() {
                            SetVolumeOnStart.this.lambda$setVolume$0$SetVolumeOnStart(audioManager);
                        }
                    }, n * 1000);
                }
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    public /* synthetic */ void lambda$setVolume$0$SetVolumeOnStart(AudioManager audioManager) {
        try {
            audioManager.setStreamMute(3, false);
            audioManager.setStreamVolume(3, this.mLevel, 0);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
