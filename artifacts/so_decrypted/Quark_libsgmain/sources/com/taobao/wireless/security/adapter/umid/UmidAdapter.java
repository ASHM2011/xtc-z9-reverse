package com.taobao.wireless.security.adapter.umid;

import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.umid.IUMIDComponent;
import com.alibaba.wireless.security.open.umid.UMIDComponent;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class UmidAdapter {

    /* renamed from: а  reason: contains not printable characters */
    private static IUMIDComponent f660;

    public static int umidInitAdapter(int i) {
        try {
            IUMIDComponent iUMIDComponent = (IUMIDComponent) UMIDComponent.m204().getInterface(IUMIDComponent.class);
            f660 = iUMIDComponent;
            if (iUMIDComponent != null) {
                iUMIDComponent.initUMIDSync(i);
                return 1;
            }
            return 0;
        } catch (SecException e) {
            e.printStackTrace();
            return 0;
        }
    }
}
