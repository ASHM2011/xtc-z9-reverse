package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.util.Base64;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.ParcelableUtil;
import com.applisto.appcloner.classes.secondary.util.ReflectionUtil;
import com.applisto.appcloner.classes.secondary.util.SecureSettingsHook;
import com.applisto.appcloner.classes.secondary.util.SuccessfulTask;
import com.applisto.appcloner.classes.secondary.util.SystemServiceHook;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import com.applisto.appcloner.hooking.Hooking;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.maps.LocationSource;
import com.google.android.gms.tasks.Task;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import com.swift.sandhook.annotation.MethodReflectParams;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class SpoofLocation extends ActivityLifecycleListener {
    public static SpoofLocation INSTANCE = null;
    private static LocationAvailability LOCATION_AVAILABILITY_AVAILABLE = null;
    private static final String PREF_KEY_SPOOF_LOCATION_OVERRIDE = "app_cloner_spoof_location_override";
    private static Class<?> sDeprecatedFusedLocationProviderApiClass;
    private static Class<?> sFusedLocationProviderApiClass;
    private static Class<?> sGoogleApiClientClass;
    private static Class<?> sObfuscatedFusedLocationProviderApiClass;
    private static LocationSource.OnLocationChangedListener sOnLocationChangedListener;
    private static int sSpoofLocationInterval;
    private static double sSpoofLocationLatitude;
    private static double sSpoofLocationLongitude;
    private SharedPreferences mPreferences;
    private String mSpoofLocationOverrideValuePrefix;
    private static final String TAG = SpoofLocation.class.getSimpleName();
    private static final Set<LocationListener> sAndroidListeners = Collections.synchronizedSet(new HashSet());
    private static final Set<Object> sGmsListeners = Collections.synchronizedSet(new HashSet());
    private static final Set<PendingIntent> sPendingIntents = Collections.synchronizedSet(new HashSet());
    private static final Set<LocationCallback> sCallbacks = Collections.synchronizedSet(new HashSet());
    private static LocationSource sLocationSource = new LocationSource() { // from class: com.applisto.appcloner.classes.secondary.SpoofLocation.1
        @Override // com.google.android.gms.maps.LocationSource
        public void activate(LocationSource.OnLocationChangedListener onLocationChangedListener) {
            String str = SpoofLocation.TAG;
            Log.i(str, "activate; onLocationChangedListener: " + onLocationChangedListener);
            LocationSource.OnLocationChangedListener unused = SpoofLocation.sOnLocationChangedListener = onLocationChangedListener;
        }

        @Override // com.google.android.gms.maps.LocationSource
        public void deactivate() {
            Log.i(SpoofLocation.TAG, "deactivate; ");
            LocationSource.OnLocationChangedListener unused = SpoofLocation.sOnLocationChangedListener = null;
        }
    };

    static /* synthetic */ Location access$200() {
        return getLocation();
    }

    static {
        try {
            byte[] bytes = Base64.decode("RU///yQAAAABAAQAAQAAAAIABAABAAAAAwAIAAAAAAAAAAAABAAEAAAAAAA=", 2);
            LOCATION_AVAILABILITY_AVAILABLE = (LocationAvailability) ParcelableUtil.unmarshall(bytes, LocationAvailability.CREATOR);
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    public void install(final Context context, double spoofLocationLatitude, double spoofLocationLongitude, int spoofLocationInterval) {
        String str = TAG;
        Log.i(str, "install; spoofLocationLatitude: " + spoofLocationLatitude + ", spoofLocationLongitude: " + spoofLocationLongitude + ", spoofLocationInterval: " + spoofLocationInterval);
        this.mPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        StringBuilder sb = new StringBuilder();
        sb.append(spoofLocationLatitude);
        sb.append(",");
        sb.append(spoofLocationLongitude);
        sb.append(",");
        this.mSpoofLocationOverrideValuePrefix = sb.toString();
        try {
            String spoofLocationOverride = this.mPreferences.getString(PREF_KEY_SPOOF_LOCATION_OVERRIDE, null);
            String str2 = TAG;
            Log.i(str2, "install; spoofLocationOverride: " + spoofLocationOverride);
            if (spoofLocationOverride != null && spoofLocationOverride.startsWith(this.mSpoofLocationOverrideValuePrefix)) {
                String[] arr = spoofLocationOverride.split(",");
                spoofLocationLatitude = Double.parseDouble(arr[2]);
                spoofLocationLongitude = Double.parseDouble(arr[3]);
                String str3 = TAG;
                Log.i(str3, "install; using overridden location; spoofLocationLatitude: " + spoofLocationLatitude + ", spoofLocationLongitude: " + spoofLocationLongitude);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
        sSpoofLocationLatitude = spoofLocationLatitude;
        sSpoofLocationLongitude = spoofLocationLongitude;
        sSpoofLocationInterval = spoofLocationInterval;
        init();
        try {
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            Field field = locationManager.getClass().getDeclaredField("mService");
            field.setAccessible(true);
            final Object originalService = field.get(locationManager);
            InvocationHandler invocationHandler = new InvocationHandler() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$SpoofLocation$aVWV9qVclLhBH9B4osR4HLcITpA
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    return SpoofLocation.this.lambda$install$0$SpoofLocation(context, originalService, obj, method, objArr);
                }
            };
            Class<?> clazz = Class.forName("android.location.ILocationManager");
            Object proxy = Proxy.newProxyInstance(getClass().getClassLoader(), new Class[]{clazz}, invocationHandler);
            field.set(locationManager, proxy);
            Log.i(TAG, "install; installed proxy");
            SystemServiceHook.install(context, "location", LocationManager.class, locationManager);
            updateSecureSettingsLocationMode();
            updateSecureSettingsLocationProvidersAllowed(context);
            Hooking.initHooking(context);
            hookFusedLocationProviderClient(context);
            hookFusedLocationProviderApi(context);
            hookDeprecatedFusedLocationProviderApi(context);
            hookObfuscatedFusedLocationProviderApi(context);
            Hooking.addHookClass(Hook5.class);
            INSTANCE = this;
        } catch (Exception e2) {
            Log.w(TAG, e2);
        }
    }

    public /* synthetic */ Object lambda$install$0$SpoofLocation(Context context, Object originalService, Object proxy, Method method, Object[] args) throws Throwable {
        if ("requestLocationUpdates".equals(method.getName())) {
            Object locationRequest = args[0];
            Field f = locationRequest.getClass().getDeclaredField("mNumUpdates");
            f.setAccessible(true);
            Integer numUpdates = (Integer) f.get(locationRequest);
            String str = TAG;
            Log.i(str, "invoke; numUpdates: " + numUpdates);
            Object transport = args[1];
            if (transport != null) {
                Field f2 = transport.getClass().getDeclaredField("mListener");
                f2.setAccessible(true);
                LocationListener listener = (LocationListener) f2.get(transport);
                String str2 = TAG;
                Log.i(str2, "requestLocationUpdates; listener: " + listener);
                sendLocationUpdateAndroidListener(listener);
                if (numUpdates.intValue() != 1) {
                    sAndroidListeners.add(listener);
                }
                return null;
            }
            PendingIntent pendingIntent = (PendingIntent) args[2];
            if (pendingIntent != null) {
                String str3 = TAG;
                Log.i(str3, "requestLocationUpdates; pendingIntent: " + pendingIntent);
                sendLocationUpdate(context, pendingIntent);
                if (numUpdates.intValue() != 1) {
                    sPendingIntents.add(pendingIntent);
                }
                return null;
            }
        }
        Object locationRequest2 = method.getName();
        if ("removeUpdates".equals(locationRequest2)) {
            Object transport2 = args[0];
            if (transport2 != null) {
                Field f3 = transport2.getClass().getDeclaredField("mListener");
                f3.setAccessible(true);
                LocationListener listener2 = (LocationListener) f3.get(transport2);
                String str4 = TAG;
                Log.i(str4, "removeUpdates; listener: " + listener2);
                sAndroidListeners.remove(listener2);
                return null;
            }
            PendingIntent pendingIntent2 = (PendingIntent) args[1];
            if (pendingIntent2 != null) {
                String str5 = TAG;
                Log.i(str5, "removeUpdates; pendingIntent: " + pendingIntent2);
                sPendingIntents.remove(pendingIntent2);
                return null;
            }
        }
        if ("getLastLocation".equals(method.getName())) {
            Object locationRequest3 = args[0];
            Field f4 = locationRequest3.getClass().getDeclaredField("mProvider");
            f4.setAccessible(true);
            String provider = (String) f4.get(locationRequest3);
            Location location = getLocation(provider);
            String str6 = TAG;
            Log.i(str6, "getLastLocation; location: " + location);
            return location;
        }
        Object locationRequest4 = method.getName();
        if ("getAllProviders".equals(locationRequest4)) {
            List<String> list = new ArrayList<>();
            list.add("network");
            list.add("gps");
            list.add("passive");
            String str7 = TAG;
            Log.i(str7, "getAllProviders; list: " + list);
            return list;
        } else if ("getProviders".equals(method.getName())) {
            List<String> list2 = new ArrayList<>();
            list2.add("network");
            list2.add("gps");
            list2.add("passive");
            String str8 = TAG;
            Log.i(str8, "getProviders; list: " + list2);
            return list2;
        } else if ("getBestProvider".equals(method.getName())) {
            Log.i(TAG, "getBestProvider");
            return "gps";
        } else if ("isProviderEnabled".equals(method.getName())) {
            String provider2 = (String) args[0];
            String str9 = TAG;
            Log.i(str9, "isProviderEnabled; provider: " + provider2);
            return true;
        } else {
            try {
                return method.invoke(originalService, args);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected int getActivityTimerDelayMillis() {
        return sSpoofLocationInterval * 1000;
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected void onActivityTimer(Activity activity) {
        sendLocationUpdates(activity);
    }

    public double[] getSpoofLocation() {
        return new double[]{sSpoofLocationLatitude, sSpoofLocationLongitude};
    }

    public void setSpoofLocation(double latitude, double longitude) {
        sSpoofLocationLatitude = latitude;
        sSpoofLocationLongitude = longitude;
        try {
            String value = this.mSpoofLocationOverrideValuePrefix + latitude + "," + longitude;
            this.mPreferences.edit().putString(PREF_KEY_SPOOF_LOCATION_OVERRIDE, value).apply();
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    public void sendLocationUpdates(Context context) {
        synchronized (sAndroidListeners) {
            for (LocationListener listener : sAndroidListeners) {
                sendLocationUpdateAndroidListener(listener);
            }
        }
        synchronized (sCallbacks) {
            for (LocationCallback callback : sCallbacks) {
                sendLocationUpdate(context, callback);
            }
        }
        synchronized (sGmsListeners) {
            for (Object listener2 : sGmsListeners) {
                sendLocationUpdateGmsListener(listener2);
            }
        }
        synchronized (sPendingIntents) {
            for (PendingIntent pendingIntent : sPendingIntents) {
                sendLocationUpdate(context, pendingIntent);
            }
        }
        LocationSource.OnLocationChangedListener onLocationChangedListener = sOnLocationChangedListener;
        if (onLocationChangedListener != null) {
            try {
                onLocationChangedListener.onLocationChanged(getLocation());
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
    }

    private void sendLocationUpdateAndroidListener(LocationListener listener) {
        String str = TAG;
        Log.i(str, "sendLocationUpdateAndroidListener; listener: " + listener);
        try {
            listener.onLocationChanged(getLocation());
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    private void sendLocationUpdateGmsListener(Object listener) {
        String str = TAG;
        Log.i(str, "sendLocationUpdateGmsListener; listener: " + listener);
        try {
            Method m = listener.getClass().getMethod("onLocationChanged", Location.class);
            m.invoke(listener, getLocation());
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    private void sendLocationUpdate(Context context, PendingIntent pendingIntent) {
        String str = TAG;
        Log.i(str, "sendLocationUpdate; pendingIntent: " + pendingIntent);
        try {
            Location location = getLocation();
            LocationResult locationResult = LocationResult.create(Collections.singletonList(location));
            Intent i = new Intent();
            i.putExtra("location", location);
            i.putExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT", (Parcelable) locationResult);
            pendingIntent.send(context, 0, i);
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    private void sendLocationUpdate(Context context, LocationCallback callback) {
        LocationResult locationResult;
        String str = TAG;
        Log.i(str, "sendLocationUpdate; callback: " + callback);
        try {
            if (LOCATION_AVAILABILITY_AVAILABLE != null) {
                String str2 = TAG;
                Log.i(str2, "sendLocationUpdate; LOCATION_AVAILABILITY_AVAILABLE: " + LOCATION_AVAILABILITY_AVAILABLE);
                callback.onLocationAvailability(LOCATION_AVAILABILITY_AVAILABLE);
            }
            try {
                locationResult = LocationResult.create(Collections.singletonList(getLocation()));
            } catch (NoSuchMethodError e) {
                Constructor<LocationResult> c = LocationResult.class.getDeclaredConstructor(List.class);
                c.setAccessible(true);
                locationResult = c.newInstance(Collections.singletonList(getLocation()));
            }
            callback.onLocationResult(locationResult);
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    private static Location getLocation() {
        return getLocation("gps");
    }

    private static Location getLocation(String provider) {
        Location location = new Location(provider);
        location.setLatitude(sSpoofLocationLatitude);
        location.setLongitude(sSpoofLocationLongitude);
        location.setTime(System.currentTimeMillis());
        if (Build.VERSION.SDK_INT >= 17) {
            location.setElapsedRealtimeNanos(SystemClock.elapsedRealtimeNanos());
            if (Build.VERSION.SDK_INT >= 29) {
                location.setElapsedRealtimeUncertaintyNanos(1.0d);
            }
        }
        location.setAccuracy(0.1f);
        location.setAltitude(1.5d);
        location.setSpeed(0.1f);
        if (Build.VERSION.SDK_INT >= 26) {
            location.setSpeedAccuracyMetersPerSecond(0.1f);
        }
        return location;
    }

    private void updateSecureSettingsLocationMode() {
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                Field f = Settings.Secure.class.getDeclaredField("LOCATION_MODE_OFF");
                f.setAccessible(true);
                f.set(null, 3);
            } catch (Exception e) {
                Log.w(TAG, e);
            }
            try {
                Field f2 = Settings.Secure.class.getDeclaredField("LOCATION_MODE_SENSORS_ONLY");
                f2.setAccessible(true);
                f2.set(null, 3);
            } catch (Exception e2) {
                Log.w(TAG, e2);
            }
            try {
                Field f3 = Settings.Secure.class.getDeclaredField("LOCATION_MODE_BATTERY_SAVING");
                f3.setAccessible(true);
                f3.set(null, 3);
            } catch (Exception e3) {
                Log.w(TAG, e3);
            }
        }
    }

    private void updateSecureSettingsLocationProvidersAllowed(Context context) {
        SecureSettingsHook.getInstance(context).setValue("location_providers_allowed", "gps");
    }

    private void hookFusedLocationProviderClient(Context context) {
        Log.i(TAG, "hookFusedLocationProviderClient; ");
        Hooking.addHookClass(Hook1.class);
        Log.i(TAG, "hookFusedLocationProviderClient; hooks installed");
    }

    @HookReflectClass("com.google.android.gms.location.FusedLocationProviderClient")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @HookMethod("getLastLocation")
        public static Task<Location> getLastLocationHook(Object thiz) {
            Log.i(SpoofLocation.TAG, "getLastLocationHook; ");
            return new SuccessfulTask(SpoofLocation.access$200());
        }

        @HookMethod("requestLocationUpdates")
        @MethodReflectParams({"com.google.android.gms.location.LocationRequest", "android.app.PendingIntent"})
        public static Task<Void> requestLocationUpdatesHook1(Object thiz, Object locationRequest, PendingIntent pendingIntent) {
            String str = SpoofLocation.TAG;
            Log.i(str, "requestLocationUpdatesHook1; pendingIntent: " + pendingIntent);
            if (pendingIntent != null) {
                SpoofLocation.sPendingIntents.add(pendingIntent);
            }
            return new SuccessfulTask(null);
        }

        @HookMethod("removeLocationUpdates")
        @MethodReflectParams({"android.app.PendingIntent"})
        public static Task<Void> removeLocationUpdatesHook1(Object thiz, PendingIntent pendingIntent) {
            String str = SpoofLocation.TAG;
            Log.i(str, "removeLocationUpdatesHook1; pendingIntent: " + pendingIntent);
            if (pendingIntent != null) {
                SpoofLocation.sPendingIntents.remove(pendingIntent);
            }
            return new SuccessfulTask(null);
        }

        @HookMethod("requestLocationUpdates")
        @MethodReflectParams({"com.google.android.gms.location.LocationRequest", "com.google.android.gms.location.LocationCallback", "android.os.Looper"})
        public static Task<Void> requestLocationUpdatesHook2(Object thiz, Object locationRequest, LocationCallback locationCallback, Looper looper) {
            String str = SpoofLocation.TAG;
            Log.i(str, "requestLocationUpdatesHook2; locationCallback: " + locationCallback);
            SpoofLocation.sCallbacks.add(locationCallback);
            return new SuccessfulTask(null);
        }

        @HookMethod("removeLocationUpdates")
        @MethodReflectParams({"com.google.android.gms.location.LocationCallback"})
        public static Task<Void> removeLocationUpdatesHook2(Object thiz, LocationCallback locationCallback) {
            String str = SpoofLocation.TAG;
            Log.i(str, "removeLocationUpdatesHook2; locationCallback: " + locationCallback);
            SpoofLocation.sCallbacks.remove(locationCallback);
            return new SuccessfulTask(null);
        }
    }

    private void hookFusedLocationProviderApi(Context context) {
        Log.i(TAG, "hookFusedLocationProviderApi; ");
        try {
            sGoogleApiClientClass = Class.forName("com.google.android.gms.common.api.GoogleApiClient");
            String str = TAG;
            Log.i(str, "hookFusedLocationProviderApi; sGoogleApiClientClass: " + sGoogleApiClientClass);
            sFusedLocationProviderApiClass = Class.forName("com.google.android.gms.internal.location.as");
            String str2 = TAG;
            Log.i(str2, "hookFusedLocationProviderApi; sFusedLocationProviderApiClass: " + sFusedLocationProviderApiClass);
            Hooking.addHookClass(Hook2.class);
            Log.i(TAG, "hookFusedLocationProviderApi; hooks installed");
        } catch (ClassNotFoundException e) {
            Log.w(TAG, e.toString());
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        public static Class getHookClass() {
            return SpoofLocation.sFusedLocationProviderApiClass;
        }

        @HookMethod("getLastLocation")
        @MethodReflectParams({"com.google.android.gms.common.api.GoogleApiClient"})
        public static Location getLastLocationHook(Object thiz, Object googleApiClient) {
            Log.i(SpoofLocation.TAG, "getLastLocationHook; ");
            return SpoofLocation.access$200();
        }

        @HookMethod("requestLocationUpdates")
        @MethodReflectParams({"com.google.android.gms.common.api.GoogleApiClient", "com.google.android.gms.location.LocationRequest", "android.app.PendingIntent"})
        public static Object requestLocationUpdatesHook1(Object thiz, Object googleApiClient, Object locationRequest, PendingIntent pendingIntent) {
            String str = SpoofLocation.TAG;
            Log.i(str, "requestLocationUpdatesHook1; pendingIntent: " + pendingIntent);
            if (pendingIntent != null) {
                SpoofLocation.sPendingIntents.add(pendingIntent);
            }
            return getSuccessResult(googleApiClient);
        }

        @HookMethod("requestLocationUpdates")
        @MethodReflectParams({"com.google.android.gms.common.api.GoogleApiClient", "com.google.android.gms.location.LocationRequest", "com.google.android.gms.location.LocationListener"})
        public static Object requestLocationUpdatesHook2(Object thiz, Object googleApiClient, Object locationRequest, Object locationListener) {
            String str = SpoofLocation.TAG;
            Log.i(str, "requestLocationUpdatesHook2; locationListener: " + locationListener);
            SpoofLocation.sGmsListeners.add(locationListener);
            return getSuccessResult(googleApiClient);
        }

        @HookMethod("requestLocationUpdates")
        @MethodReflectParams({"com.google.android.gms.common.api.GoogleApiClient", "com.google.android.gms.location.LocationRequest", "com.google.android.gms.location.LocationListener", "android.os.Looper"})
        public static Object requestLocationUpdatesHook3(Object thiz, Object googleApiClient, Object locationRequest, Object locationListener, Looper looper) {
            String str = SpoofLocation.TAG;
            Log.i(str, "requestLocationUpdatesHook3; locationListener: " + locationListener);
            SpoofLocation.sGmsListeners.add(locationListener);
            return getSuccessResult(googleApiClient);
        }

        @HookMethod("removeLocationUpdates")
        @MethodReflectParams({"com.google.android.gms.common.api.GoogleApiClient", "android.app.PendingIntent"})
        public static Object removeLocationUpdatesHook1(Object thiz, Object googleApiClient, PendingIntent pendingIntent) {
            String str = SpoofLocation.TAG;
            Log.i(str, "removeLocationUpdatesHook1; pendingIntent: " + pendingIntent);
            if (pendingIntent != null) {
                SpoofLocation.sPendingIntents.remove(pendingIntent);
            }
            return getSuccessResult(googleApiClient);
        }

        @HookMethod("removeLocationUpdates")
        @MethodReflectParams({"com.google.android.gms.common.api.GoogleApiClient", "com.google.android.gms.location.LocationListener"})
        public static Object removeLocationUpdatesHook2(Object thiz, Object googleApiClient, Object locationListener) {
            String str = SpoofLocation.TAG;
            Log.i(str, "removeLocationUpdatesHook2; locationListener: " + locationListener);
            SpoofLocation.sGmsListeners.remove(locationListener);
            return getSuccessResult(googleApiClient);
        }

        private static Object getSuccessResult(Object googleApiClient) {
            try {
                Class<?> statusClass = Class.forName("com.google.android.gms.common.api.Status");
                Field f = statusClass.getField("RESULT_SUCCESS");
                Object statusResultSuccess = f.get(null);
                Class<?> clazz = Class.forName("com.google.android.gms.common.api.d");
                Method m = clazz.getMethod("a", statusClass, SpoofLocation.sGoogleApiClientClass);
                return m.invoke(null, statusResultSuccess, googleApiClient);
            } catch (Exception e) {
                return null;
            }
        }
    }

    private void hookDeprecatedFusedLocationProviderApi(Context context) {
        Log.i(TAG, "hookDeprecatedFusedLocationProviderApi; ");
        try {
            sGoogleApiClientClass = Class.forName("com.google.android.gms.common.api.GoogleApiClient");
            String str = TAG;
            Log.i(str, "hookDeprecatedFusedLocationProviderApi; sGoogleApiClientClass: " + sGoogleApiClientClass);
            Class<?> clazz = Class.forName("com.google.android.gms.location.LocationServices");
            Field f = clazz.getField("FusedLocationApi");
            sDeprecatedFusedLocationProviderApiClass = f.get(null).getClass();
            String str2 = TAG;
            Log.i(str2, "hookDeprecatedFusedLocationProviderApi; sDeprecatedFusedLocationProviderApiClass: " + sDeprecatedFusedLocationProviderApiClass);
            Hooking.addHookClass(Hook3.class);
            Log.i(TAG, "hookDeprecatedFusedLocationProviderApi; hooks installed");
        } catch (ClassNotFoundException e) {
            Log.w(TAG, e.toString());
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook3 {
        public static Class getHookClass() {
            return SpoofLocation.sDeprecatedFusedLocationProviderApiClass;
        }

        @HookMethod("getLastLocation")
        @MethodReflectParams({"com.google.android.gms.common.api.GoogleApiClient"})
        public static Location getLastLocationHook(Object thiz, Object googleApiClient) {
            Log.i(SpoofLocation.TAG, "getLastLocationHook; ");
            return SpoofLocation.access$200();
        }

        @HookMethod("requestLocationUpdates")
        @MethodReflectParams({"com.google.android.gms.common.api.GoogleApiClient", "com.google.android.gms.location.LocationRequest", "android.app.PendingIntent"})
        public static Object requestLocationUpdatesHook1(Object thiz, Object googleApiClient, Object locationRequest, PendingIntent pendingIntent) {
            String str = SpoofLocation.TAG;
            Log.i(str, "requestLocationUpdatesHook1; pendingIntent: " + pendingIntent);
            if (pendingIntent != null) {
                SpoofLocation.sPendingIntents.add(pendingIntent);
            }
            return getSuccessResult(googleApiClient);
        }

        @HookMethod("requestLocationUpdates")
        @MethodReflectParams({"com.google.android.gms.common.api.GoogleApiClient", "com.google.android.gms.location.LocationRequest", "com.google.android.gms.location.LocationListener"})
        public static Object requestLocationUpdatesHook2(Object thiz, Object googleApiClient, Object locationRequest, Object locationListener) {
            String str = SpoofLocation.TAG;
            Log.i(str, "requestLocationUpdatesHook2; locationListener: " + locationListener);
            SpoofLocation.sGmsListeners.add(locationListener);
            return getSuccessResult(googleApiClient);
        }

        @HookMethod("requestLocationUpdates")
        @MethodReflectParams({"com.google.android.gms.common.api.GoogleApiClient", "com.google.android.gms.location.LocationRequest", "com.google.android.gms.location.LocationListener", "android.os.Looper"})
        public static Object requestLocationUpdatesHook3(Object thiz, Object googleApiClient, Object locationRequest, Object locationListener, Looper looper) {
            String str = SpoofLocation.TAG;
            Log.i(str, "requestLocationUpdatesHook3; locationListener: " + locationListener);
            SpoofLocation.sGmsListeners.add(locationListener);
            return getSuccessResult(googleApiClient);
        }

        @HookMethod("removeLocationUpdates")
        @MethodReflectParams({"com.google.android.gms.common.api.GoogleApiClient", "android.app.PendingIntent"})
        public static Object removeLocationUpdatesHook1(Object thiz, Object googleApiClient, PendingIntent pendingIntent) {
            String str = SpoofLocation.TAG;
            Log.i(str, "removeLocationUpdatesHook1; pendingIntent: " + pendingIntent);
            if (pendingIntent != null) {
                SpoofLocation.sPendingIntents.remove(pendingIntent);
            }
            return getSuccessResult(googleApiClient);
        }

        @HookMethod("removeLocationUpdates")
        @MethodReflectParams({"com.google.android.gms.common.api.GoogleApiClient", "com.google.android.gms.location.LocationListener"})
        public static Object removeLocationUpdatesHook2(Object thiz, Object googleApiClient, Object locationListener) {
            String str = SpoofLocation.TAG;
            Log.i(str, "removeLocationUpdatesHook2; locationListener: " + locationListener);
            SpoofLocation.sGmsListeners.remove(locationListener);
            return getSuccessResult(googleApiClient);
        }

        private static Object getSuccessResult(Object googleApiClient) {
            try {
                Class<?> statusClass = Class.forName("com.google.android.gms.common.api.Status");
                Field f = statusClass.getField("RESULT_SUCCESS");
                Object statusResultSuccess = f.get(null);
                Class<?> clazz = Class.forName("com.google.android.gms.common.api.PendingResults");
                Method m = clazz.getMethod("immediatePendingResult", statusClass, SpoofLocation.sGoogleApiClientClass);
                return m.invoke(null, statusResultSuccess, googleApiClient);
            } catch (Exception e) {
                return null;
            }
        }
    }

    private void hookObfuscatedFusedLocationProviderApi(Context context) {
        Log.i(TAG, "hookObfuscatedFusedLocationProviderApi; ");
        try {
            sGoogleApiClientClass = Class.forName("com.google.android.gms.common.api.f");
            String str = TAG;
            Log.i(str, "hookObfuscatedFusedLocationProviderApi; sGoogleApiClientClass: " + sGoogleApiClientClass);
            sObfuscatedFusedLocationProviderApiClass = Class.forName("com.google.android.gms.internal.location.D");
            String str2 = TAG;
            Log.i(str2, "hookObfuscatedFusedLocationProviderApi; sObfuscatedFusedLocationProviderApiClass: " + sObfuscatedFusedLocationProviderApiClass);
            Hooking.addHookClass(Hook4.class);
            Log.i(TAG, "hookObfuscatedFusedLocationProviderApi; hooks installed");
        } catch (ClassNotFoundException e) {
            Log.w(TAG, e.toString());
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook4 {
        public static Class getHookClass() {
            return SpoofLocation.sObfuscatedFusedLocationProviderApiClass;
        }

        @HookMethod("a")
        @MethodReflectParams({"com.google.android.gms.common.api.f"})
        public static Location getLastLocationHook(Object thiz, Object googleApiClient) {
            Log.i(SpoofLocation.TAG, "getLastLocationHook; ");
            return SpoofLocation.access$200();
        }

        @HookMethod("a")
        @MethodReflectParams({"com.google.android.gms.common.api.f", "com.google.android.gms.location.LocationRequest", "com.google.android.gms.location.d"})
        public static Object requestLocationUpdatesHook(Object thiz, Object googleApiClient, Object locationRequest, Object locationListener) {
            String str = SpoofLocation.TAG;
            Log.i(str, "requestLocationUpdatesHook; locationListener: " + locationListener);
            SpoofLocation.sGmsListeners.add(locationListener);
            return getSuccessResult(googleApiClient);
        }

        @HookMethod("a")
        @MethodReflectParams({"com.google.android.gms.common.api.f", "com.google.android.gms.location.d"})
        public static Object removeLocationUpdatesHook(Object thiz, Object googleApiClient, Object locationListener) {
            String str = SpoofLocation.TAG;
            Log.i(str, "removeLocationUpdatesHook; locationListener: " + locationListener);
            SpoofLocation.sGmsListeners.remove(locationListener);
            return getSuccessResult(googleApiClient);
        }

        private static Object getSuccessResult(Object googleApiClient) {
            try {
                Class<?> statusClass = Class.forName("com.google.android.gms.common.api.Status");
                Field f = statusClass.getField("a");
                f.get(null);
                return null;
            } catch (Exception e) {
                return null;
            }
        }
    }

    @HookReflectClass("com.google.android.gms.maps.GoogleMap")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook5 {
        @HookMethodBackup("setLocationSource")
        @MethodReflectParams({"com.google.android.gms.maps.LocationSource"})
        static Method setLocationSourceBackup;
        @HookMethodBackup("setMyLocationEnabled")
        @MethodParams({boolean.class})
        static Method setMyLocationEnabledBackup;

        @MethodParams({boolean.class})
        @HookMethod("setMyLocationEnabled")
        public static void setMyLocationEnabledHook(Object thiz, boolean b) throws Throwable {
            String str = SpoofLocation.TAG;
            Log.i(str, "setMyLocationEnabledHook; b: " + b);
            Hooking.callInstanceOrigin(setMyLocationEnabledBackup, thiz, new Object[]{Boolean.valueOf(b)});
            if (b) {
                ReflectionUtil.invokeMethod(thiz, "setLocationSource", SpoofLocation.sLocationSource);
            }
        }

        @HookMethod("setLocationSource")
        @MethodReflectParams({"com.google.android.gms.maps.LocationSource"})
        public static void setLocationSourceHook(Object thiz, Object locationSource) throws Throwable {
            String str = SpoofLocation.TAG;
            Log.i(str, "setLocationSourceHook; locationSource: " + locationSource);
            Hooking.callInstanceOrigin(setLocationSourceBackup, thiz, new Object[]{SpoofLocation.sLocationSource});
        }
    }
}
