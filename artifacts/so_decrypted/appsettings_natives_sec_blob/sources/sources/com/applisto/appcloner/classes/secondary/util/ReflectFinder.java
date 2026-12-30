package com.applisto.appcloner.classes.secondary.util;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ReflectFinder {
    private static final String TAG = ReflectFinder.class.getSimpleName();
    private Map<Integer, Field> mFields = new HashMap();
    private Map<Integer, Method> mMethods = new HashMap();

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public interface FieldFilter {
        boolean accept(Field field);
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public interface MethodFilter {
        boolean accept(Method method);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005d, code lost:
        r1 = r5;
        r1.setAccessible(true);
        r9.mFields.put(java.lang.Integer.valueOf(r0), r1);
        r2 = com.applisto.appcloner.classes.secondary.util.ReflectFinder.TAG;
        com.applisto.appcloner.classes.secondary.util.Log.i(r2, "findField; found field: " + r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized Field findField(Class clazz, FieldFilter filter) {
        Field field;
        int key = System.identityHashCode(filter);
        field = this.mFields.get(Integer.valueOf(key));
        if (field == null) {
            Field[] fields = clazz.getFields();
            int length = fields.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                Field f = fields[i2];
                if (!filter.accept(f)) {
                    i2++;
                } else {
                    field = f;
                    field.setAccessible(true);
                    this.mFields.put(Integer.valueOf(key), field);
                    String str = TAG;
                    Log.i(str, "findField; found field: " + field);
                    break;
                }
            }
            if (field == null) {
                Field[] declaredFields = clazz.getDeclaredFields();
                int length2 = declaredFields.length;
                while (true) {
                    if (i >= length2) {
                        break;
                    }
                    Field f2 = declaredFields[i];
                    if (filter.accept(f2)) {
                        break;
                    }
                    i++;
                }
            }
        }
        return field;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005d, code lost:
        r1 = r5;
        r1.setAccessible(true);
        r9.mMethods.put(java.lang.Integer.valueOf(r0), r1);
        r2 = com.applisto.appcloner.classes.secondary.util.ReflectFinder.TAG;
        com.applisto.appcloner.classes.secondary.util.Log.i(r2, "findMethod; found method: " + r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized Method findMethod(Class clazz, MethodFilter filter) {
        Method method;
        int key = System.identityHashCode(filter);
        method = this.mMethods.get(Integer.valueOf(key));
        if (method == null) {
            Method[] methods = clazz.getMethods();
            int length = methods.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                Method m = methods[i2];
                if (!filter.accept(m)) {
                    i2++;
                } else {
                    method = m;
                    method.setAccessible(true);
                    this.mMethods.put(Integer.valueOf(key), method);
                    String str = TAG;
                    Log.i(str, "findMethod; found method: " + method);
                    break;
                }
            }
            if (method == null) {
                Method[] declaredMethods = clazz.getDeclaredMethods();
                int length2 = declaredMethods.length;
                while (true) {
                    if (i >= length2) {
                        break;
                    }
                    Method m2 = declaredMethods[i];
                    if (filter.accept(m2)) {
                        break;
                    }
                    i++;
                }
            }
        }
        return method;
    }
}
