package com.alibaba.wireless.security.securitybody.open;

import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.maldetection.IMalDetect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class MalDetect implements IMalDetect {

    /* renamed from: б  reason: contains not printable characters */
    private static ArrayList<IMalDetect.ICallBack> f450 = new ArrayList<>();

    /* renamed from: в  reason: contains not printable characters */
    private static Map<Integer, C0075> f451 = new HashMap();

    /* renamed from: а  reason: contains not printable characters */
    private ISecurityGuardPlugin f452;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alibaba.wireless.security.securitybody.open.MalDetect$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public static class C0075 {

        /* renamed from: а  reason: contains not printable characters */
        public int f453;

        /* renamed from: б  reason: contains not printable characters */
        public String f454;

        /* renamed from: в  reason: contains not printable characters */
        public String f455;
    }

    public MalDetect(ISecurityGuardPlugin iSecurityGuardPlugin) {
        init(iSecurityGuardPlugin, new Object[0]);
    }

    public static void OnDetectionJNI(int i, String str, String str2) {
        ArrayList arrayList;
        synchronized (f451) {
            if (f451.get(Integer.valueOf(i)) != null) {
                return;
            }
            C0075 c0075 = new C0075();
            c0075.f453 = i;
            c0075.f454 = str;
            c0075.f455 = str2;
            f451.put(Integer.valueOf(i), c0075);
            synchronized (f450) {
                arrayList = (ArrayList) f450.clone();
            }
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((IMalDetect.ICallBack) it.next()).onDetection(i, str, str2);
                }
            }
        }
    }

    /* renamed from: а  reason: contains not printable characters */
    private ArrayList<Map.Entry<Integer, C0075>> m227() {
        ArrayList<Map.Entry<Integer, C0075>> arrayList = new ArrayList<>();
        synchronized (f451) {
            for (Map.Entry<Integer, C0075> entry : f451.entrySet()) {
                arrayList.add(entry);
            }
        }
        return arrayList;
    }

    public int init(ISecurityGuardPlugin iSecurityGuardPlugin, Object... objArr) {
        this.f452 = iSecurityGuardPlugin;
        return 0;
    }

    public void registerCallBack(IMalDetect.ICallBack iCallBack) {
        synchronized (f450) {
            if (iCallBack != null) {
                f450.add(iCallBack);
            }
        }
        if (iCallBack != null) {
            Iterator<Map.Entry<Integer, C0075>> it = m227().iterator();
            while (it.hasNext()) {
                C0075 value = it.next().getValue();
                iCallBack.onDetection(value.f453, value.f454, value.f455);
            }
        }
    }

    public void unregisterCallBack(IMalDetect.ICallBack iCallBack) {
        synchronized (f450) {
            if (iCallBack != null) {
                f450.remove(iCallBack);
            }
        }
    }
}
