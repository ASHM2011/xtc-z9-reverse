package com.taobao.wireless.security.adapter.common;

import android.content.Context;
import android.net.TrafficStats;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.wireless.security.framework.utils.UserTrackMethodJniBridge;
import com.taobao.wireless.security.adapter.datareport.C0113;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;
/* renamed from: com.taobao.wireless.security.adapter.common.в  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0102 {

    /* renamed from: а  reason: contains not printable characters */
    private static final boolean f574 = false;

    /* renamed from: б  reason: contains not printable characters */
    private static final String f575 = "HttpClientUtils";

    /* renamed from: в  reason: contains not printable characters */
    public static final int f576 = 22000;

    /* renamed from: г  reason: contains not printable characters */
    public static final int f577 = 0;

    /* renamed from: д  reason: contains not printable characters */
    private static final int f578 = 100168;

    /* renamed from: е  reason: contains not printable characters */
    private static Context f579;

    /* renamed from: com.taobao.wireless.security.adapter.common.в$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public static class C0103 {

        /* renamed from: а  reason: contains not printable characters */
        public static final int f580 = -1;

        /* renamed from: б  reason: contains not printable characters */
        public static final int f581 = 200;

        /* renamed from: в  reason: contains not printable characters */
        public static final int f582 = 400;

        /* renamed from: г  reason: contains not printable characters */
        public static final int f583 = 1000;

        /* renamed from: д  reason: contains not printable characters */
        public static final int f584 = 1002;

        /* renamed from: е  reason: contains not printable characters */
        public static final int f585 = 1003;

        /* renamed from: ё  reason: contains not printable characters */
        public static final int f586 = 1004;
    }

    /* renamed from: а  reason: contains not printable characters */
    private static void m317(URLConnection uRLConnection) {
        if (uRLConnection != null) {
            try {
                if (uRLConnection instanceof HttpsURLConnection) {
                    ((HttpsURLConnection) uRLConnection).disconnect();
                } else if (uRLConnection instanceof HttpURLConnection) {
                    ((HttpURLConnection) uRLConnection).disconnect();
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x01df, code lost:
        if (com.taobao.wireless.security.adapter.common.C0102.f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0229, code lost:
        if (com.taobao.wireless.security.adapter.common.C0102.f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0271, code lost:
        if (com.taobao.wireless.security.adapter.common.C0102.f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0174, code lost:
        if (com.taobao.wireless.security.adapter.common.C0102.f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0176, code lost:
        android.net.TrafficStats.clearThreadStatsTag();
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d5 A[Catch: all -> 0x0275, TRY_LEAVE, TryCatch #13 {all -> 0x0275, blocks: (B:67:0x0166, B:69:0x016a, B:71:0x0176, B:105:0x01d1, B:107:0x01d5, B:120:0x021b, B:122:0x021f, B:133:0x0263, B:135:0x0267), top: B:171:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x021f A[Catch: all -> 0x0275, TRY_LEAVE, TryCatch #13 {all -> 0x0275, blocks: (B:67:0x0166, B:69:0x016a, B:71:0x0176, B:105:0x01d1, B:107:0x01d5, B:120:0x021b, B:122:0x021f, B:133:0x0263, B:135:0x0267), top: B:171:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0267 A[Catch: all -> 0x0275, TRY_LEAVE, TryCatch #13 {all -> 0x0275, blocks: (B:67:0x0166, B:69:0x016a, B:71:0x0176, B:105:0x01d1, B:107:0x01d5, B:120:0x021b, B:122:0x021f, B:133:0x0263, B:135:0x0267), top: B:171:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0236 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: б  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0101 m318(String str, Map<String, String> map) {
        int i;
        C0101 c0101;
        BufferedReader bufferedReader;
        int i2;
        int i3;
        int i4;
        int m324;
        if (TextUtils.isEmpty(str)) {
            return new C0101(null, 400);
        }
        URLConnection m322 = m322(str, 22000, 22000, "GET");
        if (m322 == null) {
            return new C0101(null, 1002);
        }
        new C0101(null, -1);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            try {
                if (map != null) {
                    try {
                        for (String str2 : map.keySet()) {
                            m322.setRequestProperty(str2, map.get(str2));
                        }
                    } catch (UnknownHostException e) {
                        e = e;
                        bufferedReader = null;
                        i4 = 0;
                        i2 = 0;
                        c0101 = new C0101(null, 1003, e);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused) {
                            }
                        }
                        m317(m322);
                        long currentTimeMillis2 = System.currentTimeMillis();
                        if (C0113.m359()) {
                            C0113.C0116 c0116 = new C0113.C0116();
                            c0116.m371(str);
                            c0116.m372(0);
                            c0116.m367(i4);
                            c0116.m368(i2);
                            c0116.m369(currentTimeMillis2 - currentTimeMillis);
                            c0116.m370(currentTimeMillis);
                            C0113.m358(c0116);
                        }
                        if (Build.VERSION.SDK_INT >= 14) {
                        }
                        return c0101;
                    } catch (SSLHandshakeException e2) {
                        e = e2;
                        bufferedReader = null;
                        i3 = 0;
                        i2 = 0;
                        c0101 = new C0101(null, 1004, e);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        m317(m322);
                        long currentTimeMillis3 = System.currentTimeMillis();
                        if (C0113.m359()) {
                            C0113.C0116 c01162 = new C0113.C0116();
                            c01162.m371(str);
                            c01162.m372(0);
                            c01162.m367(i3);
                            c01162.m368(i2);
                            c01162.m369(currentTimeMillis3 - currentTimeMillis);
                            c01162.m370(currentTimeMillis);
                            C0113.m358(c01162);
                        }
                        if (Build.VERSION.SDK_INT >= 14) {
                        }
                        return c0101;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = null;
                        i = 0;
                        i2 = 0;
                        try {
                            c0101 = new C0101(null, 1002, th);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable unused3) {
                                }
                            }
                            m317(m322);
                            long currentTimeMillis4 = System.currentTimeMillis();
                            if (C0113.m359()) {
                                C0113.C0116 c01163 = new C0113.C0116();
                                c01163.m371(str);
                                c01163.m372(0);
                                c01163.m367(i);
                                c01163.m368(i2);
                                c01163.m369(currentTimeMillis4 - currentTimeMillis);
                                c01163.m370(currentTimeMillis);
                                C0113.m358(c01163);
                            }
                            if (Build.VERSION.SDK_INT >= 14) {
                            }
                            return c0101;
                        } catch (Throwable th2) {
                            th = th2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable unused4) {
                                }
                            }
                            m317(m322);
                            long currentTimeMillis5 = System.currentTimeMillis();
                            if (C0113.m359()) {
                                C0113.C0116 c01164 = new C0113.C0116();
                                c01164.m371(str);
                                c01164.m372(0);
                                c01164.m367(i);
                                c01164.m368(i2);
                                c01164.m369(currentTimeMillis5 - currentTimeMillis);
                                c01164.m370(currentTimeMillis);
                                C0113.m358(c01164);
                            }
                            try {
                                if (Build.VERSION.SDK_INT >= 14 && f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                                    TrafficStats.clearThreadStatsTag();
                                }
                            } catch (Throwable unused5) {
                            }
                            throw th;
                        }
                    }
                }
                try {
                    if (Build.VERSION.SDK_INT >= 14 && f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                        TrafficStats.setThreadStatsTag(61453);
                    }
                } catch (Throwable unused6) {
                }
                m322.setDoInput(true);
                m322.connect();
                m324 = m324(m322);
                try {
                } catch (UnknownHostException e3) {
                    e = e3;
                    bufferedReader = null;
                } catch (SSLHandshakeException e4) {
                    e = e4;
                    bufferedReader = null;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = null;
                }
            } catch (Throwable unused7) {
            }
            if (m324 != 200) {
                C0101 c01012 = new C0101(null, m324);
                m317(m322);
                long currentTimeMillis6 = System.currentTimeMillis();
                if (C0113.m359()) {
                    C0113.C0116 c01165 = new C0113.C0116();
                    c01165.m371(str);
                    c01165.m372(0);
                    c01165.m367(m324);
                    c01165.m368(0);
                    c01165.m369(currentTimeMillis6 - currentTimeMillis);
                    c01165.m370(currentTimeMillis);
                    C0113.m358(c01165);
                }
                try {
                    if (Build.VERSION.SDK_INT >= 14 && f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                        TrafficStats.clearThreadStatsTag();
                    }
                } catch (Throwable unused8) {
                }
                return c01012;
            }
            InputStream inputStream = m322.getInputStream();
            if (inputStream == null) {
                C0101 c01013 = new C0101(null, 1000);
                m317(m322);
                long currentTimeMillis7 = System.currentTimeMillis();
                if (C0113.m359()) {
                    C0113.C0116 c01166 = new C0113.C0116();
                    c01166.m371(str);
                    c01166.m372(0);
                    c01166.m367(m324);
                    c01166.m368(0);
                    c01166.m369(currentTimeMillis7 - currentTimeMillis);
                    c01166.m370(currentTimeMillis);
                    C0113.m358(c01166);
                }
                try {
                    if (Build.VERSION.SDK_INT >= 14 && f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                        TrafficStats.clearThreadStatsTag();
                    }
                } catch (Throwable unused9) {
                }
                return c01013;
            }
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    sb.append(readLine);
                }
                i2 = sb.length();
                try {
                    c0101 = new C0101(sb.toString(), 200);
                    try {
                        bufferedReader.close();
                    } catch (Throwable unused10) {
                    }
                    m317(m322);
                    long currentTimeMillis8 = System.currentTimeMillis();
                    if (C0113.m359()) {
                        C0113.C0116 c01167 = new C0113.C0116();
                        c01167.m371(str);
                        c01167.m372(0);
                        c01167.m367(m324);
                        c01167.m368(i2);
                        c01167.m369(currentTimeMillis8 - currentTimeMillis);
                        c01167.m370(currentTimeMillis);
                        C0113.m358(c01167);
                    }
                    if (Build.VERSION.SDK_INT >= 14) {
                    }
                } catch (UnknownHostException e5) {
                    e = e5;
                    UnknownHostException unknownHostException = e;
                    i4 = m324;
                    e = unknownHostException;
                    c0101 = new C0101(null, 1003, e);
                    if (bufferedReader != null) {
                    }
                    m317(m322);
                    long currentTimeMillis22 = System.currentTimeMillis();
                    if (C0113.m359()) {
                    }
                    if (Build.VERSION.SDK_INT >= 14) {
                    }
                    return c0101;
                } catch (SSLHandshakeException e6) {
                    e = e6;
                    SSLHandshakeException sSLHandshakeException = e;
                    i3 = m324;
                    e = sSLHandshakeException;
                    c0101 = new C0101(null, 1004, e);
                    if (bufferedReader != null) {
                    }
                    m317(m322);
                    long currentTimeMillis32 = System.currentTimeMillis();
                    if (C0113.m359()) {
                    }
                    if (Build.VERSION.SDK_INT >= 14) {
                    }
                    return c0101;
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th5 = th;
                    i = m324;
                    th = th5;
                    c0101 = new C0101(null, 1002, th);
                    if (bufferedReader != null) {
                    }
                    m317(m322);
                    long currentTimeMillis42 = System.currentTimeMillis();
                    if (C0113.m359()) {
                    }
                    if (Build.VERSION.SDK_INT >= 14) {
                    }
                    return c0101;
                }
            } catch (UnknownHostException e7) {
                e = e7;
                i2 = 0;
                UnknownHostException unknownHostException2 = e;
                i4 = m324;
                e = unknownHostException2;
                c0101 = new C0101(null, 1003, e);
                if (bufferedReader != null) {
                }
                m317(m322);
                long currentTimeMillis222 = System.currentTimeMillis();
                if (C0113.m359()) {
                }
                if (Build.VERSION.SDK_INT >= 14) {
                }
                return c0101;
            } catch (SSLHandshakeException e8) {
                e = e8;
                i2 = 0;
                SSLHandshakeException sSLHandshakeException2 = e;
                i3 = m324;
                e = sSLHandshakeException2;
                c0101 = new C0101(null, 1004, e);
                if (bufferedReader != null) {
                }
                m317(m322);
                long currentTimeMillis322 = System.currentTimeMillis();
                if (C0113.m359()) {
                }
                if (Build.VERSION.SDK_INT >= 14) {
                }
                return c0101;
            } catch (Throwable th6) {
                th = th6;
                i2 = 0;
                Throwable th52 = th;
                i = m324;
                th = th52;
                c0101 = new C0101(null, 1002, th);
                if (bufferedReader != null) {
                }
                m317(m322);
                long currentTimeMillis422 = System.currentTimeMillis();
                if (C0113.m359()) {
                }
                if (Build.VERSION.SDK_INT >= 14) {
                }
                return c0101;
            }
            return c0101;
        } catch (Throwable th7) {
            th = th7;
            i = 1002;
        }
    }

    /* renamed from: в  reason: contains not printable characters */
    public static C0101 m319(String str, Map<String, String> map, byte[] bArr) {
        return m320(str, map, bArr, null, 22000, 22000);
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x021c, code lost:
        if (com.taobao.wireless.security.adapter.common.C0102.f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x026a, code lost:
        if (com.taobao.wireless.security.adapter.common.C0102.f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02b9, code lost:
        if (com.taobao.wireless.security.adapter.common.C0102.f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01a3, code lost:
        if (com.taobao.wireless.security.adapter.common.C0102.f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a5, code lost:
        android.net.TrafficStats.clearThreadStatsTag();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x02c6: IF  (r13 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:176:0x02cd, block:B:172:0x02c6 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x02e8: INVOKE  (r5v2 ?? I:com.taobao.wireless.security.adapter.datareport.а$в), (r14 I:int) type: VIRTUAL call: com.taobao.wireless.security.adapter.datareport.а.в.з(int):void, block:B:178:0x02da */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0212 A[Catch: all -> 0x02bd, TRY_LEAVE, TryCatch #18 {all -> 0x02bd, blocks: (B:85:0x0195, B:87:0x0199, B:89:0x01a5, B:127:0x020e, B:129:0x0212, B:144:0x025c, B:146:0x0260, B:161:0x02ab, B:163:0x02af), top: B:213:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0260 A[Catch: all -> 0x02bd, TRY_LEAVE, TryCatch #18 {all -> 0x02bd, blocks: (B:85:0x0195, B:87:0x0199, B:89:0x01a5, B:127:0x020e, B:129:0x0212, B:144:0x025c, B:146:0x0260, B:161:0x02ab, B:163:0x02af), top: B:213:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02af A[Catch: all -> 0x02bd, TRY_LEAVE, TryCatch #18 {all -> 0x02bd, blocks: (B:85:0x0195, B:87:0x0199, B:89:0x01a5, B:127:0x020e, B:129:0x0212, B:144:0x025c, B:146:0x0260, B:161:0x02ab, B:163:0x02af), top: B:213:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x01e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0228 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x022f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0277 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x027e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x01da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: г  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0101 m320(String str, Map<String, String> map, byte[] bArr, String str2, int i, int i2) {
        BufferedReader bufferedReader;
        int m368;
        C0101 c0101;
        OutputStream outputStream;
        BufferedReader bufferedReader2;
        int i3;
        int i4;
        StringBuilder sb;
        if (TextUtils.isEmpty(str) || bArr == 0) {
            return new C0101(null, 400);
        }
        URLConnection m322 = m322(str, i, i2, "POST");
        if (m322 == null) {
            return new C0101(null, 1002);
        }
        new C0101(null, -1);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            try {
                if (map != null) {
                    try {
                        for (String str3 : map.keySet()) {
                            m322.setRequestProperty(str3, map.get(str3));
                        }
                    } catch (UnknownHostException e) {
                        e = e;
                        outputStream = null;
                        bufferedReader2 = null;
                        i3 = 0;
                        i4 = 0;
                        c0101 = new C0101(null, 1003, e);
                        if (outputStream != null) {
                        }
                        if (bufferedReader2 != null) {
                        }
                        m317(m322);
                        long currentTimeMillis2 = System.currentTimeMillis();
                        if (C0113.m359()) {
                        }
                        if (Build.VERSION.SDK_INT >= 14) {
                        }
                        return c0101;
                    } catch (SSLHandshakeException e2) {
                        e = e2;
                        outputStream = null;
                        bufferedReader2 = null;
                        i3 = 0;
                        i4 = 0;
                        c0101 = new C0101(null, 1004, e);
                        if (outputStream != null) {
                        }
                        if (bufferedReader2 != null) {
                        }
                        m317(m322);
                        long currentTimeMillis3 = System.currentTimeMillis();
                        if (C0113.m359()) {
                        }
                        if (Build.VERSION.SDK_INT >= 14) {
                        }
                        return c0101;
                    } catch (Throwable th) {
                        th = th;
                        outputStream = null;
                        bufferedReader2 = null;
                        i3 = 0;
                        i4 = 0;
                        c0101 = new C0101(null, 1002, th);
                        if (outputStream != null) {
                        }
                        if (bufferedReader2 != null) {
                        }
                        m317(m322);
                        long currentTimeMillis4 = System.currentTimeMillis();
                        if (C0113.m359()) {
                        }
                        if (Build.VERSION.SDK_INT >= 14) {
                        }
                        return c0101;
                    }
                }
                try {
                    if (Build.VERSION.SDK_INT >= 14 && f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                        TrafficStats.setThreadStatsTag(61453);
                    }
                } catch (Throwable unused) {
                }
                m322.setDoInput(true);
                if (str2 != 0 && str2.length() > 0) {
                    m322.setRequestProperty("Content-Type", str2);
                }
                m322.connect();
                outputStream = m322.getOutputStream();
            } catch (Throwable unused2) {
            }
            try {
                outputStream.write(bArr);
                outputStream.flush();
                i3 = m324(m322);
                try {
                } catch (UnknownHostException e3) {
                    e = e3;
                    bufferedReader2 = null;
                } catch (SSLHandshakeException e4) {
                    e = e4;
                    bufferedReader2 = null;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader2 = null;
                }
            } catch (UnknownHostException e5) {
                e = e5;
                bufferedReader2 = null;
                i3 = 0;
                i4 = 0;
                c0101 = new C0101(null, 1003, e);
                if (outputStream != null) {
                }
                if (bufferedReader2 != null) {
                }
                m317(m322);
                long currentTimeMillis22 = System.currentTimeMillis();
                if (C0113.m359()) {
                }
                if (Build.VERSION.SDK_INT >= 14) {
                }
                return c0101;
            } catch (SSLHandshakeException e6) {
                e = e6;
                bufferedReader2 = null;
                i3 = 0;
                i4 = 0;
                c0101 = new C0101(null, 1004, e);
                if (outputStream != null) {
                }
                if (bufferedReader2 != null) {
                }
                m317(m322);
                long currentTimeMillis32 = System.currentTimeMillis();
                if (C0113.m359()) {
                }
                if (Build.VERSION.SDK_INT >= 14) {
                }
                return c0101;
            } catch (Throwable th3) {
                th = th3;
                bufferedReader2 = null;
                i3 = 0;
                i4 = 0;
                c0101 = new C0101(null, 1002, th);
                if (outputStream != null) {
                }
                if (bufferedReader2 != null) {
                }
                m317(m322);
                long currentTimeMillis42 = System.currentTimeMillis();
                if (C0113.m359()) {
                }
                if (Build.VERSION.SDK_INT >= 14) {
                }
                return c0101;
            }
            if (i3 != 200) {
                C0101 c01012 = new C0101(null, i3);
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable unused3) {
                    }
                }
                m317(m322);
                long currentTimeMillis5 = System.currentTimeMillis();
                if (C0113.m359()) {
                    C0113.C0116 c0116 = new C0113.C0116();
                    c0116.m371(str);
                    c0116.m372(0);
                    c0116.m367(i3);
                    c0116.m368(0);
                    c0116.m369(currentTimeMillis5 - currentTimeMillis);
                    c0116.m370(currentTimeMillis);
                    C0113.m358(c0116);
                }
                try {
                    if (Build.VERSION.SDK_INT >= 14 && f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                        TrafficStats.clearThreadStatsTag();
                    }
                } catch (Throwable unused4) {
                }
                return c01012;
            }
            InputStream inputStream = m322.getInputStream();
            if (inputStream == null) {
                C0101 c01013 = new C0101(null, 1000);
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable unused5) {
                    }
                }
                m317(m322);
                long currentTimeMillis6 = System.currentTimeMillis();
                if (C0113.m359()) {
                    C0113.C0116 c01162 = new C0113.C0116();
                    c01162.m371(str);
                    c01162.m372(0);
                    c01162.m367(i3);
                    c01162.m368(0);
                    c01162.m369(currentTimeMillis6 - currentTimeMillis);
                    c01162.m370(currentTimeMillis);
                    C0113.m358(c01162);
                }
                try {
                    if (Build.VERSION.SDK_INT >= 14 && f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                        TrafficStats.clearThreadStatsTag();
                    }
                } catch (Throwable unused6) {
                }
                return c01013;
            }
            bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            try {
                sb = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader2.readLine();
                    if (readLine == null) {
                        break;
                    }
                    sb.append(readLine);
                }
                i4 = sb.length();
            } catch (UnknownHostException e7) {
                e = e7;
                i4 = 0;
                c0101 = new C0101(null, 1003, e);
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable unused7) {
                    }
                }
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Throwable unused8) {
                    }
                }
                m317(m322);
                long currentTimeMillis222 = System.currentTimeMillis();
                if (C0113.m359()) {
                    C0113.C0116 c01163 = new C0113.C0116();
                    c01163.m371(str);
                    c01163.m372(0);
                    c01163.m367(i3);
                    c01163.m368(i4);
                    c01163.m369(currentTimeMillis222 - currentTimeMillis);
                    c01163.m370(currentTimeMillis);
                    C0113.m358(c01163);
                }
                if (Build.VERSION.SDK_INT >= 14) {
                }
                return c0101;
            } catch (SSLHandshakeException e8) {
                e = e8;
                i4 = 0;
                c0101 = new C0101(null, 1004, e);
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable unused9) {
                    }
                }
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Throwable unused10) {
                    }
                }
                m317(m322);
                long currentTimeMillis322 = System.currentTimeMillis();
                if (C0113.m359()) {
                    C0113.C0116 c01164 = new C0113.C0116();
                    c01164.m371(str);
                    c01164.m372(0);
                    c01164.m367(i3);
                    c01164.m368(i4);
                    c01164.m369(currentTimeMillis322 - currentTimeMillis);
                    c01164.m370(currentTimeMillis);
                    C0113.m358(c01164);
                }
                if (Build.VERSION.SDK_INT >= 14) {
                }
                return c0101;
            } catch (Throwable th4) {
                th = th4;
                i4 = 0;
                c0101 = new C0101(null, 1002, th);
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable unused11) {
                    }
                }
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Throwable unused12) {
                    }
                }
                m317(m322);
                long currentTimeMillis422 = System.currentTimeMillis();
                if (C0113.m359()) {
                    C0113.C0116 c01165 = new C0113.C0116();
                    c01165.m371(str);
                    c01165.m372(0);
                    c01165.m367(i3);
                    c01165.m368(i4);
                    c01165.m369(currentTimeMillis422 - currentTimeMillis);
                    c01165.m370(currentTimeMillis);
                    C0113.m358(c01165);
                }
                if (Build.VERSION.SDK_INT >= 14) {
                }
                return c0101;
            }
            try {
                c0101 = new C0101(sb.toString(), 200);
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable unused13) {
                    }
                }
                try {
                    bufferedReader2.close();
                } catch (Throwable unused14) {
                }
                m317(m322);
                long currentTimeMillis7 = System.currentTimeMillis();
                if (C0113.m359()) {
                    C0113.C0116 c01166 = new C0113.C0116();
                    c01166.m371(str);
                    c01166.m372(0);
                    c01166.m367(i3);
                    c01166.m368(i4);
                    c01166.m369(currentTimeMillis7 - currentTimeMillis);
                    c01166.m370(currentTimeMillis);
                    C0113.m358(c01166);
                }
                if (Build.VERSION.SDK_INT >= 14) {
                }
            } catch (UnknownHostException e9) {
                e = e9;
                c0101 = new C0101(null, 1003, e);
                if (outputStream != null) {
                }
                if (bufferedReader2 != null) {
                }
                m317(m322);
                long currentTimeMillis2222 = System.currentTimeMillis();
                if (C0113.m359()) {
                }
                if (Build.VERSION.SDK_INT >= 14) {
                }
                return c0101;
            } catch (SSLHandshakeException e10) {
                e = e10;
                c0101 = new C0101(null, 1004, e);
                if (outputStream != null) {
                }
                if (bufferedReader2 != null) {
                }
                m317(m322);
                long currentTimeMillis3222 = System.currentTimeMillis();
                if (C0113.m359()) {
                }
                if (Build.VERSION.SDK_INT >= 14) {
                }
                return c0101;
            } catch (Throwable th5) {
                th = th5;
                c0101 = new C0101(null, 1002, th);
                if (outputStream != null) {
                }
                if (bufferedReader2 != null) {
                }
                m317(m322);
                long currentTimeMillis4222 = System.currentTimeMillis();
                if (C0113.m359()) {
                }
                if (Build.VERSION.SDK_INT >= 14) {
                }
                return c0101;
            }
            return c0101;
        } catch (Throwable th6) {
            if (str2 != 0) {
                try {
                    str2.close();
                } catch (Throwable unused15) {
                }
            }
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Throwable unused16) {
                }
            }
            m317(m322);
            long currentTimeMillis8 = System.currentTimeMillis();
            if (C0113.m359()) {
                C0113.C0116 c01167 = new C0113.C0116();
                c01167.m371(str);
                c01167.m372(0);
                c01167.m367(bArr);
                c01167.m368(m368);
                c01167.m369(currentTimeMillis8 - currentTimeMillis);
                c01167.m370(currentTimeMillis);
                C0113.m358(c01167);
            }
            try {
                if (Build.VERSION.SDK_INT >= 14 && f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (Throwable unused17) {
            }
            throw th6;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x0243, code lost:
        if (com.taobao.wireless.security.adapter.common.C0102.f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02e0, code lost:
        if (com.taobao.wireless.security.adapter.common.C0102.f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x037f, code lost:
        if (com.taobao.wireless.security.adapter.common.C0102.f579.getPackageName().equalsIgnoreCase(r31) != false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0381, code lost:
        android.net.TrafficStats.clearThreadStatsTag();
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0239 A[Catch: all -> 0x0384, TRY_LEAVE, TryCatch #23 {all -> 0x0384, blocks: (B:129:0x0233, B:131:0x0239, B:184:0x0381, B:155:0x02ce, B:157:0x02d4, B:180:0x036d, B:182:0x0373), top: B:241:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02d4 A[Catch: all -> 0x0384, TRY_LEAVE, TryCatch #23 {all -> 0x0384, blocks: (B:129:0x0233, B:131:0x0239, B:184:0x0381, B:155:0x02ce, B:157:0x02d4, B:180:0x036d, B:182:0x0373), top: B:241:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0373 A[Catch: all -> 0x0384, TryCatch #23 {all -> 0x0384, blocks: (B:129:0x0233, B:131:0x0239, B:184:0x0381, B:155:0x02ce, B:157:0x02d4, B:180:0x036d, B:182:0x0373), top: B:241:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03d4 A[Catch: all -> 0x03e3, TryCatch #2 {all -> 0x03e3, blocks: (B:204:0x03d0, B:206:0x03d4, B:208:0x03e0), top: B:221:0x03d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0333 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x039c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x029b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0294 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x033a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x01fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0201 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: д  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m321(String str, String str2) {
        long j;
        int i;
        FileOutputStream fileOutputStream;
        String str3;
        int i2;
        InputStream inputStream;
        FileOutputStream fileOutputStream2;
        int i3;
        int i4;
        long j2;
        String str4;
        int i5;
        int i6;
        int i7;
        long j3;
        int i8;
        int i9;
        FileOutputStream fileOutputStream3;
        InputStream inputStream2 = null;
        if (f579 == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return null;
        }
        URLConnection m322 = m322(str, 22000, 22000, "GET");
        if (m322 == null) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        int i10 = 0;
        try {
            try {
                try {
                    m322.setDoInput(true);
                    try {
                        m322.connect();
                        int m324 = m324(m322);
                        if (m324 != 200) {
                            m317(m322);
                            long currentTimeMillis2 = System.currentTimeMillis();
                            if (C0113.m359()) {
                                C0113.C0116 c0116 = new C0113.C0116();
                                c0116.m371(str);
                                c0116.m372(0);
                                c0116.m367(m324);
                                c0116.m368(0);
                                c0116.m369(currentTimeMillis2 - currentTimeMillis);
                                c0116.m370(currentTimeMillis);
                                C0113.m358(c0116);
                            }
                            try {
                                if (Build.VERSION.SDK_INT >= 14 && f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                                    TrafficStats.clearThreadStatsTag();
                                }
                            } catch (Throwable unused) {
                            }
                            return null;
                        }
                        try {
                            File file = new File(str2);
                            if (file.exists()) {
                                file.delete();
                            }
                            file.createNewFile();
                            try {
                                if (Build.VERSION.SDK_INT >= 14 && f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                                    TrafficStats.setThreadStatsTag(61453);
                                }
                            } catch (Throwable unused2) {
                            }
                            InputStream inputStream3 = m322.getInputStream();
                            if (inputStream3 == null) {
                                if (inputStream3 != null) {
                                    try {
                                        inputStream3.close();
                                    } catch (Exception unused3) {
                                    }
                                }
                                m317(m322);
                                long currentTimeMillis3 = System.currentTimeMillis();
                                if (C0113.m359()) {
                                    C0113.C0116 c01162 = new C0113.C0116();
                                    c01162.m371(str);
                                    c01162.m372(0);
                                    c01162.m367(m324);
                                    c01162.m368(0);
                                    c01162.m369(currentTimeMillis3 - currentTimeMillis);
                                    c01162.m370(currentTimeMillis);
                                    C0113.m358(c01162);
                                }
                                try {
                                    if (Build.VERSION.SDK_INT >= 14 && f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                                        TrafficStats.clearThreadStatsTag();
                                    }
                                } catch (Throwable unused4) {
                                }
                                return null;
                            }
                            try {
                                fileOutputStream3 = new FileOutputStream(file);
                            } catch (UnknownHostException e) {
                                e = e;
                                i10 = m324;
                                str3 = "com.alibaba.android.rimet";
                                fileOutputStream = null;
                                i = 0;
                                i2 = 0;
                                inputStream2 = inputStream3;
                                try {
                                    i8 = i;
                                    String str5 = str3;
                                    i9 = i10;
                                    try {
                                        UserTrackMethodJniBridge.addUtRecord("100168", 3, 0, "", 0L, e.getMessage(), str, "", "", "");
                                        if (inputStream2 != null) {
                                        }
                                        if (fileOutputStream != null) {
                                        }
                                        m317(m322);
                                        long currentTimeMillis4 = System.currentTimeMillis();
                                        if (C0113.m359()) {
                                        }
                                        if (Build.VERSION.SDK_INT >= 14) {
                                        }
                                        return null;
                                    } catch (Throwable th) {
                                        th = th;
                                        i = i8;
                                        str4 = str5;
                                        i10 = i9;
                                        j2 = currentTimeMillis;
                                        i5 = 14;
                                        i4 = i10;
                                        fileOutputStream2 = fileOutputStream;
                                        inputStream = inputStream2;
                                        if (inputStream != null) {
                                        }
                                        if (fileOutputStream2 != null) {
                                        }
                                        m317(m322);
                                        long currentTimeMillis5 = System.currentTimeMillis();
                                        if (C0113.m359()) {
                                        }
                                        try {
                                            if (Build.VERSION.SDK_INT >= i5) {
                                            }
                                        } catch (Throwable unused5) {
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    str4 = str3;
                                    j2 = currentTimeMillis;
                                }
                            } catch (SSLHandshakeException e2) {
                                e = e2;
                                i10 = m324;
                                j = currentTimeMillis;
                                fileOutputStream = null;
                                i = 0;
                                inputStream2 = inputStream3;
                                try {
                                    i6 = i;
                                    i7 = i10;
                                    j3 = j;
                                    i2 = 0;
                                    try {
                                        UserTrackMethodJniBridge.addUtRecord("100168", 4, 0, "", 0L, e.getMessage(), str, "", "", "");
                                        if (inputStream2 != null) {
                                        }
                                        if (fileOutputStream != null) {
                                        }
                                        m317(m322);
                                        long currentTimeMillis6 = System.currentTimeMillis();
                                        if (C0113.m359()) {
                                        }
                                        if (Build.VERSION.SDK_INT >= 14) {
                                        }
                                        return null;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        i = i6;
                                        i4 = i7;
                                        str4 = "com.alibaba.android.rimet";
                                        j2 = j3;
                                        i5 = 14;
                                        fileOutputStream2 = fileOutputStream;
                                        inputStream = inputStream2;
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Exception unused6) {
                                            }
                                        }
                                        if (fileOutputStream2 != null) {
                                            try {
                                                fileOutputStream2.close();
                                            } catch (Exception unused7) {
                                            }
                                        }
                                        m317(m322);
                                        long currentTimeMillis52 = System.currentTimeMillis();
                                        if (C0113.m359()) {
                                            C0113.C0116 c01163 = new C0113.C0116();
                                            c01163.m371(str);
                                            c01163.m372(i2);
                                            c01163.m367(i4);
                                            c01163.m368(i);
                                            c01163.m369(currentTimeMillis52 - j2);
                                            c01163.m370(j2);
                                            C0113.m358(c01163);
                                        }
                                        if (Build.VERSION.SDK_INT >= i5 && f579.getPackageName().equalsIgnoreCase(str4)) {
                                            TrafficStats.clearThreadStatsTag();
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    i2 = 0;
                                    str4 = "com.alibaba.android.rimet";
                                    i4 = i10;
                                    j2 = j;
                                    fileOutputStream2 = fileOutputStream;
                                    i5 = 14;
                                    inputStream = inputStream2;
                                    if (inputStream != null) {
                                    }
                                    if (fileOutputStream2 != null) {
                                    }
                                    m317(m322);
                                    long currentTimeMillis522 = System.currentTimeMillis();
                                    if (C0113.m359()) {
                                    }
                                    if (Build.VERSION.SDK_INT >= i5) {
                                        TrafficStats.clearThreadStatsTag();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                i3 = m324;
                                inputStream = inputStream3;
                                fileOutputStream2 = null;
                            }
                            try {
                                byte[] bArr = new byte[1024];
                                i = 0;
                                while (true) {
                                    try {
                                        int read = inputStream3.read(bArr);
                                        if (read == -1) {
                                            break;
                                        }
                                        fileOutputStream3.write(bArr, 0, read);
                                        i += read;
                                    } catch (UnknownHostException e3) {
                                        e = e3;
                                        i10 = m324;
                                        inputStream2 = inputStream3;
                                    } catch (SSLHandshakeException e4) {
                                        e = e4;
                                        i10 = m324;
                                        inputStream2 = inputStream3;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        i3 = m324;
                                        inputStream = inputStream3;
                                        fileOutputStream2 = fileOutputStream3;
                                    }
                                }
                                inputStream3.close();
                                try {
                                    fileOutputStream3.close();
                                } catch (UnknownHostException e5) {
                                    e = e5;
                                    i10 = m324;
                                    fileOutputStream = fileOutputStream3;
                                    str3 = "com.alibaba.android.rimet";
                                    i2 = 0;
                                    i8 = i;
                                    String str52 = str3;
                                    i9 = i10;
                                    UserTrackMethodJniBridge.addUtRecord("100168", 3, 0, "", 0L, e.getMessage(), str, "", "", "");
                                    if (inputStream2 != null) {
                                    }
                                    if (fileOutputStream != null) {
                                    }
                                    m317(m322);
                                    long currentTimeMillis42 = System.currentTimeMillis();
                                    if (C0113.m359()) {
                                    }
                                    if (Build.VERSION.SDK_INT >= 14) {
                                    }
                                    return null;
                                } catch (SSLHandshakeException e6) {
                                    e = e6;
                                    i10 = m324;
                                    fileOutputStream = fileOutputStream3;
                                    j = currentTimeMillis;
                                    i6 = i;
                                    i7 = i10;
                                    j3 = j;
                                    i2 = 0;
                                    UserTrackMethodJniBridge.addUtRecord("100168", 4, 0, "", 0L, e.getMessage(), str, "", "", "");
                                    if (inputStream2 != null) {
                                    }
                                    if (fileOutputStream != null) {
                                    }
                                    m317(m322);
                                    long currentTimeMillis62 = System.currentTimeMillis();
                                    if (C0113.m359()) {
                                    }
                                    if (Build.VERSION.SDK_INT >= 14) {
                                    }
                                    return null;
                                } catch (Throwable th7) {
                                    th = th7;
                                    i3 = m324;
                                    fileOutputStream2 = fileOutputStream3;
                                    inputStream = null;
                                }
                                try {
                                    String absolutePath = file.getAbsolutePath();
                                    m317(m322);
                                    long currentTimeMillis7 = System.currentTimeMillis();
                                    if (C0113.m359()) {
                                        C0113.C0116 c01164 = new C0113.C0116();
                                        c01164.m371(str);
                                        c01164.m372(0);
                                        c01164.m367(m324);
                                        c01164.m368(i);
                                        c01164.m369(currentTimeMillis7 - currentTimeMillis);
                                        c01164.m370(currentTimeMillis);
                                        C0113.m358(c01164);
                                    }
                                    try {
                                        if (Build.VERSION.SDK_INT >= 14 && f579.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                                            TrafficStats.clearThreadStatsTag();
                                        }
                                    } catch (Throwable unused8) {
                                    }
                                    return absolutePath;
                                } catch (UnknownHostException e7) {
                                    e = e7;
                                    i10 = m324;
                                    str3 = "com.alibaba.android.rimet";
                                    fileOutputStream = null;
                                    i2 = 0;
                                    i8 = i;
                                    String str522 = str3;
                                    i9 = i10;
                                    UserTrackMethodJniBridge.addUtRecord("100168", 3, 0, "", 0L, e.getMessage(), str, "", "", "");
                                    if (inputStream2 != null) {
                                    }
                                    if (fileOutputStream != null) {
                                    }
                                    m317(m322);
                                    long currentTimeMillis422 = System.currentTimeMillis();
                                    if (C0113.m359()) {
                                    }
                                    if (Build.VERSION.SDK_INT >= 14) {
                                    }
                                    return null;
                                } catch (SSLHandshakeException e8) {
                                    e = e8;
                                    i10 = m324;
                                    j = currentTimeMillis;
                                    fileOutputStream = null;
                                    i6 = i;
                                    i7 = i10;
                                    j3 = j;
                                    i2 = 0;
                                    UserTrackMethodJniBridge.addUtRecord("100168", 4, 0, "", 0L, e.getMessage(), str, "", "", "");
                                    if (inputStream2 != null) {
                                    }
                                    if (fileOutputStream != null) {
                                    }
                                    m317(m322);
                                    long currentTimeMillis622 = System.currentTimeMillis();
                                    if (C0113.m359()) {
                                    }
                                    if (Build.VERSION.SDK_INT >= 14) {
                                    }
                                    return null;
                                } catch (Throwable th8) {
                                    th = th8;
                                    i3 = m324;
                                    inputStream = null;
                                    fileOutputStream2 = null;
                                    try {
                                        int i11 = i;
                                        int i12 = i3;
                                        try {
                                            UserTrackMethodJniBridge.addUtRecord("100168", 5, 0, "", 0L, th.getMessage(), str, "", "", "");
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Exception unused9) {
                                                }
                                            }
                                            if (fileOutputStream2 != null) {
                                                try {
                                                    fileOutputStream2.close();
                                                } catch (Exception unused10) {
                                                }
                                            }
                                            m317(m322);
                                            long currentTimeMillis8 = System.currentTimeMillis();
                                            if (C0113.m359()) {
                                                C0113.C0116 c01165 = new C0113.C0116();
                                                c01165.m371(str);
                                                c01165.m372(0);
                                                c01165.m367(i12);
                                                c01165.m368(i11);
                                                c01165.m369(currentTimeMillis8 - currentTimeMillis);
                                                c01165.m370(currentTimeMillis);
                                                C0113.m358(c01165);
                                            }
                                            if (Build.VERSION.SDK_INT >= 14) {
                                            }
                                            return null;
                                        } catch (Throwable th9) {
                                            th = th9;
                                            i4 = i12;
                                            str4 = "com.alibaba.android.rimet";
                                            i = i11;
                                            j2 = currentTimeMillis;
                                            i5 = 14;
                                            i2 = 0;
                                            if (inputStream != null) {
                                            }
                                            if (fileOutputStream2 != null) {
                                            }
                                            m317(m322);
                                            long currentTimeMillis5222 = System.currentTimeMillis();
                                            if (C0113.m359()) {
                                            }
                                            if (Build.VERSION.SDK_INT >= i5) {
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th10) {
                                        th = th10;
                                        i4 = i3;
                                        j2 = currentTimeMillis;
                                        str4 = "com.alibaba.android.rimet";
                                    }
                                }
                            } catch (UnknownHostException e9) {
                                e = e9;
                                i10 = m324;
                                inputStream2 = inputStream3;
                                fileOutputStream = fileOutputStream3;
                                str3 = "com.alibaba.android.rimet";
                                i = 0;
                                i2 = 0;
                                i8 = i;
                                String str5222 = str3;
                                i9 = i10;
                                UserTrackMethodJniBridge.addUtRecord("100168", 3, 0, "", 0L, e.getMessage(), str, "", "", "");
                                if (inputStream2 != null) {
                                }
                                if (fileOutputStream != null) {
                                }
                                m317(m322);
                                long currentTimeMillis4222 = System.currentTimeMillis();
                                if (C0113.m359()) {
                                }
                                if (Build.VERSION.SDK_INT >= 14) {
                                }
                                return null;
                            } catch (SSLHandshakeException e10) {
                                e = e10;
                                i10 = m324;
                                inputStream2 = inputStream3;
                                fileOutputStream = fileOutputStream3;
                                j = currentTimeMillis;
                                i = 0;
                                i6 = i;
                                i7 = i10;
                                j3 = j;
                                i2 = 0;
                                UserTrackMethodJniBridge.addUtRecord("100168", 4, 0, "", 0L, e.getMessage(), str, "", "", "");
                                if (inputStream2 != null) {
                                }
                                if (fileOutputStream != null) {
                                }
                                m317(m322);
                                long currentTimeMillis6222 = System.currentTimeMillis();
                                if (C0113.m359()) {
                                }
                                if (Build.VERSION.SDK_INT >= 14) {
                                }
                                return null;
                            } catch (Throwable th11) {
                                th = th11;
                                i3 = m324;
                                inputStream = inputStream3;
                                fileOutputStream2 = fileOutputStream3;
                                i = 0;
                                int i112 = i;
                                int i122 = i3;
                                UserTrackMethodJniBridge.addUtRecord("100168", 5, 0, "", 0L, th.getMessage(), str, "", "", "");
                                if (inputStream != null) {
                                }
                                if (fileOutputStream2 != null) {
                                }
                                m317(m322);
                                long currentTimeMillis82 = System.currentTimeMillis();
                                if (C0113.m359()) {
                                }
                                if (Build.VERSION.SDK_INT >= 14) {
                                }
                                return null;
                            }
                        } catch (UnknownHostException e11) {
                            e = e11;
                            i10 = m324;
                            str3 = "com.alibaba.android.rimet";
                            fileOutputStream = null;
                            i = 0;
                            i2 = 0;
                            i8 = i;
                            String str52222 = str3;
                            i9 = i10;
                            UserTrackMethodJniBridge.addUtRecord("100168", 3, 0, "", 0L, e.getMessage(), str, "", "", "");
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (Exception unused11) {
                                }
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Exception unused12) {
                                }
                            }
                            m317(m322);
                            long currentTimeMillis42222 = System.currentTimeMillis();
                            if (C0113.m359()) {
                                C0113.C0116 c01166 = new C0113.C0116();
                                c01166.m371(str);
                                c01166.m372(i2);
                                c01166.m367(i9);
                                c01166.m368(i8);
                                c01166.m369(currentTimeMillis42222 - currentTimeMillis);
                                c01166.m370(currentTimeMillis);
                                C0113.m358(c01166);
                            }
                            if (Build.VERSION.SDK_INT >= 14) {
                            }
                            return null;
                        } catch (SSLHandshakeException e12) {
                            e = e12;
                            i10 = m324;
                            j = currentTimeMillis;
                            fileOutputStream = null;
                            i = 0;
                            i6 = i;
                            i7 = i10;
                            j3 = j;
                            i2 = 0;
                            UserTrackMethodJniBridge.addUtRecord("100168", 4, 0, "", 0L, e.getMessage(), str, "", "", "");
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (Exception unused13) {
                                }
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Exception unused14) {
                                }
                            }
                            m317(m322);
                            long currentTimeMillis62222 = System.currentTimeMillis();
                            if (C0113.m359()) {
                                C0113.C0116 c01167 = new C0113.C0116();
                                c01167.m371(str);
                                c01167.m372(0);
                                c01167.m367(i7);
                                c01167.m368(i6);
                                c01167.m369(currentTimeMillis62222 - j3);
                                c01167.m370(j3);
                                C0113.m358(c01167);
                            }
                            if (Build.VERSION.SDK_INT >= 14) {
                            }
                            return null;
                        } catch (Throwable th12) {
                            th = th12;
                            i3 = m324;
                            inputStream = null;
                            fileOutputStream2 = null;
                        }
                    } catch (UnknownHostException e13) {
                        e = e13;
                    } catch (SSLHandshakeException e14) {
                        e = e14;
                    }
                } catch (Throwable unused15) {
                    return null;
                }
            } catch (Throwable th13) {
                th = th13;
                inputStream = null;
                fileOutputStream2 = null;
                i = 0;
                i3 = 0;
            }
        } catch (UnknownHostException e15) {
            e = e15;
            str3 = "com.alibaba.android.rimet";
            i2 = 0;
            i = 0;
            i10 = 0;
            inputStream2 = null;
            fileOutputStream = null;
        } catch (SSLHandshakeException e16) {
            e = e16;
            j = currentTimeMillis;
            i = 0;
            i10 = 0;
            inputStream2 = null;
            fileOutputStream = null;
        }
    }

    /* renamed from: е  reason: contains not printable characters */
    private static URLConnection m322(String str, int i, int i2, String str2) {
        URLConnection uRLConnection = null;
        try {
        } catch (Throwable th) {
            UserTrackMethodJniBridge.addUtRecord("100168", 1, 0, "", 0L, th.getMessage(), str, "", "", "");
        }
        if (str.startsWith("http")) {
            if (Build.VERSION.SDK_INT < 8) {
                System.setProperty("http.keepAlive", "false");
            }
            uRLConnection = new URL(str).openConnection();
            if (i <= 0) {
                i = 22000;
            }
            if (i2 <= 0) {
                i2 = 22000;
            }
            if (str.startsWith("https")) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnection;
                httpsURLConnection.setConnectTimeout(i);
                httpsURLConnection.setReadTimeout(i2);
                httpsURLConnection.setRequestMethod(str2);
            } else {
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
                httpURLConnection.setConnectTimeout(i);
                httpURLConnection.setReadTimeout(i2);
                httpURLConnection.setRequestMethod(str2);
            }
            uRLConnection.setUseCaches(false);
            if ("POST".equals(str2)) {
                uRLConnection.setRequestProperty("Content-Type", "text/plain;charset=UTF-8");
                uRLConnection.setDoOutput(true);
            }
            uRLConnection.setRequestProperty("Accept-Charset", "UTF-8");
            return uRLConnection;
        }
        return null;
    }

    /* renamed from: ж  reason: contains not printable characters */
    public static void m323(Context context) {
        if (context != null) {
            f579 = context;
        }
    }

    /* renamed from: ё  reason: contains not printable characters */
    private static int m324(URLConnection uRLConnection) throws IOException {
        return uRLConnection instanceof HttpsURLConnection ? ((HttpsURLConnection) uRLConnection).getResponseCode() : ((HttpURLConnection) uRLConnection).getResponseCode();
    }
}
