package com.taobao.wireless.security.adapter.datacollection;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class g {
    private static SensorManager a;
    private static Context b;

    public static String a() {
        List<Sensor> sensorList;
        String str = null;
        if (b != null) {
            try {
                SensorManager sensorManager = (SensorManager) b.getSystemService("sensor");
                if (sensorManager != null && (sensorList = sensorManager.getSensorList(-1)) != null && sensorList.size() > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (Sensor sensor : sensorList) {
                        sb.append(sensor.getName());
                        sb.append(sensor.getVersion());
                        sb.append(sensor.getVendor());
                    }
                    str = d.a(sb.toString());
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

    public static boolean a(int i) {
        try {
            SensorManager sensorManager = a;
            if (sensorManager != null) {
                return sensorManager.getDefaultSensor(i) != null;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String b(int i) {
        Sensor defaultSensor;
        try {
            SensorManager sensorManager = a;
            if (sensorManager == null || (defaultSensor = sensorManager.getDefaultSensor(i)) == null) {
                return null;
            }
            return defaultSensor.getName();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String c(int i) {
        Sensor defaultSensor;
        try {
            SensorManager sensorManager = a;
            if (sensorManager == null || (defaultSensor = sensorManager.getDefaultSensor(i)) == null) {
                return null;
            }
            return defaultSensor.getVendor();
        } catch (Exception unused) {
            return null;
        }
    }
}
