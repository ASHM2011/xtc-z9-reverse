package me.zhanghai.android.systemuihelper;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public final class SystemUiHelper {
    public static final int FLAG_IMMERSIVE_STICKY = 2;
    public static final int FLAG_LAYOUT_IN_SCREEN_OLDER_DEVICES = 1;
    public static final int LEVEL_HIDE_STATUS_BAR = 1;
    public static final int LEVEL_IMMERSIVE = 3;
    public static final int LEVEL_LEAN_BACK = 2;
    public static final int LEVEL_LOW_PROFILE = 0;
    private static final String LOG_TAG = SystemUiHelper.class.getSimpleName();
    private final Handler mHandler;
    private final Runnable mHideRunnable;
    private final SystemUiHelperImpl mImpl;

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public interface OnVisibilityChangeListener {
        void onVisibilityChange(boolean z);
    }

    public SystemUiHelper(Activity activity, int level, int flags) {
        this(activity, level, flags, null);
    }

    public SystemUiHelper(Activity activity, int level, int flags, OnVisibilityChangeListener listener) {
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mHideRunnable = new HideRunnable();
        if (Build.VERSION.SDK_INT >= 19) {
            this.mImpl = new SystemUiHelperImplKK(activity, level, flags, listener);
        } else if (Build.VERSION.SDK_INT >= 16) {
            this.mImpl = new SystemUiHelperImplJB(activity, level, flags, listener);
        } else if (Build.VERSION.SDK_INT >= 14) {
            this.mImpl = new SystemUiHelperImplICS(activity, level, flags, listener);
        } else if (Build.VERSION.SDK_INT >= 11) {
            this.mImpl = new SystemUiHelperImplHC(activity, level, flags, listener);
        } else {
            this.mImpl = new SystemUiHelperImplBase(activity, level, flags, listener);
        }
    }

    public boolean isShowing() {
        return this.mImpl.isShowing();
    }

    public void show() {
        removeQueuedRunnables();
        this.mImpl.show();
    }

    public void hide() {
        removeQueuedRunnables();
        this.mImpl.hide();
    }

    public void delayHide(long delayMillis) {
        removeQueuedRunnables();
        this.mHandler.postDelayed(this.mHideRunnable, delayMillis);
    }

    public void toggle() {
        if (isShowing()) {
            hide();
        } else {
            show();
        }
    }

    private void removeQueuedRunnables() {
        this.mHandler.removeCallbacks(this.mHideRunnable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static abstract class SystemUiHelperImpl {
        final Activity mActivity;
        final int mFlags;
        boolean mIsShowing = true;
        final int mLevel;
        final OnVisibilityChangeListener mOnVisibilityChangeListener;

        abstract void hide();

        abstract void show();

        /* JADX INFO: Access modifiers changed from: package-private */
        public SystemUiHelperImpl(Activity activity, int level, int flags, OnVisibilityChangeListener onVisibilityChangeListener) {
            this.mActivity = activity;
            this.mLevel = level;
            this.mFlags = flags;
            this.mOnVisibilityChangeListener = onVisibilityChangeListener;
        }

        boolean isShowing() {
            return this.mIsShowing;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void setIsShowing(boolean isShowing) {
            this.mIsShowing = isShowing;
            OnVisibilityChangeListener onVisibilityChangeListener = this.mOnVisibilityChangeListener;
            if (onVisibilityChangeListener != null) {
                onVisibilityChangeListener.onVisibilityChange(this.mIsShowing);
            }
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    static class SystemUiHelperImplBase extends SystemUiHelperImpl {
        SystemUiHelperImplBase(Activity activity, int level, int flags, OnVisibilityChangeListener onVisibilityChangeListener) {
            super(activity, level, flags, onVisibilityChangeListener);
            if ((this.mFlags & 1) != 0) {
                this.mActivity.getWindow().addFlags(768);
            }
        }

        @Override // me.zhanghai.android.systemuihelper.SystemUiHelper.SystemUiHelperImpl
        void show() {
            if (this.mLevel > 0) {
                this.mActivity.getWindow().clearFlags(1024);
                setIsShowing(true);
            }
        }

        @Override // me.zhanghai.android.systemuihelper.SystemUiHelper.SystemUiHelperImpl
        void hide() {
            if (this.mLevel > 0) {
                this.mActivity.getWindow().addFlags(1024);
                setIsShowing(false);
            }
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    private class HideRunnable implements Runnable {
        private HideRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemUiHelper.this.hide();
        }
    }
}
