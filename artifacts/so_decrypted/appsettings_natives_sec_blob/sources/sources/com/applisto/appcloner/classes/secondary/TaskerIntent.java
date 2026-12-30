package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import com.applisto.appcloner.classes.secondary.util.Log;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class TaskerIntent extends Intent {
    public static final String ACTION_CODE = "action";
    private static final String ACTION_OPEN_PREFS = "net.dinglisch.android.tasker.ACTION_OPEN_PREFS";
    public static final String ACTION_TASK = "net.dinglisch.android.tasker.ACTION_TASK";
    public static final String ACTION_TASK_COMPLETE = "net.dinglisch.android.tasker.ACTION_TASK_COMPLETE";
    public static final String ACTION_TASK_SELECT = "net.dinglisch.android.tasker.ACTION_TASK_SELECT";
    public static final String APP_ARG_PREFIX = "app:";
    public static final String ARG_INDEX_PREFIX = "arg:";
    private static final int CUPCAKE_SDK_VERSION = 3;
    public static final String DEFAULT_ENCRYPTION_KEY = "default";
    public static final String ENCRYPTED_AFFIX = "tec";
    public static final String EXTRA_ACTION_INDEX_PREFIX = "action";
    private static final String EXTRA_INTENT_VERSION_NUMBER = "version_number";
    public static final String EXTRA_OPEN_PREFS_TAB_NO = "tno";
    public static final String EXTRA_PARAM_LIST = "params";
    public static final String EXTRA_SUCCESS_FLAG = "success";
    public static final String EXTRA_TASK_NAME = "task_name";
    public static final String EXTRA_TASK_OUTPUT = "output";
    public static final String EXTRA_TASK_PRIORITY = "task_priority";
    public static final String EXTRA_VAR_NAMES_LIST = "varNames";
    public static final String EXTRA_VAR_VALUES_LIST = "varValues";
    public static final String ICON_ARG_PREFIX = "icn:";
    private static final String INTENT_VERSION_NUMBER = "1.1";
    public static final String MARKET_DOWNLOAD_URL_PREFIX = "market://details?id=";
    public static final int MAX_NO_ARGS = 10;
    private static final int MAX_PRIORITY = 10;
    private static final int MIN_PRIORITY = 0;
    private static final int MISC_PREFS_TAB_NO = 3;
    public static final String PARAM_VAR_NAME_PREFIX = "par";
    private static final String PERMISSION_RUN_TASKS = "net.dinglisch.android.tasker.PERMISSION_RUN_TASKS";
    public static final String PROVIDER_COL_NAME_ENABLED = "enabled";
    public static final String PROVIDER_COL_NAME_EXTERNAL_ACCESS = "ext_access";
    private static final String TAG = "TaskerIntent";
    private static final String TASKER_DOWNLOAD_URL = "http://tasker.dinglisch.net/download.html";
    private static final String TASKER_MARKET_URL = "market://details?id=net.dinglisch.android.taskerm";
    private static final String TASKER_MARKET_URL_CUPCAKE = "market://details?id=net.dinglisch.android.taskercupcake";
    public static final String TASKER_PACKAGE = "net.dinglisch.android.tasker";
    public static final String TASKER_PACKAGE_CUPCAKE = "net.dinglisch.android.taskercupcake";
    public static final String TASKER_PACKAGE_MARKET = "net.dinglisch.android.taskerm";
    private static final String TASKER_PREFS_URI = "content://net.dinglisch.android.tasker/prefs";
    public static final String TASK_ID_SCHEME = "id";
    public static final String TASK_NAME_DATA_SCHEME = "task";
    private static Random rand = new Random();
    private int actionCount;
    private int argCount;

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public enum Status {
        NotInstalled,
        NoPermission,
        NotEnabled,
        AccessBlocked,
        NoReceiver,
        OK
    }

    public static int getMaxPriority() {
        return 10;
    }

    public static boolean validatePriority(int pri) {
        return pri >= 0 || pri <= 10;
    }

    public static String getInstalledTaskerPackage(Context context) {
        String foundPackage = null;
        try {
            context.getPackageManager().getPackageInfo(TASKER_PACKAGE, 0);
            foundPackage = TASKER_PACKAGE;
        } catch (PackageManager.NameNotFoundException e) {
        }
        try {
            context.getPackageManager().getPackageInfo(TASKER_PACKAGE_MARKET, 0);
            return TASKER_PACKAGE_MARKET;
        } catch (PackageManager.NameNotFoundException e2) {
            return foundPackage;
        }
    }

    public static Status testStatus(Context c) {
        if (!taskerInstalled(c)) {
            Status result = Status.NotInstalled;
            return result;
        } else if (!havePermission(c)) {
            Status result2 = Status.NoPermission;
            return result2;
        } else if (!prefSet(c, PROVIDER_COL_NAME_ENABLED)) {
            Status result3 = Status.NotEnabled;
            return result3;
        } else if (!prefSet(c, PROVIDER_COL_NAME_EXTERNAL_ACCESS)) {
            Status result4 = Status.AccessBlocked;
            return result4;
        } else if (!new TaskerIntent("").receiverExists(c)) {
            Status result5 = Status.NoReceiver;
            return result5;
        } else {
            Status result6 = Status.OK;
            return result6;
        }
    }

    public static boolean taskerInstalled(Context context) {
        return getInstalledTaskerPackage(context) != null;
    }

    public static Intent getTaskerInstallIntent(boolean marketFlag) {
        String str;
        if (marketFlag) {
            str = SDKVersion() == 3 ? TASKER_MARKET_URL_CUPCAKE : TASKER_MARKET_URL;
        } else {
            str = TASKER_DOWNLOAD_URL;
        }
        return new Intent("android.intent.action.VIEW", Uri.parse(str));
    }

    public static int SDKVersion() {
        try {
            Field f = Build.VERSION.class.getField("SDK_INT");
            return f.getInt(null);
        } catch (Exception e) {
            return 3;
        }
    }

    public static IntentFilter getCompletionFilter(String taskName) {
        IntentFilter filter = new IntentFilter(ACTION_TASK_COMPLETE);
        filter.addDataScheme(TASK_NAME_DATA_SCHEME);
        filter.addDataPath(taskName, 0);
        return filter;
    }

    public static Intent getTaskSelectIntent() {
        return new Intent(ACTION_TASK_SELECT).setFlags(1082392576);
    }

    public static boolean havePermission(Context c) {
        return c.checkPermission(PERMISSION_RUN_TASKS, Process.myPid(), Process.myUid()) == 0;
    }

    public static Intent getExternalAccessPrefsIntent() {
        return new Intent(ACTION_OPEN_PREFS).putExtra(EXTRA_OPEN_PREFS_TAB_NO, 3);
    }

    public TaskerIntent() {
        super(ACTION_TASK);
        this.actionCount = 0;
        setRandomData();
        putMetaExtras(getRandomString());
    }

    public TaskerIntent(String taskName) {
        super(ACTION_TASK);
        this.actionCount = 0;
        setRandomData();
        putMetaExtras(taskName);
    }

    public TaskerIntent setTaskPriority(int priority) {
        if (validatePriority(priority)) {
            putExtra(EXTRA_TASK_PRIORITY, priority);
        } else {
            Log.e(TAG, "priority out of range: 0:10");
        }
        return this;
    }

    public TaskerIntent addParameter(String value) {
        int index = 1;
        if (getExtras().containsKey(EXTRA_VAR_NAMES_LIST)) {
            index = getExtras().getStringArrayList(EXTRA_VAR_NAMES_LIST).size() + 1;
        }
        Log.d(TAG, "index: " + index);
        addLocalVariable("%par" + index, value);
        return this;
    }

    public TaskerIntent addLocalVariable(String name, String value) {
        ArrayList<String> names;
        ArrayList<String> names2;
        if (hasExtra(EXTRA_VAR_NAMES_LIST)) {
            names = getStringArrayListExtra(EXTRA_VAR_NAMES_LIST);
            names2 = getStringArrayListExtra(EXTRA_VAR_VALUES_LIST);
        } else {
            ArrayList<String> names3 = new ArrayList<>();
            ArrayList<String> values = new ArrayList<>();
            putStringArrayListExtra(EXTRA_VAR_NAMES_LIST, names3);
            putStringArrayListExtra(EXTRA_VAR_VALUES_LIST, values);
            names = names3;
            names2 = values;
        }
        names.add(name);
        names2.add(value);
        return this;
    }

    public TaskerIntent addAction(int code) {
        this.actionCount++;
        this.argCount = 1;
        Bundle actionBundle = new Bundle();
        actionBundle.putInt("action", code);
        putExtra("action" + this.actionCount, actionBundle);
        return this;
    }

    public TaskerIntent addArg(String arg) {
        Bundle b = getActionBundle();
        if (b != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(ARG_INDEX_PREFIX);
            int i = this.argCount;
            this.argCount = i + 1;
            sb.append(i);
            b.putString(sb.toString(), arg);
        }
        return this;
    }

    public TaskerIntent addArg(int arg) {
        Bundle b = getActionBundle();
        if (b != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(ARG_INDEX_PREFIX);
            int i = this.argCount;
            this.argCount = i + 1;
            sb.append(i);
            b.putInt(sb.toString(), arg);
        }
        return this;
    }

    public TaskerIntent addArg(boolean arg) {
        Bundle b = getActionBundle();
        if (b != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(ARG_INDEX_PREFIX);
            int i = this.argCount;
            this.argCount = i + 1;
            sb.append(i);
            b.putBoolean(sb.toString(), arg);
        }
        return this;
    }

    public TaskerIntent addArg(String pkg, String cls) {
        Bundle b = getActionBundle();
        if (b != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(ARG_INDEX_PREFIX);
            int i = this.argCount;
            this.argCount = i + 1;
            sb.append(Integer.toString(i));
            b.putString(sb.toString(), APP_ARG_PREFIX + pkg + "," + cls);
        }
        return this;
    }

    public IntentFilter getCompletionFilter() {
        return getCompletionFilter(getTaskName());
    }

    public String getTaskName() {
        return getStringExtra(EXTRA_TASK_NAME);
    }

    public boolean receiverExists(Context context) {
        List<ResolveInfo> recs = context.getPackageManager().queryBroadcastReceivers(this, 0);
        return recs != null && recs.size() > 0;
    }

    private String getRandomString() {
        return Long.toString(rand.nextLong());
    }

    private void setRandomData() {
        setData(Uri.parse("id:" + getRandomString()));
    }

    private Bundle getActionBundle() {
        if (this.argCount > 10) {
            Log.e(TAG, "maximum number of arguments exceeded (10)");
            return null;
        }
        String key = "action" + Integer.toString(this.actionCount);
        if (hasExtra(key)) {
            Bundle toReturn = getBundleExtra(key);
            return toReturn;
        }
        Log.e(TAG, "no actions added yet");
        return null;
    }

    private void putMetaExtras(String taskName) {
        putExtra(EXTRA_INTENT_VERSION_NUMBER, INTENT_VERSION_NUMBER);
        putExtra(EXTRA_TASK_NAME, taskName);
    }

    private static boolean prefSet(Context context, String col) {
        String[] proj = {col};
        Cursor c = context.getContentResolver().query(Uri.parse(TASKER_PREFS_URI), proj, null, null, null);
        boolean acceptingFlag = false;
        if (c == null) {
            Log.w(TAG, "no cursor for content://net.dinglisch.android.tasker/prefs");
        } else {
            c.moveToFirst();
            if (Boolean.TRUE.toString().equals(c.getString(0))) {
                acceptingFlag = true;
            }
            c.close();
        }
        return acceptingFlag;
    }
}
