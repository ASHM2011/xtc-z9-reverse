package me.zhanghai.android.systemuihelper;

import android.app.ActionBar;
import android.app.Activity;
import me.zhanghai.android.systemuihelper.SystemUiHelper;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
class SystemUiHelperImplJB extends SystemUiHelperImplICS {
    /* JADX INFO: Access modifiers changed from: package-private */
    public SystemUiHelperImplJB(Activity activity, int level, int flags, SystemUiHelper.OnVisibilityChangeListener onVisibilityChangeListener) {
        super(activity, level, flags, onVisibilityChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // me.zhanghai.android.systemuihelper.SystemUiHelperImplICS, me.zhanghai.android.systemuihelper.SystemUiHelperImplHC
    public int createShowFlags() {
        int flag = super.createShowFlags();
        if (this.mLevel >= 1) {
            int flag2 = flag | 1280;
            if (this.mLevel >= 2) {
                return flag2 | 512;
            }
            return flag2;
        }
        return flag;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // me.zhanghai.android.systemuihelper.SystemUiHelperImplICS, me.zhanghai.android.systemuihelper.SystemUiHelperImplHC
    public int createHideFlags() {
        int flag = super.createHideFlags();
        if (this.mLevel >= 1) {
            int flag2 = flag | 1284;
            if (this.mLevel >= 2) {
                return flag2 | 512;
            }
            return flag2;
        }
        return flag;
    }

    @Override // me.zhanghai.android.systemuihelper.SystemUiHelperImplHC
    protected void onSystemUiShown() {
        ActionBar ab;
        if (this.mLevel == 0 && (ab = this.mActivity.getActionBar()) != null) {
            ab.show();
        }
        setIsShowing(true);
    }

    @Override // me.zhanghai.android.systemuihelper.SystemUiHelperImplHC
    protected void onSystemUiHidden() {
        ActionBar ab;
        if (this.mLevel == 0 && (ab = this.mActivity.getActionBar()) != null) {
            ab.hide();
        }
        setIsShowing(false);
    }
}
