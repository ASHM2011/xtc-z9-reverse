package com.taobao.wireless.security.adapter.umid;

import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.umid.IUMIDComponent;
import com.alibaba.wireless.security.open.umid.UMIDComponent;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class UmidAdapter {
    private static IUMIDComponent a;

    public static int umidInitAdapter(int i) {
        try {
            a = (IUMIDComponent) UMIDComponent.a().getInterface(IUMIDComponent.class);
            if (a != null) {
                a.initUMIDSync(i);
                return 1;
            }
        } catch (SecException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
