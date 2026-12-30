package com.alibaba.wireless.security.mainplugin;

import com.alibaba.wireless.security.open.atlasencrypt.IAtlasEncryptComponent;
import com.alibaba.wireless.security.open.datacollection.IDataCollectionComponent;
import com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptComponent;
import com.alibaba.wireless.security.open.dynamicdatastore.IDynamicDataStoreComponent;
import com.alibaba.wireless.security.open.opensdk.IOpenSDKComponent;
import com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent;
import com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent;
import com.alibaba.wireless.security.open.staticdatastore.IStaticDataStoreComponent;
import com.alibaba.wireless.security.open.statickeyencrypt.IStaticKeyEncryptComponent;
import com.alibaba.wireless.security.open.umid.IUMIDComponent;
import com.alibaba.wireless.security.open.umid.UMIDComponent;
import com.taobao.wireless.security.sdk.safetoken.ISafeTokenComponent;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.HashMap;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class b {
    public static Object a(Class cls, InvocationHandler invocationHandler) {
        return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, invocationHandler);
    }

    public void a(HashMap<Class, Object> hashMap, SecurityGuardMainPlugin securityGuardMainPlugin) {
        hashMap.put(IUMIDComponent.class, new UMIDComponent(securityGuardMainPlugin));
        hashMap.put(IDataCollectionComponent.class, new com.alibaba.wireless.security.open.datacollection.a(securityGuardMainPlugin));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void a(HashMap<Class, Object> hashMap, String str, SecurityGuardMainPlugin securityGuardMainPlugin) {
        char c;
        Object a;
        Class<ISafeTokenComponent> cls;
        Object aVar;
        switch (str.hashCode()) {
            case -2107806319:
                if (str.equals("com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -1726912853:
                if (str.equals("com.alibaba.wireless.security.open.dynamicdatastore.IDynamicDataStoreComponent")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1360373035:
                if (str.equals("com.alibaba.wireless.security.open.umid.IUMIDComponent")) {
                    c = '\t';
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
                    c = 5;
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
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1441811571:
                if (str.equals("com.alibaba.wireless.security.open.statickeyencrypt.IStaticKeyEncryptComponent")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1464630417:
                if (str.equals("com.alibaba.wireless.security.open.staticdatastore.IStaticDataStoreComponent")) {
                    c = 7;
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
            case 1868651473:
                if (str.equals("com.alibaba.wireless.security.open.litevm.ILiteVMComponent")) {
                    c = 11;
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
                aVar = new com.alibaba.wireless.security.open.atlasencrypt.a(securityGuardMainPlugin);
                break;
            case 1:
                cls = IDataCollectionComponent.class;
                aVar = new com.alibaba.wireless.security.open.datacollection.a(securityGuardMainPlugin);
                break;
            case 2:
                cls = IDynamicDataEncryptComponent.class;
                aVar = new com.alibaba.wireless.security.open.dynamicdataencrypt.a(securityGuardMainPlugin);
                break;
            case 3:
                cls = IDynamicDataStoreComponent.class;
                aVar = new com.alibaba.wireless.security.open.dynamicdatastore.a(securityGuardMainPlugin);
                break;
            case 4:
                cls = IOpenSDKComponent.class;
                aVar = new com.alibaba.wireless.security.open.opensdk.a(securityGuardMainPlugin);
                break;
            case 5:
                cls = ISecureSignatureComponent.class;
                aVar = new com.alibaba.wireless.security.open.securesignature.a(securityGuardMainPlugin);
                break;
            case 6:
                cls = IStaticDataEncryptComponent.class;
                aVar = new com.alibaba.wireless.security.open.staticdataencrypt.a(securityGuardMainPlugin);
                break;
            case 7:
                cls = IStaticDataStoreComponent.class;
                aVar = new com.alibaba.wireless.security.open.staticdatastore.a(securityGuardMainPlugin);
                break;
            case '\b':
                cls = IStaticKeyEncryptComponent.class;
                aVar = new com.alibaba.wireless.security.open.statickeyencrypt.a(securityGuardMainPlugin);
                break;
            case '\t':
                cls = IUMIDComponent.class;
                aVar = new UMIDComponent(securityGuardMainPlugin);
                break;
            case '\n':
                cls = com.alibaba.wireless.security.open.safetoken.ISafeTokenComponent.class;
                aVar = new com.alibaba.wireless.security.open.safetoken.a(securityGuardMainPlugin);
                break;
            case 11:
                try {
                    Class<?> cls2 = Class.forName("com.alibaba.wireless.security.open.litevm.ILiteVMComponent");
                    if (cls2 == null || (a = com.alibaba.wireless.security.open.litevm.a.a(cls2, securityGuardMainPlugin)) == null) {
                        return;
                    }
                    hashMap.put(cls2, a);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case '\f':
                cls = com.taobao.wireless.security.sdk.atlasencrypt.IAtlasEncryptComponent.class;
                aVar = new com.taobao.wireless.security.sdk.atlasencrypt.a(securityGuardMainPlugin);
                break;
            case '\r':
                cls = com.taobao.wireless.security.sdk.datacollection.IDataCollectionComponent.class;
                aVar = new com.taobao.wireless.security.sdk.datacollection.a(securityGuardMainPlugin);
                break;
            case 14:
                cls = com.taobao.wireless.security.sdk.dynamicdataencrypt.IDynamicDataEncryptComponent.class;
                aVar = new com.taobao.wireless.security.sdk.dynamicdataencrypt.a(securityGuardMainPlugin);
                break;
            case 15:
                cls = com.taobao.wireless.security.sdk.dynamicdatastore.IDynamicDataStoreComponent.class;
                aVar = new com.taobao.wireless.security.sdk.dynamicdatastore.a(securityGuardMainPlugin);
                break;
            case 16:
                cls = com.taobao.wireless.security.sdk.securesignature.ISecureSignatureComponent.class;
                aVar = new com.taobao.wireless.security.sdk.securesignature.a(securityGuardMainPlugin);
                break;
            case 17:
                cls = com.taobao.wireless.security.sdk.staticdataencrypt.IStaticDataEncryptComponent.class;
                aVar = new com.taobao.wireless.security.sdk.staticdataencrypt.a(securityGuardMainPlugin);
                break;
            case 18:
                cls = com.taobao.wireless.security.sdk.staticdatastore.IStaticDataStoreComponent.class;
                aVar = new com.taobao.wireless.security.sdk.staticdatastore.a(securityGuardMainPlugin);
                break;
            case 19:
                cls = ISafeTokenComponent.class;
                aVar = new com.taobao.wireless.security.sdk.safetoken.a(securityGuardMainPlugin);
                break;
            default:
                return;
        }
        hashMap.put(cls, aVar);
    }
}
