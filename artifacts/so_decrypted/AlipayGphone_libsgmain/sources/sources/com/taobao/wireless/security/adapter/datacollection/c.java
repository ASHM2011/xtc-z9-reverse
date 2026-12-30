package com.taobao.wireless.security.adapter.datacollection;

import android.annotation.TargetApi;
import android.app.UiModeManager;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Paint;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class c {
    private static Context a;
    private static String b;
    private static String c;
    private static String d;
    private static long e;

    public static String a() {
        Context context = a;
        if (context == null) {
            return "";
        }
        try {
            new DisplayMetrics();
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            return String.valueOf(Math.min(i, i2)) + "*" + String.valueOf(Math.max(i, i2));
        } catch (Exception unused) {
            return "";
        }
    }

    public static String a(double d2) {
        return new DecimalFormat("#.##").format(d2);
    }

    private static String a(File file) {
        if (file != null) {
            StatFs statFs = new StatFs(file.getPath());
            if (Build.VERSION.SDK_INT >= 18) {
                try {
                    Long l = (Long) statFs.getClass().getDeclaredMethod("getTotalBytes", new Class[0]).invoke(statFs, new Object[0]);
                    if (l != null) {
                        return l.toString();
                    }
                    return null;
                } catch (Throwable unused) {
                    return null;
                }
            }
            long blockSize = statFs.getBlockSize();
            long blockCount = statFs.getBlockCount();
            return (blockCount * blockSize) + "";
        }
        return null;
    }

    private static synchronized void a(int i) {
        Intent registerReceiver;
        synchronized (c.class) {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                if (e == 0 || currentTimeMillis - e >= 10000 || ((i != 1 || b == null) && ((i != 2 || c == null) && (i != 3 || d == null)))) {
                    e = currentTimeMillis;
                    Context context = a;
                    if (context != null && (registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) != null) {
                        b = registerReceiver.getIntExtra("level", -1) + "";
                        c = registerReceiver.getIntExtra("voltage", -1) + "";
                        d = registerReceiver.getIntExtra("temperature", -1) + "";
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(Context context) {
        if (context == null || a != null) {
            return;
        }
        a = context;
    }

    public static String b() {
        Context context = a;
        if (context == null) {
            return "";
        }
        try {
            new DisplayMetrics();
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            return String.valueOf(i + "*" + i2);
        } catch (Exception unused) {
            return "";
        }
    }

    private static String b(File file) {
        if (file != null) {
            StatFs statFs = new StatFs(file.getPath());
            if (Build.VERSION.SDK_INT >= 18) {
                try {
                    Long l = (Long) statFs.getClass().getDeclaredMethod("getAvailableBytes", new Class[0]).invoke(statFs, new Object[0]);
                    if (l != null) {
                        return l.toString();
                    }
                    return null;
                } catch (Throwable unused) {
                    return null;
                }
            }
            long availableBlocks = statFs.getAvailableBlocks();
            long blockCount = statFs.getBlockCount();
            return (blockCount * availableBlocks) + "";
        }
        return null;
    }

    public static boolean b(Context context) {
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String c() {
        int i;
        int i2;
        Context context = a;
        if (context == null) {
            return "";
        }
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            float f = displayMetrics.xdpi;
            float f2 = displayMetrics.ydpi;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 < 14 || i3 >= 17) {
                if (i3 >= 17) {
                    defaultDisplay.getRealMetrics(displayMetrics);
                }
                i = displayMetrics.widthPixels;
                i2 = displayMetrics.heightPixels;
            } else {
                Method method = Display.class.getMethod("getRawWidth", new Class[0]);
                Method method2 = Display.class.getMethod("getRawHeight", new Class[0]);
                int intValue = ((Integer) method.invoke(defaultDisplay, new Object[0])).intValue();
                int intValue2 = ((Integer) method2.invoke(defaultDisplay, new Object[0])).intValue();
                i = intValue;
                i2 = intValue2;
            }
            float refreshRate = defaultDisplay.getRefreshRate();
            return a(i / f) + "*" + a(i2 / f2) + "*" + Float.toString(refreshRate);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean c(Context context) {
        try {
            return context.getPackageManager().hasSystemFeature("android.hardware.type.television");
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
        if (r4 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
        if (r4 == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
        return r2 + "";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String d() {
        BufferedReader bufferedReader;
        long j = 0;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8);
            try {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    readLine = null;
                }
                if (readLine != null) {
                    j = Integer.parseInt(readLine.substring(readLine.indexOf(58) + 1, readLine.indexOf(107)).trim());
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                th = th;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Exception unused3) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    public static boolean d(Context context) {
        try {
            return ((UiModeManager) context.getSystemService("uimode")).getCurrentModeType() == 4;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String e() {
        try {
            File dataDirectory = Environment.getDataDirectory();
            if (dataDirectory == null || dataDirectory.getAbsolutePath().length() == 0) {
                return null;
            }
            return a(dataDirectory);
        } catch (Throwable unused) {
        }
        return null;
    }

    public static String f() {
        try {
            File dataDirectory = Environment.getDataDirectory();
            if (dataDirectory == null || dataDirectory.getAbsolutePath().length() == 0) {
                return null;
            }
            return b(dataDirectory);
        } catch (Throwable unused) {
        }
        return null;
    }

    public static String g() {
        File externalStorageDirectory;
        try {
            if (!"mounted".equals(Environment.getExternalStorageState()) || (externalStorageDirectory = Environment.getExternalStorageDirectory()) == null || externalStorageDirectory.getAbsolutePath().length() == 0) {
                return null;
            }
            return a(externalStorageDirectory);
        } catch (Throwable unused) {
        }
        return null;
    }

    public static String h() {
        a(1);
        String str = b;
        return str == null ? "-1" : str;
    }

    public static String i() {
        a(2);
        String str = c;
        return str == null ? "-1" : str;
    }

    public static String j() {
        a(3);
        String str = d;
        return str == null ? "-1" : str;
    }

    @TargetApi(3)
    public static String k() {
        try {
            String string = Settings.Secure.getString(a.getContentResolver(), "android_id");
            return string != null ? string.trim() : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static String l() {
        return a == null ? "" : Float.toString(new Paint().getTextSize());
    }

    public static String m() {
        try {
            DisplayMetrics displayMetrics = a.getResources().getDisplayMetrics();
            return "" + displayMetrics.densityDpi;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String n() {
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            String address = defaultAdapter != null ? defaultAdapter.getAddress() : null;
            return address != null ? address.trim() : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static String o() {
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            String name = defaultAdapter != null ? defaultAdapter.getName() : null;
            return name != null ? name.trim() : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static String p() {
        return b(a) ? "Tablet" : (c(a) || d(a)) ? "TV" : "Phone";
    }
}
