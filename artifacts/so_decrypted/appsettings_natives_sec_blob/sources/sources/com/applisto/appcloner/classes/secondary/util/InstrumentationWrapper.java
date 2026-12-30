package com.applisto.appcloner.classes.secondary.util;

import android.app.Activity;
import android.app.Application;
import android.app.Instrumentation;
import android.app.UiAutomation;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.PersistableBundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class InstrumentationWrapper extends Instrumentation {
    protected Object mActivityThread;
    protected final Instrumentation mOriginalInstrumentation;

    public InstrumentationWrapper() {
        try {
            Class<?> clazz = Class.forName("android.app.ActivityThread");
            try {
                Field f = clazz.getDeclaredField("sCurrentActivityThread");
                f.setAccessible(true);
                this.mActivityThread = f.get(null);
            } catch (NoSuchFieldException e) {
                Method m = clazz.getMethod("currentActivityThread", new Class[0]);
                this.mActivityThread = m.invoke(null, new Object[0]);
            }
            Field f2 = this.mActivityThread.getClass().getDeclaredField("mInstrumentation");
            f2.setAccessible(true);
            this.mOriginalInstrumentation = (Instrumentation) f2.get(this.mActivityThread);
            f2.set(this.mActivityThread, this);
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // android.app.Instrumentation
    public void onCreate(Bundle arguments) {
        this.mOriginalInstrumentation.onCreate(arguments);
    }

    @Override // android.app.Instrumentation
    public void start() {
        this.mOriginalInstrumentation.start();
    }

    @Override // android.app.Instrumentation
    public void onStart() {
        this.mOriginalInstrumentation.onStart();
    }

    @Override // android.app.Instrumentation
    public boolean onException(Object obj, Throwable e) {
        return this.mOriginalInstrumentation.onException(obj, e);
    }

    @Override // android.app.Instrumentation
    public void sendStatus(int resultCode, Bundle results) {
        this.mOriginalInstrumentation.sendStatus(resultCode, results);
    }

    @Override // android.app.Instrumentation
    public void finish(int resultCode, Bundle results) {
        this.mOriginalInstrumentation.finish(resultCode, results);
    }

    @Override // android.app.Instrumentation
    public void setAutomaticPerformanceSnapshots() {
        this.mOriginalInstrumentation.setAutomaticPerformanceSnapshots();
    }

    @Override // android.app.Instrumentation
    public void startPerformanceSnapshot() {
        this.mOriginalInstrumentation.startPerformanceSnapshot();
    }

    @Override // android.app.Instrumentation
    public void endPerformanceSnapshot() {
        this.mOriginalInstrumentation.endPerformanceSnapshot();
    }

    @Override // android.app.Instrumentation
    public void onDestroy() {
        this.mOriginalInstrumentation.onDestroy();
    }

    @Override // android.app.Instrumentation
    public Context getContext() {
        return this.mOriginalInstrumentation.getContext();
    }

    @Override // android.app.Instrumentation
    public ComponentName getComponentName() {
        return this.mOriginalInstrumentation.getComponentName();
    }

    @Override // android.app.Instrumentation
    public Context getTargetContext() {
        return this.mOriginalInstrumentation.getTargetContext();
    }

    @Override // android.app.Instrumentation
    public boolean isProfiling() {
        return this.mOriginalInstrumentation.isProfiling();
    }

    @Override // android.app.Instrumentation
    public void startProfiling() {
        this.mOriginalInstrumentation.startProfiling();
    }

    @Override // android.app.Instrumentation
    public void stopProfiling() {
        this.mOriginalInstrumentation.stopProfiling();
    }

    @Override // android.app.Instrumentation
    public void setInTouchMode(boolean inTouch) {
        this.mOriginalInstrumentation.setInTouchMode(inTouch);
    }

    @Override // android.app.Instrumentation
    public void waitForIdle(Runnable recipient) {
        this.mOriginalInstrumentation.waitForIdle(recipient);
    }

    @Override // android.app.Instrumentation
    public void waitForIdleSync() {
        this.mOriginalInstrumentation.waitForIdleSync();
    }

    @Override // android.app.Instrumentation
    public void runOnMainSync(Runnable runner) {
        this.mOriginalInstrumentation.runOnMainSync(runner);
    }

    @Override // android.app.Instrumentation
    public Activity startActivitySync(Intent intent) {
        return this.mOriginalInstrumentation.startActivitySync(intent);
    }

    @Override // android.app.Instrumentation
    public void addMonitor(Instrumentation.ActivityMonitor monitor) {
        this.mOriginalInstrumentation.addMonitor(monitor);
    }

    @Override // android.app.Instrumentation
    public Instrumentation.ActivityMonitor addMonitor(IntentFilter filter, Instrumentation.ActivityResult result, boolean block) {
        return this.mOriginalInstrumentation.addMonitor(filter, result, block);
    }

    @Override // android.app.Instrumentation
    public Instrumentation.ActivityMonitor addMonitor(String cls, Instrumentation.ActivityResult result, boolean block) {
        return this.mOriginalInstrumentation.addMonitor(cls, result, block);
    }

    @Override // android.app.Instrumentation
    public boolean checkMonitorHit(Instrumentation.ActivityMonitor monitor, int minHits) {
        return this.mOriginalInstrumentation.checkMonitorHit(monitor, minHits);
    }

    @Override // android.app.Instrumentation
    public Activity waitForMonitor(Instrumentation.ActivityMonitor monitor) {
        return this.mOriginalInstrumentation.waitForMonitor(monitor);
    }

    @Override // android.app.Instrumentation
    public Activity waitForMonitorWithTimeout(Instrumentation.ActivityMonitor monitor, long timeOut) {
        return this.mOriginalInstrumentation.waitForMonitorWithTimeout(monitor, timeOut);
    }

    @Override // android.app.Instrumentation
    public void removeMonitor(Instrumentation.ActivityMonitor monitor) {
        this.mOriginalInstrumentation.removeMonitor(monitor);
    }

    @Override // android.app.Instrumentation
    public boolean invokeMenuActionSync(Activity targetActivity, int id, int flag) {
        return this.mOriginalInstrumentation.invokeMenuActionSync(targetActivity, id, flag);
    }

    @Override // android.app.Instrumentation
    public boolean invokeContextMenuAction(Activity targetActivity, int id, int flag) {
        return this.mOriginalInstrumentation.invokeContextMenuAction(targetActivity, id, flag);
    }

    @Override // android.app.Instrumentation
    public void sendStringSync(String text) {
        this.mOriginalInstrumentation.sendStringSync(text);
    }

    @Override // android.app.Instrumentation
    public void sendKeySync(KeyEvent event) {
        this.mOriginalInstrumentation.sendKeySync(event);
    }

    @Override // android.app.Instrumentation
    public void sendKeyDownUpSync(int key) {
        this.mOriginalInstrumentation.sendKeyDownUpSync(key);
    }

    @Override // android.app.Instrumentation
    public void sendCharacterSync(int keyCode) {
        this.mOriginalInstrumentation.sendCharacterSync(keyCode);
    }

    @Override // android.app.Instrumentation
    public void sendPointerSync(MotionEvent event) {
        this.mOriginalInstrumentation.sendPointerSync(event);
    }

    @Override // android.app.Instrumentation
    public void sendTrackballEventSync(MotionEvent event) {
        this.mOriginalInstrumentation.sendTrackballEventSync(event);
    }

    @Override // android.app.Instrumentation
    public Application newApplication(ClassLoader cl, String className, Context context) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return this.mOriginalInstrumentation.newApplication(cl, className, context);
    }

    public static Application newApplication(Class<?> clazz, Context context) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return Instrumentation.newApplication(clazz, context);
    }

    @Override // android.app.Instrumentation
    public void callApplicationOnCreate(Application app) {
        this.mOriginalInstrumentation.callApplicationOnCreate(app);
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(Class<?> clazz, Context context, IBinder token, Application application, Intent intent, ActivityInfo info, CharSequence title, Activity parent, String id, Object lastNonConfigurationInstance) throws InstantiationException, IllegalAccessException {
        return this.mOriginalInstrumentation.newActivity(clazz, context, token, application, intent, info, title, parent, id, lastNonConfigurationInstance);
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(ClassLoader cl, String className, Intent intent) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return this.mOriginalInstrumentation.newActivity(cl, className, intent);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle icicle) {
        this.mOriginalInstrumentation.callActivityOnCreate(activity, icicle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle icicle, PersistableBundle persistentState) {
        this.mOriginalInstrumentation.callActivityOnCreate(activity, icicle, persistentState);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnDestroy(Activity activity) {
        this.mOriginalInstrumentation.callActivityOnDestroy(activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle savedInstanceState) {
        this.mOriginalInstrumentation.callActivityOnRestoreInstanceState(activity, savedInstanceState);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle savedInstanceState, PersistableBundle persistentState) {
        this.mOriginalInstrumentation.callActivityOnRestoreInstanceState(activity, savedInstanceState, persistentState);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPostCreate(Activity activity, Bundle icicle) {
        this.mOriginalInstrumentation.callActivityOnPostCreate(activity, icicle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPostCreate(Activity activity, Bundle icicle, PersistableBundle persistentState) {
        this.mOriginalInstrumentation.callActivityOnPostCreate(activity, icicle, persistentState);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnNewIntent(Activity activity, Intent intent) {
        this.mOriginalInstrumentation.callActivityOnNewIntent(activity, intent);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStart(Activity activity) {
        this.mOriginalInstrumentation.callActivityOnStart(activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestart(Activity activity) {
        this.mOriginalInstrumentation.callActivityOnRestart(activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnResume(Activity activity) {
        this.mOriginalInstrumentation.callActivityOnResume(activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStop(Activity activity) {
        this.mOriginalInstrumentation.callActivityOnStop(activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle outState) {
        this.mOriginalInstrumentation.callActivityOnSaveInstanceState(activity, outState);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle outState, PersistableBundle outPersistentState) {
        this.mOriginalInstrumentation.callActivityOnSaveInstanceState(activity, outState, outPersistentState);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPause(Activity activity) {
        this.mOriginalInstrumentation.callActivityOnPause(activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnUserLeaving(Activity activity) {
        this.mOriginalInstrumentation.callActivityOnUserLeaving(activity);
    }

    @Override // android.app.Instrumentation
    @Deprecated
    public void startAllocCounting() {
        this.mOriginalInstrumentation.startAllocCounting();
    }

    @Override // android.app.Instrumentation
    @Deprecated
    public void stopAllocCounting() {
        this.mOriginalInstrumentation.stopAllocCounting();
    }

    @Override // android.app.Instrumentation
    public Bundle getAllocCounts() {
        return this.mOriginalInstrumentation.getAllocCounts();
    }

    @Override // android.app.Instrumentation
    public Bundle getBinderCounts() {
        return this.mOriginalInstrumentation.getBinderCounts();
    }

    @Override // android.app.Instrumentation
    public UiAutomation getUiAutomation() {
        return this.mOriginalInstrumentation.getUiAutomation();
    }

    @Override // android.app.Instrumentation
    public UiAutomation getUiAutomation(int flags) {
        return this.mOriginalInstrumentation.getUiAutomation(flags);
    }
}
