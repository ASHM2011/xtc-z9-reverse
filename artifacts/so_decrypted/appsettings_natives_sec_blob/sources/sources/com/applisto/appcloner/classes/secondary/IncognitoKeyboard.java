package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.os.ResultReceiver;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class IncognitoKeyboard extends ActivityViewVisitorLifecycleListener {
    private static Class sHookClass;
    private static Set<Class<?>> sHookedClasses;
    private static final String TAG = IncognitoKeyboard.class.getSimpleName();
    private static List<Class<?>> sHookClasses = new ArrayList();

    static {
        try {
            sHookClasses.add(Hook1.class);
            sHookClasses.add(Hook2.class);
            sHookClasses.add(Hook3.class);
            sHookClasses.add(Hook4.class);
            sHookClasses.add(Hook5.class);
            sHookClasses.add(Hook6.class);
            sHookClasses.add(Hook7.class);
            sHookClasses.add(Hook8.class);
            sHookClasses.add(Hook9.class);
            sHookClasses.add(Hook10.class);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
        sHookedClasses = new HashSet();
    }

    public void install(Context context) {
        Log.i(TAG, "install; ");
        init();
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookReflectClass("android.view.inputmethod.InputMethodManager")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("showSoftInput")
        @MethodParams({View.class, int.class, ResultReceiver.class})
        static Method showSoftInputBackup;

        @MethodParams({View.class, int.class, ResultReceiver.class})
        @HookMethod("showSoftInput")
        public static boolean showSoftInputHook(InputMethodManager thiz, View view, int flags, ResultReceiver resultReceiver) throws Throwable {
            String str = IncognitoKeyboard.TAG;
            Log.i(str, "showSoftInputHook; view.getClass(): " + view.getClass());
            try {
                if (!(view instanceof TextView)) {
                    Class<?> cls = view.getClass();
                    cls.getMethod("onCreateInputConnection", EditorInfo.class);
                    synchronized (IncognitoKeyboard.class) {
                        if (!IncognitoKeyboard.sHookedClasses.contains(cls)) {
                            IncognitoKeyboard.sHookedClasses.add(cls);
                            Class unused = IncognitoKeyboard.sHookClass = cls;
                            Class<?> hookClass = (Class) IncognitoKeyboard.sHookClasses.remove(0);
                            Hooking.addHookClass(hookClass);
                            String str2 = IncognitoKeyboard.TAG;
                            Log.i(str2, "showSoftInputHook; hooks installed; clazz: " + cls);
                        }
                    }
                } else {
                    TextView textView = (TextView) view;
                    textView.setImeOptions(textView.getImeOptions() | 16777216);
                }
            } catch (IndexOutOfBoundsException e) {
                Log.e(IncognitoKeyboard.TAG, "showSoftInputHook; no more hook classes available!");
            } catch (NoSuchMethodException e2) {
            } catch (Throwable t) {
                Log.w(IncognitoKeyboard.TAG, t);
            }
            return ((Boolean) Hooking.callInstanceOrigin(showSoftInputBackup, thiz, new Object[]{view, Integer.valueOf(flags), resultReceiver})).booleanValue();
        }
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @HookMethodBackup("onCreateInputConnection")
        @MethodParams({EditorInfo.class})
        static Method onCreateInputConnectionBackup;

        public static Class getHookClass() {
            return IncognitoKeyboard.sHookClass;
        }

        @MethodParams({EditorInfo.class})
        @HookMethod("onCreateInputConnection")
        public static InputConnection onCreateInputConnectionHook1(View thiz, EditorInfo editorInfo) throws Throwable {
            InputConnection inputConnection = (InputConnection) Hooking.callInstanceOrigin(onCreateInputConnectionBackup, thiz, new Object[]{editorInfo});
            if (editorInfo != null) {
                editorInfo.imeOptions |= 16777216;
            }
            return inputConnection;
        }
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @HookMethodBackup("onCreateInputConnection")
        @MethodParams({EditorInfo.class})
        static Method onCreateInputConnectionBackup;

        public static Class getHookClass() {
            return IncognitoKeyboard.sHookClass;
        }

        @MethodParams({EditorInfo.class})
        @HookMethod("onCreateInputConnection")
        public static InputConnection onCreateInputConnectionHook1(View thiz, EditorInfo editorInfo) throws Throwable {
            InputConnection inputConnection = (InputConnection) Hooking.callInstanceOrigin(onCreateInputConnectionBackup, thiz, new Object[]{editorInfo});
            if (editorInfo != null) {
                editorInfo.imeOptions |= 16777216;
            }
            return inputConnection;
        }
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook3 {
        @HookMethodBackup("onCreateInputConnection")
        @MethodParams({EditorInfo.class})
        static Method onCreateInputConnectionBackup;

        public static Class getHookClass() {
            return IncognitoKeyboard.sHookClass;
        }

        @MethodParams({EditorInfo.class})
        @HookMethod("onCreateInputConnection")
        public static InputConnection onCreateInputConnectionHook1(View thiz, EditorInfo editorInfo) throws Throwable {
            InputConnection inputConnection = (InputConnection) Hooking.callInstanceOrigin(onCreateInputConnectionBackup, thiz, new Object[]{editorInfo});
            if (editorInfo != null) {
                editorInfo.imeOptions |= 16777216;
            }
            return inputConnection;
        }
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook4 {
        @HookMethodBackup("onCreateInputConnection")
        @MethodParams({EditorInfo.class})
        static Method onCreateInputConnectionBackup;

        public static Class getHookClass() {
            return IncognitoKeyboard.sHookClass;
        }

        @MethodParams({EditorInfo.class})
        @HookMethod("onCreateInputConnection")
        public static InputConnection onCreateInputConnectionHook1(View thiz, EditorInfo editorInfo) throws Throwable {
            InputConnection inputConnection = (InputConnection) Hooking.callInstanceOrigin(onCreateInputConnectionBackup, thiz, new Object[]{editorInfo});
            if (editorInfo != null) {
                editorInfo.imeOptions |= 16777216;
            }
            return inputConnection;
        }
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook5 {
        @HookMethodBackup("onCreateInputConnection")
        @MethodParams({EditorInfo.class})
        static Method onCreateInputConnectionBackup;

        public static Class getHookClass() {
            return IncognitoKeyboard.sHookClass;
        }

        @MethodParams({EditorInfo.class})
        @HookMethod("onCreateInputConnection")
        public static InputConnection onCreateInputConnectionHook1(View thiz, EditorInfo editorInfo) throws Throwable {
            InputConnection inputConnection = (InputConnection) Hooking.callInstanceOrigin(onCreateInputConnectionBackup, thiz, new Object[]{editorInfo});
            if (editorInfo != null) {
                editorInfo.imeOptions |= 16777216;
            }
            return inputConnection;
        }
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook6 {
        @HookMethodBackup("onCreateInputConnection")
        @MethodParams({EditorInfo.class})
        static Method onCreateInputConnectionBackup;

        public static Class getHookClass() {
            return IncognitoKeyboard.sHookClass;
        }

        @MethodParams({EditorInfo.class})
        @HookMethod("onCreateInputConnection")
        public static InputConnection onCreateInputConnectionHook1(View thiz, EditorInfo editorInfo) throws Throwable {
            InputConnection inputConnection = (InputConnection) Hooking.callInstanceOrigin(onCreateInputConnectionBackup, thiz, new Object[]{editorInfo});
            if (editorInfo != null) {
                editorInfo.imeOptions |= 16777216;
            }
            return inputConnection;
        }
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook7 {
        @HookMethodBackup("onCreateInputConnection")
        @MethodParams({EditorInfo.class})
        static Method onCreateInputConnectionBackup;

        public static Class getHookClass() {
            return IncognitoKeyboard.sHookClass;
        }

        @MethodParams({EditorInfo.class})
        @HookMethod("onCreateInputConnection")
        public static InputConnection onCreateInputConnectionHook1(View thiz, EditorInfo editorInfo) throws Throwable {
            InputConnection inputConnection = (InputConnection) Hooking.callInstanceOrigin(onCreateInputConnectionBackup, thiz, new Object[]{editorInfo});
            if (editorInfo != null) {
                editorInfo.imeOptions |= 16777216;
            }
            return inputConnection;
        }
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook8 {
        @HookMethodBackup("onCreateInputConnection")
        @MethodParams({EditorInfo.class})
        static Method onCreateInputConnectionBackup;

        public static Class getHookClass() {
            return IncognitoKeyboard.sHookClass;
        }

        @MethodParams({EditorInfo.class})
        @HookMethod("onCreateInputConnection")
        public static InputConnection onCreateInputConnectionHook1(View thiz, EditorInfo editorInfo) throws Throwable {
            InputConnection inputConnection = (InputConnection) Hooking.callInstanceOrigin(onCreateInputConnectionBackup, thiz, new Object[]{editorInfo});
            if (editorInfo != null) {
                editorInfo.imeOptions |= 16777216;
            }
            return inputConnection;
        }
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook9 {
        @HookMethodBackup("onCreateInputConnection")
        @MethodParams({EditorInfo.class})
        static Method onCreateInputConnectionBackup;

        public static Class getHookClass() {
            return IncognitoKeyboard.sHookClass;
        }

        @MethodParams({EditorInfo.class})
        @HookMethod("onCreateInputConnection")
        public static InputConnection onCreateInputConnectionHook1(View thiz, EditorInfo editorInfo) throws Throwable {
            InputConnection inputConnection = (InputConnection) Hooking.callInstanceOrigin(onCreateInputConnectionBackup, thiz, new Object[]{editorInfo});
            if (editorInfo != null) {
                editorInfo.imeOptions |= 16777216;
            }
            return inputConnection;
        }
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook10 {
        @HookMethodBackup("onCreateInputConnection")
        @MethodParams({EditorInfo.class})
        static Method onCreateInputConnectionBackup;

        public static Class getHookClass() {
            return IncognitoKeyboard.sHookClass;
        }

        @MethodParams({EditorInfo.class})
        @HookMethod("onCreateInputConnection")
        public static InputConnection onCreateInputConnectionHook1(View thiz, EditorInfo editorInfo) throws Throwable {
            InputConnection inputConnection = (InputConnection) Hooking.callInstanceOrigin(onCreateInputConnectionBackup, thiz, new Object[]{editorInfo});
            if (editorInfo != null) {
                editorInfo.imeOptions |= 16777216;
            }
            return inputConnection;
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener
    protected boolean processView(View v) {
        if (v instanceof TextView) {
            TextView textView = (TextView) v;
            textView.setImeOptions(textView.getImeOptions() | 16777216);
            return true;
        }
        return true;
    }
}
