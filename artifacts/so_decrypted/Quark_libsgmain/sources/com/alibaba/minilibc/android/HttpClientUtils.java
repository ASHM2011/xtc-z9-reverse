package com.alibaba.minilibc.android;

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
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class HttpClientUtils {
    private static final boolean DEBUG = false;
    private static final int ERROR_HANDLER_METHOD_ID_DOWNLOAD_FILE_FAILED = 100168;
    private static final int ERROR_HANDLER_METHOD_ID_HTTPS_POST_ERROR = 100206;
    private static final String TAG = "HttpClientUtils";
    public static final int TIMEOUT_DEFAULT = 22000;
    public static final int TIMEOUT_MIN = 0;

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public static class ResCode {
        public static final int CUSTOM_SSL_HANDSHAKE_ERROR = 1004;
        public static final int CUSTOM_UNKONW_HOST = 1003;
        public static final int EXCEPTION = 1002;
        public static final int HTTP_RESPONSE_NULL = 1000;
        public static final int REQ_PARAM_INVALID = 400;
        public static final int STATUS_OK = 200;
        public static final int UNKNOWN = -1;
    }

    private static void disconnect(URLConnection uRLConnection) {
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

    /* JADX WARN: Removed duplicated region for block: B:101:0x01cf A[Catch: Exception -> 0x01cb, TRY_LEAVE, TryCatch #2 {Exception -> 0x01cb, blocks: (B:98:0x01c7, B:101:0x01cf), top: B:131:0x01c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x021d A[Catch: Exception -> 0x0219, TRY_LEAVE, TryCatch #13 {Exception -> 0x0219, blocks: (B:117:0x0215, B:120:0x021d), top: B:143:0x0215 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0215 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HttpClientResult doHttpPost(String str, Map<String, String> map, byte[] bArr, String str2, int i, int i2) {
        BufferedReader bufferedReader;
        long j;
        int i3;
        Throwable th;
        int i4;
        OutputStream outputStream;
        int i5;
        int i6;
        Exception e;
        int i7;
        OutputStream outputStream2 = null;
        if (TextUtils.isEmpty(str) || bArr == null) {
            return new HttpClientResult(null, 400);
        }
        URLConnection defaultURLConnection = getDefaultURLConnection(str, i, i2, "POST");
        if (defaultURLConnection == null) {
            return new HttpClientResult(null, 1002);
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (map != null) {
            try {
                for (String str3 : map.keySet()) {
                    defaultURLConnection.setRequestProperty(str3, map.get(str3));
                }
            } catch (Exception e2) {
                e = e2;
                outputStream = null;
                bufferedReader = null;
                i6 = 0;
                i5 = 0;
                try {
                    HttpClientResult httpClientResult = new HttpClientResult(null, 1002, e);
                    i7 = i6;
                    int i8 = i5;
                    try {
                        UserTrackMethodJniBridge.addUtRecord("100206", 0, 0, "", 0L, e.getMessage(), str, e.getClass().getCanonicalName(), "", "");
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Exception unused) {
                                disconnect(defaultURLConnection);
                                long currentTimeMillis2 = System.currentTimeMillis();
                                if (C0113.m359()) {
                                    C0113.C0116 c0116 = new C0113.C0116();
                                    c0116.m371(str);
                                    c0116.m372(bArr != null ? bArr.length : 0);
                                    c0116.m367(i8);
                                    c0116.m368(i7);
                                    c0116.m369(currentTimeMillis2 - currentTimeMillis);
                                    c0116.m370(currentTimeMillis);
                                    C0113.m358(c0116);
                                }
                                return httpClientResult;
                            }
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        disconnect(defaultURLConnection);
                        long currentTimeMillis22 = System.currentTimeMillis();
                        if (C0113.m359()) {
                        }
                        return httpClientResult;
                    } catch (Throwable th2) {
                        th = th2;
                        i3 = i8;
                        j = currentTimeMillis;
                        i4 = i7;
                        outputStream2 = outputStream;
                        if (outputStream2 != null) {
                            try {
                                outputStream2.close();
                            } catch (Exception unused2) {
                                disconnect(defaultURLConnection);
                                long currentTimeMillis3 = System.currentTimeMillis();
                                if (C0113.m359()) {
                                }
                                throw th;
                            }
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        disconnect(defaultURLConnection);
                        long currentTimeMillis32 = System.currentTimeMillis();
                        if (C0113.m359()) {
                            C0113.C0116 c01162 = new C0113.C0116();
                            c01162.m371(str);
                            c01162.m372(bArr != null ? bArr.length : 0);
                            c01162.m367(i3);
                            c01162.m368(i4);
                            c01162.m369(currentTimeMillis32 - j);
                            c01162.m370(j);
                            C0113.m358(c01162);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    i7 = i6;
                    i3 = i5;
                    j = currentTimeMillis;
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
                j = currentTimeMillis;
                i3 = 0;
                i4 = 0;
                if (outputStream2 != null) {
                }
                if (bufferedReader != null) {
                }
                disconnect(defaultURLConnection);
                long currentTimeMillis322 = System.currentTimeMillis();
                if (C0113.m359()) {
                }
                throw th;
            }
        }
        defaultURLConnection.setDoInput(true);
        if (str2 != null && str2.length() > 0) {
            defaultURLConnection.setRequestProperty("Content-Type", str2);
        }
        defaultURLConnection.connect();
        OutputStream outputStream3 = defaultURLConnection.getOutputStream();
        try {
            outputStream3.write(bArr);
            outputStream3.flush();
            i3 = getResponseCode(defaultURLConnection);
            try {
                if (i3 != 200) {
                    HttpClientResult httpClientResult2 = new HttpClientResult(null, i3);
                    if (outputStream3 != null) {
                        try {
                            outputStream3.close();
                        } catch (Exception unused3) {
                        }
                    }
                    disconnect(defaultURLConnection);
                    long currentTimeMillis4 = System.currentTimeMillis();
                    if (C0113.m359()) {
                        C0113.C0116 c01163 = new C0113.C0116();
                        c01163.m371(str);
                        c01163.m372(bArr != null ? bArr.length : 0);
                        c01163.m367(i3);
                        c01163.m368(0);
                        c01163.m369(currentTimeMillis4 - currentTimeMillis);
                        c01163.m370(currentTimeMillis);
                        C0113.m358(c01163);
                    }
                    return httpClientResult2;
                }
                InputStream inputStream = defaultURLConnection.getInputStream();
                if (inputStream == null) {
                    HttpClientResult httpClientResult3 = new HttpClientResult(null, 1000);
                    if (outputStream3 != null) {
                        try {
                            outputStream3.close();
                        } catch (Exception unused4) {
                        }
                    }
                    disconnect(defaultURLConnection);
                    long currentTimeMillis5 = System.currentTimeMillis();
                    if (C0113.m359()) {
                        C0113.C0116 c01164 = new C0113.C0116();
                        c01164.m371(str);
                        c01164.m372(bArr != null ? bArr.length : 0);
                        c01164.m367(i3);
                        c01164.m368(0);
                        c01164.m369(currentTimeMillis5 - currentTimeMillis);
                        c01164.m370(currentTimeMillis);
                        C0113.m358(c01164);
                    }
                    return httpClientResult3;
                }
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine);
                    }
                    i4 = sb.length();
                    try {
                        HttpClientResult httpClientResult4 = new HttpClientResult(sb.toString(), 200);
                        if (outputStream3 != null) {
                            try {
                                outputStream3.close();
                            } catch (Exception unused5) {
                            }
                        }
                        bufferedReader2.close();
                        disconnect(defaultURLConnection);
                        long currentTimeMillis6 = System.currentTimeMillis();
                        if (C0113.m359()) {
                            C0113.C0116 c01165 = new C0113.C0116();
                            c01165.m371(str);
                            c01165.m372(bArr != null ? bArr.length : 0);
                            c01165.m367(i3);
                            c01165.m368(i4);
                            c01165.m369(currentTimeMillis6 - currentTimeMillis);
                            c01165.m370(currentTimeMillis);
                            C0113.m358(c01165);
                            return httpClientResult4;
                        }
                        return httpClientResult4;
                    } catch (Exception e3) {
                        e = e3;
                        outputStream = outputStream3;
                        i5 = i3;
                        bufferedReader = bufferedReader2;
                        i6 = i4;
                        HttpClientResult httpClientResult5 = new HttpClientResult(null, 1002, e);
                        i7 = i6;
                        int i82 = i5;
                        UserTrackMethodJniBridge.addUtRecord("100206", 0, 0, "", 0L, e.getMessage(), str, e.getClass().getCanonicalName(), "", "");
                        if (outputStream != null) {
                        }
                        if (bufferedReader != null) {
                        }
                        disconnect(defaultURLConnection);
                        long currentTimeMillis222 = System.currentTimeMillis();
                        if (C0113.m359()) {
                        }
                        return httpClientResult5;
                    } catch (Throwable th5) {
                        th = th5;
                        outputStream2 = outputStream3;
                        bufferedReader = bufferedReader2;
                        j = currentTimeMillis;
                        if (outputStream2 != null) {
                        }
                        if (bufferedReader != null) {
                        }
                        disconnect(defaultURLConnection);
                        long currentTimeMillis3222 = System.currentTimeMillis();
                        if (C0113.m359()) {
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    outputStream = outputStream3;
                    i5 = i3;
                    bufferedReader = bufferedReader2;
                    i6 = 0;
                    HttpClientResult httpClientResult52 = new HttpClientResult(null, 1002, e);
                    i7 = i6;
                    int i822 = i5;
                    UserTrackMethodJniBridge.addUtRecord("100206", 0, 0, "", 0L, e.getMessage(), str, e.getClass().getCanonicalName(), "", "");
                    if (outputStream != null) {
                    }
                    if (bufferedReader != null) {
                    }
                    disconnect(defaultURLConnection);
                    long currentTimeMillis2222 = System.currentTimeMillis();
                    if (C0113.m359()) {
                    }
                    return httpClientResult52;
                } catch (Throwable th6) {
                    th = th6;
                    outputStream2 = outputStream3;
                    bufferedReader = bufferedReader2;
                    j = currentTimeMillis;
                    i4 = 0;
                    if (outputStream2 != null) {
                    }
                    if (bufferedReader != null) {
                    }
                    disconnect(defaultURLConnection);
                    long currentTimeMillis32222 = System.currentTimeMillis();
                    if (C0113.m359()) {
                    }
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                outputStream = outputStream3;
                bufferedReader = null;
                i5 = i3;
            } catch (Throwable th7) {
                th = th7;
                bufferedReader = null;
                j = currentTimeMillis;
                i4 = 0;
                outputStream2 = outputStream3;
                if (outputStream2 != null) {
                }
                if (bufferedReader != null) {
                }
                disconnect(defaultURLConnection);
                long currentTimeMillis322222 = System.currentTimeMillis();
                if (C0113.m359()) {
                }
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            outputStream = outputStream3;
            bufferedReader = null;
            i6 = 0;
            i5 = 0;
            HttpClientResult httpClientResult522 = new HttpClientResult(null, 1002, e);
            i7 = i6;
            int i8222 = i5;
            UserTrackMethodJniBridge.addUtRecord("100206", 0, 0, "", 0L, e.getMessage(), str, e.getClass().getCanonicalName(), "", "");
            if (outputStream != null) {
            }
            if (bufferedReader != null) {
            }
            disconnect(defaultURLConnection);
            long currentTimeMillis22222 = System.currentTimeMillis();
            if (C0113.m359()) {
            }
            return httpClientResult522;
        } catch (Throwable th8) {
            th = th8;
            bufferedReader = null;
            j = currentTimeMillis;
            i3 = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x018b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0248 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0285 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0192 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0241 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x027e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean downloadFile(String str, String str2) {
        URLConnection defaultURLConnection;
        int i;
        long j;
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        long currentTimeMillis;
        long j2;
        C0113.C0116 c0116;
        long j3;
        C0113.C0116 c01162;
        String str3;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || (defaultURLConnection = getDefaultURLConnection(str, 22000, 22000, "GET")) == null) {
            return false;
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        try {
            try {
                defaultURLConnection.setDoInput(true);
                defaultURLConnection.connect();
                int responseCode = getResponseCode(defaultURLConnection);
                if (responseCode != 200) {
                    try {
                        i = responseCode;
                        try {
                            UserTrackMethodJniBridge.addUtRecord("100168", 2, 0, "", 0L, "" + responseCode, str, "", "", "");
                            disconnect(defaultURLConnection);
                            long currentTimeMillis3 = System.currentTimeMillis();
                            if (C0113.m359()) {
                                C0113.C0116 c01163 = new C0113.C0116();
                                c01163.m371(str);
                                c01163.m372(0);
                                c01163.m367(i);
                                c01163.m368(0);
                                c01163.m369(currentTimeMillis3 - currentTimeMillis2);
                                c01163.m370(currentTimeMillis2);
                                C0113.m358(c01163);
                            }
                            return false;
                        } catch (UnknownHostException e) {
                            e = e;
                            currentTimeMillis2 = currentTimeMillis2;
                            fileOutputStream = null;
                            inputStream = null;
                            long j4 = currentTimeMillis2;
                            str3 = "";
                            try {
                                UserTrackMethodJniBridge.addUtRecord("100168", 3, 0, "", 0L, e.getMessage(), str, "", str3, "");
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Exception unused) {
                                    }
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (Exception unused2) {
                                    }
                                }
                                disconnect(defaultURLConnection);
                                long currentTimeMillis4 = System.currentTimeMillis();
                                currentTimeMillis2 = str3;
                                if (C0113.m359()) {
                                    C0113.C0116 c01164 = new C0113.C0116();
                                    c01164.m371(str);
                                    c01164.m372(0);
                                    c01164.m367(i);
                                    c01164.m368(0);
                                    c01164.m369(currentTimeMillis4 - j4);
                                    c01164.m370(j4);
                                    c01162 = c01164;
                                    j3 = str3;
                                    C0113.m358(c01162);
                                    currentTimeMillis2 = j3;
                                }
                                return false;
                            } catch (Throwable th) {
                                th = th;
                                j = j4;
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Exception unused3) {
                                    }
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (Exception unused4) {
                                    }
                                }
                                disconnect(defaultURLConnection);
                                long currentTimeMillis5 = System.currentTimeMillis();
                                if (C0113.m359()) {
                                    C0113.C0116 c01165 = new C0113.C0116();
                                    c01165.m371(str);
                                    c01165.m372(0);
                                    c01165.m367(i);
                                    c01165.m368(0);
                                    c01165.m369(currentTimeMillis5 - j);
                                    c01165.m370(j);
                                    C0113.m358(c01165);
                                }
                                throw th;
                            }
                        } catch (SSLHandshakeException e2) {
                            e = e2;
                            currentTimeMillis2 = currentTimeMillis2;
                            fileOutputStream = null;
                            inputStream = null;
                            long j5 = currentTimeMillis2;
                            String str4 = "";
                            try {
                                UserTrackMethodJniBridge.addUtRecord("100168", 4, 0, "", 0L, e.getMessage(), str, "", str4, "");
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Exception unused5) {
                                    }
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (Exception unused6) {
                                    }
                                }
                                disconnect(defaultURLConnection);
                                currentTimeMillis = System.currentTimeMillis();
                                currentTimeMillis2 = str4;
                                if (C0113.m359()) {
                                    C0113.C0116 c01166 = new C0113.C0116();
                                    c01166.m371(str);
                                    c01166.m372(0);
                                    c01166.m367(i);
                                    c01166.m368(0);
                                    j2 = j5;
                                    c0116 = c01166;
                                    c0116.m369(currentTimeMillis - j2);
                                    c0116.m370(j2);
                                    c01162 = c0116;
                                    j3 = j2;
                                    C0113.m358(c01162);
                                    currentTimeMillis2 = j3;
                                }
                                return false;
                            } catch (Throwable th2) {
                                th = th2;
                                j = j5;
                                if (inputStream != null) {
                                }
                                if (fileOutputStream != null) {
                                }
                                disconnect(defaultURLConnection);
                                long currentTimeMillis52 = System.currentTimeMillis();
                                if (C0113.m359()) {
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            currentTimeMillis2 = currentTimeMillis2;
                            fileOutputStream = null;
                            inputStream = null;
                            long j6 = currentTimeMillis2;
                            String str5 = "";
                            try {
                                UserTrackMethodJniBridge.addUtRecord("100168", 5, 0, "", 0L, th.getMessage(), str, "", str5, "");
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Exception unused7) {
                                    }
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (Exception unused8) {
                                    }
                                }
                                disconnect(defaultURLConnection);
                                currentTimeMillis = System.currentTimeMillis();
                                currentTimeMillis2 = str5;
                                if (C0113.m359()) {
                                    C0113.C0116 c01167 = new C0113.C0116();
                                    c01167.m371(str);
                                    c01167.m372(0);
                                    c01167.m367(i);
                                    c01167.m368(0);
                                    j2 = j6;
                                    c0116 = c01167;
                                    c0116.m369(currentTimeMillis - j2);
                                    c0116.m370(j2);
                                    c01162 = c0116;
                                    j3 = j2;
                                    C0113.m358(c01162);
                                    currentTimeMillis2 = j3;
                                }
                                return false;
                            } catch (Throwable th4) {
                                th = th4;
                                j = j6;
                                if (inputStream != null) {
                                }
                                if (fileOutputStream != null) {
                                }
                                disconnect(defaultURLConnection);
                                long currentTimeMillis522 = System.currentTimeMillis();
                                if (C0113.m359()) {
                                }
                                throw th;
                            }
                        }
                    } catch (UnknownHostException e3) {
                        e = e3;
                        i = responseCode;
                    } catch (SSLHandshakeException e4) {
                        e = e4;
                        i = responseCode;
                    } catch (Throwable th5) {
                        th = th5;
                        i = responseCode;
                    }
                } else {
                    i = responseCode;
                    try {
                        File file = new File(str2);
                        if (file.exists()) {
                            file.delete();
                        }
                        file.createNewFile();
                        InputStream inputStream2 = defaultURLConnection.getInputStream();
                        if (inputStream2 == null) {
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (Exception unused9) {
                                }
                            }
                            disconnect(defaultURLConnection);
                            long currentTimeMillis6 = System.currentTimeMillis();
                            if (C0113.m359()) {
                                C0113.C0116 c01168 = new C0113.C0116();
                                c01168.m371(str);
                                c01168.m372(0);
                                c01168.m367(i);
                                c01168.m368(0);
                                c01168.m369(currentTimeMillis6 - currentTimeMillis2);
                                c01168.m370(currentTimeMillis2);
                                C0113.m358(c01168);
                            }
                            return false;
                        }
                        try {
                            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int read = inputStream2.read(bArr);
                                    if (read == -1) {
                                        break;
                                    }
                                    fileOutputStream2.write(bArr, 0, read);
                                }
                                inputStream2.close();
                                try {
                                    fileOutputStream2.close();
                                    disconnect(defaultURLConnection);
                                    long currentTimeMillis7 = System.currentTimeMillis();
                                    if (C0113.m359()) {
                                        C0113.C0116 c01169 = new C0113.C0116();
                                        c01169.m371(str);
                                        c01169.m372(0);
                                        c01169.m367(i);
                                        c01169.m368(0);
                                        c01169.m369(currentTimeMillis7 - currentTimeMillis2);
                                        c01169.m370(currentTimeMillis2);
                                        C0113.m358(c01169);
                                    }
                                    return true;
                                } catch (UnknownHostException e5) {
                                    e = e5;
                                    fileOutputStream = fileOutputStream2;
                                    inputStream = null;
                                    long j42 = currentTimeMillis2;
                                    str3 = "";
                                    UserTrackMethodJniBridge.addUtRecord("100168", 3, 0, "", 0L, e.getMessage(), str, "", str3, "");
                                    if (inputStream != null) {
                                    }
                                    if (fileOutputStream != null) {
                                    }
                                    disconnect(defaultURLConnection);
                                    long currentTimeMillis42 = System.currentTimeMillis();
                                    currentTimeMillis2 = str3;
                                    if (C0113.m359()) {
                                    }
                                    return false;
                                } catch (SSLHandshakeException e6) {
                                    e = e6;
                                    fileOutputStream = fileOutputStream2;
                                    inputStream = null;
                                    long j52 = currentTimeMillis2;
                                    String str42 = "";
                                    UserTrackMethodJniBridge.addUtRecord("100168", 4, 0, "", 0L, e.getMessage(), str, "", str42, "");
                                    if (inputStream != null) {
                                    }
                                    if (fileOutputStream != null) {
                                    }
                                    disconnect(defaultURLConnection);
                                    currentTimeMillis = System.currentTimeMillis();
                                    currentTimeMillis2 = str42;
                                    if (C0113.m359()) {
                                    }
                                    return false;
                                } catch (Throwable th6) {
                                    th = th6;
                                    fileOutputStream = fileOutputStream2;
                                    inputStream = null;
                                    long j62 = currentTimeMillis2;
                                    String str52 = "";
                                    UserTrackMethodJniBridge.addUtRecord("100168", 5, 0, "", 0L, th.getMessage(), str, "", str52, "");
                                    if (inputStream != null) {
                                    }
                                    if (fileOutputStream != null) {
                                    }
                                    disconnect(defaultURLConnection);
                                    currentTimeMillis = System.currentTimeMillis();
                                    currentTimeMillis2 = str52;
                                    if (C0113.m359()) {
                                    }
                                    return false;
                                }
                            } catch (UnknownHostException e7) {
                                e = e7;
                                inputStream = inputStream2;
                                fileOutputStream = fileOutputStream2;
                                long j422 = currentTimeMillis2;
                                str3 = "";
                                UserTrackMethodJniBridge.addUtRecord("100168", 3, 0, "", 0L, e.getMessage(), str, "", str3, "");
                                if (inputStream != null) {
                                }
                                if (fileOutputStream != null) {
                                }
                                disconnect(defaultURLConnection);
                                long currentTimeMillis422 = System.currentTimeMillis();
                                currentTimeMillis2 = str3;
                                if (C0113.m359()) {
                                }
                                return false;
                            } catch (SSLHandshakeException e8) {
                                e = e8;
                                inputStream = inputStream2;
                                fileOutputStream = fileOutputStream2;
                                long j522 = currentTimeMillis2;
                                String str422 = "";
                                UserTrackMethodJniBridge.addUtRecord("100168", 4, 0, "", 0L, e.getMessage(), str, "", str422, "");
                                if (inputStream != null) {
                                }
                                if (fileOutputStream != null) {
                                }
                                disconnect(defaultURLConnection);
                                currentTimeMillis = System.currentTimeMillis();
                                currentTimeMillis2 = str422;
                                if (C0113.m359()) {
                                }
                                return false;
                            } catch (Throwable th7) {
                                th = th7;
                                inputStream = inputStream2;
                                fileOutputStream = fileOutputStream2;
                                long j622 = currentTimeMillis2;
                                String str522 = "";
                                UserTrackMethodJniBridge.addUtRecord("100168", 5, 0, "", 0L, th.getMessage(), str, "", str522, "");
                                if (inputStream != null) {
                                }
                                if (fileOutputStream != null) {
                                }
                                disconnect(defaultURLConnection);
                                currentTimeMillis = System.currentTimeMillis();
                                currentTimeMillis2 = str522;
                                if (C0113.m359()) {
                                }
                                return false;
                            }
                        } catch (UnknownHostException e9) {
                            e = e9;
                            inputStream = inputStream2;
                            fileOutputStream = null;
                        } catch (SSLHandshakeException e10) {
                            e = e10;
                            inputStream = inputStream2;
                            fileOutputStream = null;
                        } catch (Throwable th8) {
                            th = th8;
                            inputStream = inputStream2;
                            fileOutputStream = null;
                        }
                    } catch (UnknownHostException e11) {
                        e = e11;
                        fileOutputStream = null;
                        inputStream = null;
                        long j4222 = currentTimeMillis2;
                        str3 = "";
                        UserTrackMethodJniBridge.addUtRecord("100168", 3, 0, "", 0L, e.getMessage(), str, "", str3, "");
                        if (inputStream != null) {
                        }
                        if (fileOutputStream != null) {
                        }
                        disconnect(defaultURLConnection);
                        long currentTimeMillis4222 = System.currentTimeMillis();
                        currentTimeMillis2 = str3;
                        if (C0113.m359()) {
                        }
                        return false;
                    } catch (SSLHandshakeException e12) {
                        e = e12;
                        fileOutputStream = null;
                        inputStream = null;
                        long j5222 = currentTimeMillis2;
                        String str4222 = "";
                        UserTrackMethodJniBridge.addUtRecord("100168", 4, 0, "", 0L, e.getMessage(), str, "", str4222, "");
                        if (inputStream != null) {
                        }
                        if (fileOutputStream != null) {
                        }
                        disconnect(defaultURLConnection);
                        currentTimeMillis = System.currentTimeMillis();
                        currentTimeMillis2 = str4222;
                        if (C0113.m359()) {
                        }
                        return false;
                    } catch (Throwable th9) {
                        th = th9;
                        fileOutputStream = null;
                        inputStream = null;
                        long j6222 = currentTimeMillis2;
                        String str5222 = "";
                        UserTrackMethodJniBridge.addUtRecord("100168", 5, 0, "", 0L, th.getMessage(), str, "", str5222, "");
                        if (inputStream != null) {
                        }
                        if (fileOutputStream != null) {
                        }
                        disconnect(defaultURLConnection);
                        currentTimeMillis = System.currentTimeMillis();
                        currentTimeMillis2 = str5222;
                        if (C0113.m359()) {
                        }
                        return false;
                    }
                }
            } catch (Throwable th10) {
                th = th10;
                j = currentTimeMillis2;
                if (inputStream != null) {
                }
                if (fileOutputStream != null) {
                }
                disconnect(defaultURLConnection);
                long currentTimeMillis5222 = System.currentTimeMillis();
                if (C0113.m359()) {
                }
                throw th;
            }
        } catch (UnknownHostException e13) {
            e = e13;
            i = 0;
        } catch (SSLHandshakeException e14) {
            e = e14;
            i = 0;
        } catch (Throwable th11) {
            th = th11;
            i = 0;
        }
    }

    private static URLConnection getDefaultURLConnection(String str, int i, int i2, String str2) {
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

    private static int getResponseCode(URLConnection uRLConnection) throws IOException {
        return uRLConnection instanceof HttpsURLConnection ? ((HttpsURLConnection) uRLConnection).getResponseCode() : ((HttpURLConnection) uRLConnection).getResponseCode();
    }
}
