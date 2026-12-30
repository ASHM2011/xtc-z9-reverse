package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.GlobalSettingsHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.SecureSettingsHook;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class HideDeveloperMode {
    private static final String TAG = HideDeveloperMode.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        SecureSettingsHook secureSettingsHook = SecureSettingsHook.getInstance(context);
        GlobalSettingsHook globalSettingsHook = GlobalSettingsHook.getInstance(context);
        secureSettingsHook.setValue("development_settings_enabled", "0");
        globalSettingsHook.setValue("development_settings_enabled", "0");
        secureSettingsHook.setValue("adb_enabled", "0");
        globalSettingsHook.setValue("adb_enabled", "0");
    }
}
