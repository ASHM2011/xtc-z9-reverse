package com.taobao.dp;

import android.content.Context;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.umid.IUMIDInitListenerEx;
import com.taobao.dp.util.C0098;
import com.taobao.dp.util.C0099;
import com.taobao.dp.util.CallbackHelper;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public final class DeviceSecuritySDKImpl {
    private static final boolean DEBUG = false;
    private static final int SECURITY_TOKEN_LENGTH = 32;
    private static final String TAG = "DeviceSecuritySDKImpl";
    private static final int UTDID_LENGTH = 24;
    private static DeviceSecuritySDKImpl instance;
    private Context mContext;
    private int mEnv = 0;
    private C0098 mListenerHelper;
    private ISecurityGuardPlugin mPlugin;

    public DeviceSecuritySDKImpl(ISecurityGuardPlugin iSecurityGuardPlugin) {
        this.mListenerHelper = null;
        this.mContext = null;
        this.mPlugin = null;
        this.mContext = iSecurityGuardPlugin.getContext();
        this.mPlugin = iSecurityGuardPlugin;
        this.mListenerHelper = new C0098();
        CallbackHelper.getInstance();
        CallbackHelper.init(this);
    }

    private int getEnvironment(int i) {
        if (i != 0) {
            int i2 = 1;
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                    return this.mEnv;
                }
            }
            return i2;
        }
        return 0;
    }

    private String getSecurityTokenNative(int i, boolean z) {
        return (String) this.mPlugin.getRouter().doCommand(22302, new Object[]{Integer.valueOf(i), Boolean.valueOf(z)});
    }

    private void initUMIDNative(int i) {
        this.mPlugin.getRouter().doCommand(22301, new Object[]{Integer.valueOf(i)});
    }

    private void resetClientDataNative(int i) {
        this.mPlugin.getRouter().doCommand(22304, new Object[]{Integer.valueOf(i)});
    }

    private void setOnlineHostNative(String str) {
        this.mPlugin.getRouter().doCommand(22303, new Object[]{str});
    }

    public C0098 getListenerHelper() {
        return this.mListenerHelper;
    }

    public String getSecurityToken(int i, boolean z) {
        String securityTokenNative = getSecurityTokenNative(i, z);
        return (securityTokenNative == null || "".equals(securityTokenNative) || !(securityTokenNative.length() == 32 || securityTokenNative.length() == UTDID_LENGTH)) ? "000000000000000000000000" : securityTokenNative;
    }

    public void init(IUMIDInitListenerEx iUMIDInitListenerEx) {
        int i = this.mEnv;
        this.mListenerHelper.m302(i, iUMIDInitListenerEx);
        initUMIDNative(i);
    }

    public void initAsync(int i, IUMIDInitListenerEx iUMIDInitListenerEx) {
        int environment = getEnvironment(i);
        setEnvironment(environment);
        this.mListenerHelper.m302(environment, iUMIDInitListenerEx);
        initUMIDNative(environment);
    }

    public int initSync(int i) {
        int environment = getEnvironment(i);
        setEnvironment(environment);
        C0099 c0099 = new C0099(environment);
        this.mListenerHelper.m302(environment, c0099);
        initUMIDNative(environment);
        try {
            synchronized (c0099) {
                c0099.m304();
            }
            return c0099.m303();
        } catch (Exception unused) {
            return 999;
        }
    }

    public void registerListener(IUMIDInitListenerEx iUMIDInitListenerEx) {
        this.mListenerHelper.m302(this.mEnv, iUMIDInitListenerEx);
    }

    public void setEnvironment(int i) {
        if (this.mEnv != i) {
            this.mEnv = i;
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
