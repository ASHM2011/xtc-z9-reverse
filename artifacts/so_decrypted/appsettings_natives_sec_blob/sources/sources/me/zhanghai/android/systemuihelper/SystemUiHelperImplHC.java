package me.zhanghai.android.systemuihelper;

import android.app.ActionBar;
import android.app.Activity;
import android.view.View;
import me.zhanghai.android.systemuihelper.SystemUiHelper;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
class SystemUiHelperImplHC extends SystemUiHelper.SystemUiHelperImpl implements View.OnSystemUiVisibilityChangeListener {
    final View mDecorView;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SystemUiHelperImplHC(Activity activity, int level, int flags, SystemUiHelper.OnVisibilityChangeListener onVisibilityChangeListener) {
        super(activity, level, flags, onVisibilityChangeListener);
        this.mDecorView = activity.getWindow().getDecorView();
        this.mDecorView.setOnSystemUiVisibilityChangeListener(this);
    }

    @Override // me.zhanghai.android.systemuihelper.SystemUiHelper.SystemUiHelperImpl
    void show() {
        this.mDecorView.setSystemUiVisibility(createShowFlags());
        this.mDecorView.requestLayout();
    }

    @Override // me.zhanghai.android.systemuihelper.SystemUiHelper.SystemUiHelperImpl
    void hide() {
        this.mDecorView.setSystemUiVisibility(createHideFlags());
        this.mDecorView.requestLayout();
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int visibility) {
        if ((createTestFlags() & visibility) != 0) {
            onSystemUiHidden();
        } else {
            onSystemUiShown();
        }
    }

    protected void onSystemUiShown() {
        ActionBar ab = this.mActivity.getActionBar();
        if (ab != null) {
            ab.show();
        }
        this.mActivity.getWindow().clearFlags(1024);
        setIsShowing(true);
    }

    protected void onSystemUiHidden() {
        ActionBar ab = this.mActivity.getActionBar();
        if (ab != null) {
            ab.hide();
        }
        this.mActivity.getWindow().addFlags(1024);
        setIsShowing(false);
    }

    protected int createShowFlags() {
        return 0;
    }

    protected int createHideFlags() {
        return 1;
    }

    protected int createTestFlags() {
        return 1;
    }
}
