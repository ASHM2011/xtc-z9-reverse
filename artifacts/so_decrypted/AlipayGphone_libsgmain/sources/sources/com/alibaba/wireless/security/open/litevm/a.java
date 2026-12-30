package com.alibaba.wireless.security.open.litevm;

import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.litevm.LiteVMParamType;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class a {
    private static ISecurityGuardPlugin a;
    private static Object b;
    private static a c;

    private a(ISecurityGuardPlugin iSecurityGuardPlugin) throws ClassNotFoundException {
        a = iSecurityGuardPlugin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LiteVMInstance a(String str, String str2, byte[] bArr, Object[] objArr) throws SecException {
        return new LiteVMInstance(b.a(a, str, str2, bArr, objArr), str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object a(LiteVMInstance liteVMInstance, int i, LiteVMParameterWrapper[] liteVMParameterWrapperArr, int i2) throws SecException {
        if (liteVMInstance == null || !b(liteVMInstance)) {
            throw new SecException("LVM instance not valid", 2101);
        }
        LiteVMParameterWrapper[] liteVMParameterWrapperArr2 = null;
        if (liteVMParameterWrapperArr != null) {
            liteVMParameterWrapperArr2 = (LiteVMParameterWrapper[]) liteVMParameterWrapperArr.clone();
            int length = liteVMParameterWrapperArr2.length;
            for (int i3 = 0; i3 < length; i3++) {
                LiteVMParameterWrapper liteVMParameterWrapper = liteVMParameterWrapperArr2[i3];
                if (liteVMParameterWrapper != null && liteVMParameterWrapper.getType() == LiteVMParamType.PARAM_TYPE.PARAM_TYPE_STRING.getValue() && liteVMParameterWrapper.getValue() != null) {
                    try {
                        byte[] bytes = ((String) liteVMParameterWrapper.getValue()).getBytes("UTF-8");
                        byte[] bArr = new byte[bytes.length + 1];
                        for (int i4 = 0; i4 < bytes.length; i4++) {
                            bArr[i4] = bytes[i4];
                        }
                        bArr[bytes.length] = 0;
                        liteVMParameterWrapperArr2[i3] = new LiteVMParameterWrapper(LiteVMParamType.PARAM_TYPE.PARAM_TYPE_STRING, bArr);
                    } catch (Exception unused) {
                        throw new SecException("LVM string param convert error", 2101);
                    }
                }
            }
        }
        return ((b) liteVMInstance.getImpl()).a(i, liteVMParameterWrapperArr2, i2, 12504);
    }

    public static Object a(Class cls, ISecurityGuardPlugin iSecurityGuardPlugin) throws ClassNotFoundException {
        Class.forName("com.alibaba.wireless.security.open.litevm.LiteVMInstance");
        if (b == null) {
            synchronized (a.class) {
                if (b == null && iSecurityGuardPlugin != null) {
                    c = new a(iSecurityGuardPlugin);
                    b = com.alibaba.wireless.security.mainplugin.b.a(cls, new InvocationHandler() { // from class: com.alibaba.wireless.security.open.litevm.a.1
                        private boolean a(Object obj, Object obj2) {
                            if (obj2 == null || obj2.getClass() != obj.getClass()) {
                                return false;
                            }
                            try {
                                return equals(Proxy.getInvocationHandler(obj2));
                            } catch (Exception unused) {
                                return false;
                            }
                        }

                        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                        @Override // java.lang.reflect.InvocationHandler
                        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                            char c2;
                            String name = method.getName();
                            switch (name.hashCode()) {
                                case -1776922004:
                                    if (name.equals("toString")) {
                                        c2 = 7;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case -1566653364:
                                    if (name.equals("callLiteVMByteMethod")) {
                                        c2 = 5;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case -1376216685:
                                    if (name.equals("reloadLiteVMInstance")) {
                                        c2 = 1;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case -1295482945:
                                    if (name.equals("equals")) {
                                        c2 = '\b';
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case -611610698:
                                    if (name.equals("createLiteVMInstance")) {
                                        c2 = 0;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case -514295244:
                                    if (name.equals("destroyLiteVMInstance")) {
                                        c2 = 2;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case 66098133:
                                    if (name.equals("callLiteVMStringMethod")) {
                                        c2 = 4;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case 147696667:
                                    if (name.equals("hashCode")) {
                                        c2 = '\t';
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case 1109138392:
                                    if (name.equals("callLiteVMVoidMethod")) {
                                        c2 = 6;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case 1565934272:
                                    if (name.equals("callLiteVMLongMethod")) {
                                        c2 = 3;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                default:
                                    c2 = 65535;
                                    break;
                            }
                            switch (c2) {
                                case 0:
                                    return a.c.a((String) objArr[0], (String) objArr[1], (byte[]) objArr[2], (Object[]) objArr[3]);
                                case 1:
                                    a.c.a((LiteVMInstance) objArr[0], (byte[]) objArr[1]);
                                    return null;
                                case 2:
                                    a.c.a((LiteVMInstance) objArr[0]);
                                    return null;
                                case 3:
                                    return a.c.a((LiteVMInstance) objArr[0], ((Integer) objArr[1]).intValue(), (LiteVMParameterWrapper[]) objArr[2], 1);
                                case 4:
                                    return a.c.a((LiteVMInstance) objArr[0], ((Integer) objArr[1]).intValue(), (LiteVMParameterWrapper[]) objArr[2], 2);
                                case 5:
                                    return a.c.a((LiteVMInstance) objArr[0], ((Integer) objArr[1]).intValue(), (LiteVMParameterWrapper[]) objArr[2], 3);
                                case 6:
                                    a.c.a((LiteVMInstance) objArr[0], ((Integer) objArr[1]).intValue(), (LiteVMParameterWrapper[]) objArr[2], 0);
                                    return null;
                                case 7:
                                    return obj.getClass().getName() + "&ID=" + hashCode();
                                case '\b':
                                    return Boolean.valueOf(a(obj, objArr[0]));
                                case '\t':
                                    return Integer.valueOf(hashCode());
                                default:
                                    return null;
                            }
                        }
                    });
                }
            }
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(LiteVMInstance liteVMInstance) throws SecException {
        if (liteVMInstance == null || !b(liteVMInstance)) {
            throw new SecException("LVM instance not valid", 2101);
        }
        ((b) liteVMInstance.getImpl()).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(LiteVMInstance liteVMInstance, byte[] bArr) throws SecException {
        if (liteVMInstance == null || !b(liteVMInstance)) {
            throw new SecException("lvm instance not valid", 2101);
        }
        ((b) liteVMInstance.getImpl()).a(bArr);
    }

    private boolean b(LiteVMInstance liteVMInstance) {
        Object impl;
        if (liteVMInstance == null || (impl = liteVMInstance.getImpl()) == null || !(impl instanceof b)) {
            return false;
        }
        return ((b) impl).a();
    }
}
