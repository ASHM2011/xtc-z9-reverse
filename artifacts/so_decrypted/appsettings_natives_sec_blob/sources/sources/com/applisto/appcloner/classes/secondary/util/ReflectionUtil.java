package com.applisto.appcloner.classes.secondary.util;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ReflectionUtil {
    private static final String TAG = ReflectionUtil.class.getSimpleName();

    public static Field getField(Class clazz, String name) {
        Field field;
        try {
            try {
                field = clazz.getField(name);
            } catch (NoSuchFieldException e) {
                field = clazz.getDeclaredField(name);
            }
            field.setAccessible(true);
            return field;
        } catch (Exception e2) {
            Class superClass = clazz.getSuperclass();
            if (superClass != null && !clazz.equals(superClass)) {
                return getField(superClass, name);
            }
            Log.w(TAG, e2);
            return null;
        }
    }

    public static <T> T getFieldValue(Object target, Field field) {
        try {
            return (T) field.get(target);
        } catch (Exception e) {
            Log.w(TAG, e);
            return null;
        }
    }

    public static <T> T getFieldValue(Object target, String name) {
        return (T) getFieldValue(target, getField(target.getClass(), name));
    }

    public static <T> T getStaticFieldValue(Class<?> clazz, Field field) {
        try {
            return (T) field.get(null);
        } catch (Exception e) {
            Log.w(TAG, e);
            return null;
        }
    }

    public static <T> T getStaticFieldValue(Class<?> clazz, String name) {
        return (T) getStaticFieldValue(clazz, getField(clazz, name));
    }

    public static void setFieldValue(Object target, String name, Object value) {
        setFieldValue(target, getField(target.getClass(), name), value);
    }

    public static void setStaticFieldValue(Class<?> clazz, String name, Object value) {
        setFieldValue((Object) null, getField(clazz, name), value);
    }

    private static void setFieldValue(Object target, Field field, Object value) {
        try {
            field.set(target, value);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    public static <T> T newInstance(String className, Object... args) {
        try {
            return (T) newInstance(Class.forName(className), args);
        } catch (Exception e) {
            Log.w(TAG, e);
            return null;
        }
    }

    public static <T> T newInstance(Class<T> clazz, Object... args) {
        try {
            if (args.length == 0) {
                return clazz.newInstance();
            }
            Constructor<?>[] constructors = clazz.getConstructors();
            for (Constructor<?> constructor : constructors) {
                if (checkParameterTypes(constructor.getParameterTypes(), args)) {
                    return (T) constructor.newInstance(args);
                }
            }
            return null;
        } catch (Exception e) {
            Log.w(TAG, e);
            return null;
        }
    }

    public static Object invokeMethod(Object target, String name, Object... args) {
        return invokeMethod(target, findMethod(target.getClass(), name, args), args);
    }

    public static Object invokeStaticMethod(Class<?> clazz, String name, Object... args) {
        return invokeMethod((Object) null, findMethod(clazz, name, args), args);
    }

    private static Method findMethod(Class<?> clazz, String name, Object... args) {
        Method[] methods;
        Method[] declaredMethods;
        for (Method method : clazz.getMethods()) {
            if (method.getName().equals(name) && checkParameterTypes(method.getParameterTypes(), args)) {
                method.setAccessible(true);
                return method;
            }
        }
        for (Method method2 : clazz.getDeclaredMethods()) {
            if (method2.getName().equals(name) && checkParameterTypes(method2.getParameterTypes(), args)) {
                method2.setAccessible(true);
                return method2;
            }
        }
        Class superClass = clazz.getSuperclass();
        if (superClass != null && !clazz.equals(superClass)) {
            return findMethod(superClass, name, args);
        }
        return null;
    }

    private static Object invokeMethod(Object target, Method method, Object... args) {
        try {
            return method.invoke(target, args);
        } catch (Exception e) {
            Log.w(TAG, e);
            return null;
        }
    }

    private static boolean checkParameterTypes(Class<?>[] parameterTypes, Object[] args) {
        if (parameterTypes.length != args.length) {
            return false;
        }
        for (int n = 0; n < parameterTypes.length; n++) {
            if (!checkParameterType(parameterTypes[n], args[n])) {
                return false;
            }
        }
        return true;
    }

    private static boolean checkParameterType(Class<?> parameterType, Object arg) {
        if (arg == null) {
            return true;
        }
        Class<?> argClass = arg.getClass();
        if ((parameterType == Byte.TYPE && argClass == Byte.class) || ((parameterType == Byte.class && argClass == Byte.TYPE) || ((parameterType == Short.TYPE && argClass == Short.class) || ((parameterType == Short.class && argClass == Short.TYPE) || ((parameterType == Integer.TYPE && argClass == Integer.class) || ((parameterType == Integer.class && argClass == Integer.TYPE) || ((parameterType == Long.TYPE && argClass == Long.class) || ((parameterType == Long.class && argClass == Long.TYPE) || ((parameterType == Float.TYPE && argClass == Float.class) || ((parameterType == Float.class && argClass == Float.TYPE) || ((parameterType == Double.TYPE && argClass == Double.class) || ((parameterType == Double.class && argClass == Double.TYPE) || ((parameterType == Boolean.TYPE && argClass == Boolean.class) || ((parameterType == Boolean.class && argClass == Boolean.TYPE) || ((parameterType == Character.TYPE && argClass == Character.class) || (parameterType == Character.class && argClass == Character.TYPE)))))))))))))))) {
            return true;
        }
        return parameterType.isAssignableFrom(argClass);
    }

    public static <T extends Enum<T>> T getEnum(String className, String name) {
        try {
            return (T) Enum.valueOf(Class.forName(className), name);
        } catch (Exception e) {
            Log.w(TAG, e);
            return null;
        }
    }
}
