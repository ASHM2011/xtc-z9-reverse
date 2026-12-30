package com.applisto.appcloner.classes.secondary.util;

import android.content.Context;
import android.media.AudioManager;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class KeepAudioFocus extends GenericProxy {
    private static final String TAG = KeepAudioFocus.class.getSimpleName();
    private final Context mContext;

    public KeepAudioFocus(Context context) {
        this.mContext = context;
    }

    public void install() {
        AudioManager audioManager = (AudioManager) this.mContext.getSystemService("audio");
        audioManager.getMode();
        installStaticField(audioManager, "sService");
    }

    @Override // com.applisto.appcloner.classes.secondary.util.GenericProxy, java.lang.reflect.InvocationHandler
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        final Object oldAudioFocusDispatcher;
        if ("requestAudioFocus".equals(method.getName()) && (oldAudioFocusDispatcher = args[3]) != null) {
            Class clazz = Class.forName("android.media.IAudioFocusDispatcher");
            Object newAudioFocusDispatcherProxy = Proxy.newProxyInstance(getClass().getClassLoader(), new Class[]{clazz}, new InvocationHandler() { // from class: com.applisto.appcloner.classes.secondary.util.-$$Lambda$KeepAudioFocus$skfAvWD0zLmY40lmM75tQhwDSRQ
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method2, Object[] objArr) {
                    return KeepAudioFocus.lambda$invoke$0(oldAudioFocusDispatcher, obj, method2, objArr);
                }
            });
            args[3] = newAudioFocusDispatcherProxy;
            Log.i(TAG, "invoke; replaced audioFocusDispatcher");
        }
        return super.invoke(proxy, method, args);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Object lambda$invoke$0(Object oldAudioFocusDispatcher, Object proxy1, Method method1, Object[] args1) throws Throwable {
        String str = TAG;
        Log.i(str, "invoke; method: " + method1);
        if (args1 != null) {
            String str2 = TAG;
            Log.i(str2, "invoke; args: " + Arrays.asList(args1));
        }
        if ("dispatchAudioFocusChange".equals(method1.getName()) && ((Integer) args1[0]).intValue() == -1) {
            Log.i(TAG, "invoke; skip invoking dispatchAudioFocusChange for AUDIOFOCUS_LOSS");
            return null;
        }
        Object res = method1.invoke(oldAudioFocusDispatcher, args1);
        if (res != null) {
            String str3 = TAG;
            Log.i(str3, "invoke; res: " + res);
        }
        return null;
    }
}
