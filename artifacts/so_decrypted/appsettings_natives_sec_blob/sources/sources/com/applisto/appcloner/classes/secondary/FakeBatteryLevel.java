package com.applisto.appcloner.classes.secondary;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.PowerManager;
import com.applisto.appcloner.classes.secondary.FakeBatteryLevel;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.RegisterReceiverHook;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class FakeBatteryLevel {
    private static final String TAG = FakeBatteryLevel.class.getSimpleName();
    private static int sBatteryLevel;
    private static Intent sBatteryStatus;

    public static void install(Context context, int batteryLevel, boolean hidePowerSavingMode) {
        String str = TAG;
        Log.i(str, "install; batteryLevel: " + batteryLevel + ", hidePowerSavingMode: " + hidePowerSavingMode);
        sBatteryLevel = batteryLevel;
        try {
            sBatteryStatus = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Exception e) {
            Log.w(TAG, e);
        }
        new AnonymousClass1(context).install(context);
        if (hidePowerSavingMode) {
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook.class);
        }
        Log.i(TAG, "install; hooks installed");
    }

    /* renamed from: com.applisto.appcloner.classes.secondary.FakeBatteryLevel$1  reason: invalid class name */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    static class AnonymousClass1 extends RegisterReceiverHook {
        final /* synthetic */ Context val$context;

        AnonymousClass1(Context context) {
            this.val$context = context;
        }

        @Override // com.applisto.appcloner.classes.secondary.util.RegisterReceiverHook
        protected boolean onInterceptRegisterReceiver(AtomicReference<BroadcastReceiver> receiverRef, AtomicReference<IntentFilter> filterRef, AtomicReference<Intent> intentRef) {
            Intent i;
            final BroadcastReceiver receiver = receiverRef.get();
            IntentFilter filter = filterRef.get();
            String str = FakeBatteryLevel.TAG;
            Log.i(str, "onInterceptRegisterReceiver; filter: " + filter);
            if (filter != null) {
                for (int n = 0; n < filter.countActions(); n++) {
                    String action = filter.getAction(n);
                    if ("android.intent.action.BATTERY_LOW".equals(action)) {
                        Log.i(FakeBatteryLevel.TAG, "onInterceptRegisterReceiver; ignoring registering ACTION_BATTERY_LOW receiver");
                        return true;
                    } else if ("android.intent.action.BATTERY_CHANGED".equals(action)) {
                        Log.i(FakeBatteryLevel.TAG, "onInterceptRegisterReceiver; ignoring registering ACTION_BATTERY_CHANGED receiver");
                        if (receiver != null) {
                            Handler handler = new Handler();
                            final Context context = this.val$context;
                            handler.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$FakeBatteryLevel$1$wBMpS9VGj4w948OaDkjbAtIm4Bc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    FakeBatteryLevel.AnonymousClass1.lambda$onInterceptRegisterReceiver$0(receiver, context);
                                }
                            });
                        }
                        if (FakeBatteryLevel.sBatteryStatus != null) {
                            i = new Intent(FakeBatteryLevel.sBatteryStatus);
                        } else {
                            i = new Intent("android.intent.action.BATTERY_CHANGED");
                        }
                        i.putExtra("level", FakeBatteryLevel.sBatteryLevel);
                        i.putExtra("scale", 100);
                        intentRef.set(i);
                        return true;
                    }
                }
                return false;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onInterceptRegisterReceiver$0(BroadcastReceiver receiver, Context context) {
            Intent i = FakeBatteryLevel.sBatteryStatus != null ? new Intent(FakeBatteryLevel.sBatteryStatus) : new Intent("android.intent.action.BATTERY_CHANGED");
            i.putExtra("level", FakeBatteryLevel.sBatteryLevel);
            i.putExtra("scale", 100);
            receiver.onReceive(context, i);
        }
    }

    @HookClass(PowerManager.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethod("isPowerSaveMode")
        public static boolean isPowerSaveModeHook(PowerManager thiz) {
            Log.i(FakeBatteryLevel.TAG, "isPowerSaveModeHook; ");
            return false;
        }

        @HookMethod("getLocationPowerSaveMode")
        public static int getLocationPowerSaveModeHook(PowerManager thiz) {
            Log.i(FakeBatteryLevel.TAG, "getLocationPowerSaveModeHook; ");
            return 0;
        }
    }
}
