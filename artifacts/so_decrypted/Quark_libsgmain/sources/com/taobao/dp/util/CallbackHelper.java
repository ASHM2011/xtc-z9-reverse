package com.taobao.dp.util;

import com.alibaba.wireless.security.open.umid.IUMIDInitListenerEx;
import com.taobao.dp.DeviceSecuritySDKImpl;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class CallbackHelper {
    private static final boolean DEBUG = false;
    private static final String TAG = "CallbackHelper";
    private static volatile CallbackHelper instance;
    private static DeviceSecuritySDKImpl mDeviceSecurity;

    public static CallbackHelper getInstance() {
        if (instance == null) {
            synchronized (CallbackHelper.class) {
                if (instance == null) {
                    instance = new CallbackHelper();
                }
            }
        }
        return instance;
    }

    public static void init(DeviceSecuritySDKImpl deviceSecuritySDKImpl) {
        mDeviceSecurity = deviceSecuritySDKImpl;
    }

    public void onUpdated(int i, int i2, String str) {
        if (i2 == 0) {
            i2 = 200;
        }
        try {
            ArrayList<IUMIDInitListenerEx> m301 = mDeviceSecurity.getListenerHelper().m301(i);
            if (m301 == null) {
                return;
            }
            Iterator<IUMIDInitListenerEx> it = m301.iterator();
            while (it.hasNext()) {
                it.next().onUMIDInitFinishedEx(str, i2);
            }
        } catch (Exception unused) {
        }
    }
}
