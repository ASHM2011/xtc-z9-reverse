package com.applisto.appcloner.classes.secondary.util;

import android.content.Context;
import android.provider.Settings;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class SecureSettingsHook extends SettingsHook {
    private static SecureSettingsHook sHook;

    @Override // com.applisto.appcloner.classes.secondary.util.SettingsHook
    public /* bridge */ /* synthetic */ void setValue(String str, Object obj) {
        super.setValue(str, obj);
    }

    public static SecureSettingsHook getInstance(Context context) {
        if (sHook == null) {
            sHook = new SecureSettingsHook(context);
        }
        return sHook;
    }

    private SecureSettingsHook(Context context) {
        super(context, Settings.Secure.class);
    }
}
