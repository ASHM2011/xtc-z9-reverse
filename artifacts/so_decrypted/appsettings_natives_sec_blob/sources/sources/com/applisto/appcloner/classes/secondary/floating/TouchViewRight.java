package com.applisto.appcloner.classes.secondary.floating;

import android.content.Context;
import android.view.View;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class TouchViewRight extends View {
    public TouchViewRight(Context context, FloatingWindowManager floatingWindowManager) {
        super(context);
        setOnTouchListener(new TouchListenerRight(context, floatingWindowManager));
    }
}
