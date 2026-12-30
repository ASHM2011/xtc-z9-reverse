package com.alibaba.wireless.security.open.securesignature;

import com.alibaba.wireless.security.mainplugin.SecurityGuardMainPlugin;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent;
import java.util.HashMap;
import java.util.Map;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class a implements ISecureSignatureComponent {
    private ISecurityGuardPlugin a = null;

    public a(SecurityGuardMainPlugin securityGuardMainPlugin) {
        init(securityGuardMainPlugin, new Object[0]);
    }

    public String getSafeCookie(String str, String str2, String str3) throws SecException {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("INPUT", str);
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.appKey = str2;
            securityGuardParamContext.paramMap = hashMap;
            securityGuardParamContext.requestType = 3;
            String signRequest = ((ISecureSignatureComponent) this.a.getInterface(ISecureSignatureComponent.class)).signRequest(securityGuardParamContext, str3);
            String staticSafeEncrypt = ((IStaticDataEncryptComponent) this.a.getInterface(IStaticDataEncryptComponent.class)).staticSafeEncrypt(16, str2, signRequest + str, str3);
            return "AE001" + staticSafeEncrypt;
        } catch (SecException e) {
            int i = 699;
            if (e.getErrorCode() <= 600 || e.getErrorCode() >= 699) {
                switch (e.getErrorCode()) {
                    case 302:
                        i = 607;
                        break;
                    case 303:
                        i = 608;
                        break;
                    case 304:
                        i = 304;
                        break;
                    case 305:
                        i = 305;
                        break;
                    case 306:
                        i = 306;
                        break;
                    case 307:
                        i = 307;
                        break;
                    case 308:
                        i = 308;
                        break;
                }
                throw new SecException(i);
            }
            throw e;
        }
    }

    public int init(ISecurityGuardPlugin iSecurityGuardPlugin, Object... objArr) {
        this.a = iSecurityGuardPlugin;
        return 0;
    }

    public String signRequest(SecurityGuardParamContext securityGuardParamContext, String str) throws SecException {
        if (securityGuardParamContext == null || securityGuardParamContext.paramMap == null) {
            throw new SecException("", 601);
        }
        String str2 = securityGuardParamContext.appKey;
        Map map = securityGuardParamContext.paramMap;
        int i = securityGuardParamContext.requestType;
        if (map == null || map.isEmpty()) {
            throw new SecException("", 601);
        }
        if (i == 0) {
            if (((String) map.get("SEEDKEY")) == null) {
                throw new SecException(606);
            }
        } else if (i == 5 || i == 7 || i == 8) {
            String str3 = (String) map.get("ATLAS");
            if (map.size() == 2 && (str3 == null || str3.length() <= 0)) {
                throw new SecException(601);
            }
        }
        String str4 = (String) this.a.getRouter().doCommand(10401, new Object[]{map, str2, Integer.valueOf(i), str, true});
        return ((i == 0 || i == 2) && str4 != null) ? str4.toUpperCase() : str4;
    }
}
