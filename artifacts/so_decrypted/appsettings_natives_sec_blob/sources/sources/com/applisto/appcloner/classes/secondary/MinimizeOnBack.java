package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.BackKeyHandler;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.MethodParams;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.WeakHashMap;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class MinimizeOnBack {
    private static final String TAG = MinimizeOnBack.class.getSimpleName();
    private static final List<Object> mActivityTokens = new ArrayList();
    private static final Map<Object, Activity> mActivities = new WeakHashMap();

    public static void install(Context context, boolean minimizeOnBack, final Properties stringsProperties) {
        String str = TAG;
        Log.i(str, "install; minimizeOnBack: " + minimizeOnBack);
        if (minimizeOnBack) {
            new BackKeyHandler() { // from class: com.applisto.appcloner.classes.secondary.MinimizeOnBack.1
                @Override // com.applisto.appcloner.classes.secondary.util.activity.BackKeyHandler
                protected boolean handleBackPressed(Activity activity) {
                    String str2 = MinimizeOnBack.TAG;
                    Log.i(str2, "handleBackPressed; activity: " + activity);
                    if (activity.moveTaskToBack(false)) {
                        Toast.makeText(activity, stringsProperties.getProperty("minimize_on_back_app_minimized_message"), 0).show();
                        return false;
                    }
                    return true;
                }
            }.init();
            return;
        }
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookClass(Activity.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @MethodParams({boolean.class})
        @HookMethod("moveTaskToBack")
        public static void moveTaskToBackHook(Activity thiz, boolean nonRoot) {
            String str = MinimizeOnBack.TAG;
            Log.i(str, "moveTaskToBackHook; nonRoot: " + nonRoot);
            thiz.finish();
        }
    }
}
