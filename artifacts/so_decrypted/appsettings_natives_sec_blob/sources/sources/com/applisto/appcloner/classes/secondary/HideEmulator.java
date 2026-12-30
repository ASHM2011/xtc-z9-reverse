package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.opengl.GLES20;
import com.applisto.appcloner.classes.secondary.util.ExecHook;
import com.applisto.appcloner.classes.secondary.util.FileConstructorHook;
import com.applisto.appcloner.classes.secondary.util.GetNetworkInterfacesHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.SystemPropertiesOverride;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.io.File;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.net.URI;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class HideEmulator {
    private static final String TAG = HideEmulator.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        try {
            new FileConstructorHook() { // from class: com.applisto.appcloner.classes.secondary.HideEmulator.1
                @Override // com.applisto.appcloner.classes.secondary.util.FileConstructorHook
                protected void onConstructFile1(AtomicReference<File> parentRef, AtomicReference<String> childRef) {
                    String str = HideEmulator.TAG;
                    Log.i(str, "onConstructFile1; parent: " + parentRef.get() + ", child: " + childRef.get());
                    checkPath(childRef);
                }

                @Override // com.applisto.appcloner.classes.secondary.util.FileConstructorHook
                protected void onConstructFile2(AtomicReference<String> pathnameRef) {
                    String str = HideEmulator.TAG;
                    Log.i(str, "onConstructFile2; pathname: " + pathnameRef.get());
                    checkPath(pathnameRef);
                }

                @Override // com.applisto.appcloner.classes.secondary.util.FileConstructorHook
                protected void onConstructFile3(AtomicReference<String> parentRef, AtomicReference<String> childRef) {
                    String str = HideEmulator.TAG;
                    Log.i(str, "onConstructFile3; parent: " + parentRef.get() + ", child: " + childRef.get());
                    checkPath(childRef);
                }

                @Override // com.applisto.appcloner.classes.secondary.util.FileConstructorHook
                protected void onConstructFile4(AtomicReference<URI> uriRef) {
                    String str = HideEmulator.TAG;
                    Log.i(str, "onConstructFile2; uri: " + uriRef.get());
                }

                private void checkPath(AtomicReference<String> ref) {
                    String name = ref.get();
                    if (name.endsWith("/proc/tty/drivers") || name.endsWith("/proc/cpuinfo") || name.endsWith("/qemud") || name.endsWith("/qemu_pipe") || name.endsWith("/init.goldfish.rc") || name.endsWith("/sys/qemu_trace") || name.endsWith("/system/bin/qemud") || name.endsWith("/genyd") || name.endsWith("/baseband_genyd") || name.endsWith("fstab.andy") || name.endsWith("ueventd.andy.rc") || name.endsWith("fstab.nox") || name.endsWith("init.nox.rc") || name.endsWith("ueventd.nox.rc") || name.endsWith("ueventd.android_x86.rc") || name.endsWith("x86.prop") || name.endsWith("ueventd.ttVM_x86.rc") || name.endsWith("init.ttVM_x86.rc") || name.endsWith("fstab.ttVM_x86") || name.endsWith("fstab.vbox86") || name.endsWith("init.vbox86.rc") || name.endsWith("ueventd.vbox86.rc") || name.endsWith("BstSharedFolder")) {
                        String str = HideEmulator.TAG;
                        Log.i(str, "accept; rejecting name: " + name);
                        ref.set("");
                    }
                }
            }.install(context);
            new ExecHook() { // from class: com.applisto.appcloner.classes.secondary.HideEmulator.2
                @Override // com.applisto.appcloner.classes.secondary.util.ExecHook
                protected String[] handleExec(String[] cmdarray) {
                    for (int n = 0; n < cmdarray.length; n++) {
                        String s = cmdarray[n];
                        if (s != null && s.contains("/system/bin/netcfg")) {
                            cmdarray[n] = "echo";
                        }
                    }
                    return cmdarray;
                }
            }.install();
            HideOtherApps.install(context, Arrays.asList("com.google.android.launcher.layouts.genymotion", "com.bluestacks", "com.bluestacks.filemanager", "com.bluestacks.appmart", "com.bluestacks.BstCommandProcessor", "com.bluestacks.settings", "com.bluestacks.home", "com.bluestacks.appguidance", "com.microvirt.installer", "com.microvirt.guide", "com.microvirt.tools", "com.microvirt.download", "com.microvirt.memuime", "com.microvirt.launcher", "com.microvirt.launcher2", "com.bignox.app"));
            SystemPropertiesOverride.overrideSystemProperty("init.svc.qemud", null);
            SystemPropertiesOverride.overrideSystemProperty("init.svc.qemu-props", null);
            SystemPropertiesOverride.overrideSystemProperty("qemu.hw.mainkeys", null);
            SystemPropertiesOverride.overrideSystemProperty("qemu.sf.fake_camera", null);
            SystemPropertiesOverride.overrideSystemProperty("qemu.sf.lcd_density", null);
            SystemPropertiesOverride.overrideSystemProperty("ro.bootloader", "");
            SystemPropertiesOverride.overrideSystemProperty("ro.bootmode", "");
            SystemPropertiesOverride.overrideSystemProperty("ro.hardware", "");
            SystemPropertiesOverride.overrideSystemProperty("ro.kernel.android.qemud", null);
            SystemPropertiesOverride.overrideSystemProperty("ro.kernel.qemu.gles", null);
            SystemPropertiesOverride.overrideSystemProperty("ro.kernel.qemu", "");
            SystemPropertiesOverride.overrideSystemProperty("ro.product.device", "");
            SystemPropertiesOverride.overrideSystemProperty("ro.product.model", "");
            SystemPropertiesOverride.overrideSystemProperty("ro.product.name", "");
            SystemPropertiesOverride.overrideSystemProperty("ro.serialno", null);
            SystemPropertiesOverride.overrideSystemProperty("ro.secure", "1");
            SystemPropertiesOverride.overrideSystemProperty("ro.build.type", "user");
            new GetNetworkInterfacesHook() { // from class: com.applisto.appcloner.classes.secondary.HideEmulator.3
                @Override // com.applisto.appcloner.classes.secondary.util.GetNetworkInterfacesHook
                protected boolean allowNetworkInterface(NetworkInterface networkInterface) {
                    String name = networkInterface.getName();
                    if (name != null && name.startsWith("eth")) {
                        String str = HideEmulator.TAG;
                        Log.i(str, "allowNetworkInterface; excluded networkInterface: " + networkInterface);
                        return false;
                    }
                    return true;
                }
            }.install();
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook1.class);
            Hooking.addHookClass(Hook2.class);
            Log.i(TAG, "install; hooks installed");
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    @HookClass(GLES20.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @HookMethodBackup("glGetString")
        @MethodParams({int.class})
        static Method glGetStringBackup;

        @MethodParams({int.class})
        @HookMethod("glGetString")
        public static String glGetStringHook(int name) throws Throwable {
            String str = HideEmulator.TAG;
            Log.i(str, "glGetStringHook; name: " + name);
            return name == 7937 ? "-" : (String) Hooking.callStaticOrigin(glGetStringBackup, new Object[]{Integer.valueOf(name)});
        }

        public static String glGetStringHook(Class clazz, int name) throws Throwable {
            return glGetStringHook(name);
        }
    }

    @HookReflectClass("com.felhr.emulatorspotter.IsThisAnEmulator")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @MethodParams({Context.class})
        @HookMethod("isEmulator")
        public static boolean isEmulatorHook(Object thiz, Context context) {
            Log.i(HideEmulator.TAG, "isEmulatorHook; ");
            return false;
        }

        @HookMethod("getEmulatorName")
        public static String getEmulatorNameHook(Object thiz) {
            Log.i(HideEmulator.TAG, "getEmulatorNameHook; ");
            return null;
        }
    }
}
