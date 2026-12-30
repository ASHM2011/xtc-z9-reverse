package com.applisto.appcloner.classes.secondary.util.activity;

import android.app.Activity;
import android.content.Context;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class OnAppExitListener extends CreateDestroyActivityLifecycleListener {
    protected abstract void onAppExit(Context context);

    @Override // com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener
    protected final void onCreated(Activity activity) {
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.CreateDestroyActivityLifecycleListener
    protected final void onDestroyed(Context context) {
        onAppExit(context);
    }
}
