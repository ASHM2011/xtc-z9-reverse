package com.alibaba.wireless.security.open.umid;

import android.content.Intent;
import com.alibaba.wireless.security.mainplugin.SecurityGuardMainPlugin;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.taobao.dp.DeviceSecuritySDKImpl;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class UMIDComponent implements IUMIDComponent, IUMIDInitListenerEx {
    private static final Object d = new Object();
    private static SecurityGuardMainPlugin f;
    private volatile boolean a;
    private short b;
    private ArrayList<IUMIDInitListener> c;
    private DeviceSecuritySDKImpl e;

    public UMIDComponent(SecurityGuardMainPlugin securityGuardMainPlugin) {
        init(securityGuardMainPlugin, new Object[0]);
    }

    public static SecurityGuardMainPlugin a() {
        return f;
    }

    public static void a(SecurityGuardMainPlugin securityGuardMainPlugin) {
        f = securityGuardMainPlugin;
    }

    public static void sendUmidChangedNotification(String str, int i) {
        Intent intent = new Intent("NotificationUmidDidChanged");
        intent.setPackage(f.getContext().getPackageName());
        intent.putExtra("token", str);
        intent.putExtra("env", i);
        f.getContext().sendBroadcast(intent);
    }

    public void b() throws SecException {
        this.a = true;
        this.e.registerListener(this);
    }

    public String getSecurityToken() throws SecException {
        return this.e.getSecurityToken(0, false);
    }

    public String getSecurityToken(int i) throws SecException {
        if (i < 0 || i > 2) {
            throw new SecException(901);
        }
        return this.e.getSecurityToken(i, true);
    }

    public int init(ISecurityGuardPlugin iSecurityGuardPlugin, Object... objArr) {
        this.a = false;
        this.b = (short) -1;
        this.c = new ArrayList<>();
        this.e = new DeviceSecuritySDKImpl(iSecurityGuardPlugin);
        return 0;
    }

    public void initUMID() throws SecException {
        this.e.init(null);
    }

    public void initUMID(int i, IUMIDInitListenerEx iUMIDInitListenerEx) throws SecException {
        this.e.initAsync(i, iUMIDInitListenerEx);
    }

    public void initUMID(String str, int i, String str2, IUMIDInitListenerEx iUMIDInitListenerEx) throws SecException {
        initUMID(i, iUMIDInitListenerEx);
    }

    public int initUMIDSync(int i) throws SecException {
        return this.e.initSync(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0026 A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:5:0x0005, B:7:0x000b, B:13:0x0018, B:14:0x0020, B:16:0x0026, B:18:0x002e, B:19:0x0032), top: B:23:0x0005 }] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4, types: [short, boolean] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onUMIDInitFinishedEx(String str, int i) {
        ?? r3;
        Iterator<IUMIDInitListener> it;
        synchronized (d) {
            if (str != null) {
                try {
                    if (str.length() > 0 && !"000000000000000000000000".equals(str)) {
                        r3 = 1;
                        this.b = r3;
                        it = this.c.iterator();
                        while (it.hasNext()) {
                            IUMIDInitListener next = it.next();
                            if (next != null) {
                                next.onUMIDInitFinished((boolean) r3);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            r3 = 0;
            this.b = r3;
            it = this.c.iterator();
            while (it.hasNext()) {
            }
        }
    }

    public void registerInitListener(IUMIDInitListener iUMIDInitListener) throws SecException {
        if (!this.a) {
            throw new SecException(907);
        }
        synchronized (d) {
            if (this.b == -1) {
                if (iUMIDInitListener != null) {
                    this.c.add(iUMIDInitListener);
                }
            } else if (iUMIDInitListener != null) {
                iUMIDInitListener.onUMIDInitFinished(this.b == 1);
            }
        }
    }

    public void setEnvironment(int i) throws SecException {
        this.e.setEnvironment(i);
    }

    public void setOnlineHost(String str) throws SecException {
        try {
            this.e.setOnlineHost(str);
        } catch (IllegalArgumentException unused) {
            throw new SecException(901);
        }
    }
}
