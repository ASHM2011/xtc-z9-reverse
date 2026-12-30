package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.SystemPropertiesOverride;
import java.lang.reflect.Field;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class BuildProps {
    private static final String TAG = BuildProps.class.getSimpleName();

    public static void install(Context context, String manufacturer, String brand, String model, String product, String device, String board, String hardware, String bootloader, String fingerprint) {
        String str = TAG;
        Log.i(str, "install; manufacturer: " + manufacturer + ", brand: " + brand + ", model: " + model + ", product: " + product + ", device: " + device + ", board: " + board + ", hardware: " + hardware + ", bootloader: " + bootloader + ", fingerprint: " + fingerprint);
        setBuildProp("MANUFACTURER", "ro.product.manufacturer", manufacturer);
        setBuildProp("BRAND", "ro.product.brand", brand);
        setBuildProp("MODEL", "ro.product.model", model);
        setBuildProp("PRODUCT", "ro.product.name", product);
        setBuildProp("DEVICE", "ro.product.device", device);
        setBuildProp("BOARD", "ro.product.board", board);
        setBuildProp("HARDWARE", "ro.hardware", hardware);
        setBuildProp("BOOTLOADER", "ro.bootloader", bootloader);
        setBuildProp("FINGERPRINT", "ro.build.fingerprint", fingerprint);
    }

    public static void setBuildProp(String fieldName, String key, String value) {
        String str = TAG;
        Log.i(str, "setBuildProp; fieldName: " + fieldName + ", key: " + key + ", value: " + value);
        if (!TextUtils.isEmpty(value)) {
            try {
                Field f = Build.class.getField(fieldName);
                f.setAccessible(true);
                f.set(null, value);
            } catch (Exception e) {
                Log.w(TAG, e);
            }
            SystemPropertiesOverride.overrideSystemProperty(key, value);
        }
    }
}
