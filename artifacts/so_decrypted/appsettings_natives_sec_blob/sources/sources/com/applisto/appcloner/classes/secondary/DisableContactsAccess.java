package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisableContactsAccess {
    private static final String TAG = DisableContactsAccess.class.getSimpleName();

    public void init(Context context) {
        Log.i(TAG, "init; ");
        try {
            new DisableContentProviderAccess() { // from class: com.applisto.appcloner.classes.secondary.DisableContactsAccess.1
                @Override // com.applisto.appcloner.classes.secondary.DisableContentProviderAccess
                protected boolean accept(List<String> names) {
                    return names.contains("contacts") || names.contains("com.android.contacts");
                }
            }.init();
            Log.i(TAG, "init; DisableContactsAccess installed");
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }
}
