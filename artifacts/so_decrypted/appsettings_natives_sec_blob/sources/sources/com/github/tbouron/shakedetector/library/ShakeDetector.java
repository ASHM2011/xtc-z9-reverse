package com.github.tbouron.shakedetector.library;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ShakeDetector implements SensorEventListener {
    private static final float DEFAULT_THRESHOLD_ACCELERATION = 2.0f;
    private static final int DEFAULT_THRESHOLD_SHAKE_NUMBER = 3;
    private static final int INTERVAL = 200;
    private static ShakeDetector mSensorEventListener;
    private static SensorManager mSensorManager;
    private Object mLock;
    private ArrayList<SensorBundle> mSensorBundles;
    private OnShakeListener mShakeListener;
    private float mThresholdAcceleration;
    private int mThresholdShakeNumber;

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public interface OnShakeListener {
        void OnShake();
    }

    public static boolean create(Context context, OnShakeListener listener) {
        if (context == null) {
            throw new IllegalArgumentException("Context must not be null");
        }
        if (mSensorManager == null) {
            mSensorManager = (SensorManager) context.getSystemService("sensor");
        }
        mSensorEventListener = new ShakeDetector(listener);
        SensorManager sensorManager = mSensorManager;
        return sensorManager.registerListener(mSensorEventListener, sensorManager.getDefaultSensor(1), 1);
    }

    public static boolean start() {
        ShakeDetector shakeDetector;
        SensorManager sensorManager = mSensorManager;
        if (sensorManager != null && (shakeDetector = mSensorEventListener) != null) {
            return sensorManager.registerListener(shakeDetector, sensorManager.getDefaultSensor(1), 1);
        }
        return false;
    }

    public static void stop() {
        SensorManager sensorManager = mSensorManager;
        if (sensorManager != null) {
            sensorManager.unregisterListener(mSensorEventListener);
        }
    }

    public static void destroy() {
        mSensorManager = null;
        mSensorEventListener = null;
    }

    public static void updateConfiguration(float sensibility, int shakeNumber) {
        mSensorEventListener.setConfiguration(sensibility, shakeNumber);
    }

    private ShakeDetector(OnShakeListener listener) {
        if (listener == null) {
            throw new IllegalArgumentException("Shake listener must not be null");
        }
        this.mShakeListener = listener;
        this.mSensorBundles = new ArrayList<>();
        this.mLock = new Object();
        this.mThresholdAcceleration = DEFAULT_THRESHOLD_ACCELERATION;
        this.mThresholdShakeNumber = 3;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorBundle sensorBundle = new SensorBundle(sensorEvent.values[0], sensorEvent.values[1], sensorEvent.values[2], sensorEvent.timestamp);
        synchronized (this.mLock) {
            if (this.mSensorBundles.size() == 0) {
                this.mSensorBundles.add(sensorBundle);
            } else if (sensorBundle.getTimestamp() - this.mSensorBundles.get(this.mSensorBundles.size() - 1).getTimestamp() > 200) {
                this.mSensorBundles.add(sensorBundle);
            }
        }
        performCheck();
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    private void setConfiguration(float sensibility, int shakeNumber) {
        this.mThresholdAcceleration = sensibility;
        this.mThresholdShakeNumber = shakeNumber;
        synchronized (this.mLock) {
            this.mSensorBundles.clear();
        }
    }

    private void performCheck() {
        synchronized (this.mLock) {
            int[] vector = {0, 0, 0};
            int[][] matrix = {new int[]{0, 0}, new int[]{0, 0}, new int[]{0, 0}};
            Iterator i$ = this.mSensorBundles.iterator();
            while (i$.hasNext()) {
                SensorBundle sensorBundle = i$.next();
                if (sensorBundle.getXAcc() > this.mThresholdAcceleration && vector[0] < 1) {
                    vector[0] = 1;
                    int[] iArr = matrix[0];
                    iArr[0] = iArr[0] + 1;
                }
                if (sensorBundle.getXAcc() < (-this.mThresholdAcceleration) && vector[0] > -1) {
                    vector[0] = -1;
                    int[] iArr2 = matrix[0];
                    iArr2[1] = iArr2[1] + 1;
                }
                if (sensorBundle.getYAcc() > this.mThresholdAcceleration && vector[1] < 1) {
                    vector[1] = 1;
                    int[] iArr3 = matrix[1];
                    iArr3[0] = iArr3[0] + 1;
                }
                if (sensorBundle.getYAcc() < (-this.mThresholdAcceleration) && vector[1] > -1) {
                    vector[1] = -1;
                    int[] iArr4 = matrix[1];
                    iArr4[1] = iArr4[1] + 1;
                }
                if (sensorBundle.getZAcc() > this.mThresholdAcceleration && vector[2] < 1) {
                    vector[2] = 1;
                    int[] iArr5 = matrix[2];
                    iArr5[0] = iArr5[0] + 1;
                }
                if (sensorBundle.getZAcc() < (-this.mThresholdAcceleration) && vector[2] > -1) {
                    vector[2] = -1;
                    int[] iArr6 = matrix[2];
                    iArr6[1] = iArr6[1] + 1;
                }
            }
            for (int[] axis : matrix) {
                for (int direction : axis) {
                    if (direction < this.mThresholdShakeNumber) {
                        return;
                    }
                }
            }
            this.mShakeListener.OnShake();
            this.mSensorBundles.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public class SensorBundle {
        private final long mTimestamp;
        private final float mXAcc;
        private final float mYAcc;
        private final float mZAcc;

        public SensorBundle(float XAcc, float YAcc, float ZAcc, long timestamp) {
            this.mXAcc = XAcc;
            this.mYAcc = YAcc;
            this.mZAcc = ZAcc;
            this.mTimestamp = timestamp;
        }

        public float getXAcc() {
            return this.mXAcc;
        }

        public float getYAcc() {
            return this.mYAcc;
        }

        public float getZAcc() {
            return this.mZAcc;
        }

        public long getTimestamp() {
            return this.mTimestamp;
        }

        public String toString() {
            return "SensorBundle{mXAcc=" + this.mXAcc + ", mYAcc=" + this.mYAcc + ", mZAcc=" + this.mZAcc + ", mTimestamp=" + this.mTimestamp + '}';
        }
    }
}
