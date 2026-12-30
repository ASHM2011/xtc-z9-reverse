package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.content.SharedPreferences;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class OverrideSharedPreferences {
    private static final String TAG = OverrideSharedPreferences.class.getSimpleName();
    private static Map<String, String> sOverrideSharedPreferences;

    public static void install(Context context, Map<String, String> overrideSharedPreferences) {
        String str = TAG;
        Log.i(str, "install; overrideSharedPreferences: " + overrideSharedPreferences);
        sOverrideSharedPreferences = overrideSharedPreferences;
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook1.class);
        Hooking.addHookClass(Hook2.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookReflectClass("android.app.SharedPreferencesImpl")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @HookMethodBackup("contains")
        @MethodParams({String.class})
        static Method containsBackup;
        @HookMethodBackup("getBoolean")
        @MethodParams({String.class, boolean.class})
        static Method getBooleanBackup;
        @HookMethodBackup("getFloat")
        @MethodParams({String.class, float.class})
        static Method getFloatBackup;
        @HookMethodBackup("getInt")
        @MethodParams({String.class, int.class})
        static Method getIntBackup;
        @HookMethodBackup("getLong")
        @MethodParams({String.class, long.class})
        static Method getLongBackup;
        @HookMethodBackup("getString")
        @MethodParams({String.class, String.class})
        static Method getStringBackup;
        @HookMethodBackup("getStringSet")
        @MethodParams({String.class, Set.class})
        static Method getStringSetBackup;

        @MethodParams({String.class, String.class})
        @HookMethod("getString")
        public static String getStringHook(Object thiz, String key, String defValue) throws Throwable {
            if (OverrideSharedPreferences.sOverrideSharedPreferences.containsKey(key)) {
                String str = OverrideSharedPreferences.TAG;
                Log.i(str, "getStringHook; key: " + key);
                return (String) OverrideSharedPreferences.sOverrideSharedPreferences.get(key);
            }
            return (String) Hooking.callInstanceOrigin(getStringBackup, thiz, new Object[]{key, defValue});
        }

        @MethodParams({String.class, Set.class})
        @HookMethod("getStringSet")
        public static Set<String> getStringSetHook(Object thiz, String key, Set<String> defValue) throws Throwable {
            if (OverrideSharedPreferences.sOverrideSharedPreferences.containsKey(key)) {
                String str = OverrideSharedPreferences.TAG;
                Log.i(str, "getStringSetHook; key: " + key);
                String s = (String) OverrideSharedPreferences.sOverrideSharedPreferences.get(key);
                try {
                    return new HashSet(Arrays.asList(s.split(",")));
                } catch (Exception e) {
                }
            }
            return (Set) Hooking.callInstanceOrigin(getStringSetBackup, thiz, new Object[]{key, defValue});
        }

        @MethodParams({String.class, int.class})
        @HookMethod("getInt")
        public static int getIntHook(Object thiz, String key, int defValue) throws Throwable {
            if (OverrideSharedPreferences.sOverrideSharedPreferences.containsKey(key)) {
                String str = OverrideSharedPreferences.TAG;
                Log.i(str, "getIntHook; key: " + key);
                String s = (String) OverrideSharedPreferences.sOverrideSharedPreferences.get(key);
                try {
                    return Integer.parseInt(s);
                } catch (Exception e) {
                }
            }
            return ((Integer) Hooking.callInstanceOrigin(getIntBackup, thiz, new Object[]{key, Integer.valueOf(defValue)})).intValue();
        }

        @MethodParams({String.class, long.class})
        @HookMethod("getLong")
        public static long getLongHook(Object thiz, String key, long defValue) throws Throwable {
            if (OverrideSharedPreferences.sOverrideSharedPreferences.containsKey(key)) {
                String str = OverrideSharedPreferences.TAG;
                Log.i(str, "getLongHook; key: " + key);
                String s = (String) OverrideSharedPreferences.sOverrideSharedPreferences.get(key);
                try {
                    return Long.parseLong(s);
                } catch (Exception e) {
                }
            }
            return ((Long) Hooking.callInstanceOrigin(getLongBackup, thiz, new Object[]{key, Long.valueOf(defValue)})).longValue();
        }

        @MethodParams({String.class, float.class})
        @HookMethod("getFloat")
        public static float getFloatHook(Object thiz, String key, float defValue) throws Throwable {
            if (OverrideSharedPreferences.sOverrideSharedPreferences.containsKey(key)) {
                String str = OverrideSharedPreferences.TAG;
                Log.i(str, "getFloatHook; key: " + key);
                String s = (String) OverrideSharedPreferences.sOverrideSharedPreferences.get(key);
                try {
                    return Float.parseFloat(s);
                } catch (Exception e) {
                }
            }
            return ((Float) Hooking.callInstanceOrigin(getFloatBackup, thiz, new Object[]{key, Float.valueOf(defValue)})).floatValue();
        }

        @MethodParams({String.class, boolean.class})
        @HookMethod("getBoolean")
        public static boolean getBooleanHook(Object thiz, String key, boolean defValue) throws Throwable {
            if (OverrideSharedPreferences.sOverrideSharedPreferences.containsKey(key)) {
                String str = OverrideSharedPreferences.TAG;
                Log.i(str, "getBooleanHook; key: " + key);
                String s = (String) OverrideSharedPreferences.sOverrideSharedPreferences.get(key);
                try {
                    if (s.equalsIgnoreCase("true") || s.equalsIgnoreCase("yes")) {
                        return true;
                    }
                    return s.equalsIgnoreCase("1");
                } catch (Exception e) {
                }
            }
            return ((Boolean) Hooking.callInstanceOrigin(getBooleanBackup, thiz, new Object[]{key, Boolean.valueOf(defValue)})).booleanValue();
        }

        @MethodParams({String.class})
        @HookMethod("contains")
        public static boolean containsHook(Object thiz, String key) throws Throwable {
            if (OverrideSharedPreferences.sOverrideSharedPreferences.containsKey(key)) {
                String str = OverrideSharedPreferences.TAG;
                Log.i(str, "containsHook; key: " + key);
                return true;
            }
            return ((Boolean) Hooking.callInstanceOrigin(containsBackup, thiz, new Object[]{key})).booleanValue();
        }
    }

    @HookReflectClass("android.app.SharedPreferencesImpl$EditorImpl")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @HookMethodBackup("putBoolean")
        @MethodParams({String.class, boolean.class})
        static Method putBooleanBackup;
        @HookMethodBackup("putFloat")
        @MethodParams({String.class, float.class})
        static Method putFloatBackup;
        @HookMethodBackup("putInt")
        @MethodParams({String.class, int.class})
        static Method putIntBackup;
        @HookMethodBackup("putLong")
        @MethodParams({String.class, long.class})
        static Method putLongBackup;
        @HookMethodBackup("putString")
        @MethodParams({String.class, String.class})
        static Method putStringBackup;
        @HookMethodBackup("putStringSet")
        @MethodParams({String.class, Set.class})
        static Method putStringSetBackup;

        @MethodParams({String.class, String.class})
        @HookMethod("putString")
        public static SharedPreferences.Editor putStringHook(Object thiz, String key, String value) throws Throwable {
            if (OverrideSharedPreferences.sOverrideSharedPreferences.containsKey(key)) {
                value = (String) OverrideSharedPreferences.sOverrideSharedPreferences.get(key);
                String str = OverrideSharedPreferences.TAG;
                Log.i(str, "putStringHook; key: " + key + ", value: " + value);
            }
            return (SharedPreferences.Editor) Hooking.callInstanceOrigin(putStringBackup, thiz, new Object[]{key, value});
        }

        @MethodParams({String.class, Set.class})
        @HookMethod("putStringSet")
        public static SharedPreferences.Editor putStringSetHook(Object thiz, String key, Set<String> values) throws Throwable {
            if (OverrideSharedPreferences.sOverrideSharedPreferences.containsKey(key)) {
                String s = (String) OverrideSharedPreferences.sOverrideSharedPreferences.get(key);
                try {
                    values = new HashSet(Arrays.asList(s.split(",")));
                    String str = OverrideSharedPreferences.TAG;
                    Log.i(str, "putStringSetHook; key: " + key + ", values: " + values);
                } catch (Exception e) {
                }
            }
            return (SharedPreferences.Editor) Hooking.callInstanceOrigin(putStringSetBackup, thiz, new Object[]{key, values});
        }

        @MethodParams({String.class, int.class})
        @HookMethod("putInt")
        public static SharedPreferences.Editor putIntHook(Object thiz, String key, int value) throws Throwable {
            if (OverrideSharedPreferences.sOverrideSharedPreferences.containsKey(key)) {
                String s = (String) OverrideSharedPreferences.sOverrideSharedPreferences.get(key);
                try {
                    value = Integer.parseInt(s);
                    String str = OverrideSharedPreferences.TAG;
                    Log.i(str, "putIntHook; key: " + key + ", value: " + value);
                } catch (Exception e) {
                }
            }
            return (SharedPreferences.Editor) Hooking.callInstanceOrigin(putIntBackup, thiz, new Object[]{key, Integer.valueOf(value)});
        }

        @MethodParams({String.class, long.class})
        @HookMethod("putLong")
        public static SharedPreferences.Editor putLongHook(Object thiz, String key, long value) throws Throwable {
            if (OverrideSharedPreferences.sOverrideSharedPreferences.containsKey(key)) {
                String s = (String) OverrideSharedPreferences.sOverrideSharedPreferences.get(key);
                try {
                    value = Long.parseLong(s);
                    String str = OverrideSharedPreferences.TAG;
                    Log.i(str, "putLongHook; key: " + key + ", value: " + value);
                } catch (Exception e) {
                }
            }
            return (SharedPreferences.Editor) Hooking.callInstanceOrigin(putLongBackup, thiz, new Object[]{key, Long.valueOf(value)});
        }

        @MethodParams({String.class, float.class})
        @HookMethod("putFloat")
        public static SharedPreferences.Editor putFloatHook(Object thiz, String key, float value) throws Throwable {
            if (OverrideSharedPreferences.sOverrideSharedPreferences.containsKey(key)) {
                String s = (String) OverrideSharedPreferences.sOverrideSharedPreferences.get(key);
                try {
                    value = Float.parseFloat(s);
                    String str = OverrideSharedPreferences.TAG;
                    Log.i(str, "putFloatHook; key: " + key + ", value: " + value);
                } catch (Exception e) {
                }
            }
            return (SharedPreferences.Editor) Hooking.callInstanceOrigin(putFloatBackup, thiz, new Object[]{key, Float.valueOf(value)});
        }

        @MethodParams({String.class, boolean.class})
        @HookMethod("putBoolean")
        public static SharedPreferences.Editor putBooleanHook(Object thiz, String key, boolean value) throws Throwable {
            boolean z;
            if (OverrideSharedPreferences.sOverrideSharedPreferences.containsKey(key)) {
                String s = (String) OverrideSharedPreferences.sOverrideSharedPreferences.get(key);
                try {
                    if (!s.equalsIgnoreCase("true") && !s.equalsIgnoreCase("yes") && !s.equalsIgnoreCase("1")) {
                        z = false;
                        value = z;
                        String str = OverrideSharedPreferences.TAG;
                        Log.i(str, "putBooleanHook; key: " + key + ", value: " + value);
                    }
                    z = true;
                    value = z;
                    String str2 = OverrideSharedPreferences.TAG;
                    Log.i(str2, "putBooleanHook; key: " + key + ", value: " + value);
                } catch (Exception e) {
                }
            }
            return (SharedPreferences.Editor) Hooking.callInstanceOrigin(putBooleanBackup, thiz, new Object[]{key, Boolean.valueOf(value)});
        }
    }
}
