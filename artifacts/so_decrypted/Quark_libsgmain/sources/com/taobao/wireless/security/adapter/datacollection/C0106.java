package com.taobao.wireless.security.adapter.datacollection;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import java.io.File;
/* renamed from: com.taobao.wireless.security.adapter.datacollection.б  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0106 {

    /* renamed from: а  reason: contains not printable characters */
    private static Context f620;

    @TargetApi(3)
    /* renamed from: а  reason: contains not printable characters */
    public static String m339() {
        try {
            String string = Settings.Secure.getString(f620.getContentResolver(), "android_id");
            return string != null ? string.trim() : "";
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: б  reason: contains not printable characters */
    private static String m340(File file) {
        if (file != null) {
            StatFs statFs = new StatFs(file.getPath());
            if (Build.VERSION.SDK_INT >= 18) {
                try {
                    Long l = (Long) statFs.getClass().getDeclaredMethod("getAvailableBytes", new Class[0]).invoke(statFs, new Object[0]);
                    if (l != null) {
                        return l.toString();
                    }
                    return null;
                } catch (Throwable unused) {
                    return null;
                }
            }
            long availableBlocks = statFs.getAvailableBlocks();
            long blockCount = statFs.getBlockCount();
            return (blockCount * availableBlocks) + "";
        }
        return null;
    }

    /* renamed from: в  reason: contains not printable characters */
    public static String m341() {
        try {
            File dataDirectory = Environment.getDataDirectory();
            if (dataDirectory != null && dataDirectory.getAbsolutePath().length() != 0) {
                return m340(dataDirectory);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: г  reason: contains not printable characters */
    public static void m342(Context context) {
        if (context == null || f620 != null) {
            return;
        }
        f620 = context;
    }
}
