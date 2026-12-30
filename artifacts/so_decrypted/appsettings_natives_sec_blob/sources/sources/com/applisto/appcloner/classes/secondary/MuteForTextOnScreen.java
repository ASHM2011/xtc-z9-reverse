package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.media.AudioManager;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class MuteForTextOnScreen extends ActivityViewVisitorLifecycleListener {
    private static final String TAG = MuteForTextOnScreen.class.getSimpleName();
    private Context mContext;
    private boolean mFound;
    private Boolean mMute;
    private String[] mStrings;
    private Properties mStringsProperties;

    public void install(Context context, String strings, Properties stringsProperties) {
        String str = TAG;
        Log.i(str, "install; strings: " + strings);
        this.mContext = context;
        this.mStrings = strings.split(",");
        int i = 0;
        while (true) {
            String[] strArr = this.mStrings;
            if (i < strArr.length) {
                strArr[i] = strArr[i].trim().toLowerCase();
                i++;
            } else {
                this.mStringsProperties = stringsProperties;
                init();
                return;
            }
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener
    protected void beforeProcessViews() {
        this.mFound = false;
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener
    protected boolean processView(View v) {
        String[] strArr;
        if ((v instanceof TextView) && v.getVisibility() == 0) {
            TextView textView = (TextView) v;
            CharSequence text = textView.getText();
            if (text != null) {
                String s = text.toString().toLowerCase();
                for (String string : this.mStrings) {
                    if (string.length() > 0 && s.contains(string)) {
                        Log.i(TAG, "processView; text: " + ((Object) text) + ", string: " + string);
                        this.mFound = true;
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener
    protected void afterProcessViews() {
        if (this.mFound) {
            mute();
        } else {
            unMute();
        }
    }

    private void mute() {
        Log.i(TAG, "mute; ");
        Boolean bool = this.mMute;
        if (bool == null || !bool.booleanValue()) {
            try {
                AudioManager audioManager = (AudioManager) this.mContext.getSystemService("audio");
                if (audioManager != null) {
                    audioManager.setStreamMute(3, true);
                    if (this.mMute != null) {
                        Toast.makeText(this.mContext, this.mStringsProperties.getProperty("mute_on_start_muted_message"), 0).show();
                    }
                }
            } catch (Exception e) {
                Log.w(TAG, e);
                Toast.makeText(this.mContext, this.mStringsProperties.getProperty("mute_on_start_muted_error_message"), 1).show();
            }
            this.mMute = true;
        }
    }

    private void unMute() {
        Boolean bool = this.mMute;
        if (bool == null || bool.booleanValue()) {
            try {
                AudioManager audioManager = (AudioManager) this.mContext.getSystemService("audio");
                if (audioManager != null) {
                    audioManager.setStreamMute(3, false);
                    if (this.mMute != null) {
                        Toast.makeText(this.mContext, this.mStringsProperties.getProperty("mute_on_start_unmuted_message"), 0).show();
                    }
                }
            } catch (Exception e) {
                Log.w(TAG, e);
                Toast.makeText(this.mContext, this.mStringsProperties.getProperty("mute_on_start_unmuted_error_message"), 1).show();
            }
            this.mMute = false;
        }
    }
}
