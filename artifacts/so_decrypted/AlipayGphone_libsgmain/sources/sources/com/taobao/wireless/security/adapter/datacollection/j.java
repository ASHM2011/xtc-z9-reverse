package com.taobao.wireless.security.adapter.datacollection;

import android.content.Context;
import android.net.Proxy;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiEnterpriseConfig;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.util.Base64;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class j {
    private static Context a;
    private static WifiManager b;

    public static String a() {
        try {
            WifiInfo h = h();
            if (h != null) {
                return h.getSSID();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void a(Context context) {
        if (context != null && a == null) {
            a = context;
        }
        if (context == null || b != null) {
            return;
        }
        try {
            b = (WifiManager) context.getSystemService("wifi");
        } catch (Throwable unused) {
        }
    }

    public static boolean a(String str) {
        return (str == null || str.equalsIgnoreCase("02:00:00:00:00:00") || str.equalsIgnoreCase("00:00:00:00:00:00")) ? false : true;
    }

    public static String b() {
        try {
            WifiInfo h = h();
            if (h != null) {
                return h.getBSSID();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:35)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:25)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:202)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:45)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    public static java.lang.String b(java.lang.String r5) {
        /*
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "/sys/class/net/"
            r1.append(r2)
            r1.append(r5)
            java.lang.String r5 = "/address"
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L55
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L55
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L55
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L55
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L46
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L46
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L46
            r3 = 256(0x100, float:3.59E-43)
            r5.<init>(r2, r3)     // Catch: java.lang.Throwable -> L46
            java.lang.String r2 = r5.readLine()     // Catch: java.lang.Throwable -> L57
            if (r5 == 0) goto L39
            r5.close()     // Catch: java.io.IOException -> L39
        L39:
            if (r1 == 0) goto L62
            r1.close()     // Catch: java.io.IOException -> L62
            goto L62
        L3f:
            r0 = move-exception
            r4 = r0
            r0 = r5
            r5 = r4
            goto L4a
        L44:
            r5 = move-exception
            goto L4a
        L46:
            r5 = r0
            goto L57
        L48:
            r5 = move-exception
            r1 = r0
        L4a:
            if (r0 == 0) goto L4f
            r0.close()     // Catch: java.io.IOException -> L4f
        L4f:
            if (r1 == 0) goto L54
            r1.close()     // Catch: java.io.IOException -> L54
        L54:
            throw r5
        L55:
            r5 = r0
            r1 = r5
        L57:
            if (r5 == 0) goto L5c
            r5.close()     // Catch: java.io.IOException -> L5c
        L5c:
            if (r1 == 0) goto L61
            r1.close()     // Catch: java.io.IOException -> L61
        L61:
            r2 = r0
        L62:
            boolean r5 = a(r2)
            if (r5 != 0) goto L69
            return r0
        L69:
            r0 = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.wireless.security.adapter.datacollection.j.b(java.lang.String):java.lang.String");
    }

    public static String c() {
        try {
            WifiInfo h = h();
            if (h != null) {
                return String.valueOf(h.getRssi());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String c(String str) {
        String str2;
        NetworkInterface byName;
        byte[] hardwareAddress;
        if (str == null) {
            return null;
        }
        try {
            byName = NetworkInterface.getByName(str);
        } catch (Throwable unused) {
            str2 = null;
        }
        if (byName == null || (hardwareAddress = byName.getHardwareAddress()) == null || hardwareAddress.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int length = hardwareAddress.length;
        for (int i = 0; i < length; i++) {
            sb.append(String.format("%02x:", Byte.valueOf(hardwareAddress[i])));
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        str2 = sb.toString();
        if (a(str2)) {
            return str2;
        }
        return null;
    }

    public static boolean d() {
        try {
            if (Build.VERSION.SDK_INT > 14) {
                String property = System.getProperty("http.proxyHost");
                return property != null && property.length() > 0;
            }
            String host = Proxy.getHost(a);
            return host != null && host.length() > 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String e() {
        Field field;
        String str;
        StringBuilder sb = new StringBuilder();
        List<WifiConfiguration> configuredNetworks = b.getConfiguredNetworks();
        if (configuredNetworks != null) {
            Method method = null;
            try {
                field = WifiConfiguration.class.getDeclaredField("enterpriseConfig");
                try {
                    method = WifiEnterpriseConfig.class.getMethod("getIdentity", new Class[0]);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                field = null;
            }
            Collections.sort(configuredNetworks, new Comparator<WifiConfiguration>() { // from class: com.taobao.wireless.security.adapter.datacollection.j.1
                @Override // java.util.Comparator
                /* renamed from: a */
                public int compare(WifiConfiguration wifiConfiguration, WifiConfiguration wifiConfiguration2) {
                    return wifiConfiguration.networkId - wifiConfiguration2.networkId;
                }
            });
            int i = 0;
            for (WifiConfiguration wifiConfiguration : configuredNetworks) {
                sb.append(Base64.encodeToString(wifiConfiguration.SSID.getBytes(), 2));
                sb.append("|");
                sb.append(wifiConfiguration.networkId);
                if (field != null && method != null) {
                    try {
                        WifiEnterpriseConfig wifiEnterpriseConfig = (WifiEnterpriseConfig) field.get(wifiConfiguration);
                        if (wifiEnterpriseConfig != null && (str = (String) method.invoke(wifiEnterpriseConfig, new Object[0])) != null && !str.equals("")) {
                            sb.append("|");
                            sb.append(Base64.encodeToString(str.getBytes(), 2));
                        }
                    } catch (Throwable unused3) {
                    }
                }
                sb.append("&");
                int i2 = i + 1;
                if (i >= 20) {
                    break;
                }
                i = i2;
            }
            sb.append(configuredNetworks.size());
            return sb.toString();
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String f() {
        String str;
        WifiInfo h;
        try {
            h = h();
        } catch (Throwable unused) {
        }
        if (h != null) {
            str = h.getMacAddress();
            if (a(str)) {
                return null;
            }
            return str;
        }
        str = null;
        if (a(str)) {
        }
    }

    public static String g() {
        String str;
        String[] strArr;
        try {
            for (String str2 : new String[]{"wlan0", "eth1", "eth0"}) {
                String c = c(str2);
                if (c != null) {
                    return c;
                }
                String b2 = b(str2);
                if (b2 != null) {
                    return b2;
                }
            }
            str = f();
            if (str != null) {
                return str;
            }
        } catch (Throwable unused) {
            str = null;
        }
        return str == null ? "" : str.toLowerCase();
    }

    private static WifiInfo h() {
        WifiManager wifiManager = b;
        if (wifiManager != null) {
            return wifiManager.getConnectionInfo();
        }
        return null;
    }
}
