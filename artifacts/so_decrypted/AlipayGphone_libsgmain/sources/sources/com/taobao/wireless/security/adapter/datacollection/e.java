package com.taobao.wireless.security.adapter.datacollection;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import java.lang.reflect.Method;
import java.util.Locale;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class e {
    private static Context a;
    private static LocationManager b;

    public static Location a(String str, boolean z) {
        if (Build.VERSION.SDK_INT >= 23 && a.getApplicationInfo().targetSdkVersion >= 23) {
            try {
                if (a == null) {
                    return null;
                }
                Method method = Context.class.getMethod("checkSelfPermission", String.class);
                if (method != null) {
                    if (((Integer) method.invoke(a, "android.permission.ACCESS_FINE_LOCATION")).intValue() != 0) {
                        return null;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        try {
            LocationManager locationManager = b;
            if (locationManager == null || str == null) {
                return null;
            }
            if ((!z || !locationManager.isProviderEnabled(str)) && z) {
                return null;
            }
            return locationManager.getLastKnownLocation(str);
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static String a() {
        Location a2 = a("network", true);
        if (a2 == null) {
            a2 = a("gps", true);
        }
        if (a2 == null) {
            return null;
        }
        return String.format(Locale.US, "{\"latitude\":%.8f, \"longitude\":%.8f, \"altitude\":%.0f}", Double.valueOf(a2.getLatitude()), Double.valueOf(a2.getLongitude()), Double.valueOf(a2.getAltitude()));
    }

    public static void a(Context context) {
        if (context == null || b != null) {
            return;
        }
        try {
            b = (LocationManager) context.getSystemService("location");
            a = context;
        } catch (Throwable unused) {
        }
    }

    public static String b() {
        Location a2 = a("network", true);
        if (a2 == null) {
            a2 = a("gps", true);
        }
        if (a2 == null) {
            return null;
        }
        return String.valueOf(a2.getAccuracy());
    }

    public static String c() {
        Location a2 = a("network", true);
        if (a2 == null) {
            a2 = a("gps", true);
        }
        if (a2 == null) {
            return null;
        }
        return String.valueOf(a2.getTime());
    }
}
