package me.zhanghai.android.systemuihelper;

import android.app.Activity;
import me.zhanghai.android.systemuihelper.SystemUiHelper;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
class SystemUiHelperImplICS extends SystemUiHelperImplHC {
    /* JADX INFO: Access modifiers changed from: package-private */
    public SystemUiHelperImplICS(Activity activity, int level, int flags, SystemUiHelper.OnVisibilityChangeListener onVisibilityChangeListener) {
        super(activity, level, flags, onVisibilityChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // me.zhanghai.android.systemuihelper.SystemUiHelperImplHC
    public int createShowFlags() {
        return 0;
    }

    @Override // me.zhanghai.android.systemuihelper.SystemUiHelperImplHC
    protected int createTestFlags() {
        return this.mLevel >= 2 ? 2 : 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // me.zhanghai.android.systemuihelper.SystemUiHelperImplHC
    public int createHideFlags() {
        if (this.mLevel < 2) {
            return 1;
        }
        int flag = 1 | 2;
        return flag;
    }
}
