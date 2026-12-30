package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.WelcomeMessage;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Properties;
import org.json.JSONObject;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class WelcomeMessage extends StartStopActivityLifecycleListener {
    private static final String ACTION_DONT_SHOW_AGAIN_WELCOME_MESSAGE = "com.applisto.appcloner.action.DONT_SHOW_AGAIN_WELCOME_MESSAGE";
    private static final int NOTIFICATION_ID = 4534513;
    private static final String TAG = WelcomeMessage.class.getSimpleName();
    private Context mContext;
    private String mDontShowAgainKey;
    private final Handler mHandler = new Handler();
    private BroadcastReceiver mReceiver;
    private boolean mRemoteWelcomeMessageBlock;
    private String mRemoteWelcomeMessageUrl;
    private Properties mStringsProperties;
    private int mWelcomeMessageDelay;
    private String mWelcomeMessageHtml;
    private String mWelcomeMessageMode;
    private boolean mWelcomeMessageShowDialogAlways;
    private boolean mWelcomeMessageShown;

    public void install(Context context, String welcomeMessageHtml, String remoteWelcomeMessageUrl, String welcomeMessageMode, boolean welcomeMessageShowDialogAlways, boolean remoteWelcomeMessageBlock, int welcomeMessageDelay, Properties stringsProperties) {
        String str = TAG;
        Log.i(str, "install; welcomeMessageHtml: " + welcomeMessageHtml + ", remoteWelcomeMessageUrl: " + remoteWelcomeMessageUrl + ", welcomeMessageMode: " + welcomeMessageMode + ", welcomeMessageShowDialogAlways: " + welcomeMessageShowDialogAlways + ", remoteWelcomeMessageBlock: " + remoteWelcomeMessageBlock + ", welcomeMessageDelay: " + welcomeMessageDelay);
        this.mContext = context;
        this.mWelcomeMessageHtml = welcomeMessageHtml;
        this.mRemoteWelcomeMessageUrl = remoteWelcomeMessageUrl;
        this.mWelcomeMessageMode = welcomeMessageMode;
        this.mWelcomeMessageShowDialogAlways = welcomeMessageShowDialogAlways;
        this.mRemoteWelcomeMessageBlock = remoteWelcomeMessageBlock;
        if (("DIALOG".equals(this.mWelcomeMessageMode) || "NOTIFICATION".equals(this.mWelcomeMessageMode)) && !welcomeMessageShowDialogAlways) {
            this.mRemoteWelcomeMessageBlock = false;
        }
        this.mWelcomeMessageDelay = welcomeMessageDelay;
        this.mStringsProperties = stringsProperties;
        if (!TextUtils.isEmpty(this.mWelcomeMessageHtml)) {
            this.mDontShowAgainKey = "__welcome_message_shown_" + this.mWelcomeMessageHtml.hashCode();
        } else if (!TextUtils.isEmpty(this.mRemoteWelcomeMessageUrl)) {
            this.mDontShowAgainKey = "__welcome_message_shown_" + this.mRemoteWelcomeMessageUrl.hashCode();
        }
        try {
            init();
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityResumed(Activity activity) {
        maybeShowWelcomeMessage(activity);
    }

    private void maybeShowWelcomeMessage(final Activity activity) {
        String str = TAG;
        Log.i(str, "maybeShowWelcomeMessage; mWelcomeMessageShown: " + this.mWelcomeMessageShown);
        try {
            if (!this.mWelcomeMessageShown) {
                this.mHandler.removeCallbacksAndMessages(null);
                this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$WelcomeMessage$sTSbNs9ovMfkPCJbQ25eyLIrbXg
                    @Override // java.lang.Runnable
                    public final void run() {
                        WelcomeMessage.this.lambda$maybeShowWelcomeMessage$0$WelcomeMessage(activity);
                    }
                }, this.mWelcomeMessageDelay);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener
    protected void onStarted(Activity activity) {
        Log.i(TAG, "onStarted; ");
        hideNotification();
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.StartStopActivityLifecycleListener
    protected void onStopped(Context context) {
        Log.i(TAG, "onStopped; ");
        hideNotification();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: showWelcomeMessage */
    public void lambda$maybeShowWelcomeMessage$0$WelcomeMessage(Context context) {
        Log.i(TAG, "showWelcomeMessage; ");
        try {
            SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(context);
            if (!this.mWelcomeMessageShowDialogAlways && preferences.getBoolean(this.mDontShowAgainKey, false)) {
                Log.i(TAG, "showWelcomeMessage; not showing welcome message");
            }
            if (!TextUtils.isEmpty(this.mWelcomeMessageHtml)) {
                if ("TOAST".equals(this.mWelcomeMessageMode)) {
                    showToast(context, null, this.mWelcomeMessageHtml, false);
                    this.mWelcomeMessageShown = true;
                } else if ("DIALOG".equals(this.mWelcomeMessageMode)) {
                    this.mWelcomeMessageShown = showDialog(context, null, this.mWelcomeMessageHtml, false);
                } else if ("NOTIFICATION".equals(this.mWelcomeMessageMode)) {
                    showNotification(null, this.mWelcomeMessageHtml, false);
                    this.mWelcomeMessageShown = true;
                }
            } else if (!TextUtils.isEmpty(this.mRemoteWelcomeMessageUrl)) {
                new AnonymousClass1(context).start();
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.applisto.appcloner.classes.secondary.WelcomeMessage$1  reason: invalid class name */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public class AnonymousClass1 extends Thread {
        final /* synthetic */ Context val$context;

        AnonymousClass1(Context context) {
            this.val$context = context;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            URL url;
            String welcomeMessageHtml;
            String title;
            boolean blocked;
            String welcomeMessageHtml2;
            boolean blocked2 = false;
            try {
                URL url2 = new URL(WelcomeMessage.this.mRemoteWelcomeMessageUrl);
                if (!"telegra.ph".equals(url2.getHost())) {
                    url = url2;
                } else {
                    URL url3 = new URL("https://api.telegra.ph/getPage" + url2.getPath());
                    Log.i(WelcomeMessage.TAG, "showWelcomeMessage; using api.telegra.ph; url: " + url3);
                    url = url3;
                }
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(5000);
                connection.setAllowUserInteraction(false);
                connection.setUseCaches(false);
                WelcomeMessage.this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$WelcomeMessage$1$k-GBFxTyyQ5rphY_1nUfbrZ5U24
                    @Override // java.lang.Runnable
                    public final void run() {
                        WelcomeMessage.AnonymousClass1.this.lambda$run$0$WelcomeMessage$1();
                    }
                }, 3000L);
                String response = Utils.toString(connection.getInputStream(), true);
                WelcomeMessage.this.mHandler.removeCallbacksAndMessages(null);
                Log.i(WelcomeMessage.TAG, "showWelcomeMessage; response: " + response);
                if ("api.telegra.ph".equals(url.getHost())) {
                    JSONObject object = new JSONObject(response);
                    if (!object.getBoolean("ok")) {
                        throw new IllegalStateException("Unexpected response received: " + response);
                    }
                    JSONObject result = object.getJSONObject("result");
                    String title2 = result.getString("title");
                    if (WelcomeMessage.this.mRemoteWelcomeMessageBlock) {
                        String author = result.optString("author_name");
                        Log.i(WelcomeMessage.TAG, "run; author: " + author);
                        if ("BLOCKED".equals(author)) {
                            blocked2 = true;
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        welcomeMessageHtml = Html.toHtml(new SpannableString(result.getString("description")), 1);
                    } else {
                        welcomeMessageHtml = Html.toHtml(new SpannableString(result.getString("description")));
                    }
                    title = title2;
                    blocked = blocked2;
                } else {
                    welcomeMessageHtml = response;
                    title = null;
                    blocked = false;
                }
                if (welcomeMessageHtml == null) {
                    welcomeMessageHtml2 = "";
                } else {
                    welcomeMessageHtml2 = welcomeMessageHtml.trim();
                }
                if (TextUtils.isEmpty(welcomeMessageHtml2)) {
                    if (blocked) {
                        Utils.killAppProcesses(this.val$context);
                        return;
                    }
                    return;
                }
                final String finalTitle = title;
                final String finalWelcomeMessageHtml = welcomeMessageHtml2;
                final boolean finalBlocked = blocked;
                Handler handler = WelcomeMessage.this.mHandler;
                final Context context = this.val$context;
                handler.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$WelcomeMessage$1$uCESM3utm_zjSM3tBdbNoQVw78U
                    @Override // java.lang.Runnable
                    public final void run() {
                        WelcomeMessage.AnonymousClass1.this.lambda$run$1$WelcomeMessage$1(context, finalTitle, finalWelcomeMessageHtml, finalBlocked);
                    }
                });
            } catch (Exception e) {
                Log.w(WelcomeMessage.TAG, e);
                WelcomeMessage welcomeMessage = WelcomeMessage.this;
                welcomeMessage.showNotification(null, welcomeMessage.mStringsProperties.getProperty("check_internet_connection_message"), true);
            }
        }

        public /* synthetic */ void lambda$run$0$WelcomeMessage$1() {
            WelcomeMessage welcomeMessage = WelcomeMessage.this;
            welcomeMessage.showNotification(null, welcomeMessage.mStringsProperties.getProperty("check_internet_connection_message"), true);
        }

        public /* synthetic */ void lambda$run$1$WelcomeMessage$1(Context context, String finalTitle, String finalWelcomeMessageHtml, boolean finalBlocked) {
            if ("TOAST".equals(WelcomeMessage.this.mWelcomeMessageMode)) {
                WelcomeMessage.this.showToast(context, finalTitle, finalWelcomeMessageHtml, finalBlocked);
                WelcomeMessage.this.mWelcomeMessageShown = true;
            } else if (!"DIALOG".equals(WelcomeMessage.this.mWelcomeMessageMode)) {
                if ("NOTIFICATION".equals(WelcomeMessage.this.mWelcomeMessageMode)) {
                    WelcomeMessage.this.showNotification(finalTitle, finalWelcomeMessageHtml, finalBlocked);
                    WelcomeMessage.this.mWelcomeMessageShown = true;
                }
            } else {
                WelcomeMessage welcomeMessage = WelcomeMessage.this;
                welcomeMessage.mWelcomeMessageShown = welcomeMessage.showDialog(context, finalTitle, finalWelcomeMessageHtml, finalBlocked);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showToast(final Context context, String title, String welcomeMessageHtml, boolean blocked) {
        String str = TAG;
        Log.i(str, "showToast; title: " + title + ", welcomeMessageHtml: " + welcomeMessageHtml + ", blocked: " + blocked);
        try {
            CharSequence text = getTextFromHtml(welcomeMessageHtml);
            if (!TextUtils.isEmpty(title)) {
                text = TextUtils.concat(title, "\n\n", text);
            }
            Toast.makeText(context, text, 1).show();
            if (blocked) {
                this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$WelcomeMessage$b71zfcOfuVcHwZao1BEDtnlXyr4
                    @Override // java.lang.Runnable
                    public final void run() {
                        Utils.killAppProcesses(context);
                    }
                }, 3000L);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean showDialog(final Context context, String title, String welcomeMessageHtml, boolean blocked) {
        String str = TAG;
        Log.i(str, "showDialog; title: " + title + ", welcomeMessageHtml: " + welcomeMessageHtml + ", blocked: " + blocked);
        try {
            AlertDialog.Builder dialogBuilder = Utils.getDialogBuilder(context).setMessage(getTextFromHtml(welcomeMessageHtml)).setPositiveButton(17039370, (DialogInterface.OnClickListener) null);
            if (!TextUtils.isEmpty(title)) {
                dialogBuilder.setTitle(title);
            }
            if (!this.mWelcomeMessageShowDialogAlways) {
                dialogBuilder.setNeutralButton("Don't show again", new DialogInterface.OnClickListener() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$WelcomeMessage$MgoRaLUYL381bNms0ZVNxQepTw0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        WelcomeMessage.this.lambda$showDialog$2$WelcomeMessage(context, dialogInterface, i);
                    }
                });
            }
            AlertDialog alertDialog = dialogBuilder.show();
            try {
                WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
                lp.copyFrom(alertDialog.getWindow().getAttributes());
                lp.width = -2;
                lp.height = -2;
                alertDialog.getWindow().setAttributes(lp);
            } catch (Exception e) {
                Log.w(TAG, e);
            }
            TextView textView = (TextView) alertDialog.getWindow().findViewById(16908299);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            if (blocked) {
                alertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$WelcomeMessage$cx9C6oBSK-xMY_xzPQCClY9Es48
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        Utils.killAppProcesses(context);
                    }
                });
                return true;
            }
            return true;
        } catch (Exception e2) {
            Log.w(TAG, e2);
            return false;
        }
    }

    public /* synthetic */ void lambda$showDialog$2$WelcomeMessage(Context context, DialogInterface dialog, int which) {
        onDontShowAgain(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showNotification(String title, String welcomeMessageHtml, boolean blocked) {
        String str = TAG;
        Log.i(str, "showNotification; title: " + title + ", welcomeMessageHtml: " + welcomeMessageHtml + ", blocked: " + blocked);
        hideNotification();
        try {
            NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService("notification");
            if (notificationManager != null) {
                if (TextUtils.isEmpty(title)) {
                    title = Utils.getAppName(this.mContext);
                }
                Notification.Builder builder = new Notification.Builder(this.mContext).setContentTitle(title).setContentText(getTextFromHtml(welcomeMessageHtml)).setWhen(0L);
                if (!this.mWelcomeMessageShowDialogAlways && Build.VERSION.SDK_INT >= 16) {
                    this.mReceiver = new BroadcastReceiver() { // from class: com.applisto.appcloner.classes.secondary.WelcomeMessage.2
                        @Override // android.content.BroadcastReceiver
                        public void onReceive(Context context, Intent intent) {
                            String str2 = WelcomeMessage.TAG;
                            Log.i(str2, "onReceive; intent: " + intent);
                            WelcomeMessage.this.hideNotification();
                            WelcomeMessage.this.onDontShowAgain(context);
                        }
                    };
                    this.mContext.registerReceiver(this.mReceiver, new IntentFilter(ACTION_DONT_SHOW_AGAIN_WELCOME_MESSAGE));
                    Intent i = new Intent(ACTION_DONT_SHOW_AGAIN_WELCOME_MESSAGE);
                    i.setPackage(this.mContext.getPackageName());
                    PendingIntent pendingIntent = PendingIntent.getBroadcast(this.mContext, 0, i, 0);
                    builder.addAction(0, this.mStringsProperties.getProperty("label_dont_show_again"), pendingIntent);
                }
                Utils.setSmallNotificationIcon(builder, true);
                notificationManager.notify(NOTIFICATION_ID, builder.getNotification());
                if (blocked) {
                    this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$WelcomeMessage$wgg_q72sSzlf9uVO-ZLwQC4I1gE
                        @Override // java.lang.Runnable
                        public final void run() {
                            WelcomeMessage.this.lambda$showNotification$4$WelcomeMessage();
                        }
                    }, 3000L);
                }
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    public /* synthetic */ void lambda$showNotification$4$WelcomeMessage() {
        Utils.killAppProcesses(this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideNotification() {
        Log.i(TAG, "hideNotification; ");
        try {
            NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(NOTIFICATION_ID);
            }
            if (this.mReceiver != null) {
                try {
                    this.mContext.unregisterReceiver(this.mReceiver);
                    this.mReceiver = null;
                } catch (Exception e) {
                    this.mReceiver = null;
                }
            }
        } catch (Exception e2) {
            Log.w(TAG, e2);
        }
    }

    private static CharSequence getTextFromHtml(String welcomeMessageHtml) {
        CharSequence text = Html.fromHtml(welcomeMessageHtml);
        int trimmedLength = TextUtils.getTrimmedLength(text);
        return TextUtils.substring(text, 0, trimmedLength);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDontShowAgain(Context context) {
        Log.i(TAG, "onDontShowAgain; ");
        try {
            SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(context);
            preferences.edit().putBoolean(this.mDontShowAgainKey, true).commit();
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
