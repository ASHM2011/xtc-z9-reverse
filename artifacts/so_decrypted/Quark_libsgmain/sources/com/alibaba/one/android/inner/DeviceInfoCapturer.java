package com.alibaba.one.android.inner;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.os.Parcel;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import com.alibaba.one.sdk.c;
import com.alibaba.one.sdk.e;
import com.alibaba.one.sdk.f;
import com.alibaba.one.sdk.g;
import com.alibaba.wireless.security.mainplugin.SecurityGuardMainPlugin;
import com.alibaba.wireless.security.middletierplugin.open.fc.C0032;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.regex.Pattern;
import а.а.а.а.а.и.C0127;
@SuppressLint({"MissingPermission"})
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class DeviceInfoCapturer {
    public static ClassLoader a = null;
    private static Context b = null;
    private static TelephonyManager c = null;
    private static WifiManager d = null;
    private static volatile String e = null;
    private static volatile String f = null;
    private static volatile boolean g = false;
    private static Map<Integer, String> h = new HashMap();
    private static Map<Integer, Integer> i = new HashMap();
    private static final List<Integer> j = Arrays.asList(0, 1, 2, 13, 11, 15, 16, 12, 18, 25, 26, 27, 28, 24);
    private static final List<Integer> k = Arrays.asList(25, 26, 27, 28);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public class a implements FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            return Pattern.matches("cpu[0-9]+", file.getName());
        }
    }

    private static String a(boolean z) {
        WindowManager windowManager = (WindowManager) b.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (!z) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        } else if (Build.VERSION.SDK_INT >= 17) {
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        }
        return displayMetrics.widthPixels + "*" + displayMetrics.heightPixels;
    }

    private static String b() {
        Context context = b;
        try {
            String str = (String) Class.forName("com.ut.device.UTDevice").getMethod("getUtdid", Context.class).invoke(null, context);
            if (str != null) {
                if (!str.isEmpty()) {
                    if (str.contains("?")) {
                    }
                    return str;
                }
            }
            String str2 = (String) Class.forName("com.ta.utdid2.device.UTDevice").getMethod("getUtdid", Context.class).invoke(null, context);
            try {
                if (str2.contains("?")) {
                    return "";
                }
            } catch (Exception unused) {
            }
            return str2;
        } catch (Exception unused2) {
            return "";
        }
    }

    private static String c() {
        try {
            return g.a(b);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String d() {
        try {
            String string = Settings.Secure.getString(b.getContentResolver(), "android_id");
            return string != null ? string.trim() : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static String doCommandForString(int i2) {
        if (j.contains(Integer.valueOf(i2))) {
            String str = h.get(Integer.valueOf(i2));
            Integer num = i.get(Integer.valueOf(i2));
            int i3 = k.contains(Integer.valueOf(i2)) ? 2 : 1;
            if (str != null || (num != null && num.intValue() >= i3)) {
                return str;
            }
            i.put(Integer.valueOf(i2), Integer.valueOf(num == null ? 1 : num.intValue() + 1));
        }
        String str2 = null;
        try {
            switch (i2) {
                case 3:
                    str2 = a(false);
                    break;
                case C0032.f186 /* 4 */:
                    str2 = a(true);
                    break;
                case 5:
                    str2 = n();
                    break;
                case 6:
                    str2 = h();
                    break;
                case C0032.f187 /* 7 */:
                    str2 = i();
                    break;
                case 8:
                    str2 = k();
                    break;
                case 9:
                    str2 = j();
                    break;
                case 10:
                    str2 = l();
                    break;
                case 12:
                    str2 = f.b();
                    break;
                case 13:
                    str2 = m();
                    break;
                case C0127.f709 /* 17 */:
                    str2 = e.a();
                    break;
                case C0127.f710 /* 18 */:
                    str2 = d();
                    break;
                case C0127.f711 /* 19 */:
                    str2 = o();
                    break;
                case 20:
                    str2 = e();
                    break;
                case 21:
                    str2 = f();
                    break;
                case 22:
                    str2 = g();
                    break;
                case 23:
                    str2 = b();
                    break;
                case 24:
                    str2 = c();
                    break;
                case 25:
                    str2 = e;
                    break;
                case 26:
                    str2 = t();
                    break;
                case 27:
                    str2 = s();
                    break;
                case 28:
                    str2 = f;
                    break;
                case 29:
                    str2 = p();
                    break;
                case 30:
                    str2 = u();
                    break;
                case 31:
                    str2 = v();
                    break;
                case SecurityGuardMainPlugin.FLAG_KEEP_ALIVE_PROCESS /* 32 */:
                    str2 = f.a();
                    break;
            }
        } catch (Exception unused) {
        }
        if (j.contains(Integer.valueOf(i2)) && str2 != null) {
            h.put(Integer.valueOf(i2), str2);
        }
        return str2;
    }

    private static String e() {
        Context context = b;
        if (context != null) {
            try {
                return context.getPackageName();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    private static String f() {
        try {
            return b.getPackageManager().getPackageInfo(b.getPackageName(), 16).versionName;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String g() {
        try {
            PackageInfo packageInfo = b.getPackageManager().getPackageInfo(e(), 64);
            c.a();
            if (packageInfo == null || packageInfo.signatures == null || packageInfo.signatures.length <= 0) {
                return null;
            }
            return c.a(packageInfo.signatures[0].toCharsString());
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private static String h() {
        try {
            File[] listFiles = new File("/sys/devices/system/cpu/").listFiles(new a());
            return listFiles != null ? String.valueOf(listFiles.length) : "0";
        } catch (Throwable unused) {
            return "1";
        }
    }

    private static String i() {
        String str;
        try {
            String q = q();
            try {
                return q.length() > 0 ? q : r();
            } catch (Throwable unused) {
                return str;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static void initialize(Context context) {
        b = context;
        try {
            a = context.getApplicationContext().getClassLoader();
            c = (TelephonyManager) context.getSystemService("phone");
            d = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            e.a(b);
            Class.forName("com.alibaba.one.android.inner.OneStubCenter$OneNetworkCallback");
            Class.forName("com.alibaba.one.android.inner.OneStubCenter$OneServiceConnection");
            Class.forName("com.alibaba.one.android.inner.OneStubCenter$OneX509TrustManager");
        } catch (Throwable unused) {
        }
        f.a(b);
        final Context context2 = b;
        if (context2 != null) {
            try {
                if (("Huawei".equalsIgnoreCase(Build.BRAND) || "honor".equalsIgnoreCase(Build.BRAND)) && Build.VERSION.SDK_INT > 24) {
                    new Thread(new Runnable() { // from class: com.alibaba.one.android.inner.DeviceInfoCapturer.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(10);
                            ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.alibaba.one.android.inner.DeviceInfoCapturer.1.1
                                @Override // android.content.ServiceConnection
                                public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                                    linkedBlockingQueue.offer(iBinder);
                                    if (DeviceInfoCapturer.g) {
                                        Log.e("bindHwService", "onServiceConnected! save iBinder!");
                                    }
                                }

                                @Override // android.content.ServiceConnection
                                public final void onServiceDisconnected(ComponentName componentName) {
                                    if (DeviceInfoCapturer.g) {
                                        Log.e("bindOppoService", "onServiceDisconnected! clean iBinder!");
                                    }
                                    linkedBlockingQueue.clear();
                                }
                            };
                            Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
                            intent.setPackage("com.huawei.hwid");
                            if (!context2.bindService(intent, serviceConnection, 1)) {
                                if (DeviceInfoCapturer.g) {
                                    Log.e("bindHwService", "bindService ERROR!");
                                    return;
                                }
                                return;
                            }
                            Parcel obtain = Parcel.obtain();
                            Parcel obtain2 = Parcel.obtain();
                            String str = null;
                            try {
                                try {
                                    obtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                                    IBinder iBinder = (IBinder) linkedBlockingQueue.take();
                                    if (iBinder != null) {
                                        iBinder.transact(1, obtain, obtain2, 0);
                                        obtain2.readException();
                                        str = obtain2.readString();
                                    }
                                } catch (Exception e2) {
                                    if (DeviceInfoCapturer.g) {
                                        Log.e("bindHwService", "transact ERROR!", e2);
                                    }
                                }
                                obtain2.recycle();
                                obtain.recycle();
                                String unused2 = DeviceInfoCapturer.e = str;
                            } catch (Throwable th) {
                                obtain2.recycle();
                                obtain.recycle();
                                throw th;
                            }
                        }
                    }).start();
                }
            } catch (Throwable unused2) {
            }
        }
        final Context context3 = b;
        if (context3 != null) {
            try {
                if ("Oppo".equalsIgnoreCase(Build.BRAND) || "Realme".equalsIgnoreCase(Build.BRAND) || "OnePlus".equalsIgnoreCase(Build.BRAND)) {
                    new Thread(new Runnable() { // from class: com.alibaba.one.android.inner.DeviceInfoCapturer.2
                        /* JADX WARN: Can't wrap try/catch for region: R(8:(4:13|14|15|(14:17|(1:19)|20|21|22|(1:24)|25|26|27|(2:29|30)|32|(1:34)|35|36))|26|27|(0)|32|(0)|35|36) */
                        /* JADX WARN: Code restructure failed: missing block: B:42:0x00ec, code lost:
                            r0 = move-exception;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:44:0x00f1, code lost:
                            if (com.alibaba.one.android.inner.DeviceInfoCapturer.g != false) goto L41;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:45:0x00f3, code lost:
                            android.util.Log.e("bindOppoService", "transact ERROR!", r0);
                         */
                        /* JADX WARN: Removed duplicated region for block: B:34:0x00b1  */
                        /* JADX WARN: Removed duplicated region for block: B:38:0x00de A[Catch: all -> 0x00ea, Exception -> 0x00ec, TRY_LEAVE, TryCatch #0 {Exception -> 0x00ec, blocks: (B:36:0x00c8, B:38:0x00de), top: B:57:0x00c8, outer: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:48:0x0104  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            Signature[] signatureArr;
                            String str;
                            Parcel obtain;
                            Parcel obtain2;
                            IBinder iBinder;
                            MessageDigest messageDigest;
                            final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(10);
                            ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.alibaba.one.android.inner.DeviceInfoCapturer.2.1
                                @Override // android.content.ServiceConnection
                                public final void onServiceConnected(ComponentName componentName, IBinder iBinder2) {
                                    linkedBlockingQueue.offer(iBinder2);
                                    if (DeviceInfoCapturer.g) {
                                        Log.e("bindOppoService", "onServiceConnected! save iBinder!");
                                    }
                                }

                                @Override // android.content.ServiceConnection
                                public final void onServiceDisconnected(ComponentName componentName) {
                                    if (DeviceInfoCapturer.g) {
                                        Log.e("bindOppoService", "onServiceDisconnected! clean iBinder!");
                                    }
                                    linkedBlockingQueue.clear();
                                }
                            };
                            Intent intent = new Intent();
                            intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
                            intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
                            if (!context3.bindService(intent, serviceConnection, 1)) {
                                if (DeviceInfoCapturer.g) {
                                    Log.e("bindOppoService", "bindService ERROR!");
                                    return;
                                }
                                return;
                            }
                            String packageName = context3.getPackageName();
                            if (DeviceInfoCapturer.g) {
                                Log.e("bindOppoService", "in getOaid. packageName + ".concat(String.valueOf(packageName)));
                            }
                            String str2 = null;
                            try {
                                signatureArr = context3.getPackageManager().getPackageInfo(packageName, 64).signatures;
                            } catch (PackageManager.NameNotFoundException e2) {
                                if (DeviceInfoCapturer.g) {
                                    Log.e("bindOppoService", "GET_SIGNATURES ERROR!", e2);
                                }
                                signatureArr = null;
                            }
                            try {
                                if (signatureArr != null && signatureArr.length > 0) {
                                    byte[] byteArray = signatureArr[0].toByteArray();
                                    try {
                                        messageDigest = MessageDigest.getInstance("SHA1");
                                    } catch (NoSuchAlgorithmException e3) {
                                        if (DeviceInfoCapturer.g) {
                                            Log.e("bindOppoService", "SHA1 ERROR!", e3);
                                        }
                                    }
                                    if (messageDigest != null) {
                                        byte[] digest = messageDigest.digest(byteArray);
                                        StringBuilder sb = new StringBuilder();
                                        for (byte b2 : digest) {
                                            sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
                                        }
                                        str = sb.toString();
                                        if (DeviceInfoCapturer.g) {
                                            Log.e("bindOppoService", "in getOaid. sha1 + ".concat(String.valueOf(str)));
                                        }
                                        obtain = Parcel.obtain();
                                        obtain2 = Parcel.obtain();
                                        obtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                                        obtain.writeString(packageName);
                                        obtain.writeString(str);
                                        obtain.writeString("OUID");
                                        iBinder = (IBinder) linkedBlockingQueue.take();
                                        if (iBinder != null) {
                                            iBinder.transact(1, obtain, obtain2, 0);
                                            obtain2.readException();
                                            str2 = obtain2.readString();
                                        }
                                        obtain2.recycle();
                                        obtain.recycle();
                                        if (TextUtils.isEmpty(str2)) {
                                            str2 = "";
                                        }
                                        String unused3 = DeviceInfoCapturer.f = str2;
                                        return;
                                    }
                                }
                                obtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                                obtain.writeString(packageName);
                                obtain.writeString(str);
                                obtain.writeString("OUID");
                                iBinder = (IBinder) linkedBlockingQueue.take();
                                if (iBinder != null) {
                                }
                                obtain2.recycle();
                                obtain.recycle();
                                if (TextUtils.isEmpty(str2)) {
                                }
                                String unused32 = DeviceInfoCapturer.f = str2;
                                return;
                            } catch (Throwable th) {
                                obtain2.recycle();
                                obtain.recycle();
                                throw th;
                            }
                            str = null;
                            if (DeviceInfoCapturer.g) {
                            }
                            obtain = Parcel.obtain();
                            obtain2 = Parcel.obtain();
                        }
                    }).start();
                }
            } catch (Throwable unused3) {
            }
        }
        UserTrackBridge.init(b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0035, code lost:
        if (r1 == null) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String j() {
        BufferedReader bufferedReader;
        String str = "0";
        FileReader fileReader = null;
        try {
            FileReader fileReader2 = new FileReader("/proc/meminfo");
            try {
                bufferedReader = new BufferedReader(fileReader2, 8192);
            } catch (Throwable unused) {
                bufferedReader = null;
            }
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    String[] split = readLine.split("\\s+");
                    if (split.length > 1) {
                        str = split[1];
                    }
                }
                try {
                    fileReader2.close();
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                fileReader = fileReader2;
                if (fileReader != null) {
                    try {
                        fileReader.close();
                    } catch (Throwable unused4) {
                    }
                }
            }
        } catch (Throwable unused5) {
            bufferedReader = null;
        }
        try {
            bufferedReader.close();
        } catch (Throwable unused6) {
            return str;
        }
    }

    private static String k() {
        long j2;
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            j2 = statFs.getBlockCount() * statFs.getBlockSize();
        } catch (Throwable unused) {
            j2 = 0;
        }
        return String.valueOf(j2);
    }

    private static String l() {
        long j2 = 0;
        try {
            if ("mounted".equals(Environment.getExternalStorageState())) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                j2 = statFs.getBlockSize() * statFs.getBlockCount();
            }
        } catch (Throwable unused) {
        }
        return String.valueOf(j2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
        if (r1.hasTransport(3) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
        r0 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009f, code lost:
        if (r5 != 9) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051 A[Catch: all -> 0x0078, TryCatch #1 {all -> 0x0078, blocks: (B:11:0x002e, B:19:0x003e, B:21:0x0051, B:23:0x005f, B:25:0x0069, B:28:0x0070, B:32:0x007a, B:34:0x0080, B:36:0x0086, B:40:0x0095, B:46:0x00a3), top: B:58:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007a A[Catch: all -> 0x0078, TryCatch #1 {all -> 0x0078, blocks: (B:11:0x002e, B:19:0x003e, B:21:0x0051, B:23:0x005f, B:25:0x0069, B:28:0x0070, B:32:0x007a, B:34:0x0080, B:36:0x0086, B:40:0x0095, B:46:0x00a3), top: B:58:0x002e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m() {
        TelephonyManager telephonyManager;
        PackageManager packageManager;
        int i2;
        NetworkCapabilities networkCapabilities;
        int i3 = -1;
        try {
            telephonyManager = (TelephonyManager) b.getSystemService("phone");
            packageManager = b.getPackageManager();
        } catch (Throwable unused) {
        }
        if (telephonyManager != null) {
            if (Build.VERSION.SDK_INT < 24) {
                i2 = telephonyManager.getNetworkType();
            } else if (packageManager.checkPermission("android.permission.READ_PHONE_STATE", b.getPackageName()) == 0) {
                i2 = telephonyManager.getNetworkType();
                if (i2 == 0) {
                    try {
                        i2 = telephonyManager.getDataNetworkType();
                    } catch (Throwable unused2) {
                    }
                }
            }
            if (i2 != 0 || 2 == i2) {
                ConnectivityManager connectivityManager = (ConnectivityManager) b.getSystemService("connectivity");
                if (Build.VERSION.SDK_INT >= 29) {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                        if (activeNetworkInfo.getTypeName().equalsIgnoreCase("WIFI")) {
                            i2 = -1;
                        }
                        if (i2 == 0) {
                            int type = activeNetworkInfo.getType();
                            if (type == 0) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                    case C0032.f186 /* 4 */:
                                    case C0032.f187 /* 7 */:
                                    case 11:
                                    case C0127.f708 /* 16 */:
                                        i3 = 2;
                                        break;
                                    case 3:
                                    case 5:
                                    case 6:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case C0127.f709 /* 17 */:
                                        i3 = 3;
                                        break;
                                    case 13:
                                    case C0127.f710 /* 18 */:
                                        i3 = 18;
                                        break;
                                    case C0127.f711 /* 19 */:
                                    default:
                                        i3 = 0;
                                        break;
                                    case 20:
                                        i3 = 20;
                                        break;
                                }
                            } else if (type != 1) {
                            }
                        }
                    }
                } else if (packageManager.checkPermission("android.permission.ACCESS_NETWORK_STATE", b.getPackageName()) == 0 && (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) != null) {
                    if (!networkCapabilities.hasTransport(1)) {
                    }
                }
                return String.valueOf(i3);
            }
            i3 = i2;
            return String.valueOf(i3);
        }
        i2 = 0;
        if (i2 != 0) {
        }
        ConnectivityManager connectivityManager2 = (ConnectivityManager) b.getSystemService("connectivity");
        if (Build.VERSION.SDK_INT >= 29) {
        }
        return String.valueOf(i3);
    }

    private static String n() {
        String str;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str = (String) cls.getMethod("get", String.class, String.class).invoke(cls.newInstance(), "gsm.version.baseband", "no message");
        } catch (Throwable unused) {
            str = "";
        }
        return str == null ? "" : str;
    }

    private static String o() {
        try {
            return String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime());
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String p() {
        Context context = b;
        try {
            Class<?> cls = Class.forName("com.alibaba.wireless.security.open.SecurityGuardManager");
            Object invoke = cls.getMethod("getInstance", Context.class).invoke(null, context);
            return invoke != null ? (String) cls.getMethod("getSDKVerison", new Class[0]).invoke(invoke, new Object[0]) : "";
        } catch (Exception unused) {
            return "";
        }
    }

    private static String q() {
        FileReader fileReader;
        BufferedReader bufferedReader;
        String readLine;
        BufferedReader bufferedReader2 = null;
        try {
            fileReader = new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq");
            try {
                bufferedReader = new BufferedReader(fileReader, 8192);
            } catch (Throwable unused) {
            }
            try {
                readLine = bufferedReader.readLine();
            } catch (Throwable unused2) {
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Throwable unused3) {
                    }
                }
                if (fileReader == null) {
                    return "";
                }
                try {
                    fileReader.close();
                } catch (Throwable unused4) {
                    return "";
                }
            }
        } catch (Throwable unused5) {
            fileReader = null;
        }
        if (readLine != null && readLine.length() > 0) {
            String trim = readLine.trim();
            try {
                bufferedReader.close();
            } catch (Throwable unused6) {
            }
            try {
                fileReader.close();
            } catch (Throwable unused7) {
            }
            return trim;
        }
        try {
            bufferedReader.close();
        } catch (Throwable unused8) {
        }
        fileReader.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
        r1 = r3[1].trim();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
        r2.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String r() {
        BufferedReader bufferedReader;
        FileReader fileReader = null;
        String str = null;
        try {
            FileReader fileReader2 = new FileReader("/proc/cpuinfo");
            try {
                bufferedReader = new BufferedReader(fileReader2, 8192);
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine != null) {
                            if (readLine.length() > 0) {
                                String[] split = readLine.split(":");
                                if (split.length > 1 && split[0].contains("BogoMIPS")) {
                                    break;
                                }
                            }
                        }
                    } catch (Throwable unused) {
                        fileReader = fileReader2;
                        if (fileReader != null) {
                            try {
                                fileReader.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                return "";
                            } catch (Throwable unused3) {
                                return "";
                            }
                        }
                        return "";
                    }
                }
                try {
                    bufferedReader.close();
                } catch (Throwable unused4) {
                }
                return str;
                return str;
            } catch (Throwable unused5) {
                bufferedReader = null;
            }
        } catch (Throwable unused6) {
            bufferedReader = null;
        }
    }

    private static String s() {
        try {
            Cursor query = b.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
            if (query != null) {
                r0 = query.moveToNext() ? query.getString(query.getColumnIndex("value")) : null;
                query.close();
            }
        } catch (Throwable unused) {
        }
        return r0;
    }

    private static String t() {
        Method method;
        try {
            Class<?> cls = Class.forName("com.android.id.IdentifierManager");
            if (cls == null || (method = cls.getMethod("getOAID", Context.class)) == null) {
                return null;
            }
            method.setAccessible(true);
            return (String) method.invoke(cls, b);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String u() {
        Method method;
        try {
            Class<?> cls = Class.forName("com.yunos.tvtaobao.uuid.CloudUUID");
            if (cls == null || (method = cls.getMethod("getCloudUUID", new Class[0])) == null) {
                return null;
            }
            return (String) method.invoke(null, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x003e -> B:15:0x003f). Please submit an issue!!! */
    private static String v() {
        long j2;
        String str;
        if (Build.VERSION.SDK_INT > 8) {
            PackageInfo packageInfo = b.getPackageManager().getPackageInfo(b.getPackageName(), 0);
            if (packageInfo != null) {
                j2 = packageInfo.firstInstallTime;
            }
            j2 = -1;
        } else {
            ApplicationInfo applicationInfo = b.getPackageManager().getApplicationInfo(b.getPackageName(), 0);
            if (applicationInfo != null && (str = applicationInfo.sourceDir) != null) {
                j2 = new File(str).lastModified();
            }
            j2 = -1;
        }
        if (j2 != -1) {
            try {
                return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(Long.valueOf(j2));
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }
}
