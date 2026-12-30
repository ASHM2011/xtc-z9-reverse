package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.media.AudioManager;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.FloatingActivityView;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.KeyEventActivityLifecycleListener;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class VolumeControlIndicator extends KeyEventActivityLifecycleListener {
    private static final String TAG = VolumeControlIndicator.class.getSimpleName();
    private AudioManager mAudioManager;
    private Map<Activity, FloatingActivityView> mFloatingActivityViews = new HashMap();
    private Handler mHandler = new Handler();
    private int mMaxVolume;
    private Integer mStream;
    private Properties mStringsProperties;
    private Toast mToast;
    private String mVolumeControlIndicator;
    private int mVolumeControlIndicatorStep;

    public void install(Context context, String volumeControlIndicator, int volumeControlIndicatorStep, String volumeRockerLocker, Properties stringsProperties) {
        String str = TAG;
        Log.i(str, "install; volumeControlIndicator: " + volumeControlIndicator + ", volumeControlIndicatorStep: " + volumeControlIndicatorStep + ", volumeRockerLocker: " + volumeRockerLocker);
        this.mStream = VolumeRockerLocker.getStream(volumeRockerLocker);
        if (this.mStream == null) {
            this.mStream = 3;
        }
        String str2 = TAG;
        Log.i(str2, "install; mStream: " + this.mStream);
        this.mStringsProperties = stringsProperties;
        this.mAudioManager = (AudioManager) context.getSystemService("audio");
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null) {
            this.mMaxVolume = audioManager.getStreamMaxVolume(this.mStream.intValue());
            this.mVolumeControlIndicator = volumeControlIndicator;
            this.mVolumeControlIndicatorStep = volumeControlIndicatorStep;
            init();
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.KeyEventActivityLifecycleListener
    protected boolean handleKeyEvent(Activity activity, KeyEvent event) {
        try {
            int keyCode = event.getKeyCode();
            int action = event.getAction();
            if (keyCode == 24 && action == 0) {
                int volume = this.mAudioManager.getStreamVolume(this.mStream.intValue()) + this.mVolumeControlIndicatorStep;
                if (volume > this.mMaxVolume) {
                    volume = this.mMaxVolume;
                }
                String str = TAG;
                Log.i(str, "handleKeyEvent; increase; volume: " + volume);
                setVolume(activity, volume);
                return true;
            } else if (keyCode == 25 && action == 0) {
                int volume2 = this.mAudioManager.getStreamVolume(this.mStream.intValue()) - this.mVolumeControlIndicatorStep;
                if (volume2 < 0) {
                    volume2 = 0;
                }
                String str2 = TAG;
                Log.i(str2, "handleKeyEvent; decrease; volume: " + volume2);
                setVolume(activity, volume2);
                return true;
            } else {
                return false;
            }
        } catch (Throwable t) {
            Log.w(TAG, t);
            return false;
        }
    }

    private void setVolume(Activity activity, int volume) {
        this.mAudioManager.setStreamVolume(this.mStream.intValue(), volume, 0);
        if ("TOAST".equals(this.mVolumeControlIndicator)) {
            Toast toast = this.mToast;
            if (toast != null) {
                try {
                    toast.cancel();
                } catch (Exception e) {
                }
            }
            this.mToast = Toast.makeText(activity, this.mStringsProperties.getProperty("volume_control_indicator_toast_message").replace("%d", Integer.toString(volume)), 0);
            this.mToast.show();
        } else if ("BAR_TOP".equals(this.mVolumeControlIndicator) || "BAR_BOTTOM".equals(this.mVolumeControlIndicator)) {
            Point viewSize = new Point(-1, Utils.dp2px(activity, 5.0f));
            FloatingActivityView floatingActivityView = this.mFloatingActivityViews.get(activity);
            if (floatingActivityView == null) {
                floatingActivityView = new FloatingActivityView(activity, new MyView(activity), viewSize, null) { // from class: com.applisto.appcloner.classes.secondary.VolumeControlIndicator.1
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.applisto.appcloner.classes.secondary.util.FloatingActivityView
                    public WindowManager.LayoutParams createLayoutParams() {
                        WindowManager.LayoutParams params = super.createLayoutParams();
                        if ("BAR_BOTTOM".equals(VolumeControlIndicator.this.mVolumeControlIndicator)) {
                            params.gravity = 83;
                        }
                        return params;
                    }

                    @Override // com.applisto.appcloner.classes.secondary.util.FloatingActivityView
                    protected void addOnTouchListener(Activity activity2) {
                    }

                    @Override // com.applisto.appcloner.classes.secondary.util.FloatingActivityView
                    protected Point getDefaultViewPoint(int screenWidth, int screenHeight, Point viewSize2) {
                        return new Point(0, 0);
                    }
                };
                this.mFloatingActivityViews.put(activity, floatingActivityView);
                floatingActivityView.addView();
            }
            MyView view = (MyView) floatingActivityView.getView();
            view.value = volume / this.mMaxVolume;
            view.invalidate();
            floatingActivityView.updateView();
            floatingActivityView.showView();
            final FloatingActivityView finalFloatingActivityView = floatingActivityView;
            this.mHandler.removeCallbacksAndMessages(null);
            this.mHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$VolumeControlIndicator$hzzHTvcs0H8hgC86ji4TbdXkjI8
                @Override // java.lang.Runnable
                public final void run() {
                    VolumeControlIndicator.lambda$setVolume$0(FloatingActivityView.this);
                }
            }, 1500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$setVolume$0(FloatingActivityView finalFloatingActivityView) {
        try {
            finalFloatingActivityView.hideView();
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityPaused(Activity activity) {
        try {
            FloatingActivityView floatingActivityView = this.mFloatingActivityViews.remove(activity);
            if (floatingActivityView != null) {
                floatingActivityView.removeView();
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public class MyView extends View {
        private final Paint mPaint;
        private RectF mRect;
        private float value;

        public MyView(Context context) {
            super(context);
            this.mPaint = new Paint();
            this.mRect = new RectF();
            setBackgroundColor(-2141891243);
            this.mPaint.setStyle(Paint.Style.FILL);
            this.mPaint.setColor(-3355444);
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            this.mRect.right = getWidth() * this.value;
            this.mRect.bottom = getHeight();
            canvas.drawRect(this.mRect, this.mPaint);
        }
    }
}
