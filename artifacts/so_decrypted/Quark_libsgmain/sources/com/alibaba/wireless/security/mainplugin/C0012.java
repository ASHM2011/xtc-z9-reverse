package com.alibaba.wireless.security.mainplugin;

import com.alibaba.wireless.security.framework.IRouterComponent;
import com.taobao.wireless.security.adapter.JNICLibrary;
/* renamed from: com.alibaba.wireless.security.mainplugin.д  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0012 implements IRouterComponent {
    public Object doCommand(int i, Object... objArr) {
        return JNICLibrary.doCommandNative(i, objArr);
    }
}
