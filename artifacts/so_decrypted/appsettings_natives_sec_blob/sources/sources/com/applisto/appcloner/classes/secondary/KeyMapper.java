package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import com.applisto.appcloner.classes.secondary.util.DecorViewDispatchKeyEventHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import java.lang.reflect.Field;
import java.util.Map;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class KeyMapper {
    private static final String TAG = KeyMapper.class.getSimpleName();

    public static void install(Context context, final Map<String, String> mappedKeys) {
        String str = TAG;
        Log.i(str, "install; mappedKeys: " + mappedKeys);
        new DecorViewDispatchKeyEventHook() { // from class: com.applisto.appcloner.classes.secondary.KeyMapper.1
            @Override // com.applisto.appcloner.classes.secondary.util.DecorViewDispatchKeyEventHook
            protected Boolean dispatchKeyEventHook(View decorView, KeyEvent event) {
                int keyCode = event.getKeyCode();
                String key = KeyEvent.keyCodeToString(keyCode);
                if (key.startsWith("KEYCODE_")) {
                    key = key.substring(8);
                }
                String mappedKey = (String) mappedKeys.get(key);
                if (mappedKey != null) {
                    String mappedKey2 = "KEYCODE_" + mappedKey;
                    int mappedKeyCode = KeyEvent.keyCodeFromString(mappedKey2);
                    Log.i(KeyMapper.TAG, "dispatchKeyEventHook; key: " + key + ", keyCode: " + keyCode + ", mappedKey: " + mappedKey2 + ", mappedKeyCode: " + mappedKeyCode);
                    try {
                        Field f = KeyEvent.class.getDeclaredField("mKeyCode");
                        f.setAccessible(true);
                        f.set(event, Integer.valueOf(mappedKeyCode));
                        return null;
                    } catch (Exception e) {
                        Log.w(KeyMapper.TAG, e);
                        return null;
                    }
                }
                return null;
            }
        }.install(context);
    }
}
