package com.applisto.appcloner.classes.secondary;

import android.os.Handler;
import android.view.Display;
import android.view.WindowManager;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.WindowManagerGlobalHook;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class HideNotch extends ActivityLifecycleListener {
    private static final String TAG = HideNotch.class.getSimpleName();
    private Handler mHandler = new Handler();

    public void install() {
        Log.i(TAG, "install; ");
        init();
        new WindowManagerGlobalHook() { // from class: com.applisto.appcloner.classes.secondary.HideNotch.1
            @Override // com.applisto.appcloner.classes.secondary.util.WindowManagerGlobalHook, com.applisto.appcloner.classes.secondary.util.GenericProxy, java.lang.reflect.InvocationHandler
            public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                String name = method.getName();
                if ("add".equals(name) || "addToDisplay".equals(name) || "addWithoutInputChannel".equals(name) || "addToDisplayWithoutInputChannel".equals(name) || "relayout".equals(name)) {
                    String str = HideNotch.TAG;
                    Log.i(str, "invoke; name: " + name);
                    WindowManager.LayoutParams params = (WindowManager.LayoutParams) args[2];
                    if (params != null) {
                        boolean fullscreen = params.x == 0 && params.y == 0 && params.width == -1 && params.height == -1;
                        if (fullscreen) {
                            WindowManager windowManager = (WindowManager) Utils.getApplication().getSystemService("window");
                            Display display = windowManager.getDefaultDisplay();
                            int width = display.getWidth();
                            int height = display.getHeight();
                            int rotation = display.getRotation();
                            String str2 = HideNotch.TAG;
                            Log.i(str2, "invoke; width: " + width + ", height: " + height + ", rotation: " + rotation);
                            if (rotation == 0) {
                                params.height = height;
                                params.gravity = 80;
                                Log.i(HideNotch.TAG, "invoke; bottom");
                            } else if (rotation == 1) {
                                params.width = width;
                                params.gravity = 5;
                                Log.i(HideNotch.TAG, "invoke; right");
                            } else if (rotation == 2) {
                                params.height = height;
                                params.gravity = 48;
                                Log.i(HideNotch.TAG, "invoke; top");
                            } else if (rotation == 3) {
                                params.width = width;
                                params.gravity = 3;
                                Log.i(HideNotch.TAG, "invoke; left");
                            }
                        }
                    }
                }
                return method.invoke(this.mOriginalInstance, args);
            }
        }.install();
    }
}
