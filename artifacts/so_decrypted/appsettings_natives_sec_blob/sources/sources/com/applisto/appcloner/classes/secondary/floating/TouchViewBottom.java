package com.applisto.appcloner.classes.secondary.floating;

import android.content.Context;
import android.view.View;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class TouchViewBottom extends View {
    public TouchViewBottom(Context context, FloatingWindowManager floatingWindowManager) {
        super(context);
        setOnTouchListener(new TouchListenerBottom(context, floatingWindowManager));
    }
}
