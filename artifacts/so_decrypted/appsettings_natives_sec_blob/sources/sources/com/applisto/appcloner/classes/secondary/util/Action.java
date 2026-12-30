package com.applisto.appcloner.classes.secondary.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.Window;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class Action extends ActivityLifecycleListener {
    private static final String TAG = Action.class.getSimpleName();
    private static Handler sHandler = new Handler();
    private String mAction;
    private String mActionParam;
    private List<Activity> mCreatedActivities = new ArrayList();

    public Action(String action, String actionParam) {
        this.mAction = action;
        this.mActionParam = actionParam;
        String str = TAG;
        Log.i(str, "init; mAction: " + this.mAction + ", mActionParam: " + this.mActionParam);
        init();
    }

    public void performAction(Activity activity) {
        try {
            if ("BACK".equals(this.mAction)) {
                back(activity, false);
            } else if ("DOUBLE_BACK".equals(this.mAction)) {
                back(activity, true);
            } else if ("OPEN_OPTIONS_MENU".equals(this.mAction)) {
                openOptionsMenu(activity);
            } else if ("KILL_APP".equals(this.mAction)) {
                killAll();
            } else if ("KILL_APP_CLEAR_DATA".equals(this.mAction)) {
                Utils.clearAppDataAndExit(activity);
            } else if ("MINIMIZE_AND_HIDE".equals(this.mAction)) {
                minimizeAndHide(activity);
            } else if ("RETURN_TO_MAIN_SCREEN".equals(this.mAction)) {
                returnToMainScreen(activity);
            } else if ("START_OTHER_APP".equals(this.mAction)) {
                startOtherApp(activity);
            } else if ("START_PIP_MODE".equals(this.mAction)) {
                startPipMode(activity);
            } else if ("EXECUTE_TASKER_TASK".equals(this.mAction)) {
                executeTaskerTask(activity);
            } else if ("SEARCH".equals(this.mAction)) {
                search(activity);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityCreated; activity: " + activity);
        this.mCreatedActivities.add(activity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityDestroyed(Activity activity) {
        String str = TAG;
        Log.i(str, "onActivityDestroyed; activity: " + activity);
        this.mCreatedActivities.remove(activity);
    }

    private void back(final Activity activity, boolean doubleBack) {
        String str = TAG;
        Log.i(str, "back; doubleBack: " + doubleBack);
        fireKey(activity, 4);
        if (doubleBack) {
            sHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.util.-$$Lambda$Action$lCZGFQxiRdhRfXZOie9VSIOwBl8
                @Override // java.lang.Runnable
                public final void run() {
                    Action.fireKey(activity, 4);
                }
            }, 450L);
        }
    }

    private void openOptionsMenu(Activity activity) {
        Log.i(TAG, "openOptionsMenu; ");
        activity.openOptionsMenu();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.applisto.appcloner.classes.secondary.util.Action$1] */
    private void killAll() {
        Log.i(TAG, "killAll; ");
        for (Activity activity : this.mCreatedActivities) {
            try {
                activity.finish();
            } catch (Exception e) {
            }
        }
        new Thread() { // from class: com.applisto.appcloner.classes.secondary.util.Action.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(250L);
                } catch (InterruptedException e2) {
                }
                Log.i(Action.TAG, "run; exiting...");
                System.exit(0);
            }
        }.start();
    }

    private void minimizeAndHide(Activity activity) {
        Log.i(TAG, "minimizeAndHide; ");
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                ActivityManager am = (ActivityManager) activity.getSystemService("activity");
                List<ActivityManager.AppTask> tasks = am.getAppTasks();
                if (tasks != null && tasks.size() > 0) {
                    ActivityManager.AppTask task = tasks.get(0);
                    task.setExcludeFromRecents(true);
                }
                activity.moveTaskToBack(true);
                return;
            } catch (Throwable t) {
                Log.w(TAG, t);
                Toast.makeText(activity, "Failed to minimize and hide.", 1).show();
                return;
            }
        }
        Toast.makeText(activity, "Minimize and hide requires Android 5.0+.", 1).show();
    }

    private void returnToMainScreen(Activity activity) {
        String str = TAG;
        Log.i(str, "returnToMainScreen; activity: " + activity + ", mStartedActivities: " + this.mCreatedActivities);
        try {
            if (this.mCreatedActivities.indexOf(activity) == 1) {
                Log.i(TAG, "returnToMainScreen; finishing current activity");
                activity.finish();
                return;
            }
            Activity mainActivity = this.mCreatedActivities.get(0);
            String str2 = TAG;
            Log.i(str2, "returnToMainScreen; mainActivity: " + mainActivity);
            if (mainActivity != activity) {
                Intent intent = new Intent(activity, mainActivity.getClass());
                intent.addFlags(32768);
                intent.addFlags(268435456);
                activity.startActivity(intent);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
            Toast.makeText(activity, "Failed to return to main screen.", 1).show();
        }
    }

    private void startOtherApp(Activity activity) {
        String str = TAG;
        Log.i(str, "startOtherApp; activity: " + activity);
        try {
            Method method = Class.forName("com.applisto.appcloner.classes.Utils").getMethod("getLaunchIntent", Context.class, String.class);
            Intent i = (Intent) method.invoke(null, activity, this.mActionParam);
            i.setFlags(335544320);
            activity.startActivity(i);
        } catch (Throwable t) {
            Log.w(TAG, t);
            Toast.makeText(activity, "Failed to start app.", 1).show();
        }
    }

    private void startPipMode(Activity activity) {
        String str = TAG;
        Log.i(str, "startPipMode; activity: " + activity);
        try {
            Method method = activity.getClass().getMethod("enterPictureInPictureMode", new Class[0]);
            method.invoke(activity, new Object[0]);
        } catch (Throwable t) {
            Log.w(TAG, t);
            Toast.makeText(activity, "Failed to start picture-in-picture mode.", 1).show();
        }
    }

    private void executeTaskerTask(Activity activity) {
        String str = TAG;
        Log.i(str, "executeTaskerTask; activity: " + activity);
        try {
            Utils.sendTaskerBroadcast(activity, this.mActionParam);
        } catch (Throwable t) {
            Log.w(TAG, t);
            Toast.makeText(activity, "Failed to execute Tasker task.", 1).show();
        }
    }

    private void search(Activity activity) {
        Log.i(TAG, "search; ");
        fireKey(activity, 4);
    }

    public static void fireKey(Activity activity, int keyCode) {
        try {
            Window window = activity.getWindow();
            fireKey(window.getCallback(), keyCode);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    public static void fireKey(final Window.Callback callback, final int keyCode) {
        String str = TAG;
        Log.i(str, "fireKey; keyCode: " + keyCode);
        try {
            callback.dispatchKeyEvent(new KeyEvent(0, keyCode));
            sHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.util.-$$Lambda$Action$Ru-k5G-kfY7bjfgA40qQPg9GM58
                @Override // java.lang.Runnable
                public final void run() {
                    Action.lambda$fireKey$1(callback, keyCode);
                }
            }, 10L);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$fireKey$1(Window.Callback callback, int keyCode) {
        try {
            callback.dispatchKeyEvent(new KeyEvent(1, keyCode));
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
