package com.alibaba.wireless.security.securitybody.open;

import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent;
import java.net.URLEncoder;
import java.util.HashMap;
/* renamed from: com.alibaba.wireless.security.securitybody.open.б  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0078 implements ISecurityBodyComponent {

    /* renamed from: а  reason: contains not printable characters */
    private ISecurityGuardPlugin f465;

    public C0078(ISecurityGuardPlugin iSecurityGuardPlugin) {
        init(iSecurityGuardPlugin, new Object[0]);
    }

    /* renamed from: а  reason: contains not printable characters */
    private String m234(HashMap<String, String> hashMap) {
        String m235;
        StringBuilder sb = new StringBuilder();
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                String m2352 = m235(str);
                if (m2352 != null && m2352.length() > 0 && (m235 = m235(hashMap.get(m2352))) != null) {
                    if (sb.length() != 0) {
                        sb.append("&");
                    }
                    sb.append(m2352);
                    sb.append("=");
                    sb.append(m235);
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: б  reason: contains not printable characters */
    private String m235(String str) {
        if (str != null) {
            try {
                return URLEncoder.encode(str, "UTF-8");
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public boolean enterRiskScene(int i, HashMap<String, Object> hashMap) throws SecException {
        return ((Boolean) this.f465.getRouter().doCommand(20110, new Object[]{Integer.valueOf(i), hashMap})).booleanValue();
    }

    public String getSecurityBodyDataEx(String str, String str2, String str3, HashMap<String, String> hashMap, int i, int i2) throws SecException {
        m234(hashMap);
        return (String) this.f465.getRouter().doCommand(20102, new Object[]{str, str2, Integer.valueOf(i), str3, m234(hashMap), Integer.valueOf(i2)});
    }

    public String getSecurityBodyDataEx(String str, HashMap<String, String> hashMap, int i, int i2) throws SecException {
        return getSecurityBodyDataEx(null, null, str, hashMap, i, i2);
    }

    public int init(ISecurityGuardPlugin iSecurityGuardPlugin, Object... objArr) {
        this.f465 = iSecurityGuardPlugin;
        return 0;
    }

    public boolean leaveRiskScene(int i) throws SecException {
        return ((Boolean) this.f465.getRouter().doCommand(20111, new Object[]{Integer.valueOf(i)})).booleanValue();
    }
}
