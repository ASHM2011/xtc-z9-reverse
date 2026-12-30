package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Vibrator;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.FingerprintTapAction;
import com.applisto.appcloner.classes.secondary.util.Action;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ResumePauseActivityLifecycleListener;
import java.util.ArrayList;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class FingerprintTapAction extends ResumePauseActivityLifecycleListener {
    private static final int LONG_PRESS_TIMEOUT = 650;
    private static final int LONG_TAP_RESET_TIMEOUT = 1000;
    private static final String TAG = FingerprintTapAction.class.getSimpleName();
    private static final int TAP_RESET_TIMEOUT = 500;
    private CancellationSignal mCancellationSignal;
    private Context mContext;
    private long mFirstEventTimestamp;
    private int mLastError;
    private Action mLongTapAction;
    private boolean mLongTapped;
    private boolean mResumed;
    private Action mSingleTapAction;
    private boolean mTapped;
    private List<Activity> mResumedActivities = new ArrayList();
    private Handler mHandler = new Handler();
    private Runnable mSingleTapRunnable = new Runnable() { // from class: com.applisto.appcloner.classes.secondary.FingerprintTapAction.1
        @Override // java.lang.Runnable
        public void run() {
            if (!FingerprintTapAction.this.mLongTapped) {
                FingerprintTapAction.this.onSingleTap();
            }
        }
    };
    private Runnable mResetRunnable = new Runnable() { // from class: com.applisto.appcloner.classes.secondary.FingerprintTapAction.2
        @Override // java.lang.Runnable
        public void run() {
            FingerprintTapAction.this.mFirstEventTimestamp = 0L;
            FingerprintTapAction.this.mTapped = false;
            FingerprintTapAction.this.mLongTapped = false;
        }
    };

    public void install(Context context, String fingerprintTapAction, String fingerprintTapActionParam, String fingerprintLongTapAction, String fingerprintLongTapActionParam) {
        String str = TAG;
        Log.i(str, "install; fingerprintTapAction: " + fingerprintTapAction + ", fingerprintTapActionParam: " + fingerprintTapActionParam + ", fingerprintLongTapAction: " + fingerprintLongTapAction + ", fingerprintLongTapActionParam: " + fingerprintLongTapActionParam);
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                this.mContext = context;
                init();
                if (!"NONE".equals(fingerprintTapAction)) {
                    this.mSingleTapAction = new Action(fingerprintTapAction, fingerprintTapActionParam);
                }
                if (!"NONE".equals(fingerprintLongTapAction)) {
                    this.mLongTapAction = new Action(fingerprintLongTapAction, fingerprintLongTapActionParam);
                }
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startListenFingerprints() {
        Log.i(TAG, "startListenFingerprints; ");
        stopListenFingerprints();
        FingerprintManager fingerprintManager = (FingerprintManager) this.mContext.getSystemService("fingerprint");
        if (fingerprintManager != null && fingerprintManager.isHardwareDetected()) {
            Log.i(TAG, "listenFingerprints; authenticating...");
            this.mCancellationSignal = new CancellationSignal();
            fingerprintManager.authenticate(null, this.mCancellationSignal, 0, new AnonymousClass3(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.applisto.appcloner.classes.secondary.FingerprintTapAction$3  reason: invalid class name */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public class AnonymousClass3 extends FingerprintManager.AuthenticationCallback {
        AnonymousClass3() {
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult result) {
            String str = FingerprintTapAction.TAG;
            Log.i(str, "onAuthenticationSucceeded; mResumed: " + FingerprintTapAction.this.mResumed);
            FingerprintTapAction.this.mLastError = 0;
            if (FingerprintTapAction.this.mResumed) {
                FingerprintTapAction.this.onFingerprintEvent();
            }
            FingerprintTapAction.this.startListenFingerprints();
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationFailed() {
            Log.i(FingerprintTapAction.TAG, "onAuthenticationFailed; ");
            FingerprintTapAction.this.mLastError = 0;
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationError(int errorCode, CharSequence errString) {
            String str = FingerprintTapAction.TAG;
            Log.i(str, "onAuthenticationError; errorCode: " + errorCode + ", errString: " + ((Object) errString));
            if (errorCode != 5 && errorCode != FingerprintTapAction.this.mLastError) {
                Context context = FingerprintTapAction.this.mContext;
                Toast.makeText(context, "Fingerprint sensor: " + ((Object) errString), 0).show();
                FingerprintTapAction.this.mLastError = errorCode;
            }
            FingerprintTapAction.this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$FingerprintTapAction$3$bwVuno1excTGqxoxhP6x1UUQFHM
                @Override // java.lang.Runnable
                public final void run() {
                    FingerprintTapAction.AnonymousClass3.this.lambda$onAuthenticationError$0$FingerprintTapAction$3();
                }
            }, 1000L);
        }

        public /* synthetic */ void lambda$onAuthenticationError$0$FingerprintTapAction$3() {
            FingerprintTapAction.this.startListenFingerprints();
        }
    }

    private void stopListenFingerprints() {
        Log.i(TAG, "stopListenFingerprints; ");
        CancellationSignal cancellationSignal = this.mCancellationSignal;
        if (cancellationSignal != null) {
            if (!cancellationSignal.isCanceled()) {
                this.mCancellationSignal.cancel();
            }
            this.mCancellationSignal = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFingerprintEvent() {
        long now = System.currentTimeMillis();
        if (this.mFirstEventTimestamp == 0) {
            this.mFirstEventTimestamp = now;
        }
        if (this.mLongTapAction != null) {
            this.mHandler.removeCallbacks(this.mSingleTapRunnable);
            this.mHandler.postDelayed(this.mSingleTapRunnable, 650L);
            this.mHandler.removeCallbacks(this.mResetRunnable);
            this.mHandler.postDelayed(this.mResetRunnable, 1000L);
            if (now - this.mFirstEventTimestamp > 650 && !this.mLongTapped) {
                onLongTap();
                this.mLongTapped = true;
                return;
            }
            return;
        }
        this.mHandler.removeCallbacks(this.mResetRunnable);
        this.mHandler.postDelayed(this.mResetRunnable, 500L);
        if (!this.mTapped) {
            onSingleTap();
            this.mTapped = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSingleTap() {
        Activity activity;
        if (this.mSingleTapAction != null && (activity = getActivity()) != null) {
            if (!isActivityValid(activity)) {
                Log.i(TAG, "onSingleTap; activity not valid");
                return;
            }
            String str = TAG;
            Log.i(str, "onSingleTap; activity: " + activity);
            this.mSingleTapAction.performAction(activity);
            try {
                Vibrator v = (Vibrator) activity.getSystemService("vibrator");
                if (v != null) {
                    v.vibrate(100L);
                }
            } catch (Throwable t) {
                Log.w(TAG, t);
            }
        }
    }

    private void onLongTap() {
        Activity activity;
        if (this.mLongTapAction != null && (activity = getActivity()) != null) {
            if (!isActivityValid(activity)) {
                Log.i(TAG, "onLongTap; activity not valid");
                return;
            }
            String str = TAG;
            Log.i(str, "onLongTap; activity: " + activity);
            this.mLongTapAction.performAction(activity);
            try {
                Vibrator v = (Vibrator) activity.getSystemService("vibrator");
                if (v != null) {
                    v.vibrate(300L);
                }
            } catch (Throwable t) {
                Log.w(TAG, t);
            }
        }
    }

    private synchronized Activity getActivity() {
        if (this.mResumedActivities.isEmpty()) {
            return null;
        }
        return this.mResumedActivities.get(this.mResumedActivities.size() - 1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ResumePauseActivityLifecycleListener, com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public synchronized void onActivityResumed(Activity activity) {
        if (!isActivityValid(activity)) {
            String str = TAG;
            Log.i(str, "onActivityResumed; not valid; activity: " + activity);
            return;
        }
        super.onActivityResumed(activity);
        this.mResumedActivities.add(activity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ResumePauseActivityLifecycleListener, com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public synchronized void onActivityPaused(Activity activity) {
        if (!isActivityValid(activity)) {
            String str = TAG;
            Log.i(str, "onActivityPaused; not valid; activity: " + activity);
            return;
        }
        super.onActivityPaused(activity);
        this.mResumedActivities.remove(activity);
    }

    private boolean isActivityValid(Activity activity) {
        return !activity.getClass().getName().contains("com.applisto.appcloner.classes.PasswordActivity");
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ResumePauseActivityLifecycleListener
    protected void onResumed(Activity activity) {
        Log.i(TAG, "onResumed; ");
        this.mResumed = true;
        startListenFingerprints();
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ResumePauseActivityLifecycleListener
    protected void onPaused(Context context) {
        Log.i(TAG, "onPaused; ");
        this.mResumed = false;
        stopListenFingerprints();
    }
}
