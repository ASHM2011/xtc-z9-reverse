package com.applisto.appcloner.classes.secondary;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.applisto.appcloner.classes.secondary.util.ExecStartActivityHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class BlockActivities {
    private static final String TAG = BlockActivities.class.getSimpleName();
    private boolean mActivityMonitor;
    private List<String> mBlockActivitiesNames;
    private Properties mStringsProperties;

    public void install(final Context context, List<String> blockActivitiesNames, boolean activityMonitor, Properties stringsProperties) {
        String str = TAG;
        Log.i(str, "install; blockActivitiesNames: " + blockActivitiesNames + ", activityMonitor: " + activityMonitor);
        this.mBlockActivitiesNames = blockActivitiesNames;
        this.mActivityMonitor = activityMonitor;
        this.mStringsProperties = stringsProperties;
        try {
            context.getPackageName();
            new ExecStartActivityHook() { // from class: com.applisto.appcloner.classes.secondary.BlockActivities.1
                @Override // com.applisto.appcloner.classes.secondary.util.ExecStartActivityHook
                protected boolean onExecStartActivity(ExecStartActivityHook.ExecStartActivityArgs args) {
                    try {
                        Intent intent = args.intent;
                        if (intent != null) {
                            String activityName = BlockActivities.getActivityName(intent);
                            String str2 = BlockActivities.TAG;
                            Log.i(str2, "invoke; activityName: " + activityName);
                            boolean blocked = false;
                            if (BlockActivities.this.mBlockActivitiesNames != null) {
                                Iterator it = BlockActivities.this.mBlockActivitiesNames.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    String blockActivityName = (String) it.next();
                                    if (!TextUtils.isEmpty(blockActivityName) && activityName.contains(blockActivityName)) {
                                        blocked = true;
                                        break;
                                    }
                                }
                            }
                            if (blocked) {
                                String str3 = BlockActivities.TAG;
                                Log.i(str3, "invoke; blocked activity; intent: " + intent);
                                if (BlockActivities.this.mActivityMonitor) {
                                    String title = BlockActivities.this.mStringsProperties.getProperty("block_activities_blocked_message");
                                    Map<String, Object> entry = ActivityMonitor.getEntry(intent);
                                    ActivityMonitor.showNotification(context, title, entry);
                                    return false;
                                }
                                return false;
                            }
                            return true;
                        }
                        return true;
                    } catch (Exception e) {
                        Log.w(BlockActivities.TAG, e);
                        return true;
                    }
                }
            }.install(context);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getActivityName(Intent intent) {
        StringBuilder b = new StringBuilder();
        String action = intent.getAction();
        if (!TextUtils.isEmpty(action)) {
            b.append(action);
        }
        ComponentName component = intent.getComponent();
        if (component != null) {
            if (b.length() > 0) {
                b.append(' ');
            }
            b.append(component.flattenToString());
        }
        return b.toString();
    }
}
