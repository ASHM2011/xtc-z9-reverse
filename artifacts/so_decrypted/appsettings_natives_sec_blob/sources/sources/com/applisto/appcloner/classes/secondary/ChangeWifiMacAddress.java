package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.system.ErrnoException;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.ReflectionUtil;
import com.applisto.appcloner.classes.secondary.util.SystemServiceHook;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookReflectClass;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.NetworkInterface;
import java.util.Arrays;
import java.util.Random;
import libcore.io.ForwardingOs;
import libcore.io.Libcore;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ChangeWifiMacAddress {
    private static String sMacAddress;
    private static final String TAG = ChangeWifiMacAddress.class.getSimpleName();
    private static byte[] sMacAddressBytes = {2, 0, 0, 0, 0, 0};

    public void install(Context context, String changeWifiMacAddress, String customWifiMacAddress, int seed) {
        String str = TAG;
        Log.i(str, "install; changeWifiMacAddress: " + changeWifiMacAddress + ", customWifiMacAddress: " + customWifiMacAddress + ", seed: " + seed);
        if ("HIDE".equals(changeWifiMacAddress)) {
            sMacAddress = getDefaultMacAddress();
        } else if ("RANDOM".equals(changeWifiMacAddress)) {
            sMacAddress = getRandomMacAddress(context, seed);
        } else {
            sMacAddress = customWifiMacAddress;
        }
        String str2 = TAG;
        Log.i(str2, "install; sMacAddress: " + sMacAddress);
        sMacAddressBytes = hexStringToByteArray(sMacAddress.replace(":", ""));
        String str3 = TAG;
        Log.i(str3, "install; sMacAddressBytes: " + Arrays.toString(sMacAddressBytes));
        installWifiManagerHook(context);
        installNetworkInterfaceHook(context);
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookReflectClass("java.net.NetworkInterface")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethod("getHardwareAddress")
        public static byte[] getHardwareAddressHook(NetworkInterface thiz) {
            Log.i(ChangeWifiMacAddress.TAG, "getHardwareAddressHook; ");
            return ChangeWifiMacAddress.sMacAddressBytes;
        }
    }

    private String getDefaultMacAddress() {
        try {
            Field f = WifiInfo.class.getField("DEFAULT_MAC_ADDRESS");
            return (String) f.get(null);
        } catch (Exception e) {
            return "02:00:00:00:00:00";
        }
    }

    private String getRandomMacAddress(Context context, int seed) {
        String baseHashString = seed == 0 ? ChangeAndroidId.getBaseHashString(context) : Integer.toString(seed);
        Log.i(TAG, "getRandomMacAddress; baseHashString: " + baseHashString);
        Random random = new Random((long) baseHashString.hashCode());
        byte[] bytes = new byte[6];
        random.nextBytes(bytes);
        StringBuilder buf = new StringBuilder();
        for (byte b : bytes) {
            if (buf.length() > 0) {
                buf.append(':');
            }
            buf.append(String.format("%02X", Byte.valueOf(b)));
        }
        return buf.toString();
    }

    private void installWifiManagerHook(Context context) {
        try {
            WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
            if (wifiManager != null) {
                installWifiManagerHook(wifiManager);
                SystemServiceHook.install(context, "wifi", WifiManager.class, wifiManager);
                Log.i(TAG, "installWifiManagerHook; done");
            }
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    private void installWifiManagerHook(WifiManager wifiManager) {
        try {
            final Object originalService = ReflectionUtil.getFieldValue(wifiManager, "mService");
            InvocationHandler invocationHandler = new InvocationHandler() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$ChangeWifiMacAddress$vG5Uc10qIt4ltdD6XF0WrjRO3yM
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    return ChangeWifiMacAddress.this.lambda$installWifiManagerHook$0$ChangeWifiMacAddress(originalService, obj, method, objArr);
                }
            };
            Class<?> clazz = Class.forName("android.net.wifi.IWifiManager");
            Object proxy = Proxy.newProxyInstance(getClass().getClassLoader(), new Class[]{clazz}, invocationHandler);
            ReflectionUtil.setFieldValue(wifiManager, "mService", proxy);
            Log.i(TAG, "installWifiManagerHook; installed proxy");
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    public /* synthetic */ Object lambda$installWifiManagerHook$0$ChangeWifiMacAddress(Object originalService, Object proxy, Method method, Object[] args) throws Throwable {
        Object res = method.invoke(originalService, args);
        if ("getConnectionInfo".equals(method.getName())) {
            WifiInfo wifiInfo = (WifiInfo) res;
            setMacAddress(wifiInfo, sMacAddress);
            String str = TAG;
            Log.i(str, "invoke; set macAddress; wifiInfo: " + wifiInfo);
        }
        return res;
    }

    private void setMacAddress(WifiInfo wifiInfo, String macAddress) {
        try {
            Field f = WifiInfo.class.getDeclaredField("mMacAddress");
            f.setAccessible(true);
            f.set(wifiInfo, macAddress);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private void installNetworkInterfaceHook(final Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            Libcore.os = new ForwardingOs(Libcore.os) { // from class: com.applisto.appcloner.classes.secondary.ChangeWifiMacAddress.1
                private File mMacAddressFile;

                @Override // libcore.io.ForwardingOs
                public FileDescriptor open(String path, int flags, int mode) throws ErrnoException {
                    synchronized (this) {
                        if (path != null) {
                            if (path.endsWith("wlan0/address")) {
                                try {
                                    if (this.mMacAddressFile == null) {
                                        File filesDir = context.getFilesDir();
                                        this.mMacAddressFile = new File(filesDir, "wlan0_address.txt");
                                        this.mMacAddressFile.deleteOnExit();
                                        FileOutputStream fos = new FileOutputStream(this.mMacAddressFile);
                                        fos.write((ChangeWifiMacAddress.sMacAddress + "\n").getBytes("UTF-8"));
                                        fos.flush();
                                        fos.close();
                                        String str = ChangeWifiMacAddress.TAG;
                                        Log.i(str, "open; saved macAddress: " + ChangeWifiMacAddress.sMacAddress + ", mMacAddressFile: " + this.mMacAddressFile);
                                    }
                                    File filesDir2 = this.mMacAddressFile;
                                    path = filesDir2.getAbsolutePath();
                                    String str2 = ChangeWifiMacAddress.TAG;
                                    Log.i(str2, "open; path: " + path);
                                } catch (Exception e) {
                                    Log.w(ChangeWifiMacAddress.TAG, e);
                                }
                            }
                        }
                    }
                    return super.open(path, flags, mode);
                }
            };
        }
        Log.i(TAG, "installNetworkInterfaceHook; done");
    }

    private static byte[] hexStringToByteArray(String s) {
        byte[] b = new byte[s.length() / 2];
        for (int i = 0; i < b.length; i++) {
            int index = i * 2;
            int v = Integer.parseInt(s.substring(index, index + 2), 16);
            b[i] = (byte) v;
        }
        return b;
    }
}
