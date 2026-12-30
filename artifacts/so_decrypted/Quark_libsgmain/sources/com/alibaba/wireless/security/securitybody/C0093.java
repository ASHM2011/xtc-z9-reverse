package com.alibaba.wireless.security.securitybody;

import com.alibaba.wireless.security.open.maldetection.IMalDetect;
import com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent;
import com.alibaba.wireless.security.open.simulatordetect.ISimulatorDetectComponent;
import com.alibaba.wireless.security.open.umid.IUMIDComponent;
import com.alibaba.wireless.security.open.umid.UMIDComponent;
import com.alibaba.wireless.security.securitybody.open.C0076;
import com.alibaba.wireless.security.securitybody.open.C0078;
import com.alibaba.wireless.security.securitybody.open.C0079;
import com.alibaba.wireless.security.securitybody.open.C0084;
import com.alibaba.wireless.security.securitybody.open.MalDetect;
import com.taobao.wireless.security.sdk.rootdetect.IRootDetectComponent;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.concurrent.ConcurrentHashMap;
import а.б.а.а.а.ё.C0139;
import а.б.а.а.а.ё.C0140;
import а.б.а.а.а.ё.C0141;
/* renamed from: com.alibaba.wireless.security.securitybody.е  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0093 {
    /* renamed from: а  reason: contains not printable characters */
    public static Object m283(Class cls, InvocationHandler invocationHandler) {
        return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, invocationHandler);
    }

    /* renamed from: б  reason: contains not printable characters */
    public void m284(ConcurrentHashMap<Class, Object> concurrentHashMap, SecurityGuardSecurityBodyPlugin securityGuardSecurityBodyPlugin) {
        concurrentHashMap.put(IUMIDComponent.class, new UMIDComponent(securityGuardSecurityBodyPlugin));
        concurrentHashMap.put(ISimulatorDetectComponent.class, new C0084(securityGuardSecurityBodyPlugin));
        concurrentHashMap.put(IMalDetect.class, new MalDetect(securityGuardSecurityBodyPlugin));
        concurrentHashMap.put(ISecurityBodyComponent.class, new C0078(securityGuardSecurityBodyPlugin));
        concurrentHashMap.put(com.taobao.wireless.security.sdk.securitybody.ISecurityBodyComponent.class, new C0140(securityGuardSecurityBodyPlugin));
        concurrentHashMap.put(IRootDetectComponent.class, new C0139(securityGuardSecurityBodyPlugin));
        concurrentHashMap.put(com.taobao.wireless.security.sdk.simulatordetect.ISimulatorDetectComponent.class, new C0141(securityGuardSecurityBodyPlugin));
        try {
            Class<?> cls = Class.forName("com.alibaba.wireless.security.open.securitybodysdk.ISecurityBodyPageTrack");
            if (cls != null) {
                concurrentHashMap.put(cls, C0079.m237(cls, securityGuardSecurityBodyPlugin));
            }
            Class<?> cls2 = Class.forName("com.alibaba.wireless.security.open.lbsrisk.ILBSRiskComponent");
            if (cls2 != null) {
                concurrentHashMap.put(cls2, C0076.m229(cls2, securityGuardSecurityBodyPlugin));
            }
        } catch (Exception unused) {
        }
    }
}
