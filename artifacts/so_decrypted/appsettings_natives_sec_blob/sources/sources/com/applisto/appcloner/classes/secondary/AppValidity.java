package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.ntp.Client;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import java.text.DateFormat;
import java.util.Date;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class AppValidity extends ActivityLifecycleListener {
    private static final String TAG = AppValidity.class.getSimpleName();
    private long mAppValidFrom;
    private String mAppValidFromErrorMessage;
    private long mAppValidUntil;
    private String mAppValidUntilErrorMessage;
    private Handler mHandler = new Handler();
    private boolean mNtpChecked;
    private boolean mResetOnResume;
    private Properties mStringsProperties;

    public void install(long appValidFrom, String appValidFromErrorMessage, long appValidUntil, String appValidUntilErrorMessage, Properties stringsProperties) {
        String str = TAG;
        Log.i(str, "install; appValidFrom: " + appValidFrom + ", appValidFromErrorMessage: " + appValidFromErrorMessage + ", appValidUntil: " + appValidUntil + ", appValidUntilErrorMessage: " + appValidUntilErrorMessage);
        this.mAppValidFrom = appValidFrom;
        this.mAppValidFromErrorMessage = appValidFromErrorMessage;
        this.mAppValidUntil = appValidUntil;
        this.mAppValidUntilErrorMessage = appValidUntilErrorMessage;
        this.mStringsProperties = stringsProperties;
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityResumed(Activity activity) {
        if (this.mResetOnResume) {
            this.mNtpChecked = false;
        }
        super.onActivityResumed(activity);
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected void onActivityTimer(Activity activity) {
        try {
            checkAppValidity(activity);
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    protected int getActivityTimerDelayMillis() {
        return 60000;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.applisto.appcloner.classes.secondary.AppValidity$1] */
    private void checkAppValidity(final Activity activity) {
        String str = TAG;
        Log.i(str, "checkAppValidity; mNtpChecked: " + this.mNtpChecked);
        if (!this.mNtpChecked) {
            new Thread() { // from class: com.applisto.appcloner.classes.secondary.AppValidity.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        long now = System.currentTimeMillis();
                        String str2 = AppValidity.TAG;
                        Log.i(str2, "checkAppValidity; now: " + now);
                        try {
                            now = new Client(123, "pool.ntp.org", 5000).getServerTimestamp();
                            String str3 = AppValidity.TAG;
                            Log.i(str3, "checkAppValidity; now (NTP): " + now);
                            AppValidity.this.mNtpChecked = true;
                        } catch (Exception e) {
                            Log.w(AppValidity.TAG, e);
                        }
                        if (AppValidity.this.mAppValidFrom == 0 || now >= AppValidity.this.mAppValidFrom) {
                            if (AppValidity.this.mAppValidUntil != 0) {
                                if (now > AppValidity.this.mAppValidUntil) {
                                    AppValidity.this.showAppValidityDialog(activity, TextUtils.isEmpty(AppValidity.this.mAppValidUntilErrorMessage) ? AppValidity.this.mStringsProperties.getProperty("app_was_valid_until_message") : AppValidity.this.mAppValidUntilErrorMessage, AppValidity.this.mAppValidUntil);
                                    AppValidity.this.mResetOnResume = true;
                                    return;
                                }
                                AppValidity.this.showAppValidityToast(activity, AppValidity.this.mStringsProperties.getProperty("app_is_valid_until_message"), AppValidity.this.mAppValidUntil);
                                return;
                            }
                            return;
                        }
                        AppValidity.this.showAppValidityDialog(activity, TextUtils.isEmpty(AppValidity.this.mAppValidFromErrorMessage) ? AppValidity.this.mStringsProperties.getProperty("app_is_valid_from_message") : AppValidity.this.mAppValidFromErrorMessage, AppValidity.this.mAppValidFrom);
                        AppValidity.this.mResetOnResume = true;
                    } catch (Exception e2) {
                        Log.w(AppValidity.TAG, e2);
                    }
                }
            }.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAppValidityDialog(final Activity activity, final CharSequence message, final long timestamp) {
        this.mHandler.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AppValidity$FcKqQE2NJ46eqPdBNiToyp8znng
            @Override // java.lang.Runnable
            public final void run() {
                AppValidity.lambda$showAppValidityDialog$1(message, timestamp, activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$showAppValidityDialog$1(CharSequence message, long timestamp, final Activity activity) {
        try {
            String finalMessage = message.toString().replace("%s", DateFormat.getDateInstance(1).format(new Date(timestamp)));
            AlertDialog alertDialog = new AlertDialog.Builder(activity).setMessage(finalMessage).setPositiveButton(17039370, (DialogInterface.OnClickListener) null).show();
            Utils.keepDialogOpenOnOrientationChange(alertDialog);
            Utils.enableLinks(alertDialog);
            alertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AppValidity$YI8rFDJTz_70tuzmc-n5pgt8Qxo
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    Utils.killAppProcesses(activity);
                }
            });
        } catch (Exception e) {
            Log.w(TAG, e);
            Utils.killAppProcesses(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAppValidityToast(final Activity activity, final CharSequence message, final long timestamp) {
        this.mHandler.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AppValidity$im9TP-1PoTwPUI9U7l6BN4NCHMw
            @Override // java.lang.Runnable
            public final void run() {
                AppValidity.lambda$showAppValidityToast$2(message, timestamp, activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$showAppValidityToast$2(CharSequence message, long timestamp, Activity activity) {
        try {
            String finalMessage = message.toString().replace("%s", DateFormat.getDateInstance(1).format(new Date(timestamp)));
            Toast.makeText(activity, finalMessage, 1).show();
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
