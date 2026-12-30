package com.alibaba.wireless.security.middletierplugin.open.fc;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.alibaba.wireless.security.middletierplugin.SecurityGuardMiddleTierPlugin;
import com.alibaba.wireless.security.middletierplugin.open.fc.strategy.C0026;
import com.alibaba.wireless.security.middletierplugin.open.fc.strategy.IStrategyCallback;
import com.alibaba.wireless.security.middletierplugin.open.fc.strategy.StrategyCenter;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.middletier.fc.FCAction;
import com.alibaba.wireless.security.open.middletier.fc.IFCActionCallback;
import com.alibaba.wireless.security.open.middletier.fc.IFCComponent;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class FCComponent {

    /* renamed from: а  reason: contains not printable characters */
    private static volatile Object f76 = null;

    /* renamed from: б  reason: contains not printable characters */
    private static ISecurityGuardPlugin f77 = null;

    /* renamed from: в  reason: contains not printable characters */
    private static FCComponent f78 = null;

    /* renamed from: г  reason: contains not printable characters */
    private static StrategyCenter f79 = null;

    /* renamed from: д  reason: contains not printable characters */
    private static volatile Handler f80 = null;

    /* renamed from: е  reason: contains not printable characters */
    private static int f81 = 0;

    /* renamed from: ж  reason: contains not printable characters */
    private static volatile int f82 = 0;

    /* renamed from: з  reason: contains not printable characters */
    private static final String f83 = "setUp";

    /* renamed from: и  reason: contains not printable characters */
    private static final String f84 = "needFCProcessOrNot";

    /* renamed from: й  reason: contains not printable characters */
    private static final String f85 = "processFCContent";

    /* renamed from: к  reason: contains not printable characters */
    private static final String f86 = "needFCProcessOrNotV2";

    /* renamed from: л  reason: contains not printable characters */
    private static final String f87 = "processFCContentV2";

    /* renamed from: м  reason: contains not printable characters */
    private static final String f88 = "getFCPluginVersion";

    /* renamed from: н  reason: contains not printable characters */
    private static final String f89 = "secDelay";

    /* renamed from: о  reason: contains not printable characters */
    private static final String f90 = "hashCode";

    /* renamed from: п  reason: contains not printable characters */
    private static final String f91 = "equals";

    /* renamed from: р  reason: contains not printable characters */
    private static final String f92 = "toString";

    /* renamed from: ё  reason: contains not printable characters */
    private static volatile int f93;

    /* renamed from: com.alibaba.wireless.security.middletierplugin.open.fc.FCComponent$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    static class C0017 implements InvocationHandler {
        C0017() {
        }

        /* renamed from: а  reason: contains not printable characters */
        private boolean m56(Object obj, Object obj2) {
            if (obj2 != null && obj2.getClass() == obj.getClass()) {
                try {
                    return equals(Proxy.getInvocationHandler(obj2));
                } catch (Exception unused) {
                }
            }
            return false;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            char c;
            String name = method.getName();
            switch (name.hashCode()) {
                case -1776922004:
                    if (name.equals(FCComponent.f92)) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case -1295482945:
                    if (name.equals(FCComponent.f91)) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case -674205102:
                    if (name.equals(FCComponent.f88)) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case -557739155:
                    if (name.equals(FCComponent.f85)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 109328029:
                    if (name.equals(FCComponent.f83)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 147696667:
                    if (name.equals(FCComponent.f90)) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 278841396:
                    if (name.equals(FCComponent.f84)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 883586761:
                    if (name.equals(FCComponent.f87)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1678611920:
                    if (name.equals(FCComponent.f86)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    FCComponent.f78.setUp((Context) objArr[0], (HashMap) objArr[1]);
                    return null;
                case 1:
                    return Boolean.valueOf(FCComponent.f78.needFCProcessOrNot(((Integer) objArr[0]).intValue(), (HashMap) objArr[1], (IFCComponent.ResponseHeaderType) objArr[2]));
                case 2:
                    return Boolean.valueOf(FCComponent.f78.needFCProcessOrNotV2(((Integer) objArr[0]).intValue(), (String) objArr[1]));
                case 3:
                    FCComponent.f78.processFCContent(((Integer) objArr[0]).intValue(), (HashMap) objArr[1], (IFCActionCallback) objArr[2], (IFCComponent.ResponseHeaderType) objArr[3]);
                    return null;
                case C0032.f186 /* 4 */:
                    FCComponent.f78.processFCContentV2((String) objArr[0], (IFCActionCallback) objArr[1]);
                    return null;
                case 5:
                    return FCComponent.f78.getFCPluginVersion();
                case 6:
                    return obj.getClass().getName() + "&ID=" + hashCode();
                case C0032.f187 /* 7 */:
                    return Boolean.valueOf(m56(obj, objArr[0]));
                case '\b':
                    return Integer.valueOf(hashCode());
                default:
                    return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alibaba.wireless.security.middletierplugin.open.fc.FCComponent$б  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public class C0018 implements IStrategyCallback {

        /* renamed from: а  reason: contains not printable characters */
        final /* synthetic */ IFCActionCallback f94;

        C0018(IFCActionCallback iFCActionCallback) {
            this.f94 = iFCActionCallback;
        }

        @Override // com.alibaba.wireless.security.middletierplugin.open.fc.strategy.IStrategyCallback
        public void onPreStrategy(long j, boolean z) {
            String str = "[processFCContent][processFCContent] onPreStrategy : " + j + " , hasUI = " + z;
            this.f94.onPreAction(j, z);
        }

        @Override // com.alibaba.wireless.security.middletierplugin.open.fc.strategy.IStrategyCallback
        public void onStrategy(long j, C0026.EnumC0027 enumC0027, long j2, HashMap hashMap) {
            StringBuilder sb = new StringBuilder();
            sb.append("[processFCContent][processFCContent] onStrategy : ");
            sb.append(j);
            sb.append(" , action = ");
            sb.append(enumC0027);
            sb.append(" ,subAction = ");
            sb.append(j2);
            sb.append(" ,actionInfo = ");
            sb.append(hashMap == null ? "null" : hashMap.toString());
            sb.toString();
            this.f94.onAction(j, FCComponent.this.m52(enumC0027), j2, hashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alibaba.wireless.security.middletierplugin.open.fc.FCComponent$в  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public class C0019 implements IStrategyCallback {

        /* renamed from: а  reason: contains not printable characters */
        final /* synthetic */ IFCActionCallback f96;

        C0019(IFCActionCallback iFCActionCallback) {
            this.f96 = iFCActionCallback;
        }

        @Override // com.alibaba.wireless.security.middletierplugin.open.fc.strategy.IStrategyCallback
        public void onPreStrategy(long j, boolean z) {
            String str = "[FCComponent][processFCContentV2] onPreStrategy : " + j + " , hasUI = " + z;
            this.f96.onPreAction(j, z);
        }

        @Override // com.alibaba.wireless.security.middletierplugin.open.fc.strategy.IStrategyCallback
        public void onStrategy(long j, C0026.EnumC0027 enumC0027, long j2, HashMap hashMap) {
            StringBuilder sb = new StringBuilder();
            sb.append("[FCComponent][processFCContentV2] onStrategy : ");
            sb.append(j);
            sb.append(" , action = ");
            sb.append(enumC0027);
            sb.append(" ,subAction = ");
            sb.append(j2);
            sb.append(" ,actionInfo = ");
            sb.append(hashMap == null ? "null" : hashMap.toString());
            sb.toString();
            this.f96.onAction(j, FCComponent.this.m52(enumC0027), j2, hashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alibaba.wireless.security.middletierplugin.open.fc.FCComponent$г  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public class RunnableC0020 implements Runnable {

        /* renamed from: а  reason: contains not printable characters */
        final /* synthetic */ HashMap f98;

        /* renamed from: б  reason: contains not printable characters */
        final /* synthetic */ int f99;

        RunnableC0020(HashMap hashMap, int i) {
            this.f98 = hashMap;
            this.f99 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap hashMap = new HashMap();
                for (String str : this.f98.keySet()) {
                    hashMap.put(str, this.f98.get(str) instanceof List ? ((List) this.f98.get(str)).get(0) : this.f98.get(str));
                }
                hashMap.put("resCode", Integer.valueOf(this.f99));
                FCComponent.f77.getRouter().doCommand(70504, new Object[]{Integer.valueOf(this.f99), hashMap});
            } catch (Exception unused) {
            }
        }
    }

    public FCComponent(ISecurityGuardPlugin iSecurityGuardPlugin) throws ClassNotFoundException {
        f77 = iSecurityGuardPlugin;
        C0032.m98(iSecurityGuardPlugin);
        C0039.m120(f77);
    }

    public static int getAndroid14Switch() {
        return f81;
    }

    public static int getFcbxstSwitch() {
        return f82;
    }

    public static int getLoginBxViewIntervalSwitch() {
        return f93;
    }

    public static String getPluginVersion() {
        try {
            return f77.getSGPluginInfo().getVersion();
        } catch (Exception e) {
            String str = "getPluginVersion : " + e.getMessage();
            return "";
        }
    }

    public static Object getProxyInstance(Class cls, ISecurityGuardPlugin iSecurityGuardPlugin) throws ClassNotFoundException {
        if (f76 == null) {
            synchronized (FCComponent.class) {
                if (f76 == null && iSecurityGuardPlugin != null) {
                    f78 = new FCComponent(iSecurityGuardPlugin);
                    f76 = SecurityGuardMiddleTierPlugin.getProxyInstance(cls, new C0017());
                }
            }
        }
        return f76;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: г  reason: contains not printable characters */
    public FCAction.FCMainAction m52(C0026.EnumC0027 enumC0027) {
        return enumC0027 == C0026.EnumC0027.SUCCESS ? FCAction.FCMainAction.SUCCESS : enumC0027 == C0026.EnumC0027.FAIL ? FCAction.FCMainAction.FAIL : enumC0027 == C0026.EnumC0027.CANCEL ? FCAction.FCMainAction.CANCEL : enumC0027 == C0026.EnumC0027.RETRY ? FCAction.FCMainAction.RETRY : enumC0027 == C0026.EnumC0027.TIMEOUT ? FCAction.FCMainAction.TIMEOUT : FCAction.FCMainAction.FAIL;
    }

    /* renamed from: д  reason: contains not printable characters */
    private Object m53(int i, String str, int i2, Object obj) {
        try {
            return f77.getRouter().doCommand(13204, new Object[]{Integer.valueOf(i), str, Integer.valueOf(i2), obj});
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* renamed from: е  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m54() {
        Object obj;
        Object obj2;
        Object obj3 = null;
        try {
            obj = m53(0, "atsk14", 0, 1);
            try {
                obj2 = m53(0, "lbxvi", 0, 1);
            } catch (Exception e) {
                e = e;
                obj2 = null;
            }
        } catch (Exception e2) {
            e = e2;
            obj = null;
            obj2 = null;
        }
        try {
            obj3 = m53(0, "fcbxst", 0, 1);
        } catch (Exception e3) {
            e = e3;
            e.printStackTrace();
            if (obj instanceof Integer) {
            }
            if (obj2 instanceof Integer) {
            }
            if (obj3 instanceof Integer) {
            }
        }
        if (obj instanceof Integer) {
            f81 = ((Integer) obj).intValue();
        }
        if (obj2 instanceof Integer) {
            f93 = ((Integer) obj2).intValue();
        }
        if (obj3 instanceof Integer) {
            return;
        }
        f82 = ((Integer) obj3).intValue();
    }

    /* renamed from: ё  reason: contains not printable characters */
    private void m55(int i, HashMap hashMap) {
        if (f80 == null) {
            synchronized (FCComponent.class) {
                if (f80 == null) {
                    HandlerThread handlerThread = new HandlerThread("FC");
                    handlerThread.start();
                    f80 = new Handler(handlerThread.getLooper());
                }
            }
        }
        if (f80 != null) {
            f80.post(new RunnableC0020(hashMap, i));
        }
    }

    public String getFCPluginVersion() {
        try {
            return f77.getSGPluginInfo().getVersion();
        } catch (Exception e) {
            String str = "getPluginVersion : " + e.getMessage();
            return "";
        }
    }

    public int init(ISecurityGuardPlugin iSecurityGuardPlugin, Object... objArr) {
        f77 = iSecurityGuardPlugin;
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean needFCProcessOrNot(int i, HashMap hashMap, IFCComponent.ResponseHeaderType responseHeaderType) throws SecException {
        int i2;
        StrategyCenter strategyCenter;
        if (i == 419 && C0032.m101(responseHeaderType.ordinal(), hashMap)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Strategycenter=");
            sb.append(f79 == null ? "0" : "1");
            C0032.m110(InterfaceC0038.f235, 0, 7L, "", "FccomponentNeedfcprocessornot", sb.toString(), "", C0036.m113(responseHeaderType.ordinal(), hashMap, null, C0036.f214, C0036.f216), 7, false);
        }
        if (i == 419) {
            i2 = InterfaceC0038.f239;
        } else if (i != 200) {
            if (i == 420) {
                i2 = InterfaceC0038.f249;
            }
            strategyCenter = f79;
            if (strategyCenter == null) {
                boolean needFCProcessOrNot = strategyCenter.needFCProcessOrNot(i, hashMap);
                m55(i, hashMap);
                return needFCProcessOrNot;
            }
            throw new SecException("StrategyCenter not init!", 2302);
        } else {
            i2 = InterfaceC0038.f240;
        }
        C0039.m119(i2);
        strategyCenter = f79;
        if (strategyCenter == null) {
        }
    }

    public boolean needFCProcessOrNotV2(int i, String str) throws SecException {
        StrategyCenter strategyCenter = f79;
        if (strategyCenter == null || i == 0) {
            throw new SecException("StrategyCenter not init!", 2302);
        }
        return strategyCenter.needFCProcessOrNotV2(i, str);
    }

    public void processFCContent(int i, HashMap hashMap, IFCActionCallback iFCActionCallback, IFCComponent.ResponseHeaderType responseHeaderType) throws SecException {
        if (f79 == null) {
            if (i == 419) {
                C0032.m110(InterfaceC0038.f236, 0, 0L, "", "FcomponentProcessfccontent", "Strategycenter=0", "", C0036.m113(responseHeaderType.ordinal(), hashMap, null, C0036.f214, C0036.f216), 7, false);
            }
            C0039.m119(InterfaceC0038.f236);
            throw new SecException("StrategyCenter not init!", 2302);
        } else if (iFCActionCallback != null) {
            f79.processFCContent(i, hashMap, new C0018(iFCActionCallback), responseHeaderType.ordinal());
            C0039.m119(InterfaceC0038.f241);
        } else {
            if (i == 419) {
                C0032.m110(InterfaceC0038.f236, 0, 0L, "", "FcomponentProcessfccontent", "Actioncallback=0", "", C0036.m113(responseHeaderType.ordinal(), hashMap, null, C0036.f214, C0036.f216), 7, false);
            }
            C0039.m119(InterfaceC0038.f236);
            throw new SecException("processFCContent no cb!", 2301);
        }
    }

    public void processFCContentV2(String str, IFCActionCallback iFCActionCallback) throws SecException {
        if (f79 == null) {
            throw new SecException("StrategyCenter not init!", 2302);
        }
        if (iFCActionCallback == null) {
            throw new SecException("processFCContent no cb!", 2301);
        }
        f79.processFCContentV2(str, new C0019(iFCActionCallback));
    }

    public void setUp(Context context, HashMap hashMap) throws SecException {
        m54();
        if (context == null || hashMap == null) {
            C0032.m110(InterfaceC0038.f234, 2301, 0L, "", "FccomponentSetup", "", "", "", 3, false);
            C0039.m119(InterfaceC0038.f234);
            throw new SecException("setUp param error!", 2301);
        }
        synchronized (FCComponent.class) {
            if (f79 == null) {
                StrategyCenter strategyCenter = new StrategyCenter(context, hashMap);
                f79 = strategyCenter;
                strategyCenter.setPlugin(f77);
            }
        }
        C0039.m119(InterfaceC0038.f250);
    }
}
