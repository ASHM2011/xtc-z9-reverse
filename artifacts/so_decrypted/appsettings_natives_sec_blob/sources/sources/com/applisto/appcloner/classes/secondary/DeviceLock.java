package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.os.Handler;
import android.text.Html;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DeviceLock extends ActivityLifecycleListener {
    private static final String TAG = DeviceLock.class.getSimpleName();
    private String mCustomErrorMessage;
    private String mDeviceIdentifier;
    private Set<String> mDeviceIdentifiers;
    private Properties mStringsProperties;

    public void install(List<String> deviceIdentifiers, String customErrorMessage, Properties stringsProperties) {
        this.mDeviceIdentifier = Utils.getBuildSerial();
        this.mDeviceIdentifiers = new HashSet(deviceIdentifiers);
        this.mCustomErrorMessage = customErrorMessage;
        this.mStringsProperties = stringsProperties;
        String str = TAG;
        Log.i(str, "install; mDeviceIdentifier: " + this.mDeviceIdentifier + ", mDeviceIdentifiers: " + this.mDeviceIdentifiers + ", mCustomErrorMessage: " + this.mCustomErrorMessage);
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityStarted(final Activity activity) {
        Set<String> set = this.mDeviceIdentifiers;
        if (set != null && !set.contains(this.mDeviceIdentifier)) {
            new Handler().postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$DeviceLock$XyWFKCDVM6ohjiVNXMIrK_9cisE
                @Override // java.lang.Runnable
                public final void run() {
                    DeviceLock.this.lambda$onActivityStarted$2$DeviceLock(activity);
                }
            }, 250L);
        }
    }

    public /* synthetic */ void lambda$onActivityStarted$2$DeviceLock(final Activity activity) {
        CharSequence replace;
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(activity, 16974126);
            if (TextUtils.isEmpty(this.mCustomErrorMessage)) {
                replace = Html.fromHtml(this.mStringsProperties.getProperty("device_lock_message").replace("%s", this.mDeviceIdentifier));
            } else {
                replace = this.mCustomErrorMessage.replace("%s", this.mDeviceIdentifier);
            }
            AlertDialog.Builder builder2 = builder.setMessage(replace).setPositiveButton(17039370, (DialogInterface.OnClickListener) null);
            if (TextUtils.isEmpty(this.mCustomErrorMessage)) {
                builder2.setTitle(this.mStringsProperties.getProperty("device_lock_title")).setNeutralButton(this.mStringsProperties.getProperty("label_copy_identifier"), new DialogInterface.OnClickListener() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$DeviceLock$rKtTb95G8iSG-6be0M4U0TAdHwo
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        DeviceLock.lambda$null$0(activity, dialogInterface, i);
                    }
                });
            }
            AlertDialog alertDialog = builder2.show();
            alertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$DeviceLock$6J5wC5ru1dVv9R8QBULyvNqWM4U
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    Utils.killAppProcesses(activity);
                }
            });
            Utils.keepDialogOpenOnOrientationChange(alertDialog);
            Utils.enableLinks(alertDialog);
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
