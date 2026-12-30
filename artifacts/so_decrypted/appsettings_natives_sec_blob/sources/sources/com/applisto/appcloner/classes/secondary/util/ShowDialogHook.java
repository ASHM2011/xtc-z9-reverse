package com.applisto.appcloner.classes.secondary.util;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class ShowDialogHook {
    private static final String TAG = ShowDialogHook.class.getSimpleName();
    private static final List<ShowDialogHook> sHooks = new ArrayList();
    private static boolean sInstalled;

    protected abstract Boolean handleShowDialog(Dialog dialog);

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
        Log.i(str, "install; installed ShowAlertDialogHook: " + getClass());
    }

    @HookReflectClass("android.app.AlertDialog")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("show")
        static Method showBackup;

        @HookMethod("show")
        public static void showHook(Dialog thiz) throws Throwable {
            Boolean b;
            for (ShowDialogHook hook : ShowDialogHook.sHooks) {
                try {
                    b = hook.handleShowDialog(thiz);
                } catch (Throwable t) {
                    Log.w(ShowDialogHook.TAG, t);
                }
                if (b != null) {
                    if (b.booleanValue()) {
                        Log.i(ShowDialogHook.TAG, "showHook; forcing show dialog");
                        Hooking.callInstanceOrigin(showBackup, thiz, new Object[0]);
                        return;
                    }
                    Log.i(ShowDialogHook.TAG, "showHook; skipping show dialog");
                    return;
                }
            }
            Hooking.callInstanceOrigin(showBackup, thiz, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getAlertDialogText(Dialog dialog) {
        Field field;
        Object obj;
        StringBuilder b = new StringBuilder();
        try {
            if (dialog instanceof AlertDialog) {
                if (!(dialog instanceof ProgressDialog)) {
                    try {
                        field = dialog.getClass().getDeclaredField("mAlert");
                    } catch (NoSuchFieldException e) {
                        Log.w(TAG, e);
                        field = AlertDialog.class.getDeclaredField("mAlert");
                    }
                    field.setAccessible(true);
                    obj = field.get(dialog);
                } else {
                    obj = dialog;
                }
                appendTextFields(obj, b);
            } else {
                Field[] declaredFields = dialog.getClass().getDeclaredFields();
                int length = declaredFields.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Field f = declaredFields[i];
                    if (!f.getType().toString().contains("AlertController")) {
                        i++;
                    } else {
                        f.setAccessible(true);
                        Object obj2 = f.get(dialog);
                        if (obj2 != null) {
                            appendTextFields(obj2, b);
                        }
                    }
                }
            }
            View decorView = dialog.getWindow().peekDecorView();
            if (decorView instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) decorView;
                appendViewText(viewGroup, b);
            }
        } catch (Exception e2) {
            Log.w(TAG, e2);
        }
        return b.toString();
    }

    private static void appendTextFields(Object obj, StringBuilder b) throws IllegalAccessException {
        Field[] fields = obj.getClass().getDeclaredFields();
        for (Field f : fields) {
            Class<?> type = f.getType();
            if (CharSequence.class.isAssignableFrom(type)) {
                f.setAccessible(true);
                CharSequence text = (CharSequence) f.get(obj);
                if (!TextUtils.isEmpty(text)) {
                    b.append(text);
                    b.append('\n');
                }
            }
        }
    }

    private static void appendViewText(ViewGroup viewGroup, StringBuilder b) {
        int childCount = viewGroup.getChildCount();
        for (int n = 0; n < childCount; n++) {
            View v = viewGroup.getChildAt(n);
            if (v instanceof ViewGroup) {
                appendViewText((ViewGroup) v, b);
            } else if (v instanceof TextView) {
                b.append(((TextView) v).getText());
                b.append('\n');
            }
        }
    }
}
