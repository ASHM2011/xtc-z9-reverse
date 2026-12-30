package com.taobao.dp;

import android.content.Context;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.umid.IUMIDInitListenerEx;
import com.taobao.dp.util.CallbackHelper;
import com.taobao.dp.util.a;
import com.taobao.dp.util.b;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public final class DeviceSecuritySDKImpl {
    private static final int SECURITY_TOKEN_LENGTH = 32;
    private static final int UTDID_LENGTH = 24;
    private static DeviceSecuritySDKImpl instance;
    private Context mContext;
    private int mEnv = 0;
    private a mListenerHelper;
    private ISecurityGuardPlugin mPlugin;

    public DeviceSecuritySDKImpl(ISecurityGuardPlugin iSecurityGuardPlugin) {
        this.mListenerHelper = null;
        this.mContext = null;
        this.mPlugin = null;
        this.mContext = iSecurityGuardPlugin.getContext();
        this.mPlugin = iSecurityGuardPlugin;
        this.mListenerHelper = new a();
        CallbackHelper.init(this);
    }

    private int getEnvironment(int i) {
        switch (i) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            default:
                return this.mEnv;
        }
    }

    private String getSecurityTokenNative(int i, boolean z) {
        return (String) this.mPlugin.getRouter().doCommand(12302, new Object[]{Integer.valueOf(i), Boolean.valueOf(z)});
    }

    private void initUMIDNative(int i) {
        this.mPlugin.getRouter().doCommand(12301, new Object[]{Integer.valueOf(i)});
    }

    private void resetClientDataNative(int i) {
        this.mPlugin.getRouter().doCommand(12304, new Object[]{Integer.valueOf(i)});
    }

    private void setOnlineHostNative(String str) {
        this.mPlugin.getRouter().doCommand(12303, new Object[]{str});
    }

    public a getListenerHelper() {
        return this.mListenerHelper;
    }

    public String getSecurityToken(int i, boolean z) {
        String securityTokenNative = getSecurityTokenNative(i, z);
        return (securityTokenNative == null || "".equals(securityTokenNative) || !(securityTokenNative.length() == SECURITY_TOKEN_LENGTH || securityTokenNative.length() == UTDID_LENGTH)) ? "000000000000000000000000" : securityTokenNative;
    }

    public void init(IUMIDInitListenerEx iUMIDInitListenerEx) {
        int i = this.mEnv;
        this.mListenerHelper.a(i, iUMIDInitListenerEx);
        initUMIDNative(i);
    }

    public void initAsync(int i, IUMIDInitListenerEx iUMIDInitListenerEx) {
        int environment = getEnvironment(i);
        setEnvironment(environment);
        this.mListenerHelper.a(environment, iUMIDInitListenerEx);
        initUMIDNative(environment);
    }

    public int initSync(int i) {
        int environment = getEnvironment(i);
        setEnvironment(environment);
        b bVar = new b(environment);
        this.mListenerHelper.a(environment, bVar);
        initUMIDNative(environment);
        try {
            synchronized (bVar) {
                if (!bVar.b()) {
                    bVar.wait(10000L);
                }
            }
            return bVar.a();
        } catch (Exception unused) {
            return 999;
        }
    }

    public void registerListener(IUMIDInitListenerEx iUMIDInitListenerEx) {
        this.mListenerHelper.a(this.mEnv, iUMIDInitListenerEx);
    }

    public void setEnvironment(int i) {
        if (this.mEnv != i) {
            this.mEnv = i;
            resetClientDataNative(i);
        }
    }

    public synchronized void setOnlineHost(String str) throws IllegalArgumentException {
        if (str != null) {
            if (str.length() != 0) {
                setOnlineHostNative(str);
            }
        }
        throw new IllegalArgumentException("host is null");
    }
}
