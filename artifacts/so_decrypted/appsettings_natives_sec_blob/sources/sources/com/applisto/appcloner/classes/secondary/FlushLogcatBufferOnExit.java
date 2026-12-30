package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener;
import java.lang.reflect.Method;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class FlushLogcatBufferOnExit extends OnAppExitListener {
    private static final int LOG_ID_CRASH = 4;
    private static final int LOG_ID_EVENTS = 2;
    private static final int LOG_ID_MAIN = 0;
    private static final int LOG_ID_RADIO = 1;
    private static final int LOG_ID_SYSTEM = 3;
    private static final String TAG = FlushLogcatBufferOnExit.class.getSimpleName();
    private Method mAndroidLogBufWriteMethod;
    private Properties mStringsProperties;

    public void install(Properties stringsProperties) {
        Log.i(TAG, "install; ");
        this.mStringsProperties = stringsProperties;
        try {
            Class<?> clazz = Class.forName("com.applisto.appcloner.classes.AppClonerNative");
            this.mAndroidLogBufWriteMethod = clazz.getMethod("androidLogBufWrite", Integer.TYPE, Integer.TYPE, String.class, String.class);
            init();
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.OnAppExitListener
    protected void onAppExit(Context context) {
        flushLogcatBuffer();
        Toast.makeText(context, this.mStringsProperties.getProperty("flush_logcat_buffer_flushed_message"), 1).show();
    }

    private void flushLogcatBuffer() {
        Log.i(TAG, "flushLogcatBuffer; ");
        try {
            StringBuilder b = new StringBuilder(1024);
            for (int n = 0; n < 1024; n++) {
                b.append(' ');
            }
            String msg = b.toString();
            for (int n2 = 0; n2 < 16394; n2++) {
                String tag = Integer.toString(n2);
                this.mAndroidLogBufWriteMethod.invoke(null, 0, 6, tag, msg);
                this.mAndroidLogBufWriteMethod.invoke(null, 1, 6, tag, msg);
                this.mAndroidLogBufWriteMethod.invoke(null, 2, 6, tag, msg);
                this.mAndroidLogBufWriteMethod.invoke(null, 3, 6, tag, msg);
                this.mAndroidLogBufWriteMethod.invoke(null, 4, 6, tag, msg);
            }
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }
}
