package com.applisto.appcloner.classes.secondary;

import android.view.View;
import android.widget.EditText;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisableFullscreenEditing extends ActivityViewVisitorLifecycleListener {
    private static final String TAG = DisableFullscreenEditing.class.getSimpleName();

    public void install() {
        Log.i(TAG, "install; ");
        init();
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener
    protected boolean processView(View v) {
        if (v instanceof EditText) {
            EditText editText = (EditText) v;
            editText.setImeOptions(editText.getImeOptions() | 268435456 | 33554432);
            return true;
        }
        return true;
    }
}
