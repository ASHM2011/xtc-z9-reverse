package com.taobao.dp.util;

import com.alibaba.wireless.security.open.umid.IUMIDInitListenerEx;
import com.taobao.dp.DeviceSecuritySDKImpl;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class CallbackHelper {
    private static DeviceSecuritySDKImpl mDeviceSecurity;

    public static void init(DeviceSecuritySDKImpl deviceSecuritySDKImpl) {
        mDeviceSecurity = deviceSecuritySDKImpl;
    }

    public static void onCallBack(int i, String str, int i2) {
        try {
            ArrayList<IUMIDInitListenerEx> a = mDeviceSecurity.getListenerHelper().a(i);
            if (a == null) {
                return;
            }
            Iterator<IUMIDInitListenerEx> it = a.iterator();
            while (it.hasNext()) {
                it.next().onUMIDInitFinishedEx(str, i2);
            }
        } catch (Exception unused) {
        }
    }
}
