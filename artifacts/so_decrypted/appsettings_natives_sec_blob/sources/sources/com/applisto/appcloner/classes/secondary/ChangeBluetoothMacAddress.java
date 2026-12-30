package com.applisto.appcloner.classes.secondary;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.SecureSettingsHook;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import java.util.Random;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ChangeBluetoothMacAddress {
    private static final String TAG = ChangeBluetoothMacAddress.class.getSimpleName();
    private static String sMacAddress;

    public void install(Context context, String changeBluetoothMacAddress, String customBluetoothMacAddress, int seed) {
        String str = TAG;
        Log.i(str, "install; changeBluetoothMacAddress: " + changeBluetoothMacAddress + ", customBluetoothMacAddress: " + customBluetoothMacAddress + ", seed: " + seed);
        if ("HIDE".equals(changeBluetoothMacAddress)) {
            sMacAddress = getDefaultMacAddress();
        } else if ("RANDOM".equals(changeBluetoothMacAddress)) {
            sMacAddress = getRandomMacAddress(context, seed);
        } else {
            sMacAddress = customBluetoothMacAddress;
        }
        String str2 = TAG;
        Log.i(str2, "install; sMacAddress: " + sMacAddress);
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
        SecureSettingsHook.getInstance(context).setValue("bluetooth_address", sMacAddress);
    }

    private String getDefaultMacAddress() {
        return "02:00:00:00:00:00";
    }

    private String getRandomMacAddress(Context context, int seed) {
        String baseHashString = seed == 0 ? ChangeAndroidId.getBaseHashString(context) : Integer.toString(seed);
        Log.i(TAG, "getRandomMacAddress; baseHashString: " + baseHashString);
        Random random = new Random((long) baseHashString.hashCode());
        byte[] bytes = new byte[6];
        random.nextBytes(bytes);
        StringBuilder buf = new StringBuilder();
        for (byte b : bytes) {
            if (buf.length() > 0) {
                buf.append(':');
            }
            buf.append(String.format("%02X", Byte.valueOf(b)));
        }
        return buf.toString();
    }

    @HookClass(BluetoothAdapter.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethod("getAddress")
        public static String getAddressHook(Object thiz) {
            Log.i(ChangeBluetoothMacAddress.TAG, "getAddress; ");
            return ChangeBluetoothMacAddress.sMacAddress;
        }
    }
}
