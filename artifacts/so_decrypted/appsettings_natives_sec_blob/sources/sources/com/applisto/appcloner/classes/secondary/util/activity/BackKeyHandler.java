package com.applisto.appcloner.classes.secondary.util.activity;

import android.app.Activity;
import android.os.Build;
import com.applisto.appcloner.classes.secondary.util.GenericProxy;
import com.applisto.appcloner.classes.secondary.util.IActivityManagerHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class BackKeyHandler extends ActivityLifecycleListener {
    private static final String TAG = BackKeyHandler.class.getSimpleName();
    private List<Object> mActivityTokens = new ArrayList();
    private Map<Object, Activity> mActivities = new WeakHashMap();

    protected abstract boolean handleBackPressed(Activity activity);

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void init() {
        super.init();
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                Class<?> clazz = Class.forName("android.app.ActivityTaskManager");
                Field field = clazz.getDeclaredField("IActivityTaskManagerSingleton");
                field.setAccessible(true);
                Object singleton = field.get(null);
                clazz.getMethod("getService", new Class[0]).invoke(null, new Object[0]);
                new GenericProxy() { // from class: com.applisto.appcloner.classes.secondary.util.activity.BackKeyHandler.1
                    @Override // com.applisto.appcloner.classes.secondary.util.GenericProxy, java.lang.reflect.InvocationHandler
                    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                        if ("onBackPressedOnTaskRoot".equals(method.getName())) {
                            Object token = args[0];
                            String str = BackKeyHandler.TAG;
                            Log.i(str, "invoke; token: " + token + ", mActivityTokens: " + BackKeyHandler.this.mActivityTokens);
                            if (BackKeyHandler.this.mActivityTokens.isEmpty() || BackKeyHandler.this.mActivityTokens.get(0) != token) {
                                BackKeyHandler.this.removeToken(token);
                            } else {
                                BackKeyHandler backKeyHandler = BackKeyHandler.this;
                                if (!backKeyHandler.handleBackPressed((Activity) backKeyHandler.mActivities.get(token))) {
                                    return null;
                                }
                            }
                        }
                        return super.invoke(proxy, method, args);
                    }
                }.installField(Class.forName("android.util.Singleton"), "mInstance", singleton);
            } else {
                new IActivityManagerHook() { // from class: com.applisto.appcloner.classes.secondary.util.activity.BackKeyHandler.2
                    private boolean mRecursion;

                    @Override // com.applisto.appcloner.classes.secondary.util.GenericProxy, java.lang.reflect.InvocationHandler
                    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                        if ("finishActivity".equals(method.getName()) || "moveActivityTaskToBack".equals(method.getName())) {
                            Log.i(BackKeyHandler.TAG, "invoke; finishActivity/moveActivityTaskToBack; ");
                            if (!this.mRecursion) {
                                Object token = args[0];
                                String str = BackKeyHandler.TAG;
                                Log.i(str, "invoke; token: " + token + ", mActivityTokens: " + BackKeyHandler.this.mActivityTokens);
                                if (BackKeyHandler.this.mActivityTokens.isEmpty() || BackKeyHandler.this.mActivityTokens.get(0) != token) {
                                    BackKeyHandler.this.removeToken(token);
                                } else if (!"moveActivityTaskToBack".equals(method.getName()) && !Log.getStackTraceString(new Exception()).contains("onBackPressed")) {
                                    Log.i(BackKeyHandler.TAG, "invoke; no onBackPressed");
                                } else {
                                    this.mRecursion = true;
                                    try {
                                        if (!BackKeyHandler.this.handleBackPressed((Activity) BackKeyHandler.this.mActivities.get(token))) {
                                            return false;
                                        }
                                    } finally {
                                        this.mRecursion = false;
                                    }
                                }
                            }
                        }
                        return super.invoke(proxy, method, args);
                    }
                }.install();
                Log.i(TAG, "onCreate; IActivityManagerHook installed");
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(Activity activity) {
        int flags = activity.getIntent().getFlags();
        if ((268435456 & flags) != 0) {
            Log.i(TAG, "onActivityCreated; new task");
            this.mActivityTokens.clear();
        }
        Object token = getActivityToken(activity);
        if (!this.mActivityTokens.contains(token)) {
            this.mActivityTokens.add(token);
            this.mActivities.put(token, activity);
        }
        String str = TAG;
        Log.i(str, "onActivityCreated; activity: " + activity + ", flags: " + flags + ", mActivityTokens: " + this.mActivityTokens);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityDestroyed(Activity activity) {
        super.onActivityDestroyed(activity);
        removeToken(getActivityToken(activity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeToken(Object token) {
        do {
        } while (this.mActivityTokens.remove(token));
        this.mActivities.remove(token);
        String str = TAG;
        Log.i(str, "removeToken; mActivityTokens: " + this.mActivityTokens);
    }

    private static Object getActivityToken(Activity activity) {
        try {
            Field f = Activity.class.getDeclaredField("mToken");
            f.setAccessible(true);
            return f.get(activity);
        } catch (Exception e) {
            Log.w(TAG, e);
            return "";
        }
    }
}
