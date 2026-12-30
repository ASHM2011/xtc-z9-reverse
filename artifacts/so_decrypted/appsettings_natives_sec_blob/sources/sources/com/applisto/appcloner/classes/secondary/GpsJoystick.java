package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.GpsJoystick;
import com.applisto.appcloner.classes.secondary.util.FloatingActivityView;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import io.github.controlwear.virtual.joystick.android.JoystickView;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class GpsJoystick extends ActivityLifecycleListener {
    private static final String ACTION_COPY_GPS_JOYSTICK_LOCATION = "com.applisto.appcloner.action.COPY_GPS_JOYSTICK_LOCATION";
    private static final double EARTH_RADIUS_METERS = 6531174.4d;
    private static final int NOTIFICATION_ID = 264823215;
    private static final String TAG = GpsJoystick.class.getSimpleName();
    private static Properties sStringsProperties;
    private int mColor;
    private String mHorizontalAlignment;
    private float mMaxSpeed;
    private float mOpacity;
    private String mSize;
    private String mVerticalAlignment;
    private Handler mHandler = new Handler();
    private Map<Activity, GpsJoystickView> mViews = new HashMap();
    private Map<Activity, FloatingActivityView> mFloatingActivityViews = new HashMap();

    public void install(Context context, String horizontalAlignment, String verticalAlignment, String size, int color, float opacity, float maxSpeed, Properties stringsProperties) {
        String str = TAG;
        Log.i(str, "install; horizontalAlignment: " + horizontalAlignment + ", verticalAlignment: " + verticalAlignment + ", size: " + size + ", color: " + color + ", opacity: " + opacity + ", maxSpeed: " + maxSpeed);
        this.mHorizontalAlignment = horizontalAlignment;
        this.mVerticalAlignment = verticalAlignment;
        this.mSize = size;
        this.mColor = color;
        this.mOpacity = opacity;
        this.mMaxSpeed = maxSpeed;
        sStringsProperties = stringsProperties;
        init();
        try {
            init();
            context.registerReceiver(new CopyGpsJoystickLocationReceiver(), new IntentFilter(ACTION_COPY_GPS_JOYSTICK_LOCATION));
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityStarted(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityStarted; activity: " + activity);
        GpsJoystickView gpsJoystickView = new GpsJoystickView(activity);
        gpsJoystickView.show();
        GpsJoystickView oldGpsJoystickView = this.mViews.put(activity, gpsJoystickView);
        if (oldGpsJoystickView != null) {
            oldGpsJoystickView.hide();
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected void onActivityStopped(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityStopped; activity: " + activity);
        try {
            activity.getWindowManager();
            GpsJoystickView gpsJoystickView = this.mViews.remove(activity);
            if (gpsJoystickView != null) {
                gpsJoystickView.hide();
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public class GpsJoystickView {
        private final Activity mActivity;
        private JoystickView mView;

        GpsJoystickView(Activity activity) {
            this.mActivity = activity;
        }

        public void show() {
            String str = GpsJoystick.TAG;
            Log.i(str, "show; mActivity: " + this.mActivity);
            try {
                this.mView = new JoystickView(this.mActivity) { // from class: com.applisto.appcloner.classes.secondary.GpsJoystick.GpsJoystickView.1
                    private final int DOUBLE_TAP_TIMEOUT = ViewConfiguration.getDoubleTapTimeout();
                    private long mLastActionPointerUpTimestamp;

                    @Override // io.github.controlwear.virtual.joystick.android.JoystickView, android.view.View
                    public boolean onTouchEvent(MotionEvent event) {
                        if (event.getAction() == 1) {
                            long now = System.currentTimeMillis();
                            if (now - this.mLastActionPointerUpTimestamp < this.DOUBLE_TAP_TIMEOUT) {
                                GpsJoystickView.this.hide();
                                Toast.makeText(GpsJoystickView.this.mActivity, GpsJoystick.sStringsProperties.getProperty("gps_joystick_temporarily_hidden_message"), 1).show();
                                this.mLastActionPointerUpTimestamp = 0L;
                            } else {
                                this.mLastActionPointerUpTimestamp = now;
                            }
                        }
                        return super.onTouchEvent(event);
                    }
                };
                this.mView.setOnMoveListener(new JoystickView.OnMoveListener() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$GpsJoystick$GpsJoystickView$FuSLv-HkXEKzPUU9lAjlQojK98o
                    @Override // io.github.controlwear.virtual.joystick.android.JoystickView.OnMoveListener
                    public final void onMove(int i, int i2) {
                        GpsJoystick.GpsJoystickView.this.lambda$show$0$GpsJoystick$GpsJoystickView(i, i2);
                    }
                }, 500);
                this.mView.setButtonSizeRatio(0.2f);
                this.mView.setBackgroundSizeRatio(0.6f);
                this.mView.setBackgroundColor(GpsJoystick.this.mColor);
                this.mView.setAlpha(GpsJoystick.this.mOpacity);
                WindowManager windowManager = this.mActivity.getWindowManager();
                windowManager.addView(this.mView, getParams());
            } catch (Exception e) {
                Log.w(GpsJoystick.TAG, e);
            }
        }

        public /* synthetic */ void lambda$show$0$GpsJoystick$GpsJoystickView(int angle, int strength) {
            String str = GpsJoystick.TAG;
            Log.i(str, "show; angle: " + angle + ", strength: " + strength);
            SpoofLocation spoofLocation = SpoofLocation.INSTANCE;
            if (spoofLocation != null) {
                double[] latLng = GpsJoystick.this.destCoordsInDegrees(spoofLocation.getSpoofLocation(), (GpsJoystick.this.mMaxSpeed * (strength / 100.0f)) / 2.0f, (180 - angle) - 90);
                String str2 = GpsJoystick.TAG;
                Log.i(str2, "show; latLng: " + Arrays.toString(latLng));
                spoofLocation.setSpoofLocation(latLng[0], latLng[1]);
                spoofLocation.sendLocationUpdates(this.mActivity);
                GpsJoystick.this.showNotification(this.mActivity, latLng[0], latLng[1]);
            }
        }

        public void update(String size) {
            try {
                WindowManager windowManager = this.mActivity.getWindowManager();
                windowManager.updateViewLayout(this.mView, getParams());
            } catch (Exception e) {
                Log.w(GpsJoystick.TAG, e);
            }
        }

        private WindowManager.LayoutParams getParams() {
            int sizeDp;
            if (!"HUGE".equals(GpsJoystick.this.mSize)) {
                if (!"LARGE".equals(GpsJoystick.this.mSize)) {
                    if ("MEDIUM".equals(GpsJoystick.this.mSize)) {
                        sizeDp = Utils.dp2px(this.mActivity, 48.0f);
                    } else {
                        sizeDp = Utils.dp2px(this.mActivity, 32.0f);
                    }
                } else {
                    sizeDp = Utils.dp2px(this.mActivity, 64.0f);
                }
            } else {
                sizeDp = Utils.dp2px(this.mActivity, 112.0f);
            }
            WindowManager.LayoutParams params = new WindowManager.LayoutParams(Utils.dp2px(this.mActivity, sizeDp), Utils.dp2px(this.mActivity, sizeDp), 0, 0, 4, 40, -3);
            if (!"LEFT".equals(GpsJoystick.this.mHorizontalAlignment)) {
                if (!"CENTER".equals(GpsJoystick.this.mHorizontalAlignment)) {
                    if ("RIGHT".equals(GpsJoystick.this.mHorizontalAlignment)) {
                        params.gravity |= 5;
                    }
                } else {
                    params.gravity |= 1;
                }
            } else {
                params.gravity |= 3;
            }
            if (!"TOP".equals(GpsJoystick.this.mVerticalAlignment)) {
                if (!"CENTER".equals(GpsJoystick.this.mVerticalAlignment)) {
                    if ("BOTTOM".equals(GpsJoystick.this.mVerticalAlignment)) {
                        params.gravity |= 80;
                    }
                } else {
                    params.gravity |= 16;
                }
            } else {
                params.gravity |= 48;
            }
            return params;
        }

        public void hide() {
            Log.i(GpsJoystick.TAG, "hide; ");
            try {
                if (this.mView != null) {
                    WindowManager windowManager = this.mActivity.getWindowManager();
                    windowManager.removeViewImmediate(this.mView);
                    GpsJoystick.this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$GpsJoystick$GpsJoystickView$cINNc0CW5-BVvsd0EpSoeEHLqvo
                        @Override // java.lang.Runnable
                        public final void run() {
                            GpsJoystick.GpsJoystickView.this.lambda$hide$1$GpsJoystick$GpsJoystickView();
                        }
                    }, 1000L);
                    this.mView = null;
                }
            } catch (Exception e) {
                Log.w(GpsJoystick.TAG, e);
            }
        }

        public /* synthetic */ void lambda$hide$1$GpsJoystick$GpsJoystickView() {
            GpsJoystick.this.hideNotification(this.mActivity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double[] destCoordsInDegrees(double[] latLng, double distanceMeters, double bearing) {
        double[] latLng2 = destCoordsInRadians(toRad(latLng[0]), toRad(latLng[1]), distanceMeters, toRad(bearing));
        latLng2[0] = toDeg(latLng2[0]);
        latLng2[1] = normalize180(toDeg(latLng2[1]));
        return latLng2;
    }

    private double[] destCoordsInRadians(double lat, double lng, double distanceMeters, double bearing) {
        double distRadians = distanceMeters / EARTH_RADIUS_METERS;
        double newLat = Math.asin((Math.sin(lat) * Math.cos(distRadians)) + (Math.cos(lat) * Math.sin(distRadians) * Math.cos(bearing)));
        double newLng = Math.atan2(Math.sin(bearing) * Math.sin(distRadians) * Math.cos(lat), Math.cos(distRadians) - (Math.sin(lat) * Math.sin(newLat))) + lng;
        return new double[]{newLat, newLng};
    }

    private double toRad(double value) {
        return 0.017453292519943295d * value;
    }

    private double toDeg(double value) {
        return 57.29577951308232d * value;
    }

    private double normalize180(double heading) {
        while (true) {
            if (heading <= -180.0d) {
                heading += 360.0d;
            } else if (heading > 180.0d) {
                heading -= 360.0d;
            } else {
                return heading;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showNotification(Context context, double latitude, double longitude) {
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                Notification.Builder builder = new Notification.Builder(context).setContentTitle(sStringsProperties.getProperty("gps_joystick_location_title")).setWhen(0L);
                builder.setContentText(latitude + ", " + longitude);
                Utils.setSmallNotificationIcon(builder);
                if (Build.VERSION.SDK_INT >= 16) {
                    Intent i = new Intent(ACTION_COPY_GPS_JOYSTICK_LOCATION);
                    i.setPackage(context.getPackageName());
                    PendingIntent copyPendingIntent = PendingIntent.getBroadcast(context, 0, i, 0);
                    builder.addAction(0, sStringsProperties.getProperty("gps_joystick_copy_location_label"), copyPendingIntent);
                }
                Notification notification = builder.getNotification();
                notification.sound = null;
                notification.defaults &= -2;
                notificationManager.notify(NOTIFICATION_ID, notification);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideNotification(Context context) {
        Log.i(TAG, "hideNotification; ");
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(NOTIFICATION_ID);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class CopyGpsJoystickLocationReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String str = GpsJoystick.TAG;
            Log.i(str, "onReceive; intent: " + intent);
            try {
                SpoofLocation spoofLocation = SpoofLocation.INSTANCE;
                if (spoofLocation != null) {
                    double[] latLng = spoofLocation.getSpoofLocation();
                    ClipboardManager clipboard = (ClipboardManager) context.getSystemService("clipboard");
                    ClipData clip = ClipData.newPlainText("", latLng[0] + ", " + latLng[1]);
                    clipboard.setPrimaryClip(clip);
                    Toast.makeText(context, GpsJoystick.sStringsProperties.getProperty("gps_joystick_location_copied_message"), 0).show();
                }
            } catch (Exception e) {
                android.util.Log.w(GpsJoystick.TAG, e);
            }
        }
    }
}
