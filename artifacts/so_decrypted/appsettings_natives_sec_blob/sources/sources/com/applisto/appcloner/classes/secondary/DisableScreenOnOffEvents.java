package com.applisto.appcloner.classes.secondary;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.RegisterReceiverHook;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisableScreenOnOffEvents {
    private static final String TAG = DisableScreenOnOffEvents.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        new RegisterReceiverHook() { // from class: com.applisto.appcloner.classes.secondary.DisableScreenOnOffEvents.1
            @Override // com.applisto.appcloner.classes.secondary.util.RegisterReceiverHook
            protected boolean onInterceptRegisterReceiver(AtomicReference<BroadcastReceiver> receiverRef, AtomicReference<IntentFilter> filterRef, AtomicReference<Intent> intentRef) {
                IntentFilter filter = filterRef.get();
                if (filter != null) {
                    disableActions(filter, Arrays.asList("android.intent.action.SCREEN_OFF", "android.intent.action.SCREEN_ON", "android.intent.action.USER_PRESENT"));
                }
                return false;
            }
        }.install(context);
    }
}
