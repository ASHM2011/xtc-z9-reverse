package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class AlwaysAllowCopyPaste {
    private static final String TAG = AlwaysAllowCopyPaste.class.getSimpleName();
    private static Field sInsertionControllerEnabledField;

    static {
        try {
            Class clazz = Class.forName("android.widget.Editor");
            sInsertionControllerEnabledField = clazz.getDeclaredField("mInsertionControllerEnabled");
            sInsertionControllerEnabledField.setAccessible(true);
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook1.class);
        Hooking.addHookClass(Hook2.class);
        Hooking.addHookClass(Hook3.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookClass(TextView.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @MethodParams({boolean.class})
        @HookMethod("setTextIsSelectable")
        public static void setTextIsSelectableHook(TextView thiz, boolean selectable) {
        }

        @MethodParams({ActionMode.Callback.class})
        @HookMethod("setCustomSelectionActionModeCallback")
        public static void setCustomSelectionActionModeCallbackHook(TextView thiz, ActionMode.Callback actionModeCallback) {
        }
    }

    @HookClass(View.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @HookMethodBackup("setLongClickable")
        @MethodParams({boolean.class})
        static Method backup;

        @MethodParams({boolean.class})
        @HookMethod("setLongClickable")
        public static void hook(View thiz, boolean longClickable) throws Throwable {
            if (!longClickable) {
                return;
            }
            Hooking.callInstanceOrigin(backup, thiz, new Object[]{true});
        }
    }

    @HookReflectClass("android.widget.Editor")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook3 {
        @HookMethodBackup("onTouchEvent")
        @MethodParams({MotionEvent.class})
        static Method backup;

        @MethodParams({MotionEvent.class})
        @HookMethod("onTouchEvent")
        public static void hook(Object thiz, MotionEvent event) throws Throwable {
            AlwaysAllowCopyPaste.sInsertionControllerEnabledField.set(thiz, true);
            Hooking.callInstanceOrigin(backup, thiz, new Object[]{event});
        }
    }
}
