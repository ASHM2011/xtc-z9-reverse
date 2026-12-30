package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class VolumeRockerLocker extends ActivityLifecycleListener {
    private static final String TAG = VolumeRockerLocker.class.getSimpleName();
    private String mVolumeRockerLocker;

    public void init(Context context, String volumeRockerLocker) {
        String str = TAG;
        Log.i(str, "init; volumeRockerLocker: " + volumeRockerLocker);
        this.mVolumeRockerLocker = volumeRockerLocker;
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(Activity activity) {
        try {
            Integer stream = getStream(this.mVolumeRockerLocker);
            String str = TAG;
            Log.i(str, "onActivityCreated; setVolumeControlStream; stream: " + stream);
            if (stream != null) {
                activity.setVolumeControlStream(stream.intValue());
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Integer getStream(String volumeRockerLocker) {
        if ("MEDIA".equals(volumeRockerLocker)) {
            return 3;
        }
        if ("RINGTONE".equals(volumeRockerLocker)) {
            return 2;
        }
        if ("NOTIFICATIONS".equals(volumeRockerLocker)) {
            return 5;
        }
        if ("SYSTEM".equals(volumeRockerLocker)) {
            return 1;
        }
        if ("ALARM".equals(volumeRockerLocker)) {
            return 4;
        }
        return null;
    }
}
