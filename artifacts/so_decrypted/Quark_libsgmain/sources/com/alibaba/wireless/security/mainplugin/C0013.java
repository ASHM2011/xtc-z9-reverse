package com.alibaba.wireless.security.mainplugin;

import com.alibaba.wireless.security.middletierplugin.open.fc.C0032;
import com.alibaba.wireless.security.open.atlasencrypt.IAtlasEncryptComponent;
import com.alibaba.wireless.security.open.compat.ICompatComponent;
import com.alibaba.wireless.security.open.datacollection.IDataCollectionComponent;
import com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptComponent;
import com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptFastComponent;
import com.alibaba.wireless.security.open.dynamicdatastore.IDynamicDataStoreComponent;
import com.alibaba.wireless.security.open.opensdk.IOpenSDKComponent;
import com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent;
import com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent;
import com.alibaba.wireless.security.open.staticdatastore.IStaticDataStoreComponent;
import com.alibaba.wireless.security.open.statickeyencrypt.IStaticKeyEncryptComponent;
import com.taobao.wireless.security.sdk.safetoken.ISafeTokenComponent;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.concurrent.ConcurrentHashMap;
import а.а.а.а.а.а.C0117;
import а.а.а.а.а.в.C0120;
import а.а.а.а.а.г.C0121;
import а.а.а.а.а.д.C0122;
import а.а.а.а.а.д.C0123;
import а.а.а.а.а.е.C0124;
import а.а.а.а.а.ж.C0125;
import а.а.а.а.а.з.C0126;
import а.а.а.а.а.и.C0127;
import а.а.а.а.а.й.C0128;
import а.а.а.а.а.к.C0129;
import а.а.а.а.а.ё.C0130;
import а.б.а.а.а.а.C0131;
import а.б.а.а.а.б.C0132;
import а.б.а.а.а.в.C0133;
import а.б.а.а.а.г.C0134;
import а.б.а.а.а.д.C0135;
import а.б.а.а.а.е.C0136;
import а.б.а.а.а.ж.C0137;
import а.б.а.а.а.з.C0138;
/* renamed from: com.alibaba.wireless.security.mainplugin.е  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0013 {
    /* renamed from: а  reason: contains not printable characters */
    public static Object m39(Class cls, InvocationHandler invocationHandler) {
        return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, invocationHandler);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: б  reason: contains not printable characters */
    public void m40(ConcurrentHashMap<Class, Object> concurrentHashMap, String str, SecurityGuardMainPlugin securityGuardMainPlugin) {
        char c;
        Class<ISafeTokenComponent> cls;
        Object c0117;
        switch (str.hashCode()) {
            case -2107806319:
                if (str.equals("com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -1726912853:
                if (str.equals("com.alibaba.wireless.security.open.dynamicdatastore.IDynamicDataStoreComponent")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1508190505:
                if (str.equals("com.alibaba.wireless.security.open.compat.ICompatComponent")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case -1062752269:
                if (str.equals("com.taobao.wireless.security.sdk.safetoken.ISafeTokenComponent")) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case -759346967:
                if (str.equals("com.taobao.wireless.security.sdk.atlasencrypt.IAtlasEncryptComponent")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case -680196717:
                if (str.equals("com.taobao.wireless.security.sdk.securesignature.ISecureSignatureComponent")) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case -319873839:
                if (str.equals("com.alibaba.wireless.security.open.safetoken.ISafeTokenComponent")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case -308669071:
                if (str.equals("com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -202074525:
                if (str.equals("com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptComponent")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 541243213:
                if (str.equals("com.taobao.wireless.security.sdk.datacollection.IDataCollectionComponent")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 656374963:
                if (str.equals("com.taobao.wireless.security.sdk.staticdataencrypt.IStaticDataEncryptComponent")) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 1093102771:
                if (str.equals("com.taobao.wireless.security.sdk.staticdatastore.IStaticDataStoreComponent")) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 1282550417:
                if (str.equals("com.alibaba.wireless.security.open.opensdk.IOpenSDKComponent")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 1441811571:
                if (str.equals("com.alibaba.wireless.security.open.statickeyencrypt.IStaticKeyEncryptComponent")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 1464630417:
                if (str.equals("com.alibaba.wireless.security.open.staticdatastore.IStaticDataStoreComponent")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1713857127:
                if (str.equals("com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptFastComponent")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1852512071:
                if (str.equals("com.alibaba.wireless.security.open.atlasencrypt.IAtlasEncryptComponent")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1886348549:
                if (str.equals("com.taobao.wireless.security.sdk.dynamicdataencrypt.IDynamicDataEncryptComponent")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case 2012272205:
                if (str.equals("com.taobao.wireless.security.sdk.dynamicdatastore.IDynamicDataStoreComponent")) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 2038834859:
                if (str.equals("com.alibaba.wireless.security.open.datacollection.IDataCollectionComponent")) {
                    c = 1;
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
                cls = IAtlasEncryptComponent.class;
                c0117 = new C0117(securityGuardMainPlugin);
                break;
            case 1:
                cls = IDataCollectionComponent.class;
                c0117 = new C0121(securityGuardMainPlugin);
                break;
            case 2:
                cls = IDynamicDataEncryptComponent.class;
                c0117 = new C0122(securityGuardMainPlugin);
                break;
            case 3:
                cls = IDynamicDataEncryptFastComponent.class;
                c0117 = new C0123(securityGuardMainPlugin);
                break;
            case C0032.f186 /* 4 */:
                cls = IDynamicDataStoreComponent.class;
                c0117 = new C0124(securityGuardMainPlugin);
                break;
            case 5:
                cls = IOpenSDKComponent.class;
                c0117 = new C0130(securityGuardMainPlugin);
                break;
            case 6:
                cls = ISecureSignatureComponent.class;
                c0117 = new C0126(securityGuardMainPlugin);
                break;
            case C0032.f187 /* 7 */:
                cls = IStaticDataEncryptComponent.class;
                c0117 = new C0127(securityGuardMainPlugin);
                break;
            case '\b':
                cls = IStaticDataStoreComponent.class;
                c0117 = new C0128(securityGuardMainPlugin);
                break;
            case '\t':
                cls = IStaticKeyEncryptComponent.class;
                c0117 = new C0129(securityGuardMainPlugin);
                break;
            case '\n':
                cls = com.alibaba.wireless.security.open.safetoken.ISafeTokenComponent.class;
                c0117 = new C0125(securityGuardMainPlugin);
                break;
            case 11:
                cls = ICompatComponent.class;
                c0117 = new C0120(securityGuardMainPlugin);
                break;
            case '\f':
                cls = com.taobao.wireless.security.sdk.atlasencrypt.IAtlasEncryptComponent.class;
                c0117 = new C0131(securityGuardMainPlugin);
                break;
            case '\r':
                cls = com.taobao.wireless.security.sdk.datacollection.IDataCollectionComponent.class;
                c0117 = new C0132(securityGuardMainPlugin);
                break;
            case 14:
                cls = com.taobao.wireless.security.sdk.dynamicdataencrypt.IDynamicDataEncryptComponent.class;
                c0117 = new C0133(securityGuardMainPlugin);
                break;
            case 15:
                cls = com.taobao.wireless.security.sdk.dynamicdatastore.IDynamicDataStoreComponent.class;
                c0117 = new C0134(securityGuardMainPlugin);
                break;
            case C0127.f708 /* 16 */:
                cls = com.taobao.wireless.security.sdk.securesignature.ISecureSignatureComponent.class;
                c0117 = new C0136(securityGuardMainPlugin);
                break;
            case C0127.f709 /* 17 */:
                cls = com.taobao.wireless.security.sdk.staticdataencrypt.IStaticDataEncryptComponent.class;
                c0117 = new C0137(securityGuardMainPlugin);
                break;
            case C0127.f710 /* 18 */:
                cls = com.taobao.wireless.security.sdk.staticdatastore.IStaticDataStoreComponent.class;
                c0117 = new C0138(securityGuardMainPlugin);
                break;
            case C0127.f711 /* 19 */:
                cls = ISafeTokenComponent.class;
                c0117 = new C0135(securityGuardMainPlugin);
                break;
            default:
                return;
        }
        concurrentHashMap.put(cls, c0117);
    }

    /* renamed from: в  reason: contains not printable characters */
    public void m41(ConcurrentHashMap<Class, Object> concurrentHashMap, SecurityGuardMainPlugin securityGuardMainPlugin) {
        concurrentHashMap.put(IDataCollectionComponent.class, new C0121(securityGuardMainPlugin));
    }
}
