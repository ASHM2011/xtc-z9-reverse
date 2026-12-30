package com.taobao.dp.util;

import com.alibaba.wireless.security.open.umid.IUMIDInitListenerEx;
import java.util.ArrayList;
/* renamed from: com.taobao.dp.util.б  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0098 {

    /* renamed from: а  reason: contains not printable characters */
    private Object f544 = new Object();

    /* renamed from: б  reason: contains not printable characters */
    private ArrayList<IUMIDInitListenerEx> f545 = new ArrayList<>();

    /* renamed from: в  reason: contains not printable characters */
    private ArrayList<IUMIDInitListenerEx> f546 = new ArrayList<>();

    /* renamed from: г  reason: contains not printable characters */
    private ArrayList<IUMIDInitListenerEx> f547 = new ArrayList<>();

    /* renamed from: а  reason: contains not printable characters */
    public ArrayList<IUMIDInitListenerEx> m301(int i) {
        ArrayList<IUMIDInitListenerEx> arrayList;
        synchronized (this.f544) {
            if (i == 0) {
                arrayList = this.f545;
                this.f545 = new ArrayList<>();
            } else if (i == 1) {
                arrayList = this.f546;
                this.f546 = new ArrayList<>();
            } else if (i != 2) {
                arrayList = null;
            } else {
                arrayList = this.f547;
                this.f547 = new ArrayList<>();
            }
        }
        return arrayList;
    }

    /* renamed from: б  reason: contains not printable characters */
    public void m302(int i, IUMIDInitListenerEx iUMIDInitListenerEx) {
        synchronized (this.f544) {
            ArrayList<IUMIDInitListenerEx> arrayList = i != 0 ? i != 1 ? i != 2 ? null : this.f547 : this.f546 : this.f545;
            if (arrayList != null && iUMIDInitListenerEx != null) {
                arrayList.add(iUMIDInitListenerEx);
            }
        }
    }
}
