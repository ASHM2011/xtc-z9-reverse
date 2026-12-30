package com.applisto.appcloner.classes.secondary;

import android.view.View;
import android.widget.EditText;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class LongPressToRevealPassword extends ActivityViewVisitorLifecycleListener {
    private static final int KEY_TAG = 346548923;
    private static final String TAG = LongPressToRevealPassword.class.getSimpleName();
    private View.OnLongClickListener mRevealLongClickListener = new View.OnLongClickListener() { // from class: com.applisto.appcloner.classes.secondary.LongPressToRevealPassword.1
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            EditText editText = (EditText) v;
            int inputType = editText.getInputType();
            editText.setTag(LongPressToRevealPassword.KEY_TAG, Integer.valueOf(inputType));
            editText.setInputType((inputType & (-129) & (-17) & (-225)) | 144);
            editText.selectAll();
            editText.setOnLongClickListener(LongPressToRevealPassword.this.mConcealLongClickListener);
            return true;
        }
    };
    private View.OnLongClickListener mConcealLongClickListener = new View.OnLongClickListener() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$LongPressToRevealPassword$4dmomRVO-5rdaMRDLrf2j6Kz3j0
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            return LongPressToRevealPassword.this.lambda$new$0$LongPressToRevealPassword(view);
        }
    };

    public /* synthetic */ boolean lambda$new$0$LongPressToRevealPassword(View v) {
        EditText editText = (EditText) v;
        int inputType = ((Integer) editText.getTag(KEY_TAG)).intValue();
        editText.setInputType(inputType);
        editText.selectAll();
        editText.setTag(KEY_TAG, null);
        editText.setOnLongClickListener(this.mRevealLongClickListener);
        return true;
    }

    public void install() {
        Log.i(TAG, "install; ");
        init();
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener
    protected boolean processView(View v) {
        if (v instanceof EditText) {
            EditText editText = (EditText) v;
            int inputType = editText.getInputType();
            if (((inputType & 128) != 0 || (inputType & 16) != 0 || (inputType & 224) != 0) && editText.getTag(KEY_TAG) == null) {
                editText.setOnLongClickListener(this.mRevealLongClickListener);
                return true;
            }
            return true;
        }
        return true;
    }
}
