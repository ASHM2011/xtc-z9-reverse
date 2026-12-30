package com.applisto.appcloner.classes.secondary.util;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class GenericProxy implements InvocationHandler {
    private static final String TAG = GenericProxy.class.getSimpleName();
    protected Object mOriginalInstance;

    public void installStaticField(Object o, String fieldName) {
        installStaticField((Class) o.getClass(), fieldName);
    }

    public void installStaticField(String className, String fieldName) {
        try {
            installField(Class.forName(className), fieldName, null);
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    public void installStaticField(Class clazz, String fieldName) {
        installField(clazz, fieldName, null);
    }

    public void installMemberField(Object o, String fieldName) {
        installField(o.getClass(), fieldName, o);
    }

    public void installField(Class clazz, String fieldName, Object instance) {
        try {
            Field field = clazz.getDeclaredField(fieldName);
            field.setAccessible(true);
            this.mOriginalInstance = field.get(instance);
            if (this.mOriginalInstance == null) {
                initOriginalInstance(clazz, instance);
                this.mOriginalInstance = field.get(instance);
            }
            Class<?>[] interfaces = getInterfaces();
            Object proxy = Proxy.newProxyInstance(getClass().getClassLoader(), interfaces, this);
            field.set(instance, proxy);
            String str = TAG;
            Log.i(str, "installField; installed proxy for " + fieldName + "; interfaces: " + Arrays.asList(interfaces));
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    protected Class<?>[] getInterfaces() {
        return this.mOriginalInstance.getClass().getInterfaces();
    }

    protected void initOriginalInstance(Class clazz, Object instance) throws Exception {
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        try {
            Object res = method.invoke(this.mOriginalInstance, args);
            return res;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
