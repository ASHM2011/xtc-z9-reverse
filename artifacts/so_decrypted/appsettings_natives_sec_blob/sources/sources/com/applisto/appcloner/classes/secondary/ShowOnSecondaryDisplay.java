package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.hardware.display.DisplayManager;
import android.text.TextUtils;
import android.view.Display;
import com.applisto.appcloner.classes.secondary.util.ExecStartActivityHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ShowOnSecondaryDisplay extends ActivityLifecycleListener {
    private static final String EXTRA_APP_CLONER_SECONDARY_WINDOW = "app_cloner_secondary_window";
    private static final String TAG = ShowOnSecondaryDisplay.class.getSimpleName();
    private List<String> mActivitiesNames;

    public void install(final Context context, List<String> activitiesNames) {
        String str = TAG;
        Log.i(str, "install; activitiesNames: " + activitiesNames);
        this.mActivitiesNames = activitiesNames;
        new ExecStartActivityHook() { // from class: com.applisto.appcloner.classes.secondary.ShowOnSecondaryDisplay.1
            @Override // com.applisto.appcloner.classes.secondary.util.ExecStartActivityHook
            protected boolean onExecStartActivity(ExecStartActivityHook.ExecStartActivityArgs args) {
                String str2 = ShowOnSecondaryDisplay.TAG;
                Log.i(str2, "onExecStartActivity; args.target: " + args.target);
                try {
                } catch (Exception e) {
                    Log.w(ShowOnSecondaryDisplay.TAG, e);
                }
                if (ShowOnSecondaryDisplay.this.mActivitiesNames == null || ShowOnSecondaryDisplay.this.mActivitiesNames.isEmpty() || ShowOnSecondaryDisplay.this.showOnSecondaryDisplay(args.intent)) {
                    Display display = ShowOnSecondaryDisplay.getDisplay(context);
                    String str3 = ShowOnSecondaryDisplay.TAG;
                    Log.i(str3, "onExecStartActivity; display: " + display);
                    if (display != null) {
                        if (args.options == null) {
                            args.options = ActivityOptions.makeBasic().toBundle();
                        }
                        args.options.putInt("android.activity.launchDisplayId", display.getDisplayId());
                        args.intent.addFlags(402653184);
                        args.intent.putExtra(ShowOnSecondaryDisplay.EXTRA_APP_CLONER_SECONDARY_WINDOW, true);
                    }
                    return true;
                }
                Log.i(ShowOnSecondaryDisplay.TAG, "onExecStartActivity; not showing activity on second display");
                args.intent.putExtra(ShowOnSecondaryDisplay.EXTRA_APP_CLONER_SECONDARY_WINDOW, true);
                return true;
            }
        }.install(context);
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean showOnSecondaryDisplay(Intent intent) {
        String activityName = BlockActivities.getActivityName(intent);
        String str = TAG;
        Log.i(str, "showOnSecondaryDisplay; activityName: " + activityName);
        for (String activitiesName : this.mActivitiesNames) {
            if (!TextUtils.isEmpty(activitiesName) && activityName.contains(activitiesName)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Display getDisplay(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager != null) {
            Display[] displays = displayManager.getDisplays();
            if (displays.length > 1) {
                for (int n = 1; n < displays.length; n++) {
                    Display display = displays[n];
                    if (display.isValid() && display.getState() != 1) {
                        return display;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityCreated(Activity activity) {
        boolean secondaryWindow = activity.getIntent().getBooleanExtra(EXTRA_APP_CLONER_SECONDARY_WINDOW, false);
        if (!secondaryWindow && showOnSecondaryDisplay(activity.getIntent())) {
            Display display = getDisplay(activity);
            String str = TAG;
            Log.i(str, "onActivityCreated; display: " + display);
            if (display != null) {
                String str2 = TAG;
                Log.i(str2, "onActivityCreated; restarting activity: " + activity);
                activity.finish();
                activity.startActivity(activity.getIntent());
            }
        }
    }
}
