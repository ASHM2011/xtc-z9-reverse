package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.applisto.appcloner.classes.secondary.util.FloatingKeyboardView;
import com.applisto.appcloner.classes.secondary.util.GenericProxy;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class InAppFloatingKeyboard extends ActivityViewVisitorLifecycleListener {
    private static final String TAG = InAppFloatingKeyboard.class.getSimpleName();
    private static final int TAG_KEY = 685894033;
    private Set<IBinder> mWindowTokens = new HashSet();

    public void install(Context context, String inAppFloatingKeyboard) {
        String str = TAG;
        Log.i(str, "install; inAppFloatingKeyboard: " + inAppFloatingKeyboard);
        init();
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
            new GenericProxy() { // from class: com.applisto.appcloner.classes.secondary.InAppFloatingKeyboard.1
                @Override // com.applisto.appcloner.classes.secondary.util.GenericProxy, java.lang.reflect.InvocationHandler
                public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                    try {
                        String name = method.getName();
                        if ("startInputOrWindowGainedFocus".equals(name)) {
                            IBinder windowToken = (IBinder) args[2];
                            if (windowToken != null && InAppFloatingKeyboard.this.mWindowTokens.contains(windowToken)) {
                                return null;
                            }
                        } else if ("showSoftInput".equals(name)) {
                            String resultReceiverToString = "" + args[2];
                            if (!resultReceiverToString.contains("chromium") && !resultReceiverToString.contains("web") && !resultReceiverToString.contains("browser")) {
                                return false;
                            }
                        }
                    } catch (Throwable t) {
                        Log.w(InAppFloatingKeyboard.TAG, t);
                    }
                    return super.invoke(proxy, method, args);
                }
            }.installMemberField(inputMethodManager, "mService");
            Log.i(TAG, "install; InputMethodManager hook installed");
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener
    protected boolean processView(View v) {
        EditText editText;
        FloatingKeyboardView floatingKeyboardView;
        if ((v instanceof EditText) && v.getTag(TAG_KEY) == null && (floatingKeyboardView = getFloatingKeyboardView((editText = (EditText) v))) != null) {
            this.mWindowTokens.add(editText.getWindowToken());
            floatingKeyboardView.registerEditText(editText);
            return true;
        }
        return true;
    }

    private FloatingKeyboardView getFloatingKeyboardView(EditText editText) {
        FloatingKeyboardView keyboardView = (FloatingKeyboardView) editText.getTag(TAG_KEY);
        if (keyboardView != null) {
            return keyboardView;
        }
        ViewParent parent = editText.getParent();
        while (parent.getParent() instanceof ViewGroup) {
            parent = parent.getParent();
        }
        String str = TAG;
        Log.i(str, "getFloatingKeyboardView; parent: " + parent);
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            FloatingKeyboardView keyboardView2 = new FloatingKeyboardView(editText.getContext());
            viewGroup.addView(keyboardView2);
            editText.setTag(TAG_KEY, keyboardView2);
            return keyboardView2;
        }
        return keyboardView;
    }
}
