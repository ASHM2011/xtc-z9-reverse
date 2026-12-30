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
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class SPUtility2 {
    private static Context a;
    private static e b;

    private static int a(Context context, String str, String str2) {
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
                    return file.renameTo(file2) ? 0 : 5;
                } catch (Exception unused) {
                    outputStreamWriter = outputStreamWriter2;
                    if (outputStreamWriter != null) {
                        try {
                            outputStreamWriter.close();
                        } catch (Exception unused2) {
                        }
                    }
                    return 6;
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

    private static int a(String str, String str2, String str3) {
        Context context = a;
        if (str2 == null || str2.length() <= 0 || str == null || str.length() <= 0) {
            return 2;
        }
        try {
            JSONObject a2 = a(str);
            if (a2 == null) {
                a2 = new JSONObject();
            }
            a2.put(str2, str3);
            return a(context, str, a2.toString());
        } catch (Throwable unused) {
            return 2;
        }
    }

    private static String a(String str, boolean z) throws IOException {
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

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
        if (r5 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
        if (r5 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static JSONObject a(String str) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(a.getFilesDir().getAbsolutePath() + File.separator + str))));
        } catch (Exception unused) {
            bufferedReader = null;
        } catch (Throwable th) {
            th = th;
        }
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
        } catch (Exception unused2) {
        } catch (Throwable unused3) {
        }
    }

    private static void a(String str, String str2, boolean z) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(new File(str), z);
        fileOutputStream.write(str2.getBytes());
        fileOutputStream.flush();
        fileOutputStream.close();
    }

    private static boolean a(int i) {
        Context context = a;
        if (Build.VERSION.SDK_INT >= 23 && context.getApplicationInfo().targetSdkVersion >= 23) {
            if (context == null) {
                return false;
            }
            try {
                Method method = Context.class.getMethod("checkSelfPermission", String.class);
                if (method == null) {
                    return false;
                }
                if (((Integer) method.invoke(context, i == 0 ? "android.permission.WRITE_EXTERNAL_STORAGE" : "android.permission.READ_EXTERNAL_STORAGE")).intValue() != 0) {
                    return false;
                }
            } catch (Throwable unused) {
                return false;
            }
        }
        return true;
    }

    private static boolean a(String str, String str2) {
        Context context = a;
        if (context == null || str2 == null || str2.length() <= 0 || str == null || str.length() <= 0) {
            return false;
        }
        try {
            String str3 = str + "_" + str2;
            JSONObject a2 = a("SGMANAGER_DATA2");
            if (a2 != null) {
                a2.remove(str3);
                return a(context, "SGMANAGER_DATA2", a2.toString()) == 0;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static String b(String str, String str2, String str3) {
        if (str2 == null || str2.length() <= 0 || str == null || str.length() <= 0) {
            return str3;
        }
        try {
            String str4 = str + "_" + str2;
            JSONObject a2 = a("SGMANAGER_DATA2");
            return a2 != null ? a2.getString(str4) : str3;
        } catch (Throwable unused) {
            return str3;
        }
    }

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
            a = context;
            b = new e(context, "sp.lock");
        }
    }

    public static String read(String str) {
        String str2 = "";
        try {
            if (a(1)) {
                String tempFile = getTempFile(str);
                synchronized (SPUtility2.class) {
                    try {
                        String a2 = b.a() ? a(tempFile, true) : "";
                        try {
                            b.b();
                            return a2;
                        } catch (Throwable th) {
                            str2 = a2;
                            throw th;
                        }
                    }
                }
            }
            return "";
        } catch (IOException unused) {
            return str2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0026, code lost:
        if (r3.length() > 0) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String readFromSPUnified(String str, String str2, String str3) {
        if (str2 == null || str2.length() <= 0 || str == null || str.length() <= 0) {
            return str3;
        }
        synchronized (SPUtility2.class) {
            try {
                if (b.a() && (r3 = b(str, str2, str3)) != null) {
                }
                String str4 = str3;
                b.b();
                str3 = str4;
            } catch (Exception unused) {
                b.b();
            } catch (Throwable th) {
                b.b();
                throw th;
            }
        }
        return str3;
    }

    public static String readSS(Context context, String str) {
        String string;
        if (context != null) {
            try {
                if ((Build.VERSION.SDK_INT < 23 || context.getApplicationInfo().targetSdkVersion < 23) && str != null && str.length() > 0) {
                    synchronized (SPUtility2.class) {
                        try {
                            string = b.a() ? Settings.System.getString(context.getContentResolver(), str) : null;
                        } finally {
                            b.b();
                        }
                    }
                    return string;
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static boolean removeFromSPUnified(String str, String str2, boolean z) {
        if (str2 == null || str2.length() <= 0 || str == null || str.length() <= 0) {
            return false;
        }
        synchronized (SPUtility2.class) {
            if (!b.a()) {
                b.b();
                return false;
            }
            boolean a2 = a(str, str2);
            b.b();
            return a2;
        }
    }

    public static String rootDir() {
        try {
            if ("mounted".equals(Environment.getExternalStorageState())) {
                File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/.com.taobao.dp");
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
        if (str2 == null || str2.length() <= 0 || str == null || str.length() <= 0) {
            return 1;
        }
        synchronized (SPUtility2.class) {
            if (b.a()) {
                i = a("SGMANAGER_DATA2", str + "_" + str2, str3);
            }
            b.b();
        }
        return i;
    }

    public static boolean saveToSPUnified(String str, String str2, String str3, boolean z) {
        return saveToFileUnifiedForNative(str, str2, str3, z) == 0;
    }

    public static void write(String str, String str2) {
        String tempFile;
        try {
            if (a(0) && (tempFile = getTempFile(str)) != null && tempFile.length() > 0) {
                synchronized (SPUtility2.class) {
                    if (b.a()) {
                        a(tempFile, str2, false);
                    }
                    b.b();
                }
            }
        } catch (IOException unused) {
        }
    }

    public static boolean writeSS(Context context, String str, String str2) {
        boolean putString;
        if (context != null) {
            try {
                if ((Build.VERSION.SDK_INT < 23 || context.getApplicationInfo().targetSdkVersion < 23) && str != null && str.length() > 0) {
                    synchronized (SPUtility2.class) {
                        try {
                            putString = b.a() ? Settings.System.putString(context.getContentResolver(), str, str2) : false;
                        } finally {
                            b.b();
                        }
                    }
                    return putString;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
