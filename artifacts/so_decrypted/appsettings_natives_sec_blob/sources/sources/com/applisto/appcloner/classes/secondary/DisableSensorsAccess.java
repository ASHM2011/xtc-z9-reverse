package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorListener;
import android.hardware.SensorManager;
import android.os.Handler;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.MethodParams;
import java.util.ArrayList;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisableSensorsAccess {
    private static final String TAG = DisableSensorsAccess.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookClass(SensorManager.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @MethodParams({int.class})
        @HookMethod("getSensorList")
        public static List<Sensor> getSensorListHook(SensorManager thiz, int type) {
            String str = DisableSensorsAccess.TAG;
            Log.i(str, "getSensorListHook; type: " + type);
            return new ArrayList();
        }

        @MethodParams({int.class})
        @HookMethod("getDynamicSensorList")
        public static List<Sensor> getDynamicSensorListHook(SensorManager thiz, int type) {
            String str = DisableSensorsAccess.TAG;
            Log.i(str, "getDynamicSensorListHook; type: " + type);
            return new ArrayList();
        }

        @MethodParams({int.class})
        @HookMethod("getDefaultSensor")
        public static Sensor getDefaultSensorHook(SensorManager thiz, int type) {
            String str = DisableSensorsAccess.TAG;
            Log.i(str, "getDefaultSensorHook; type: " + type);
            return null;
        }

        @MethodParams({int.class, boolean.class})
        @HookMethod("getDefaultSensor")
        public static Sensor getDefaultSensorHook(SensorManager thiz, int type, boolean wakeUp) {
            String str = DisableSensorsAccess.TAG;
            Log.i(str, "getDefaultSensorHook; type: " + type + ", wakeUp: " + wakeUp);
            return null;
        }

        @MethodParams({SensorListener.class, int.class, int.class})
        @HookMethod("registerListener")
        public static boolean registerListenerHook(SensorManager thiz, SensorListener listener, int sensors, int rate) {
            String str = DisableSensorsAccess.TAG;
            Log.i(str, "registerListenerHook; listener: " + listener + ", sensors: " + sensors + ", rate: " + rate);
            return true;
        }

        @MethodParams({SensorListener.class, int.class})
        @HookMethod("unregisterListener")
        public static void unregisterListenerHook(SensorManager thiz, SensorListener listener, int sensors) {
            String str = DisableSensorsAccess.TAG;
            Log.i(str, "unregisterListenerHook; listener: " + listener + ", sensors: " + sensors);
        }

        @MethodParams({SensorEventListener.class, Sensor.class, int.class, Handler.class, int.class, int.class})
        @HookMethod("registerListenerImpl")
        public static boolean registerListenerImplHook(SensorManager thiz, SensorEventListener listener, Sensor sensor, int delayUs, Handler handler, int maxReportLatencyUs, int reservedFlags) {
            String str = DisableSensorsAccess.TAG;
            Log.i(str, "registerListenerImplHook; listener: " + listener + ", sensor: " + sensor + ", handler: " + handler + ", maxReportLatencyUs: " + maxReportLatencyUs + ", reservedFlags: " + reservedFlags);
            return true;
        }

        @MethodParams({SensorEventListener.class, Sensor.class})
        @HookMethod("unregisterListenerImpl")
        public static void unregisterListenerImplHook(SensorManager thiz, SensorEventListener listener, Sensor sensor) {
            String str = DisableSensorsAccess.TAG;
            Log.i(str, "unregisterListenerImplHook; listener: " + listener + ", sensor: " + sensor);
        }
    }
}
