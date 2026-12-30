package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.content.SharedPreferences;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.PathClassScanner;
import com.applisto.appcloner.classes.secondary.util.ResourcesHook;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class FabricWorkaround {
    private static final String TAG = FabricWorkaround.class.getSimpleName();
    private static Method sCrashMethod;
    private static Class sCrashlyticsClass;
    private static String sCrashlyticsClassName;
    private static Class sCrashlyticsCoreClass;
    private static Method sIsBuildIdValidMethod;
    private static Method sLog2Method;
    private static Method sLogExceptionMethod;
    private static Method sLogMethod;
    private static Method sSetBoolMethod;
    private static Method sSetDoubleMethod;
    private static Method sSetFloatMethod;
    private static Method sSetIntMethod;
    private static Method sSetLongMethod;
    private static Method sSetStringMethod;
    private static Method sSetUserEmailMethod;
    private static Method sSetUserIdentifierMethod;
    private static Method sSetUserNameMethod;

    public static void install(Context context, Properties strings) {
        Log.i(TAG, "install; ");
        SharedPreferences preferences = context.getSharedPreferences("com.google.firebase.crashlytics.prefs", 0);
        preferences.edit().putBoolean("firebase_crashlytics_collection_enabled", false).apply();
        sCrashlyticsClassName = strings.getProperty("crashlyticsClassName");
        sCrashlyticsClass = new PathClassScanner() { // from class: com.applisto.appcloner.classes.secondary.FabricWorkaround.1
            @Override // com.applisto.appcloner.classes.secondary.util.PathClassScanner
            protected boolean acceptClassName(String className) {
                return FabricWorkaround.sCrashlyticsClassName == null ? className.startsWith("com.crashlytics.android.") : FabricWorkaround.sCrashlyticsClassName.equals(className);
            }

            @Override // com.applisto.appcloner.classes.secondary.util.PathClassScanner
            protected boolean acceptClass(Class<?> clazz) {
                boolean res = false;
                if (!clazz.isInterface()) {
                    Method[] methods = clazz.getDeclaredMethods();
                    boolean res2 = false;
                    for (Method method : methods) {
                        if (Modifier.isStatic(method.getModifiers()) && method.getExceptionTypes().length == 0) {
                            Class<?>[] params = method.getParameterTypes();
                            if (params.length == 0) {
                                res2 = true;
                            } else if (params.length == 1 && Throwable.class.equals(params[0])) {
                                Method unused = FabricWorkaround.sLogExceptionMethod = method;
                            } else if (params.length == 1 && String.class.equals(params[0])) {
                                if (FabricWorkaround.sLogMethod == null) {
                                    Method unused2 = FabricWorkaround.sLogMethod = method;
                                } else if (FabricWorkaround.sSetUserIdentifierMethod == null) {
                                    Method unused3 = FabricWorkaround.sSetUserIdentifierMethod = method;
                                } else if (FabricWorkaround.sSetUserNameMethod == null) {
                                    Method unused4 = FabricWorkaround.sSetUserNameMethod = method;
                                } else {
                                    Method unused5 = FabricWorkaround.sSetUserEmailMethod = method;
                                }
                            } else if (params.length == 2 && String.class.equals(params[0]) && String.class.equals(params[1])) {
                                Method unused6 = FabricWorkaround.sSetStringMethod = method;
                            } else if (params.length == 2 && String.class.equals(params[0]) && Boolean.TYPE.equals(params[1])) {
                                Method unused7 = FabricWorkaround.sSetBoolMethod = method;
                            } else if (params.length == 2 && String.class.equals(params[0]) && Integer.TYPE.equals(params[1])) {
                                Method unused8 = FabricWorkaround.sSetIntMethod = method;
                            } else if (params.length == 2 && String.class.equals(params[0]) && Long.TYPE.equals(params[1])) {
                                Method unused9 = FabricWorkaround.sSetLongMethod = method;
                            } else if (params.length == 2 && String.class.equals(params[0]) && Float.TYPE.equals(params[1])) {
                                Method unused10 = FabricWorkaround.sSetFloatMethod = method;
                            } else if (params.length == 2 && String.class.equals(params[0]) && Double.TYPE.equals(params[1])) {
                                Method unused11 = FabricWorkaround.sSetDoubleMethod = method;
                            } else if (params.length == 3 && Integer.TYPE.equals(params[0]) && String.class.equals(params[1]) && String.class.equals(params[2])) {
                                Method unused12 = FabricWorkaround.sLog2Method = method;
                            }
                        } else if (Void.class.equals(method.getReturnType())) {
                            Method unused13 = FabricWorkaround.sCrashMethod = method;
                        }
                    }
                    res = res2;
                }
                return res && !(FabricWorkaround.sLogExceptionMethod == null && FabricWorkaround.sLogMethod == null && FabricWorkaround.sSetUserIdentifierMethod == null && FabricWorkaround.sSetStringMethod == null && FabricWorkaround.sSetBoolMethod == null && FabricWorkaround.sSetIntMethod == null && FabricWorkaround.sSetLongMethod == null && FabricWorkaround.sSetFloatMethod == null && FabricWorkaround.sSetDoubleMethod == null);
            }
        }.findClass();
        String str = TAG;
        Log.i(str, "install; sCrashlyticsClass: " + sCrashlyticsClass + ", sLogExceptionMethod: " + sLogExceptionMethod + ", sLogMethod: " + sLogMethod + ", sLog2Method: " + sLog2Method + ", sSetUserIdentifierMethod: " + sSetUserIdentifierMethod + ", sSetUserNameMethod: " + sSetUserNameMethod + ", sSetUserEmailMethod: " + sSetUserEmailMethod + ", sSetStringMethod: " + sSetStringMethod + ", sSetBoolMethod: " + sSetBoolMethod + ", sSetIntMethod: " + sSetIntMethod + ", sSetLongMethod: " + sSetLongMethod + ", sSetFloatMethod: " + sSetFloatMethod + ", sSetDoubleMethod: " + sSetDoubleMethod + ", sCrashMethod: " + sCrashMethod);
        sCrashlyticsCoreClass = new PathClassScanner() { // from class: com.applisto.appcloner.classes.secondary.FabricWorkaround.2
            @Override // com.applisto.appcloner.classes.secondary.util.PathClassScanner
            protected boolean acceptClassName(String className) {
                return className.startsWith("com.crashlytics.android.core.");
            }

            @Override // com.applisto.appcloner.classes.secondary.util.PathClassScanner
            protected boolean acceptClass(Class<?> clazz) {
                Method[] methods = clazz.getDeclaredMethods();
                for (Method method : methods) {
                    if (Modifier.isStatic(method.getModifiers())) {
                        Class<?>[] params = method.getParameterTypes();
                        if (params.length == 2 && String.class.equals(params[0]) && Boolean.TYPE.equals(params[1])) {
                            Method unused = FabricWorkaround.sIsBuildIdValidMethod = method;
                            return true;
                        }
                    }
                }
                return false;
            }
        }.findClass();
        String str2 = TAG;
        StringBuilder sb = new StringBuilder();
        sb.append("install; sCrashlyticsCoreClass: ");
        sb.append(sCrashlyticsCoreClass);
        sb.append(", sIsBuildIdValidMethod: ");
        sb.append(sIsBuildIdValidMethod);
        Log.i(str2, sb.toString());
        Hooking.initHooking(context);
        if (sCrashlyticsClass != null) {
            Hooking.addHookClass(Hook1.class);
        }
        if (sCrashlyticsCoreClass != null) {
            Hooking.addHookClass(Hook2.class);
        }
        Log.i(TAG, "install; hooks installed");
        try {
            final int resId1 = context.getResources().getIdentifier("google_crash_reporting_api_key", "string", context.getPackageName());
            final int resId3 = context.getResources().getIdentifier("io.fabric.ApiKey", "string", context.getPackageName());
            final int resId4 = context.getResources().getIdentifier("com.crashlytics.android.build_id", "string", context.getPackageName());
            String str3 = TAG;
            Log.i(str3, "install; resId1: " + resId1 + ", resId3: " + resId3 + ", resId4: " + resId4);
            if (resId1 != 0 || resId3 != 0 || resId4 != 0) {
                new ResourcesHook() { // from class: com.applisto.appcloner.classes.secondary.FabricWorkaround.3
                    @Override // com.applisto.appcloner.classes.secondary.util.ResourcesHook
                    protected CharSequence getText(int id, CharSequence original) {
                        if (id != 0) {
                            if (id == resId1 || id == resId3 || id == resId4) {
                                return "_";
                            }
                            return null;
                        }
                        return null;
                    }
                }.install(context);
            }
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        public static Class getHookClass() {
            return FabricWorkaround.sCrashlyticsClass;
        }

        @MethodParams({Throwable.class})
        @HookMethod("")
        public static void logExceptionHook(Throwable throwable) {
            String str = FabricWorkaround.TAG;
            Log.i(str, "logExceptionHook; throwable: " + Log.getStackTraceString(throwable));
        }

        public static void logExceptionHook(Class clazz, Throwable throwable) {
            logExceptionHook(throwable);
        }

        @MethodParams({String.class})
        @HookMethod("")
        public static void logHook(String msg) {
            Log.i(FabricWorkaround.TAG, "logHook; ");
        }

        public static void logHook(Class clazz, String msg) {
            logHook(msg);
        }

        @MethodParams({String.class})
        @HookMethod("")
        public static void log2Hook(int priority, String tag, String msg) {
            Log.i(FabricWorkaround.TAG, "log2Hook; ");
        }

        public static void log2Hook(Class clazz, int priority, String tag, String msg) {
            log2Hook(priority, tag, msg);
        }

        @MethodParams({String.class})
        @HookMethod("")
        public static void setUserIdentifierHook(String identifier) {
            Log.i(FabricWorkaround.TAG, "setUserIdentifierHook; ");
        }

        public static void setUserIdentifierHook(Class clazz, String identifier) {
            setUserIdentifierHook(identifier);
        }

        @MethodParams({String.class})
        @HookMethod("")
        public static void setUserNameHook(String name) {
            Log.i(FabricWorkaround.TAG, "setUserNameHook; ");
        }

        public static void setUserNameHook(Class clazz, String name) {
            setUserNameHook(name);
        }

        @MethodParams({String.class})
        @HookMethod("")
        public static void setUserEmailHook(String email) {
            Log.i(FabricWorkaround.TAG, "setUserEmailHook; ");
        }

        public static void setUserEmailHook(Class clazz, String email) {
            setUserEmailHook(email);
        }

        @MethodParams({String.class, String.class})
        @HookMethod("")
        public static void setStringHook(String key, String value) {
            Log.i(FabricWorkaround.TAG, "setStringHook; ");
        }

        public static void setStringHook(Class clazz, String key, String value) {
            setStringHook(key, value);
        }

        @MethodParams({String.class, boolean.class})
        @HookMethod("")
        public static void setBoolHook(String key, boolean value) {
            Log.i(FabricWorkaround.TAG, "setBoolHook; ");
        }

        public static void setBoolHook(Class clazz, String key, boolean value) {
            setBoolHook(key, value);
        }

        @MethodParams({String.class, int.class})
        @HookMethod("")
        public static void setIntHook(String key, int value) {
            Log.i(FabricWorkaround.TAG, "setIntHook; ");
        }

        public static void setIntHook(Class clazz, String key, int value) {
            setIntHook(key, value);
        }

        @MethodParams({String.class, long.class})
        @HookMethod("")
        public static void setLongHook(String key, long value) {
            Log.i(FabricWorkaround.TAG, "setLongHook; ");
        }

        public static void setLongHook(Class clazz, String key, long value) {
            setLongHook(key, value);
        }

        @MethodParams({String.class, float.class})
        @HookMethod("")
        public static void setFloatHook(String key, float value) {
            Log.i(FabricWorkaround.TAG, "setFloatHook; ");
        }

        public static void setFloatHook(Class clazz, String key, float value) {
            setFloatHook(key, value);
        }

        @MethodParams({String.class, double.class})
        @HookMethod("")
        public static void setDoubleHook(String key, double value) {
            Log.i(FabricWorkaround.TAG, "setDoubleHook; ");
        }

        public static void setDoubleHook(Class clazz, String key, double value) {
            setDoubleHook(key, value);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public static Method getHookMethod(Method targetMethod) {
            char c;
            String name = targetMethod.getName();
            switch (name.hashCode()) {
                case -1597098471:
                    if (name.equals("setUserIdentifierHook")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1097048362:
                    if (name.equals("setStringHook")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case -685406021:
                    if (name.equals("setUserNameHook")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -572313763:
                    if (name.equals("setFloatHook")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case -300434001:
                    if (name.equals("setBoolHook")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case -85446591:
                    if (name.equals("setLongHook")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 341363335:
                    if (name.equals("logHook")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 635894512:
                    if (name.equals("setIntHook")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 1072395566:
                    if (name.equals("logExceptionHook")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 1134817810:
                    if (name.equals("setUserEmailHook")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 1254791830:
                    if (name.equals("setDoubleHook")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case 1846714730:
                    if (name.equals("crashHook")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case 1970849713:
                    if (name.equals("log2Hook")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return FabricWorkaround.sLogExceptionMethod;
                case 1:
                    return FabricWorkaround.sLogMethod;
                case 2:
                    return FabricWorkaround.sLog2Method;
                case 3:
                    return FabricWorkaround.sSetUserIdentifierMethod;
                case 4:
                    return FabricWorkaround.sSetUserNameMethod;
                case 5:
                    return FabricWorkaround.sSetUserEmailMethod;
                case 6:
                    return FabricWorkaround.sSetStringMethod;
                case 7:
                    return FabricWorkaround.sSetBoolMethod;
                case '\b':
                    return FabricWorkaround.sSetIntMethod;
                case '\t':
                    return FabricWorkaround.sSetLongMethod;
                case '\n':
                    return FabricWorkaround.sSetFloatMethod;
                case 11:
                    return FabricWorkaround.sSetDoubleMethod;
                case '\f':
                    return FabricWorkaround.sCrashMethod;
                default:
                    return null;
            }
        }
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        public static Class getHookClass() {
            return FabricWorkaround.sCrashlyticsCoreClass;
        }

        @MethodParams({String.class, boolean.class})
        @HookMethod("")
        public static boolean isBuildIdValidHook(String buildId, boolean requireValid) {
            String str = FabricWorkaround.TAG;
            Log.i(str, "isBuildIdValidHook; buildId: " + buildId);
            return true;
        }

        public static boolean isBuildIdValidHook(Class clazz, String buildId, boolean requireValid) {
            return isBuildIdValidHook(buildId, requireValid);
        }

        public static Method getHookMethod(Method targetMethod) {
            return FabricWorkaround.sIsBuildIdValidMethod;
        }
    }
}
