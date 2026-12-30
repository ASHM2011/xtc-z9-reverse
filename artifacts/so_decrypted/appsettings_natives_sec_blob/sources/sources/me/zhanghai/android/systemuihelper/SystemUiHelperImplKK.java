package me.zhanghai.android.systemuihelper;

import android.app.Activity;
import me.zhanghai.android.systemuihelper.SystemUiHelper;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
class SystemUiHelperImplKK extends SystemUiHelperImplJB {
    /* JADX INFO: Access modifiers changed from: package-private */
    public SystemUiHelperImplKK(Activity activity, int level, int flags, SystemUiHelper.OnVisibilityChangeListener onVisibilityChangeListener) {
        super(activity, level, flags, onVisibilityChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // me.zhanghai.android.systemuihelper.SystemUiHelperImplJB, me.zhanghai.android.systemuihelper.SystemUiHelperImplICS, me.zhanghai.android.systemuihelper.SystemUiHelperImplHC
    public int createHideFlags() {
        int flag = super.createHideFlags();
        if (this.mLevel == 3) {
            return flag | ((this.mFlags & 2) != 0 ? 4096 : 2048);
        }
        return flag;
    }
}
