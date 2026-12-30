package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.media.MediaRecorder;
import android.os.Build;
import android.os.Handler;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.ResumePauseActivityLifecycleListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class SneezeToExit extends ResumePauseActivityLifecycleListener {
    private static final String PERMISSION = "android.permission.RECORD_AUDIO";
    private static final String TAG = SneezeToExit.class.getSimpleName();
    private Context mContext;
    private final Handler mHandler = new Handler();
    private MediaRecorder mRecorder;
    private int mSneezeToExitThreshold;
    private boolean mStarted;

    public void install(Context context, int sneezeToExitThreshold) {
        String str = TAG;
        Log.i(str, "install; sneezeToExitThreshold: " + sneezeToExitThreshold);
        this.mContext = context;
        this.mSneezeToExitThreshold = (sneezeToExitThreshold * 32767) / 100;
        String str2 = TAG;
        Log.i(str2, "install; this.mSneezeToExitThreshold: " + this.mSneezeToExitThreshold);
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityCreated; activity: " + activity);
        if (Build.VERSION.SDK_INT < 23 || activity.checkSelfPermission(PERMISSION) == 0) {
            return;
        }
        activity.requestPermissions(new String[]{PERMISSION}, 0);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ResumePauseActivityLifecycleListener
    protected void onResumed(Activity activity) {
        Log.i(TAG, "onResumed; ");
        start();
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ResumePauseActivityLifecycleListener
    protected void onPaused(Context context) {
        Log.i(TAG, "onPaused; ");
        stop();
    }

    private void start() {
        Log.i(TAG, "start; ");
        if (!this.mStarted) {
            try {
                Runnable runnable = new Runnable() { // from class: com.applisto.appcloner.classes.secondary.SneezeToExit.1
                    @Override // java.lang.Runnable
                    public void run() {
                        int maxAmplitude;
                        SneezeToExit.this.initRecorder();
                        try {
                            if (SneezeToExit.this.mRecorder != null && (maxAmplitude = SneezeToExit.this.mRecorder.getMaxAmplitude()) > SneezeToExit.this.mSneezeToExitThreshold) {
                                String str = SneezeToExit.TAG;
                                Log.i(str, "run; killing app processes; maxAmplitude: " + maxAmplitude);
                                Utils.killAppProcesses(SneezeToExit.this.mContext);
                            }
                        } catch (Exception e) {
                            Log.w(SneezeToExit.TAG, e);
                        }
                        SneezeToExit.this.mHandler.postDelayed(this, 100L);
                    }
                };
                runnable.run();
                this.mStarted = true;
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
    }

    private void stop() {
        Log.i(TAG, "stop; ");
        if (this.mStarted) {
            this.mHandler.removeCallbacksAndMessages(null);
            destroyRecorder();
            this.mStarted = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initRecorder() {
        if (this.mRecorder == null) {
            try {
                MediaRecorder recorder = new MediaRecorder();
                recorder.setAudioSource(1);
                recorder.setOutputFormat(1);
                recorder.setAudioEncoder(1);
                recorder.setOutputFile("/dev/null");
                recorder.prepare();
                recorder.start();
                this.mRecorder = recorder;
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
    }

    private void destroyRecorder() {
        MediaRecorder mediaRecorder = this.mRecorder;
        if (mediaRecorder != null) {
            try {
                mediaRecorder.stop();
                this.mRecorder.release();
            } catch (Exception e) {
                Log.w(TAG, e);
            }
            this.mRecorder = null;
        }
    }
}
