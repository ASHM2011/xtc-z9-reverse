package com.applisto.appcloner.classes.secondary.util;

import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class WindowManagerGlobalHook extends GenericProxy {
    public void install() {
        installStaticField("android.view.WindowManagerGlobal", "sWindowSession");
    }

    @Override // com.applisto.appcloner.classes.secondary.util.GenericProxy
    protected void initOriginalInstance(Class clazz, Object instance) throws Exception {
        clazz.getMethod("getWindowSession", new Class[0]).invoke(null, new Object[0]);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.GenericProxy, java.lang.reflect.InvocationHandler
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        return super.invoke(proxy, method, args);
    }
}
