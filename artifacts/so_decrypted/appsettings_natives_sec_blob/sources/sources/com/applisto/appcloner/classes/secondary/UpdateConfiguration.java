package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import com.swift.sandhook.annotation.MethodReflectParams;
import java.lang.reflect.Method;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class UpdateConfiguration {
    private static final String TAG = UpdateConfiguration.class.getSimpleName();
    private static Integer sDensityDpi;
    private static float sFontScale;
    private static boolean sHideSimOperatorInfo;
    private static String sLanguage;

    public static void install(Context context, String language, float densityDpiScale, float fontScale, boolean hideSimOperatorInfo) {
        String str = TAG;
        Log.i(str, "install; language: " + language + ", densityDpiScale: " + densityDpiScale + ", fontScale: " + fontScale + ", hideSimOperatorInfo: " + hideSimOperatorInfo);
        sLanguage = language;
        sFontScale = fontScale;
        sHideSimOperatorInfo = hideSimOperatorInfo;
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook1.class);
        Hooking.addHookClass(Hook2.class);
        Hooking.addHookClass(Hook3.class);
        Log.i(TAG, "install; hooks installed");
        try {
            Resources resources = context.getResources();
            Configuration config = resources.getConfiguration();
            if (densityDpiScale != 1.0f && Build.VERSION.SDK_INT >= 17) {
                sDensityDpi = Integer.valueOf(Math.round(config.densityDpi * densityDpiScale));
                String str2 = TAG;
                Log.i(str2, "install; config.densityDpi: " + config.densityDpi + ", sDensityDpi: " + sDensityDpi);
            }
            setConfiguration(config);
            resources.updateConfiguration(config, resources.getDisplayMetrics());
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    @HookClass(Configuration.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @HookMethodBackup("readFromParcel")
        @MethodParams({Parcel.class})
        static Method readFromParcelBackup;
        @HookMethodBackup("readXmlAttrs")
        @MethodParams({XmlPullParser.class, Configuration.class})
        static Method readXmlAttrsBackup;
        @HookMethodBackup("setToDefaults")
        static Method setToDefaultsBackup;
        @HookMethodBackup("updateFrom")
        @MethodParams({Configuration.class})
        static Method updateFromBackup;

        @HookMethod("setToDefaults")
        public static void setToDefaultsHook(Configuration thiz) throws Throwable {
            Hooking.callInstanceOrigin(setToDefaultsBackup, thiz, new Object[0]);
            UpdateConfiguration.setConfiguration(thiz);
        }

        @MethodParams({Configuration.class})
        @HookMethod("updateFrom")
        public static int updateFromHook(Configuration thiz, Configuration delta) throws Throwable {
            int res = ((Integer) Hooking.callInstanceOrigin(updateFromBackup, thiz, new Object[]{delta})).intValue();
            UpdateConfiguration.setConfiguration(thiz);
            return res;
        }

        @MethodParams({Parcel.class})
        @HookMethod("readFromParcel")
        public static void readFromParcelHook(Configuration thiz, Parcel source) throws Throwable {
            Hooking.callInstanceOrigin(readFromParcelBackup, thiz, new Object[]{source});
            UpdateConfiguration.setConfiguration(thiz);
        }

        @MethodParams({XmlPullParser.class, Configuration.class})
        @HookMethod("readXmlAttrs")
        public static void readXmlAttrsHook(XmlPullParser parser, Configuration configOut) throws Throwable {
            Hooking.callStaticOrigin(readFromParcelBackup, new Object[]{parser, configOut});
            UpdateConfiguration.setConfiguration(configOut);
        }

        public static void readXmlAttrsHook(Class clazz, XmlPullParser parser, Configuration configOut) throws Throwable {
            readXmlAttrsHook(parser, configOut);
        }
    }

    @HookReflectClass("android.content.res.ResourcesImpl")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @HookMethodBackup("calcConfigChanges")
        @MethodParams({Configuration.class})
        static Method calcConfigChangesBackup;
        @HookMethodBackup("updateConfiguration")
        @MethodReflectParams({"android.content.res.Configuration", "android.util.DisplayMetrics", "android.content.res.CompatibilityInfo"})
        static Method updateConfigurationBackup;

        @HookMethod("updateConfiguration")
        @MethodReflectParams({"android.content.res.Configuration", "android.util.DisplayMetrics", "android.content.res.CompatibilityInfo"})
        public static void updateConfigurationHook(Object thiz, Configuration config, DisplayMetrics metrics, Object compat) throws Throwable {
            Hooking.callInstanceOrigin(updateConfigurationBackup, thiz, new Object[]{config, metrics, compat});
            UpdateConfiguration.setConfiguration(config);
        }

        @MethodParams({Configuration.class})
        @HookMethod("calcConfigChanges")
        public static int calcConfigChangesHook(Object thiz, Configuration config) throws Throwable {
            UpdateConfiguration.setConfiguration(config);
            return ((Integer) Hooking.callInstanceOrigin(calcConfigChangesBackup, thiz, new Object[]{config})).intValue();
        }
    }

    @HookClass(AssetManager.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook3 {
        @HookMethodBackup("setConfiguration")
        @MethodParams({int.class, int.class, String.class, int.class, int.class, int.class, int.class, int.class, int.class, int.class, int.class, int.class, int.class, int.class, int.class, int.class, int.class, int.class})
        static Method setConfigurationBackup;

        @MethodParams({int.class, int.class, String.class, int.class, int.class, int.class, int.class, int.class, int.class, int.class, int.class, int.class, int.class, int.class, int.class, int.class, int.class, int.class})
        @HookMethod("setConfiguration")
        public static void setConfigurationHook(AssetManager thiz, int mcc, int mnc, String locale, int orientation, int touchscreen, int density, int keyboard, int keyboardHidden, int navigation, int screenWidth, int screenHeight, int smallestScreenWidthDp, int screenWidthDp, int screenHeightDp, int screenLayout, int uiMode, int colorMode, int majorVersion) throws Throwable {
            Hooking.callInstanceOrigin(setConfigurationBackup, thiz, new Object[]{Integer.valueOf(mcc), Integer.valueOf(mnc), locale, Integer.valueOf(orientation), Integer.valueOf(touchscreen), Integer.valueOf(density), Integer.valueOf(keyboard), Integer.valueOf(keyboardHidden), Integer.valueOf(navigation), Integer.valueOf(screenWidth), Integer.valueOf(screenHeight), Integer.valueOf(smallestScreenWidthDp), Integer.valueOf(screenWidthDp), Integer.valueOf(screenHeightDp), Integer.valueOf(screenLayout), Integer.valueOf(uiMode), Integer.valueOf(colorMode), Integer.valueOf(majorVersion)});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setConfiguration(Configuration config) {
        Locale l;
        if (!TextUtils.isEmpty(sLanguage)) {
            try {
                int pos = sLanguage.indexOf("-");
                if (pos == -1) {
                    pos = sLanguage.indexOf("_");
                }
                if (pos == -1) {
                    l = new Locale(sLanguage);
                } else {
                    l = new Locale(sLanguage.substring(0, pos), sLanguage.substring(pos + 1));
                }
                Locale.setDefault(l);
                config.locale = l;
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
        if (sDensityDpi != null && Build.VERSION.SDK_INT >= 17) {
            config.densityDpi = sDensityDpi.intValue();
        }
        float f = sFontScale;
        if (f != 1.0f) {
            config.fontScale = f;
        }
        if (sHideSimOperatorInfo) {
            config.mcc = 0;
            config.mnc = 0;
        }
    }
}
