package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.nfc.NdefMessage;
import android.nfc.NdefRecord;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import android.nfc.tech.Ndef;
import android.os.Handler;
import android.view.View;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class FlipScreen extends ActivityLifecycleListener {
    private static final String ACTION_FLIP_SCREEN = "com.applisto.appcloner.action.FLIP_SCREEN";
    private static final int NOTIFICATION_ID = 45445221;
    private static final String TAG = FlipScreen.class.getSimpleName();
    private boolean mFlipScreenHorizontally;
    private boolean mFlipScreenUsingNfcTag;
    private boolean mFlipScreenUsingNotification;
    private boolean mFlipScreenVertically;
    private boolean mFlippingScreen;
    private Properties mStringsProperties;
    private final Set<View> mRootViews = new HashSet();
    private final List<Activity> mActivities = new ArrayList();
    private final Handler mHandler = new Handler();

    public void install(Context context, boolean flipScreenHorizontally, boolean flipScreenVertically, boolean flipScreenUsingNotification, boolean flipScreenUsingNfcTag, Properties stringsProperties) {
        String str = TAG;
        Log.i(str, "install; flipScreenHorizontally: " + flipScreenHorizontally + ", flipScreenVertically: " + flipScreenVertically + ", flipScreenUsingNotification: " + flipScreenUsingNotification + ", flipScreenUsingNfcTag: " + flipScreenUsingNfcTag);
        this.mFlipScreenHorizontally = flipScreenHorizontally;
        this.mFlipScreenVertically = flipScreenVertically;
        this.mFlipScreenUsingNotification = flipScreenUsingNotification;
        this.mFlipScreenUsingNfcTag = flipScreenUsingNfcTag;
        this.mStringsProperties = stringsProperties;
        if (!flipScreenUsingNotification && !flipScreenUsingNfcTag) {
            this.mFlippingScreen = true;
        }
        init();
        BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.applisto.appcloner.classes.secondary.FlipScreen.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                String str2 = FlipScreen.TAG;
                Log.i(str2, "onReceive; intent: " + intent);
                try {
                    if (!FlipScreen.checkNfcTag(context2, intent)) {
                        return;
                    }
                    FlipScreen.this.mFlippingScreen = !FlipScreen.this.mFlippingScreen;
                    FlipScreen.this.update();
                } catch (Exception e) {
                    Log.w(FlipScreen.TAG, e);
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter(ACTION_FLIP_SCREEN);
        context.registerReceiver(receiver, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean checkNfcTag(Context context, Intent intent) throws UnsupportedEncodingException {
        Tag tag = (Tag) intent.getParcelableExtra("android.nfc.extra.TAG");
        short s = 1;
        if (tag != null) {
            Ndef ndef = Ndef.get(tag);
            NdefMessage ndefMessage = ndef.getCachedNdefMessage();
            NdefRecord[] ndefRecords = ndefMessage.getRecords();
            int length = ndefRecords.length;
            int i = 0;
            while (i < length) {
                NdefRecord ndefRecord = ndefRecords[i];
                if (ndefRecord.getTnf() == s && Arrays.equals(ndefRecord.getType(), NdefRecord.RTD_URI)) {
                    byte[] payload = ndefRecord.getPayload();
                    String textEncoding = (payload[0] & 128) == 0 ? "UTF-8" : "UTF-16";
                    int languageCodeLength = payload[0] & 51;
                    String s2 = new String(payload, languageCodeLength + 1, (payload.length - languageCodeLength) - s, textEncoding);
                    String str = TAG;
                    Log.i(str, "checkNfcTag; s: " + s2);
                    if (!("flipscreen://" + context.getPackageName()).equals(s2)) {
                        return false;
                    }
                }
                i++;
                s = 1;
            }
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityStarted(Activity activity) {
        NotificationManager notificationManager;
        String str = TAG;
        Log.i(str, "onActivityStarted; activity: " + activity);
        try {
            if (this.mFlipScreenUsingNotification && (notificationManager = (NotificationManager) activity.getSystemService("notification")) != null) {
                Intent i = new Intent(ACTION_FLIP_SCREEN);
                i.setPackage(activity.getPackageName());
                PendingIntent pendingIntent = PendingIntent.getBroadcast(activity, 0, i, 0);
                Notification.Builder builder = new Notification.Builder(activity).setWhen(0L);
                builder.setContentTitle(Utils.getAppName(activity)).setContentText(this.mStringsProperties.getProperty("flip_screen_notification_message")).setContentIntent(pendingIntent);
                Utils.setSmallNotificationIcon(builder);
                notificationManager.notify(NOTIFICATION_ID, builder.getNotification());
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityResumed(Activity activity) {
        super.onActivityResumed(activity);
        View rootView = activity.findViewById(16908290).getRootView();
        String str = TAG;
        Log.i(str, "onActivityResumed; rootView: " + rootView);
        this.mRootViews.add(rootView);
        update();
        this.mActivities.add(activity);
        registerNfc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void update() {
        Log.i(TAG, "update; ");
        for (View rootView : this.mRootViews) {
            String str = TAG;
            Log.i(str, "update; rootView: " + rootView);
            float f = -1.0f;
            rootView.setScaleX((this.mFlippingScreen && this.mFlipScreenHorizontally) ? -1.0f : 1.0f);
            if (!this.mFlippingScreen || !this.mFlipScreenVertically) {
                f = 1.0f;
            }
            rootView.setScaleY(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityPaused(Activity activity) {
        super.onActivityPaused(activity);
        View rootView = activity.findViewById(16908290).getRootView();
        String str = TAG;
        Log.i(str, "onActivityPaused; rootView: " + rootView);
        this.mRootViews.remove(rootView);
        this.mActivities.remove(activity);
        registerNfc();
    }

    private void registerNfc() {
        if (this.mFlipScreenUsingNfcTag && !this.mActivities.isEmpty()) {
            List<Activity> list = this.mActivities;
            final Activity activity = list.get(list.size() - 1);
            String str = TAG;
            Log.i(str, "registerNfc; activity: " + activity);
            this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$FlipScreen$xNrqSCwkUZkxeIB_RzfXwzT28ZE
                @Override // java.lang.Runnable
                public final void run() {
                    FlipScreen.lambda$registerNfc$0(activity);
                }
            }, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$registerNfc$0(Activity activity) {
        try {
            Intent i = new Intent(ACTION_FLIP_SCREEN);
            i.setPackage(activity.getPackageName());
            PendingIntent pendingIntent = PendingIntent.getBroadcast(activity, System.identityHashCode(activity), i, 134217728);
            IntentFilter intentFilter = new IntentFilter("android.nfc.action.TAG_DISCOVERED");
            intentFilter.addCategory("android.intent.category.DEFAULT");
            NfcAdapter adapter = NfcAdapter.getDefaultAdapter(activity);
            adapter.enableForegroundDispatch(activity, pendingIntent, new IntentFilter[]{intentFilter}, null);
            String str = TAG;
            Log.i(str, "registerNfc; enableForegroundDispatch for activity: " + activity);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
