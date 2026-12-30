package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.media.AudioManager;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class PreventAppFromChangingVolume {
    private static final String TAG = PreventAppFromChangingVolume.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookClass(AudioManager.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("adjustStreamVolume")
        @MethodParams({int.class, int.class, int.class})
        static Method adjustStreamVolumeBackup;
        @HookMethodBackup("adjustVolume")
        @MethodParams({int.class, int.class})
        static Method adjustVolumeBackup;
        @HookMethodBackup("setStreamMute")
        @MethodParams({int.class, boolean.class})
        static Method setStreamMuteBackup;
        @HookMethodBackup("setStreamVolume")
        @MethodParams({int.class, int.class, int.class})
        static Method setStreamVolumeBackup;

        @MethodParams({int.class, int.class, int.class})
        @HookMethod("setStreamVolume")
        public static void setStreamVolumeHook(AudioManager thiz, int streamType, int index, int flags) throws Throwable {
            if (allowChangeVolume()) {
                Hooking.callInstanceOrigin(setStreamVolumeBackup, thiz, new Object[]{Integer.valueOf(streamType), Integer.valueOf(index), Integer.valueOf(flags)});
            }
        }

        @MethodParams({int.class, int.class, int.class})
        @HookMethod("adjustStreamVolume")
        public static void adjustStreamVolumeHook(AudioManager thiz, int streamType, int direction, int flags) throws Throwable {
            if (allowChangeVolume()) {
                Hooking.callInstanceOrigin(adjustStreamVolumeBackup, thiz, new Object[]{Integer.valueOf(streamType), Integer.valueOf(direction), Integer.valueOf(flags)});
            }
        }

        @MethodParams({int.class, boolean.class})
        @HookMethod("setStreamMute")
        public static void setStreamMuteHook(AudioManager thiz, int streamType, boolean state) throws Throwable {
            if (allowChangeVolume()) {
                Hooking.callInstanceOrigin(setStreamMuteBackup, thiz, new Object[]{Integer.valueOf(streamType), Boolean.valueOf(state)});
            }
        }

        @MethodParams({int.class, int.class})
        @HookMethod("adjustVolume")
        public static void adjustVolumeHook(AudioManager thiz, int direction, int flags) throws Throwable {
            if (allowChangeVolume()) {
                Hooking.callInstanceOrigin(adjustVolumeBackup, thiz, new Object[]{Integer.valueOf(direction), Integer.valueOf(flags)});
            }
        }

        private static boolean allowChangeVolume() {
            StackTraceElement[] elements = new Exception().getStackTrace();
            for (int n = 2; n < elements.length && n < 5; n++) {
                String className = elements[n].getClassName();
                if (className.startsWith("com.applisto.appcloner.classes")) {
                    return true;
                }
            }
            return false;
        }
    }
}
