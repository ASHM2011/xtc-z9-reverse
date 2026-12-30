package com.applisto.appcloner.classes.secondary.util;

import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class GetNetworkInterfacesHook {
    private static final String TAG = GetNetworkInterfacesHook.class.getSimpleName();
    private static final List<GetNetworkInterfacesHook> sHooks = new ArrayList();
    private static boolean sInstalled;

    protected abstract boolean allowNetworkInterface(NetworkInterface networkInterface);

    public synchronized void install() {
        Log.i(TAG, "install; ");
        if (!sInstalled) {
            Hooking.initHooking(Utils.getApplication());
            Hooking.addHookClass(Hook.class);
            Log.i(TAG, "install; hooks installed");
            sInstalled = true;
        }
        sHooks.add(this);
    }

    @HookClass(NetworkInterface.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("getNetworkInterfaces")
        static Method getNetworkInterfacesBackup;

        @HookMethod("getNetworkInterfaces")
        public static Enumeration<NetworkInterface> getNetworkInterfacesHook() throws Throwable {
            Log.i(GetNetworkInterfacesHook.TAG, "getNetworkInterfacesHook; ");
            Enumeration<NetworkInterface> e = (Enumeration) Hooking.callStaticOrigin(getNetworkInterfacesBackup, new Object[0]);
            List<NetworkInterface> networkInterfaces = new ArrayList<>();
            if (e != null) {
                while (e.hasMoreElements()) {
                    NetworkInterface networkInterface = e.nextElement();
                    boolean allow = true;
                    Iterator it = GetNetworkInterfacesHook.sHooks.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        GetNetworkInterfacesHook hook = (GetNetworkInterfacesHook) it.next();
                        if (!hook.allowNetworkInterface(networkInterface)) {
                            allow = false;
                            break;
                        }
                    }
                    if (allow) {
                        networkInterfaces.add(networkInterface);
                    }
                }
            }
            return Collections.enumeration(networkInterfaces);
        }

        public static Enumeration<NetworkInterface> getNetworkInterfacesHook(Class clazz) throws Throwable {
            return getNetworkInterfacesHook();
        }
    }
}
