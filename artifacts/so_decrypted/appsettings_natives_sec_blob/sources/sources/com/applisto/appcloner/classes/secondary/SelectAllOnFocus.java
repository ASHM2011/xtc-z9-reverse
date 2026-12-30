package com.applisto.appcloner.classes.secondary;

import android.view.View;
import android.widget.EditText;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class SelectAllOnFocus extends ActivityViewVisitorLifecycleListener {
    private static final String TAG = SelectAllOnFocus.class.getSimpleName();

    public void install() {
        Log.i(TAG, "install; ");
        init();
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener
    protected boolean processView(View v) {
        if (v instanceof EditText) {
            ((EditText) v).setSelectAllOnFocus(true);
        }
        return true;
    }
}
