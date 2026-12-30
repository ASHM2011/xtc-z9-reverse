package com.alibaba.wireless.security.open.umid;

import android.content.Intent;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.securitybody.ApmSecurityBodyPluginAdapter;
import com.alibaba.wireless.security.securitybody.SecurityGuardSecurityBodyPlugin;
import com.taobao.dp.DeviceSecuritySDKImpl;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class UMIDComponent implements IUMIDComponent, IUMIDInitListenerEx {

    /* renamed from: д  reason: contains not printable characters */
    private static final short f383 = -1;

    /* renamed from: е  reason: contains not printable characters */
    private static final short f384 = 0;

    /* renamed from: ж  reason: contains not printable characters */
    private static final Object f385 = new Object();

    /* renamed from: з  reason: contains not printable characters */
    private static SecurityGuardSecurityBodyPlugin f386 = null;

    /* renamed from: ё  reason: contains not printable characters */
    private static final short f387 = 1;

    /* renamed from: а  reason: contains not printable characters */
    private volatile boolean f388;

    /* renamed from: б  reason: contains not printable characters */
    private short f389;

    /* renamed from: в  reason: contains not printable characters */
    private ArrayList<IUMIDInitListener> f390;

    /* renamed from: г  reason: contains not printable characters */
    private DeviceSecuritySDKImpl f391;

    public UMIDComponent(SecurityGuardSecurityBodyPlugin securityGuardSecurityBodyPlugin) {
        init(securityGuardSecurityBodyPlugin, new Object[0]);
    }

    public static void sendUmidChangedNotification(String str, int i) {
        Intent intent = new Intent("NotificationUmidDidChanged");
        intent.setPackage(f386.getContext().getPackageName());
        intent.putExtra("token", str);
        intent.putExtra("env", i);
        f386.getContext().sendBroadcast(intent);
    }

    /* renamed from: а  reason: contains not printable characters */
    public static SecurityGuardSecurityBodyPlugin m204() {
        return f386;
    }

    /* renamed from: в  reason: contains not printable characters */
    public static void m205(SecurityGuardSecurityBodyPlugin securityGuardSecurityBodyPlugin) {
        f386 = securityGuardSecurityBodyPlugin;
    }

    public String getSecurityToken() throws SecException {
        return this.f391.getSecurityToken(0, false);
    }

    public String getSecurityToken(int i) throws SecException {
        ApmSecurityBodyPluginAdapter.monitorStart("getSecurityToken");
        if (i < 0 || i > 2) {
            throw new SecException(901);
        }
        String securityToken = this.f391.getSecurityToken(i, true);
        ApmSecurityBodyPluginAdapter.monitorEnd("getSecurityToken");
        return securityToken;
    }

    public int init(ISecurityGuardPlugin iSecurityGuardPlugin, Object... objArr) {
        this.f388 = false;
        this.f389 = f383;
        this.f390 = new ArrayList<>();
        this.f391 = new DeviceSecuritySDKImpl(iSecurityGuardPlugin);
        return 0;
    }

    public void initUMID() throws SecException {
        this.f391.init(null);
    }

    public void initUMID(int i, IUMIDInitListenerEx iUMIDInitListenerEx) throws SecException {
        this.f391.initAsync(i, iUMIDInitListenerEx);
    }

    public void initUMID(String str, int i, String str2, IUMIDInitListenerEx iUMIDInitListenerEx) throws SecException {
        initUMID(i, iUMIDInitListenerEx);
    }

    public int initUMIDSync(int i) throws SecException {
        return this.f391.initSync(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002c A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0007, B:8:0x000d, B:17:0x001e, B:18:0x0026, B:20:0x002c, B:22:0x0034, B:23:0x0038), top: B:29:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onUMIDInitFinishedEx(String str, int i) {
        boolean z;
        Iterator<IUMIDInitListener> it;
        synchronized (f385) {
            short s = f387;
            if (str != null) {
                try {
                    if (str.length() > 0 && !"000000000000000000000000".equals(str)) {
                        z = true;
                        if (z) {
                            s = f384;
                        }
                        this.f389 = s;
                        it = this.f390.iterator();
                        while (it.hasNext()) {
                            IUMIDInitListener next = it.next();
                            if (next != null) {
                                next.onUMIDInitFinished(z);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            z = false;
            if (z) {
            }
            this.f389 = s;
            it = this.f390.iterator();
            while (it.hasNext()) {
            }
        }
    }

    public void registerInitListener(IUMIDInitListener iUMIDInitListener) throws SecException {
        if (!this.f388) {
            throw new SecException(907);
        }
        synchronized (f385) {
            if (this.f389 == -1) {
                if (iUMIDInitListener != null) {
                    this.f390.add(iUMIDInitListener);
                }
            } else if (iUMIDInitListener != null) {
                iUMIDInitListener.onUMIDInitFinished(this.f389 == 1);
            }
        }
    }

    public void setEnvironment(int i) throws SecException {
        this.f391.setEnvironment(i);
    }

    public void setOnlineHost(String str) throws SecException {
        try {
            this.f391.setOnlineHost(str);
        } catch (IllegalArgumentException unused) {
            throw new SecException(901);
        }
    }

    /* renamed from: б  reason: contains not printable characters */
    public void m206() throws SecException {
        this.f388 = true;
        this.f391.registerListener(this);
    }
}
