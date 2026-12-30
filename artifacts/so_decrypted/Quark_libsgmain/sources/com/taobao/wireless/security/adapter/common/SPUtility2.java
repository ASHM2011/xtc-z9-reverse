package com.taobao.wireless.security.adapter.common;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.reflect.Method;
import org.json.JSONObject;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class SPUtility2 {

    /* renamed from: а  reason: contains not printable characters */
    private static final String f556 = ".com.taobao.dp";

    /* renamed from: б  reason: contains not printable characters */
    private static final String f557 = "SGMANAGER_DATA";

    /* renamed from: в  reason: contains not printable characters */
    private static final String f558 = "SGMANAGER_DATA2";

    /* renamed from: г  reason: contains not printable characters */
    private static final String f559 = "sp.lock";

    /* renamed from: д  reason: contains not printable characters */
    private static Context f560 = null;

    /* renamed from: е  reason: contains not printable characters */
    private static C0104 f561 = null;

    /* renamed from: ж  reason: contains not printable characters */
    private static final int f562 = 1;

    /* renamed from: з  reason: contains not printable characters */
    private static final int f563 = 2;

    /* renamed from: и  reason: contains not printable characters */
    private static final int f564 = 3;

    /* renamed from: й  reason: contains not printable characters */
    private static final int f565 = 4;

    /* renamed from: к  reason: contains not printable characters */
    private static final int f566 = 5;

    /* renamed from: л  reason: contains not printable characters */
    private static final int f567 = 6;

    /* renamed from: м  reason: contains not printable characters */
    private static final int f568 = 0;

    /* renamed from: н  reason: contains not printable characters */
    private static final int f569 = 1;

    /* renamed from: ё  reason: contains not printable characters */
    private static final int f570 = 0;

    public static String getTempFile(String str) throws IOException {
        String rootDir = rootDir();
        if (rootDir != null) {
            File file = new File(rootDir, str);
            return (file.exists() || file.createNewFile()) ? file.getAbsolutePath() : "";
        }
        return "";
    }

    public static void init(Context context) {
        if (context != null) {
            f560 = context;
            f561 = new C0104(context, f559);
        }
    }

    public static String read(String str) {
        String str2;
        str2 = "";
        if (m305(1)) {
            String tempFile = getTempFile(str);
            synchronized (SPUtility2.class) {
                str2 = f561.m326() ? m306(tempFile, true) : "";
                f561.m327();
            }
            return str2;
        }
        return "";
    }

    public static String readFromSPUnified(String str, String str2, String str3) {
        C0104 c0104;
        String m308;
        if (str2 != null && str2.length() > 0 && str != null && str.length() > 0) {
            synchronized (SPUtility2.class) {
                try {
                    if (f561.m326() && (m308 = m308(str, str2, str3)) != null) {
                        if (m308.length() > 0) {
                            str3 = m308;
                        }
                    }
                    c0104 = f561;
                } catch (Exception unused) {
                    c0104 = f561;
                } catch (Throwable th) {
                    f561.m327();
                    throw th;
                }
                c0104.m327();
            }
        }
        return str3;
    }

    public static String readSS(Context context, String str) {
        if (context != null) {
            try {
                if ((Build.VERSION.SDK_INT < 23 || context.getApplicationInfo().targetSdkVersion < 23) && str != null && str.length() > 0) {
                    synchronized (SPUtility2.class) {
                        r0 = f561.m326() ? Settings.System.getString(context.getContentResolver(), str) : null;
                        f561.m327();
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return r0;
    }

    public static boolean removeFromSPUnified(String str, String str2, boolean z) {
        if (str2 == null || str2.length() <= 0 || str == null || str.length() <= 0) {
            return false;
        }
        synchronized (SPUtility2.class) {
            if (!f561.m326()) {
                f561.m327();
                return false;
            }
            boolean m309 = m309(str, str2);
            f561.m327();
            return m309;
        }
    }

    public static String rootDir() {
        try {
            if ("mounted".equals(Environment.getExternalStorageState())) {
                File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/" + f556);
                if (file.exists() || file.mkdir()) {
                    return file.getAbsolutePath();
                }
                return null;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static int saveToFileUnifiedForNative(String str, String str2, String str3, boolean z) {
        int i = 1;
        if (str2 != null && str2.length() > 0 && str != null && str.length() > 0) {
            synchronized (SPUtility2.class) {
                if (f561.m326()) {
                    i = m312(f558, str + "_" + str2, str3);
                }
                f561.m327();
            }
        }
        return i;
    }

    public static boolean saveToSPUnified(String str, String str2, String str3, boolean z) {
        return saveToFileUnifiedForNative(str, str2, str3, z) == 0;
    }

    public static void write(String str, String str2) {
        String tempFile;
        try {
            if (m305(0) && (tempFile = getTempFile(str)) != null && tempFile.length() > 0) {
                synchronized (SPUtility2.class) {
                    if (f561.m326()) {
                        m311(tempFile, str2, false);
                    }
                    f561.m327();
                }
            }
        } catch (IOException unused) {
        }
    }

    public static boolean writeSS(Context context, String str, String str2) {
        if (context != null) {
            try {
                if ((Build.VERSION.SDK_INT < 23 || context.getApplicationInfo().targetSdkVersion < 23) && str != null && str.length() > 0) {
                    synchronized (SPUtility2.class) {
                        r0 = f561.m326() ? Settings.System.putString(context.getContentResolver(), str, str2) : false;
                        f561.m327();
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return r0;
    }

    /* renamed from: а  reason: contains not printable characters */
    private static boolean m305(int i) {
        Context context = f560;
        if (Build.VERSION.SDK_INT >= 23) {
            if (context == null) {
                return false;
            }
            try {
                if (context.getApplicationInfo().targetSdkVersion < 23) {
                    return true;
                }
                try {
                    Method method = Context.class.getMethod("checkSelfPermission", String.class);
                    if (method != null) {
                        if (((Integer) method.invoke(context, i == 0 ? "android.permission.WRITE_EXTERNAL_STORAGE" : "android.permission.READ_EXTERNAL_STORAGE")).intValue() == 0) {
                            return true;
                        }
                    }
                } catch (Throwable unused) {
                }
                return false;
            } catch (Throwable unused2) {
                return true;
            }
        }
        return true;
    }

    /* renamed from: б  reason: contains not printable characters */
    private static String m306(String str, boolean z) throws IOException {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(str))));
        String readLine = bufferedReader.readLine();
        if (readLine == null) {
            readLine = "";
        }
        sb.append(readLine);
        if (!z) {
            while (true) {
                String readLine2 = bufferedReader.readLine();
                if (readLine2 == null) {
                    break;
                }
                sb.append(readLine2);
            }
        }
        bufferedReader.close();
        return sb.toString();
    }

    /* renamed from: в  reason: contains not printable characters */
    private static JSONObject m307(String str) {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(f560.getFilesDir().getAbsolutePath() + File.separator + str))));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        bufferedReader.close();
                        return new JSONObject(sb.toString());
                    }
                    sb.append(readLine);
                }
            } catch (Exception unused) {
                if (bufferedReader == null) {
                    return null;
                }
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                    return null;
                }
            } catch (Throwable unused3) {
                if (bufferedReader == null) {
                    return null;
                }
                bufferedReader.close();
            }
        } catch (Exception unused4) {
            bufferedReader = null;
        } catch (Throwable unused5) {
            bufferedReader = null;
        }
    }

    /* renamed from: г  reason: contains not printable characters */
    private static String m308(String str, String str2, String str3) {
        if (str2 == null || str2.length() <= 0 || str == null || str.length() <= 0) {
            return str3;
        }
        try {
            String str4 = str + "_" + str2;
            JSONObject m307 = m307(f558);
            return m307 != null ? m307.getString(str4) : str3;
        } catch (Throwable unused) {
            return str3;
        }
    }

    /* renamed from: д  reason: contains not printable characters */
    private static boolean m309(String str, String str2) {
        Context context = f560;
        if (context == null || str2 == null || str2.length() <= 0 || str == null || str.length() <= 0) {
            return false;
        }
        try {
            String str3 = str + "_" + str2;
            JSONObject m307 = m307(f558);
            if (m307 != null) {
                m307.remove(str3);
                return m310(context, f558, m307.toString()) == 0;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: е  reason: contains not printable characters */
    private static int m310(Context context, String str, String str2) {
        OutputStreamWriter outputStreamWriter = null;
        try {
            String absolutePath = context.getFilesDir().getAbsolutePath();
            if (absolutePath != null && absolutePath.length() > 0) {
                File file = new File(absolutePath + File.separator + str + ".tmp");
                StringBuilder sb = new StringBuilder();
                sb.append(absolutePath);
                sb.append(File.separator);
                sb.append(str);
                File file2 = new File(sb.toString());
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(file));
                try {
                    outputStreamWriter2.write(str2);
                    outputStreamWriter2.close();
                    file2.delete();
                    if (file.renameTo(file2)) {
                        return 0;
                    }
                    return f566;
                } catch (Exception unused) {
                    outputStreamWriter = outputStreamWriter2;
                    if (outputStreamWriter != null) {
                        try {
                            outputStreamWriter.close();
                            return f567;
                        } catch (Exception unused2) {
                            return f567;
                        }
                    }
                    return f567;
                } catch (Throwable th) {
                    outputStreamWriter = outputStreamWriter2;
                    th = th;
                    if (outputStreamWriter != null) {
                        try {
                            outputStreamWriter.close();
                        } catch (Exception unused3) {
                        }
                    }
                    throw th;
                }
            }
            return 4;
        } catch (Exception unused4) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: ж  reason: contains not printable characters */
    private static void m311(String str, String str2, boolean z) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(new File(str), z);
        fileOutputStream.write(str2.getBytes());
        fileOutputStream.flush();
        fileOutputStream.close();
    }

    /* renamed from: ё  reason: contains not printable characters */
    private static int m312(String str, String str2, String str3) {
        Context context = f560;
        if (str2 != null && str2.length() > 0 && str != null && str.length() > 0) {
            try {
                JSONObject m307 = m307(str);
                if (m307 == null) {
                    m307 = new JSONObject();
                }
                m307.put(str2, str3);
                return m310(context, str, m307.toString());
            } catch (Throwable unused) {
            }
        }
        return 2;
    }
}
