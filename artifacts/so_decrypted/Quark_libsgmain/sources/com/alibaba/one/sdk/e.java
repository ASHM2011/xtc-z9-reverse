package com.alibaba.one.sdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public final class e {
    private static SensorManager a;
    private static Context b;

    public static String a() {
        List<Sensor> sensorList;
        Context context = b;
        String str = null;
        if (context != null) {
            try {
                SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
                if (sensorManager != null && (sensorList = sensorManager.getSensorList(-1)) != null && sensorList.size() > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (Sensor sensor : sensorList) {
                        sb.append(sensor.getName());
                        sb.append(sensor.getVersion());
                        sb.append(sensor.getVendor());
                    }
                    str = c.a(sb.toString());
                }
            } catch (Exception unused) {
            }
        }
        return str == null ? "" : str;
    }

    public static void a(Context context) {
        if (context == null || a != null) {
            return;
        }
        try {
            b = context;
            a = (SensorManager) context.getSystemService("sensor");
        } catch (Throwable unused) {
        }
    }
}
