package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ForceDeviceLock extends ActivityLifecycleListener {
    private static final String TAG = ForceDeviceLock.class.getSimpleName();
    private boolean mChecked;
    private String mManufacturer;
    private String mModel;
    private Properties mStringsProperties;

    public void install(Context context, Properties stringsProperties) {
        this.mStringsProperties = stringsProperties;
        this.mManufacturer = Build.MANUFACTURER;
        this.mModel = Build.MODEL;
        if (Utils.isAndroidTv(context) || Utils.isAndroidWear(context)) {
            return;
        }
        if (Utils.isDevDevice() && !Utils.isEmulator()) {
            return;
        }
        String str = TAG;
        Log.i(str, "install; mManufacturer: " + this.mManufacturer + ", mModel: " + this.mModel);
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityStarted(final Activity activity) {
        try {
            PackageManager packageManager = activity.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(activity.getPackageName(), 128);
            Bundle metaData = applicationInfo.metaData;
            boolean forceDeviceLock = metaData.getBoolean("com.applisto.appcloner.forceDeviceLock", false);
            Log.i(TAG, "onActivityStarted; forceDeviceLock: " + forceDeviceLock + "; activity: " + activity);
            if (forceDeviceLock) {
                boolean match = false;
                if (Build.VERSION.SDK_INT < 26) {
                    String buildSerial = Utils.getBuildSerial();
                    String cloneBuildSerial = metaData.getString("com.applisto.appcloner.cloneBuildSerial");
                    Log.i(TAG, "onActivityStarted; buildSerial: " + buildSerial + ", cloneBuildSerial: " + cloneBuildSerial);
                    match = buildSerial.equals(cloneBuildSerial);
                }
                if (!match) {
                    String buildDevice = this.mManufacturer + " " + this.mModel;
                    String cloneBuildDevice = metaData.getString("com.applisto.appcloner.cloneBuildManufacturer") + " " + metaData.getString("com.applisto.appcloner.cloneBuildModel");
                    Log.i(TAG, "onActivityStarted; buildDevice: " + buildDevice + ", cloneBuildDevice: " + cloneBuildDevice);
                    match = buildDevice.equals(cloneBuildDevice);
                }
                if (!match) {
                    new Handler().postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$ForceDeviceLock$Ql-G5nrs1ZpZfVh0nT3NxhL22S4
                        @Override // java.lang.Runnable
                        public final void run() {
                            ForceDeviceLock.this.lambda$onActivityStarted$2$ForceDeviceLock(activity);
                        }
                    }, 250L);
                }
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    public /* synthetic */ void lambda$onActivityStarted$2$ForceDeviceLock(final Activity activity) {
        try {
            String title = this.mStringsProperties.getProperty("force_device_lock_title");
            CharSequence message1 = this.mStringsProperties.getProperty("force_device_lock_message1") + "\n\n";
            CharSequence message2 = this.mStringsProperties.getProperty("force_device_lock_message2") + "\n\n";
            CharSequence message3 = TextUtils.concat(TextUtils.replace(Html.fromHtml(this.mStringsProperties.getProperty("force_device_lock_message3")), new String[]{"%s"}, new String[]{Utils.getBuildSerial()}));
            CharSequence message4 = Html.fromHtml("<small>" + this.mStringsProperties.getProperty("force_device_lock_message4") + "</small>");
            AlertDialog.Builder builder = new AlertDialog.Builder(activity, 16974126).setTitle(title).setMessage(TextUtils.concat(message1, message2, message3, message4)).setPositiveButton(17039370, (DialogInterface.OnClickListener) null).setNeutralButton(this.mStringsProperties.getProperty("label_copy_identifier"), new DialogInterface.OnClickListener() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$ForceDeviceLock$FzvaMgFezMKwGhtGsC9Wju3rNcg
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ForceDeviceLock.lambda$null$0(activity, dialogInterface, i);
                }
            });
            AlertDialog alertDialog = builder.show();
            alertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$ForceDeviceLock$5l_VTK0BRGdTcH7ojYC1blJ5SXA
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    Utils.killAppProcesses(activity);
                }
            });
            Utils.keepDialogOpenOnOrientationChange(alertDialog);
            Window window = alertDialog.getWindow();
            WindowManager.LayoutParams lp = window.getAttributes();
            lp.dimAmount = 1.0f;
            window.setAttributes(lp);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$null$0(Activity activity, DialogInterface dialog, int which) {
        try {
            ClipboardManager clipboardManager = (ClipboardManager) activity.getSystemService("clipboard");
            clipboardManager.setText(Utils.getBuildSerial());
        } catch (Exception e) {
            Log.w(TAG, e);
        }
        Utils.killAppProcesses(activity);
    }
}
