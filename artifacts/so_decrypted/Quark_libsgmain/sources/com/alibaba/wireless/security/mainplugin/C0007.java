package com.alibaba.wireless.security.mainplugin;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
/* renamed from: com.alibaba.wireless.security.mainplugin.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0007 {

    /* renamed from: а  reason: contains not printable characters */
    private static Object f53;

    /* renamed from: б  reason: contains not printable characters */
    private static Method f54;

    /* renamed from: в  reason: contains not printable characters */
    private static Method f55;

    /* renamed from: г  reason: contains not printable characters */
    private static Field f56;

    /* renamed from: д  reason: contains not printable characters */
    private static Class f57;

    /* renamed from: а  reason: contains not printable characters */
    public static Object m35() {
        try {
            if (f57 != null) {
                Field[] declaredFields = f57.getDeclaredFields();
                int length = declaredFields.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Field field = declaredFields[i];
                    if (!field.isSynthetic() && !field.getType().isPrimitive() && !Modifier.isStatic(field.getModifiers()) && Modifier.isPrivate(field.getModifiers()) && !Modifier.isFinal(field.getModifiers()) && !field.getType().getPackage().getName().startsWith("android.") && !field.getType().getPackage().getName().startsWith("java.")) {
                        Class<?>[] interfaces = field.getType().getInterfaces();
                        if (interfaces.length > 0 && "com.alibaba.wireless.security.framework.ISGPluginManager".equals(interfaces[0].getName())) {
                            f56 = field;
                            break;
                        }
                    }
                    i++;
                }
            }
            if (f53 == null || f56 == null) {
                return null;
            }
            f56.setAccessible(true);
            return f56.get(f53);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: б  reason: contains not printable characters */
    public static void m36() {
        try {
            Class<?> cls = Class.forName("com.alibaba.wireless.security.framework.SGApmMonitorManager");
            f57 = cls;
            if (cls != null) {
                Method method = cls.getMethod("getInstance", new Class[0]);
                f54 = f57.getMethod("monitorStart", String.class);
                f55 = f57.getMethod("monitorEnd", String.class);
                if (method != null) {
                    f53 = method.invoke(f57, new Object[0]);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: в  reason: contains not printable characters */
    public static void m37(String str) {
        try {
            if (f53 == null || f55 == null) {
                return;
            }
            f55.invoke(f53, str);
        } catch (Exception unused) {
        }
    }

    /* renamed from: г  reason: contains not printable characters */
    public static void m38(String str) {
        try {
            if (f53 == null || f54 == null) {
                return;
            }
            f54.invoke(f53, str);
        } catch (Exception unused) {
        }
    }
}
