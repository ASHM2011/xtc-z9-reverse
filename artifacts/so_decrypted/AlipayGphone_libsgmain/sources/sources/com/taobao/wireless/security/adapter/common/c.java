package com.taobao.wireless.security.adapter.common;

import android.content.Context;
import android.net.TrafficStats;
import android.os.Build;
import android.text.TextUtils;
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
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class c {
    private static Context a;

    private static int a(URLConnection uRLConnection) throws IOException {
        return uRLConnection instanceof HttpsURLConnection ? ((HttpsURLConnection) uRLConnection).getResponseCode() : ((HttpURLConnection) uRLConnection).getResponseCode();
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00ff, code lost:
        if (com.taobao.wireless.security.adapter.common.c.a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0101, code lost:
        android.net.TrafficStats.clearThreadStatsTag();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0104, code lost:
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0128, code lost:
        if (com.taobao.wireless.security.adapter.common.c.a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x014a, code lost:
        if (com.taobao.wireless.security.adapter.common.c.a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x016c, code lost:
        if (com.taobao.wireless.security.adapter.common.c.a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L61;
     */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0171: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:101:0x0171 */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0134 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011c A[Catch: Throwable -> 0x016f, TRY_LEAVE, TryCatch #12 {Throwable -> 0x016f, blocks: (B:60:0x00ef, B:62:0x00f3, B:64:0x0101, B:76:0x0118, B:78:0x011c, B:85:0x013a, B:87:0x013e, B:94:0x015c, B:96:0x0160), top: B:125:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x013e A[Catch: Throwable -> 0x016f, TRY_LEAVE, TryCatch #12 {Throwable -> 0x016f, blocks: (B:60:0x00ef, B:62:0x00f3, B:64:0x0101, B:76:0x0118, B:78:0x011c, B:85:0x013a, B:87:0x013e, B:94:0x015c, B:96:0x0160), top: B:125:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0160 A[Catch: Throwable -> 0x016f, TRY_LEAVE, TryCatch #12 {Throwable -> 0x016f, blocks: (B:60:0x00ef, B:62:0x00f3, B:64:0x0101, B:76:0x0118, B:78:0x011c, B:85:0x013a, B:87:0x013e, B:94:0x015c, B:96:0x0160), top: B:125:0x0029 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b a(String str, Map<String, String> map) {
        BufferedReader bufferedReader;
        b bVar;
        BufferedReader bufferedReader2;
        int a2;
        BufferedReader bufferedReader3 = null;
        if (TextUtils.isEmpty(str)) {
            return new b(null, 400);
        }
        URLConnection a3 = a(str, 22000, 22000, "GET");
        if (a3 == null) {
            return new b(null, 1002);
        }
        new b(null, -1);
        try {
            try {
                if (map != null) {
                    try {
                        for (String str2 : map.keySet()) {
                            a3.setRequestProperty(str2, map.get(str2));
                        }
                    } catch (UnknownHostException e) {
                        e = e;
                        bufferedReader2 = null;
                        bVar = new b(null, 1003, e);
                        if (bufferedReader2 != null) {
                        }
                        b(a3);
                        if (Build.VERSION.SDK_INT >= 14) {
                        }
                        return bVar;
                    } catch (SSLHandshakeException e2) {
                        e = e2;
                        bufferedReader2 = null;
                        bVar = new b(null, 1004, e);
                        if (bufferedReader2 != null) {
                        }
                        b(a3);
                        if (Build.VERSION.SDK_INT >= 14) {
                        }
                        return bVar;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader2 = null;
                        bVar = new b(null, 1002, th);
                        if (bufferedReader2 != null) {
                        }
                        b(a3);
                        if (Build.VERSION.SDK_INT >= 14) {
                        }
                        return bVar;
                    }
                }
                try {
                    if (Build.VERSION.SDK_INT >= 14 && a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                        TrafficStats.setThreadStatsTag(61453);
                    }
                } catch (Throwable unused) {
                }
                a3.setDoInput(true);
                a3.connect();
                a2 = a(a3);
            } catch (Throwable th2) {
                th = th2;
                bufferedReader3 = bufferedReader;
            }
        } catch (Throwable unused2) {
        }
        if (a2 != 200) {
            b bVar2 = new b(null, a2);
            b(a3);
            try {
                if (Build.VERSION.SDK_INT >= 14 && a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (Throwable unused3) {
            }
            return bVar2;
        }
        InputStream inputStream = a3.getInputStream();
        if (inputStream == null) {
            b bVar3 = new b(null, 1000);
            b(a3);
            try {
                if (Build.VERSION.SDK_INT >= 14 && a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (Throwable unused4) {
            }
            return bVar3;
        }
        bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        try {
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader2.readLine();
                if (readLine == null) {
                    break;
                }
                sb.append(readLine);
            }
            bVar = new b(sb.toString(), 200);
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (Throwable unused5) {
                }
            }
            b(a3);
            if (Build.VERSION.SDK_INT >= 14) {
            }
        } catch (UnknownHostException e3) {
            e = e3;
            bVar = new b(null, 1003, e);
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (Throwable unused6) {
                }
            }
            b(a3);
            if (Build.VERSION.SDK_INT >= 14) {
            }
            return bVar;
        } catch (SSLHandshakeException e4) {
            e = e4;
            bVar = new b(null, 1004, e);
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (Throwable unused7) {
                }
            }
            b(a3);
            if (Build.VERSION.SDK_INT >= 14) {
            }
            return bVar;
        } catch (Throwable th3) {
            th = th3;
            bVar = new b(null, 1002, th);
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (Throwable unused8) {
                }
            }
            b(a3);
            if (Build.VERSION.SDK_INT >= 14) {
            }
            return bVar;
        }
        return bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0164, code lost:
        if (com.taobao.wireless.security.adapter.common.c.a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x018f, code lost:
        if (com.taobao.wireless.security.adapter.common.c.a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x01b6, code lost:
        if (com.taobao.wireless.security.adapter.common.c.a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0124, code lost:
        if (com.taobao.wireless.security.adapter.common.c.a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0126, code lost:
        android.net.TrafficStats.clearThreadStatsTag();
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0129, code lost:
        return r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0158 A[Catch: Throwable -> 0x01ba, TRY_LEAVE, TryCatch #18 {Throwable -> 0x01ba, blocks: (B:72:0x0114, B:74:0x0118, B:76:0x0126, B:100:0x0154, B:102:0x0158, B:113:0x017f, B:115:0x0183, B:124:0x01a6, B:126:0x01aa), top: B:168:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0183 A[Catch: Throwable -> 0x01ba, TRY_LEAVE, TryCatch #18 {Throwable -> 0x01ba, blocks: (B:72:0x0114, B:74:0x0118, B:76:0x0126, B:100:0x0154, B:102:0x0158, B:113:0x017f, B:115:0x0183, B:124:0x01a6, B:126:0x01aa), top: B:168:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01aa A[Catch: Throwable -> 0x01ba, TRY_LEAVE, TryCatch #18 {Throwable -> 0x01ba, blocks: (B:72:0x0114, B:74:0x0118, B:76:0x0126, B:100:0x0154, B:102:0x0158, B:113:0x017f, B:115:0x0183, B:124:0x01a6, B:126:0x01aa), top: B:168:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x019b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x014e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0179 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x01bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x01c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0174 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.Map<java.lang.String, java.lang.String>, java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b a(String str, Map<String, String> map, byte[] bArr, String str2, int i, int i2) {
        b bVar;
        Throwable th;
        BufferedReader bufferedReader;
        OutputStream outputStream;
        OutputStream outputStream2;
        int a2;
        ?? r1 = 0;
        if (TextUtils.isEmpty(str) || bArr == null) {
            return new b(null, 400);
        }
        URLConnection a3 = a(str, i, i2, "POST");
        if (a3 == null) {
            return new b(null, 1002);
        }
        ?? r0 = -1;
        ?? r02 = -1;
        new b(null, -1);
        try {
            try {
                try {
                    if (map != 0) {
                        try {
                            for (String str3 : map.keySet()) {
                                a3.setRequestProperty(str3, (String) map.get(str3));
                            }
                        } catch (UnknownHostException e) {
                            e = e;
                            outputStream2 = null;
                            bufferedReader = null;
                            bVar = new b(null, 1003, e);
                            if (outputStream2 != null) {
                            }
                            if (bufferedReader != null) {
                            }
                            b(a3);
                            if (Build.VERSION.SDK_INT >= 14) {
                            }
                            return bVar;
                        } catch (SSLHandshakeException e2) {
                            e = e2;
                            outputStream = null;
                            bufferedReader = null;
                            bVar = new b(null, 1004, e);
                            if (outputStream != null) {
                            }
                            if (bufferedReader != null) {
                            }
                            b(a3);
                            if (Build.VERSION.SDK_INT >= 14) {
                            }
                            return bVar;
                        } catch (Throwable th2) {
                            th = th2;
                            map = 0;
                            bufferedReader = null;
                            bVar = new b(null, 1002, th);
                            if (map != 0) {
                            }
                            if (bufferedReader != null) {
                            }
                            b(a3);
                            if (Build.VERSION.SDK_INT >= 14) {
                            }
                            return bVar;
                        }
                    }
                    try {
                        if (Build.VERSION.SDK_INT >= 14 && a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                            TrafficStats.setThreadStatsTag(61453);
                        }
                    } catch (Throwable unused) {
                    }
                    a3.setDoInput(true);
                    if (str2 != null && str2.length() > 0) {
                        a3.setRequestProperty("Content-Type", str2);
                    }
                    a3.connect();
                    map = a3.getOutputStream();
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                r1 = bArr;
            }
            try {
                map.write(bArr);
                map.flush();
                a2 = a(a3);
            } catch (UnknownHostException e3) {
                e = e3;
                bufferedReader = null;
            } catch (SSLHandshakeException e4) {
                e = e4;
                bufferedReader = null;
            } catch (Throwable th5) {
                th = th5;
                bufferedReader = null;
            }
        } catch (Throwable unused2) {
        }
        if (a2 != 200) {
            b bVar2 = new b(null, a2);
            if (map != 0) {
                try {
                    map.close();
                } catch (Throwable unused3) {
                }
            }
            b(a3);
            try {
                if (Build.VERSION.SDK_INT >= 14 && a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (Throwable unused4) {
            }
            return bVar2;
        }
        InputStream inputStream = a3.getInputStream();
        if (inputStream == null) {
            b bVar3 = new b(null, 1000);
            if (map != 0) {
                try {
                    map.close();
                } catch (Throwable unused5) {
                }
            }
            b(a3);
            try {
                if (Build.VERSION.SDK_INT >= 14 && a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (Throwable unused6) {
            }
            return bVar3;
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
            bVar = new b(sb.toString(), 200);
            if (map != 0) {
                try {
                    map.close();
                } catch (Throwable unused7) {
                }
            }
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Throwable unused8) {
                }
            }
            b(a3);
            if (Build.VERSION.SDK_INT >= 14) {
            }
        } catch (UnknownHostException e5) {
            e = e5;
            UnknownHostException unknownHostException = e;
            outputStream2 = map;
            e = unknownHostException;
            bVar = new b(null, 1003, e);
            if (outputStream2 != null) {
                try {
                    outputStream2.close();
                } catch (Throwable unused9) {
                }
            }
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Throwable unused10) {
                }
            }
            b(a3);
            if (Build.VERSION.SDK_INT >= 14) {
            }
            return bVar;
        } catch (SSLHandshakeException e6) {
            e = e6;
            SSLHandshakeException sSLHandshakeException = e;
            outputStream = map;
            e = sSLHandshakeException;
            bVar = new b(null, 1004, e);
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Throwable unused11) {
                }
            }
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Throwable unused12) {
                }
            }
            b(a3);
            if (Build.VERSION.SDK_INT >= 14) {
            }
            return bVar;
        } catch (Throwable th6) {
            th = th6;
            bVar = new b(null, 1002, th);
            if (map != 0) {
                try {
                    map.close();
                } catch (Throwable unused13) {
                }
            }
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Throwable unused14) {
                }
            }
            b(a3);
            if (Build.VERSION.SDK_INT >= 14) {
            }
            return bVar;
        }
        return bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x014c, code lost:
        if (com.taobao.wireless.security.adapter.common.c.a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x016e, code lost:
        if (com.taobao.wireless.security.adapter.common.c.a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0127, code lost:
        if (com.taobao.wireless.security.adapter.common.c.a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet") != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0129, code lost:
        android.net.TrafficStats.clearThreadStatsTag();
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x012c, code lost:
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(String str, String str2) {
        URLConnection a2;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        InputStream inputStream2 = null;
        if (a == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || (a2 = a(str, 22000, 22000, "GET")) == null) {
            return null;
        }
        try {
            try {
                a2.setDoInput(true);
                a2.connect();
                if (a(a2) != 200) {
                    b(a2);
                    try {
                        if (Build.VERSION.SDK_INT >= 14 && a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                            TrafficStats.clearThreadStatsTag();
                        }
                    } catch (Throwable unused) {
                    }
                    return null;
                }
                File file = new File(str2);
                if (file.exists()) {
                    file.delete();
                }
                file.createNewFile();
                try {
                    if (Build.VERSION.SDK_INT >= 14 && a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                        TrafficStats.setThreadStatsTag(61453);
                    }
                } catch (Throwable unused2) {
                }
                inputStream = a2.getInputStream();
                if (inputStream == null) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Exception unused3) {
                        }
                    }
                    b(a2);
                    try {
                        if (Build.VERSION.SDK_INT >= 14 && a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                            TrafficStats.clearThreadStatsTag();
                        }
                    } catch (Throwable unused4) {
                    }
                    return null;
                }
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (UnknownHostException unused5) {
                    fileOutputStream = null;
                } catch (SSLHandshakeException unused6) {
                    fileOutputStream = null;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = null;
                }
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, read);
                    }
                    inputStream.close();
                    try {
                        fileOutputStream.close();
                        String absolutePath = file.getAbsolutePath();
                        b(a2);
                        try {
                            if (Build.VERSION.SDK_INT >= 14 && a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                                TrafficStats.clearThreadStatsTag();
                            }
                        } catch (Throwable unused7) {
                        }
                        return absolutePath;
                    } catch (UnknownHostException unused8) {
                        inputStream = null;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Exception unused9) {
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused10) {
                            }
                        }
                        b(a2);
                        if (Build.VERSION.SDK_INT >= 14) {
                        }
                        return null;
                    } catch (SSLHandshakeException unused11) {
                        inputStream = null;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Exception unused12) {
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused13) {
                            }
                        }
                        b(a2);
                        if (Build.VERSION.SDK_INT >= 14) {
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (Exception unused14) {
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused15) {
                            }
                        }
                        b(a2);
                        try {
                            if (Build.VERSION.SDK_INT >= 14 && a.getPackageName().equalsIgnoreCase("com.alibaba.android.rimet")) {
                                TrafficStats.clearThreadStatsTag();
                            }
                        } catch (Throwable unused16) {
                        }
                        throw th;
                    }
                } catch (UnknownHostException unused17) {
                } catch (SSLHandshakeException unused18) {
                } catch (Throwable th3) {
                    th = th3;
                    inputStream2 = inputStream;
                    th = th;
                    if (inputStream2 != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                    b(a2);
                    if (Build.VERSION.SDK_INT >= 14) {
                        TrafficStats.clearThreadStatsTag();
                    }
                    throw th;
                }
            } catch (Throwable unused19) {
                return null;
            }
        } catch (UnknownHostException unused20) {
            inputStream = null;
            fileOutputStream = null;
        } catch (SSLHandshakeException unused21) {
            inputStream = null;
            fileOutputStream = null;
        } catch (Throwable unused22) {
            inputStream = null;
            fileOutputStream = null;
        }
    }

    private static URLConnection a(String str, int i, int i2, String str2) {
        try {
            if (str.startsWith("http")) {
                if (Build.VERSION.SDK_INT < 8) {
                    System.setProperty("http.keepAlive", "false");
                }
                URLConnection openConnection = new URL(str).openConnection();
                if (i <= 0) {
                    i = 22000;
                }
                if (i2 <= 0) {
                    i2 = 22000;
                }
                try {
                    if (str.startsWith("https")) {
                        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) openConnection;
                        httpsURLConnection.setConnectTimeout(i);
                        httpsURLConnection.setReadTimeout(i2);
                        httpsURLConnection.setRequestMethod(str2);
                    } else {
                        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                        httpURLConnection.setConnectTimeout(i);
                        httpURLConnection.setReadTimeout(i2);
                        httpURLConnection.setRequestMethod(str2);
                    }
                    openConnection.setUseCaches(false);
                    if ("POST".equals(str2)) {
                        openConnection.setRequestProperty("Content-Type", "text/plain;charset=UTF-8");
                        openConnection.setDoOutput(true);
                    }
                    openConnection.setRequestProperty("Accept-Charset", "UTF-8");
                    return openConnection;
                } catch (Throwable unused) {
                    return openConnection;
                }
            }
            return null;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static void a(Context context) {
        if (context != null) {
            a = context;
        }
    }

    private static void b(URLConnection uRLConnection) {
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
}
