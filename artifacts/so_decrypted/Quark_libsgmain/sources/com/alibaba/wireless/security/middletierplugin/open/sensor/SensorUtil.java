package com.alibaba.wireless.security.middletierplugin.open.sensor;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class SensorUtil {

    /* renamed from: а  reason: contains not printable characters */
    static ISecurityGuardPlugin f252 = null;

    /* renamed from: б  reason: contains not printable characters */
    private static final int f253 = 100;

    /* renamed from: г  reason: contains not printable characters */
    static int f255;

    /* renamed from: в  reason: contains not printable characters */
    private static SensorEventWrapper[] f254 = new SensorEventWrapper[100];

    /* renamed from: д  reason: contains not printable characters */
    static SensorEventListener f256 = new C0040();

    /* renamed from: com.alibaba.wireless.security.middletierplugin.open.sensor.SensorUtil$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    static class C0040 implements SensorEventListener {
        C0040() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            float[] fArr;
            if (sensorEvent == null || (fArr = sensorEvent.values) == null || sensorEvent.sensor == null || fArr.length == 0 || SensorUtil.f255 >= 100) {
                return;
            }
            if (SensorUtil.f254[SensorUtil.f255] == null || SensorUtil.f254[SensorUtil.f255].values == null || sensorEvent.values.length > SensorUtil.f254[SensorUtil.f255].values.length) {
                SensorUtil.f254[SensorUtil.f255] = new SensorEventWrapper(sensorEvent.values.length);
            }
            SensorUtil.f254[SensorUtil.f255].accuracy = sensorEvent.accuracy;
            SensorUtil.f254[SensorUtil.f255].sensorType = sensorEvent.sensor.getType();
            SensorUtil.f254[SensorUtil.f255].timestamp = sensorEvent.timestamp;
            for (int i = 0; i < sensorEvent.values.length && i < SensorUtil.f254[SensorUtil.f255].values.length; i++) {
                SensorUtil.f254[SensorUtil.f255].values[i] = sensorEvent.values[i];
            }
            int i2 = SensorUtil.f255 + 1;
            SensorUtil.f255 = i2;
            if (i2 == 100) {
                try {
                    SensorUtil.f252.getRouter().doCommand(70603, new Object[]{100, SensorUtil.f254});
                } catch (Exception unused) {
                }
                SensorUtil.f255 = 0;
            }
        }
    }

    public static SensorEventListener getListener() {
        return f256;
    }

    public static void init(ISecurityGuardPlugin iSecurityGuardPlugin) {
        f252 = iSecurityGuardPlugin;
    }
}
