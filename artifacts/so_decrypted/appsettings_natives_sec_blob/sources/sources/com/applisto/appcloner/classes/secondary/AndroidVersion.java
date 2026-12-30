package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.SystemPropertiesOverride;
import java.lang.reflect.Field;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class AndroidVersion {
    private static final String TAG = AndroidVersion.class.getSimpleName();

    public void init(Context context, String sdk, String sdkInt, String previewSdkInt, String codename, String incremental, String release, String baseOs, String securityPatch) {
        String str = TAG;
        Log.i(str, "init; sdk: " + sdk + ", sdkInt: " + sdkInt + ", previewSdkInt: " + previewSdkInt + ", codename: " + codename + ", incremental: " + incremental + ", release: " + release + ", baseOs: " + baseOs + ", securityPatch: " + securityPatch);
        setAndroidVersion("SDK", "ro.build.version.sdk", sdk);
        setAndroidVersionInt("SDK_INT", "ro.build.version.sdk", sdkInt);
        setAndroidVersionInt("PREVIEW_SDK_INT", "ro.build.version.preview_sdk", previewSdkInt);
        setAndroidVersion("CODENAME", "ro.build.version.codename", codename);
        setAndroidVersion("INCREMENTAL", "ro.build.version.incremental", incremental);
        setAndroidVersion("RELEASE", "ro.build.version.release", release);
        setAndroidVersion("BASE_OS", "ro.build.version.base_os", baseOs);
        setAndroidVersion("SECURITY_PATCH", "ro.build.version.security_patch", securityPatch);
    }

    private void setAndroidVersion(String fieldName, String key, String value) {
        String str = TAG;
        Log.i(str, "setAndroidVersion; fieldName: " + fieldName + ", key: " + key + ", value: " + value);
        if (!TextUtils.isEmpty(value)) {
            try {
                Field f = Build.VERSION.class.getField(fieldName);
                f.setAccessible(true);
                f.set(null, value);
            } catch (Exception e) {
                Log.w(TAG, e);
            }
            SystemPropertiesOverride.overrideSystemProperty(key, value);
        }
    }

    private void setAndroidVersionInt(String fieldName, String key, String value) {
        String str = TAG;
        Log.i(str, "setAndroidVersionInt; fieldName: " + fieldName + ", key: " + key + ", value: " + value);
        if (!TextUtils.isEmpty(value)) {
            try {
                Field f = Build.VERSION.class.getField(fieldName);
                f.setAccessible(true);
                f.set(null, Integer.valueOf(Integer.parseInt(value)));
            } catch (Exception e) {
                Log.w(TAG, e);
            }
            SystemPropertiesOverride.overrideSystemProperty(key, value);
        }
    }
}
