package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.MethodParams;
import com.swift.sandhook.annotation.MethodReflectParams;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisableAudioFocus {
    private static final String TAG = DisableAudioFocus.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookClass(AudioManager.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @MethodParams({AudioManager.OnAudioFocusChangeListener.class, int.class, int.class})
        @HookMethod("requestAudioFocus")
        public static int requestAudioFocusHook1(AudioManager thiz, AudioManager.OnAudioFocusChangeListener l, int streamType, int durationHint) {
            String str = DisableAudioFocus.TAG;
            Log.i(str, "requestAudioFocusHook1; l: " + l + ", streamType: " + streamType + ", durationHint: " + durationHint);
            return 1;
        }

        @MethodParams({AudioManager.OnAudioFocusChangeListener.class, AudioAttributes.class, int.class, int.class})
        @HookMethod("requestAudioFocus")
        public static int requestAudioFocusHook2(AudioManager thiz, AudioManager.OnAudioFocusChangeListener l, AudioAttributes requestAttributes, int durationHint, int flags) {
            String str = DisableAudioFocus.TAG;
            Log.i(str, "requestAudioFocusHook2; l: " + l + ", requestAttributes: " + requestAttributes + ", durationHint: " + durationHint + ", flags: " + flags);
            return 1;
        }

        @HookMethod("requestAudioFocus")
        @MethodReflectParams({"android.media.AudioManager$OnAudioFocusChangeListener", "android.media.AudioAttributes", MethodReflectParams.INT, MethodReflectParams.INT, "android.media.audiopolicy.AudioPolicy"})
        public static int requestAudioFocusHook3(AudioManager thiz, AudioManager.OnAudioFocusChangeListener l, AudioAttributes requestAttributes, int durationHint, int flags, Object ap) {
            String str = DisableAudioFocus.TAG;
            Log.i(str, "requestAudioFocusHook3; l: " + l + ", requestAttributes: " + requestAttributes + ", durationHint: " + durationHint + ", flags: " + flags + ", ap: " + ap);
            return 1;
        }

        @MethodParams({AudioManager.OnAudioFocusChangeListener.class})
        @HookMethod("abandonAudioFocus")
        public static int abandonAudioFocusHook(AudioManager thiz, AudioManager.OnAudioFocusChangeListener l) {
            String str = DisableAudioFocus.TAG;
            Log.i(str, "abandonAudioFocusHook; l: " + l);
            return 1;
        }

        @MethodParams({AudioFocusRequest.class})
        @HookMethod("requestAudioFocus")
        public static int requestAudioFocusHook(AudioManager thiz, AudioFocusRequest focusRequest) {
            String str = DisableAudioFocus.TAG;
            Log.i(str, "requestAudioFocusHook; focusRequest: " + focusRequest);
            return 1;
        }

        @HookMethod("requestAudioFocus")
        @MethodReflectParams({"android.media.AudioFocusRequest", "android.media.audiopolicy.AudioPolicy"})
        public static int requestAudioFocusHook(AudioManager thiz, AudioFocusRequest focusRequest, Object ap) {
            String str = DisableAudioFocus.TAG;
            Log.i(str, "requestAudioFocusHook; focusRequest: " + focusRequest);
            return 1;
        }

        @MethodParams({AudioFocusRequest.class})
        @HookMethod("abandonAudioFocusRequest")
        public static int abandonAudioFocusRequestHook(AudioManager thiz, AudioFocusRequest focusRequest) {
            String str = DisableAudioFocus.TAG;
            Log.i(str, "abandonAudioFocusRequestHook; focusRequest: " + focusRequest);
            return 1;
        }
    }
}
