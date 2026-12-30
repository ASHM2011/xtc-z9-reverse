package com.applisto.appcloner.classes.secondary.util;

import android.content.Context;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.MethodParams;
import java.io.File;
import java.lang.reflect.Method;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class FileConstructorHook {
    private static final String TAG = FileConstructorHook.class.getSimpleName();
    private static List<FileConstructorHook> sHooks = new ArrayList();
    private static boolean sInstalled;

    protected abstract void onConstructFile1(AtomicReference<File> atomicReference, AtomicReference<String> atomicReference2);

    protected abstract void onConstructFile2(AtomicReference<String> atomicReference);

    protected abstract void onConstructFile3(AtomicReference<String> atomicReference, AtomicReference<String> atomicReference2);

    protected abstract void onConstructFile4(AtomicReference<URI> atomicReference);

    public void install(Context context) {
        Log.i(TAG, "install; ");
        if (!sInstalled) {
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook.class);
            Log.i(TAG, "install; hooks installed");
            sInstalled = true;
        }
        sHooks.add(this);
        String str = TAG;
        Log.i(str, "install; installed FileConstructorHook: " + getClass());
    }

    @HookClass(File.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup
        @MethodParams({File.class, String.class})
        static Method constructor1Backup;
        @HookMethodBackup
        @MethodParams({String.class})
        static Method constructor2Backup;
        @HookMethodBackup
        @MethodParams({String.class, String.class})
        static Method constructor3Backup;
        @HookMethodBackup
        @MethodParams({URI.class})
        static Method constructor4Backup;

        @MethodParams({File.class, String.class})
        @HookMethod
        public static void constructor1Hook(Object thiz, File parent, String child) throws Throwable {
            String str = FileConstructorHook.TAG;
            Log.i(str, "constructor1Hook; parent: " + parent + ", child: " + child);
            AtomicReference<File> parentRef = new AtomicReference<>(parent);
            AtomicReference<String> childRef = new AtomicReference<>(child);
            for (FileConstructorHook hook : FileConstructorHook.sHooks) {
                hook.onConstructFile1(parentRef, childRef);
            }
            Hooking.callInstanceOrigin(constructor1Backup, thiz, new Object[]{parentRef.get(), childRef.get()});
        }

        @MethodParams({String.class})
        @HookMethod
        public static void constructor2Hook(Object thiz, String pathname) throws Throwable {
            String str = FileConstructorHook.TAG;
            Log.i(str, "constructor2Hook; pathname: " + pathname);
            AtomicReference<String> pathnameRef = new AtomicReference<>(pathname);
            for (FileConstructorHook hook : FileConstructorHook.sHooks) {
                hook.onConstructFile2(pathnameRef);
            }
            Hooking.callInstanceOrigin(constructor2Backup, thiz, new Object[]{pathnameRef.get()});
        }

        @MethodParams({String.class, String.class})
        @HookMethod
        public static void constructor3Hook(Object thiz, String parent, String child) throws Throwable {
            String str = FileConstructorHook.TAG;
            Log.i(str, "constructor3Hook; parent: " + parent + ", child: " + child);
            AtomicReference<String> parentRef = new AtomicReference<>(parent);
            AtomicReference<String> childRef = new AtomicReference<>(child);
            for (FileConstructorHook hook : FileConstructorHook.sHooks) {
                hook.onConstructFile3(parentRef, childRef);
            }
            Hooking.callInstanceOrigin(constructor3Backup, thiz, new Object[]{parentRef.get(), childRef.get()});
        }

        @MethodParams({URI.class})
        @HookMethod
        public static void constructor4Hook(Object thiz, URI uri) throws Throwable {
            String str = FileConstructorHook.TAG;
            Log.i(str, "constructor4Hook; uri: " + uri);
            AtomicReference<URI> uriRef = new AtomicReference<>(uri);
            for (FileConstructorHook hook : FileConstructorHook.sHooks) {
                hook.onConstructFile4(uriRef);
            }
            Hooking.callInstanceOrigin(constructor4Backup, thiz, new Object[]{uriRef.get()});
        }
    }
}
