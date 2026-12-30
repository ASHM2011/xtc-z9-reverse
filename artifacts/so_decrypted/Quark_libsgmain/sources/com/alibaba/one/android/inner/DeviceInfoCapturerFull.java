package com.alibaba.one.android.inner;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MediaDrm;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.provider.Settings;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import com.alibaba.one.sdk.d;
import com.alibaba.one.sdk.f;
import com.alibaba.one.sdk.h;
import com.alibaba.wireless.security.mainplugin.SecurityGuardMainPlugin;
import com.alibaba.wireless.security.middletierplugin.open.fc.C0032;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Random;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;
import а.а.а.а.а.и.C0127;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class DeviceInfoCapturerFull {
    private static Context a;
    private static volatile IBinder b;
    private static volatile String c;
    private static volatile String d;
    private static volatile String e;
    private static volatile IBinder f;
    private static volatile IBinder g;
    private static volatile IBinder h;
    private static volatile IBinder i;
    private static a j = new a("hw_ifaa");
    private static CountDownLatch k = null;
    private static CountDownLatch l = null;
    private static a m = new a("honor_ifaa");
    private static a n = new a("xm_tz_token");
    private static CountDownLatch o = null;
    private static a p = new a("op_cplc");
    private static volatile boolean q = false;
    private static Object r = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alibaba.one.android.inner.DeviceInfoCapturerFull$2  reason: invalid class name */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public static class AnonymousClass2 implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ Context c;

        AnonymousClass2(String str, String str2, Context context) {
            this.a = str;
            this.b = str2;
            this.c = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.alibaba.one.android.inner.DeviceInfoCapturerFull.2.1
                @Override // android.content.ServiceConnection
                public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
                    new Thread(new Runnable() { // from class: com.alibaba.one.android.inner.DeviceInfoCapturerFull.2.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                if (AnonymousClass2.this.a.equals("com.tencent.soter.soterserver.ISoterService")) {
                                    IBinder unused = DeviceInfoCapturerFull.b = iBinder;
                                } else if (AnonymousClass2.this.a.equals("com.hihonor.hnpanpayservice.HwIFAAService")) {
                                    IBinder unused2 = DeviceInfoCapturerFull.g = iBinder;
                                } else if (AnonymousClass2.this.a.equals("com.huawei.hwpanpayservice.HwIFAAService")) {
                                    IBinder unused3 = DeviceInfoCapturerFull.f = iBinder;
                                } else if (AnonymousClass2.this.a.equals("com.xiaomi.account.action.SECURITY_DEVICE_SIGN")) {
                                    IBinder unused4 = DeviceInfoCapturerFull.h = iBinder;
                                } else if (AnonymousClass2.this.a.equals("com.unionpay.tsm.VENDOR_SERVICE")) {
                                    IBinder unused5 = DeviceInfoCapturerFull.i = iBinder;
                                }
                            } catch (Exception unused6) {
                            }
                        }
                    }).start();
                }

                @Override // android.content.ServiceConnection
                public final void onServiceDisconnected(ComponentName componentName) {
                }
            };
            Intent intent = new Intent(this.a);
            intent.setPackage(this.b);
            this.c.bindService(intent, serviceConnection, 1);
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    static class a extends Binder {
        public String a;
        private String b = "com.xiaomi.passport.ISecurityDeviceSignResponse";

        public a(String str) {
            this.a = "";
            this.a = str;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str;
            if (this.a.equalsIgnoreCase("xm_tz_token")) {
                if (i == 1598968902) {
                    parcel2.writeString(this.b);
                    return true;
                }
                if (i == 1) {
                    parcel.enforceInterface(this.b);
                    parcel.readInt();
                    String str2 = (String) parcel.readBundle().get("userData");
                    if (str2 == null) {
                        return true;
                    }
                    try {
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (Build.VERSION.SDK_INT < 26) {
                        return true;
                    }
                    String unused = DeviceInfoCapturerFull.d = new JSONObject(new String(Base64.decode(str2, 0), StandardCharsets.UTF_8)).getString("tzToken").substring(0, 192);
                    DeviceInfoCapturerFull.l.countDown();
                    parcel2.writeNoException();
                }
                return true;
            } else if (this.a.equalsIgnoreCase("op_cplc")) {
                if (i == 1598968902) {
                    parcel2.writeString("com.unionpay.tsm.vendorservice.IVendorTsmCallback");
                    return true;
                } else if (i != 1) {
                    try {
                        return super.onTransact(i, parcel, parcel2, i2);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                        return true;
                    }
                } else {
                    parcel.enforceInterface("com.unionpay.tsm.vendorservice.IVendorTsmCallback");
                    int readInt = parcel.readInt();
                    Bundle readBundle = parcel.readBundle();
                    if (readBundle != null && readInt == 1) {
                        readBundle.keySet();
                        String unused2 = DeviceInfoCapturerFull.e = readBundle.getString("cplcData");
                        DeviceInfoCapturerFull.o.countDown();
                    }
                    parcel2.writeNoException();
                    return true;
                }
            } else {
                if (this.a.equalsIgnoreCase("hw_ifaa")) {
                    str = "com.huawei.hwpanpayservice.IHwIFAAServiceCallBack";
                } else if (!this.a.equalsIgnoreCase("honor_ifaa")) {
                    return false;
                } else {
                    str = "com.hihonor.hnpanpayservice.IHwIFAAServiceCallBack";
                }
                if (i == 1598968902) {
                    parcel2.writeString(str);
                    return true;
                }
                if (i != 1) {
                    try {
                        return super.onTransact(i, parcel, parcel2, i2);
                    } catch (RemoteException e3) {
                        e3.printStackTrace();
                    }
                }
                parcel.enforceInterface(str);
                int readInt2 = parcel.readInt();
                byte[] createByteArray = parcel.createByteArray();
                if (readInt2 == 0 && DeviceInfoCapturerFull.bytesToIntLowAhead(createByteArray, 0) == 0 && DeviceInfoCapturerFull.bytesToIntLowAhead(createByteArray, 4) == 40) {
                    byte[] bArr = new byte[32];
                    System.arraycopy(createByteArray, 8, bArr, 0, 32);
                    String unused3 = DeviceInfoCapturerFull.c = DeviceInfoCapturerFull.toHexString(bArr);
                    DeviceInfoCapturerFull.k.countDown();
                }
                parcel2.writeNoException();
                return true;
            }
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public static class b {
        int a;
        String b;

        public b(String str) {
            this.a = -1;
            this.b = "";
            this.a = -1;
            this.b = str;
        }
    }

    private DeviceInfoCapturerFull() {
    }

    private static String a(Context context) {
        String string = Settings.System.getString(context.getContentResolver(), "com.baidu.deviceid.v2");
        if (string == null) {
            return "";
        }
        byte[] decode = Base64.decode(string, 0);
        SecretKeySpec secretKeySpec = new SecretKeySpec("30212102dicudiab".getBytes(), "AES");
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec("30212102dicudiab".getBytes()));
            return new String(cipher.doFinal(decode));
        } catch (Exception unused) {
            return "";
        }
    }

    private static String a(IBinder iBinder, IBinder iBinder2) {
        if (iBinder == null) {
            return null;
        }
        byte[] bArr = {4, 0, 0, 0};
        byte[] bArr2 = {0, 0, 0, 0};
        byte[] bArr3 = new byte[0];
        if (iBinder2 != null) {
            bArr2 = new byte[]{1, 0, 0, 0};
            bArr3 = new byte[]{1};
        }
        if (Build.VERSION.SDK_INT < 19) {
            return null;
        }
        byte[] bytes = "com.test.notexist".getBytes(StandardCharsets.UTF_8);
        byte[] a2 = a(bArr, bArr2, bArr3, intToBytesLowAhead(bytes.length), bytes, new byte[]{1, 0, 0, 0}, new byte[]{0, 0, 0, 0}, new byte[0]);
        if (iBinder2 != null) {
            a(iBinder, iBinder2, a2);
            return null;
        }
        byte[] a3 = a(iBinder, iBinder2, a2);
        if (bytesToIntLowAhead(a3, 0) == 0 && bytesToIntLowAhead(a3, 4) == 48) {
            byte[] bArr4 = new byte[40];
            System.arraycopy(a3, 16, bArr4, 0, 40);
            return toHexString(bArr4);
        }
        return null;
    }

    private static void a(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT <= 24) {
                return;
            }
            new Thread(new AnonymousClass2(str2, str, context)).start();
        } catch (Throwable unused) {
        }
    }

    private static byte[] a(IBinder iBinder, IBinder iBinder2, byte[] bArr) {
        byte[] bArr2 = null;
        if (iBinder == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(iBinder.getInterfaceDescriptor());
            if (iBinder2 != null) {
                obtain.writeStrongBinder(iBinder2);
                obtain.writeByteArray(bArr);
                if (iBinder.transact(1, obtain, obtain2, 0)) {
                    obtain2.readException();
                }
            } else {
                obtain.writeByteArray(bArr);
                obtain.writeString("org.ifaa.ext.key.GET_SENSOR_LOCATION");
                if (iBinder.transact(4, obtain, obtain2, 0)) {
                    obtain2.readException();
                    bArr2 = obtain2.createByteArray();
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            obtain2.recycle();
            obtain.recycle();
            throw th;
        }
        obtain2.recycle();
        obtain.recycle();
        return bArr2;
    }

    private static byte[] a(byte[]... bArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < 8; i3++) {
            i2 += bArr[i3].length;
        }
        byte[] bArr2 = new byte[i2];
        int i4 = 0;
        for (int i5 = 0; i5 < 8; i5++) {
            byte[] bArr3 = bArr[i5];
            System.arraycopy(bArr3, 0, bArr2, i4, bArr3.length);
            i4 += bArr3.length;
        }
        return bArr2;
    }

    public static int audioRoute() {
        AudioManager audioManager;
        Context context = a;
        if (context == null || (audioManager = (AudioManager) context.getSystemService("audio")) == null) {
            return -1;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            AudioDeviceInfo[] devices = audioManager.getDevices(2);
            if (devices != null && devices[0] != null) {
                return devices[0].getType();
            }
        } else if (audioManager.isWiredHeadsetOn()) {
            return 3;
        } else {
            if (audioManager.isBluetoothScoOn()) {
                return 7;
            }
            if (audioManager.isBluetoothA2dpOn()) {
                return 8;
            }
        }
        return -1;
    }

    public static int byteArrayToInt(byte[] bArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i2 += (bArr[i3] & 255) << (i3 * 8);
        }
        return i2;
    }

    public static int bytesToIntLowAhead(byte[] bArr, int i2) {
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public static String currentThread() {
        return Thread.currentThread().getName();
    }

    /* JADX WARN: Code restructure failed: missing block: B:97:0x01aa, code lost:
        if (com.alibaba.one.sdk.d.b() != false) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String doCommandForString(int i2) {
        Parcel obtain;
        Parcel obtain2;
        String str;
        if (!q) {
            synchronized (r) {
                if (!q) {
                    d.a(a);
                    f.a(a);
                    com.alibaba.one.sdk.a.a(a);
                    h.a(a);
                    com.alibaba.one.sdk.b.a(a);
                    q = true;
                }
            }
        }
        try {
            switch (i2) {
                case 0:
                    return com.alibaba.one.sdk.b.b();
                case 1:
                    return com.alibaba.one.sdk.b.f();
                case 2:
                    return com.alibaba.one.sdk.b.a();
                case 3:
                    return com.alibaba.one.sdk.b.g();
                case C0032.f186 /* 4 */:
                    return com.alibaba.one.sdk.b.c();
                case 5:
                    return f.a();
                case 6:
                    if (h.a()) {
                        str = "1";
                        return str;
                    }
                    str = "0";
                    return str;
                case C0032.f187 /* 7 */:
                case 9:
                case 27:
                case 28:
                case 30:
                case 31:
                case 33:
                default:
                    return null;
                case 8:
                    return com.alibaba.one.sdk.b.d();
                case 10:
                    return j();
                case 11:
                    return com.alibaba.one.sdk.b.e();
                case 12:
                    return f();
                case 13:
                    return d.a();
                case 14:
                    return h();
                case 15:
                    return i();
                case C0127.f708 /* 16 */:
                    break;
                case C0127.f709 /* 17 */:
                    return e();
                case C0127.f710 /* 18 */:
                    return g();
                case C0127.f711 /* 19 */:
                    return m();
                case 20:
                    return d.e();
                case 21:
                    return d.c();
                case 22:
                    return k();
                case 23:
                    return l();
                case 24:
                    return d.d();
                case 25:
                    final SharedPreferences sharedPreferences = a.getSharedPreferences("sgPrefs", 0);
                    String string = sharedPreferences.getString("2144d8c39b6aea0", null);
                    if (string == null) {
                        new Thread(new Runnable() { // from class: com.alibaba.one.android.inner.DeviceInfoCapturerFull.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    Thread.sleep(10000L);
                                    Class<?> cls = Class.forName("com.alipay.apmobilesecuritysdk.face.APSecuritySdk");
                                    Object invoke = cls.getDeclaredMethod("getTokenResult", new Class[0]).invoke(cls.getDeclaredMethod("getInstance", Context.class).invoke(cls, DeviceInfoCapturerFull.a), new Object[0]);
                                    Field declaredField = invoke.getClass().getDeclaredField("apdidToken");
                                    declaredField.setAccessible(true);
                                    SharedPreferences.Editor edit = sharedPreferences.edit();
                                    edit.putString("2144d8c39b6aea0", (String) declaredField.get(invoke));
                                    edit.apply();
                                } catch (Throwable unused) {
                                }
                            }
                        }).start();
                    }
                    return string;
                case 26:
                    return n();
                case 29:
                    return a(a);
                case SecurityGuardMainPlugin.FLAG_KEEP_ALIVE_PROCESS /* 32 */:
                    try {
                        a(f, j);
                        a(g, m);
                        k.await(400L, TimeUnit.MILLISECONDS);
                        return c;
                    } catch (InterruptedException unused) {
                        return c;
                    }
                case 34:
                    try {
                        IBinder iBinder = h;
                        a aVar = n;
                        if (iBinder != null && aVar != null) {
                            obtain = Parcel.obtain();
                            obtain2 = Parcel.obtain();
                            try {
                                try {
                                    obtain.writeInterfaceToken(iBinder.getInterfaceDescriptor());
                                    obtain.writeStrongBinder(aVar);
                                    obtain.writeString(a.getPackageName());
                                    obtain.writeString(a.getPackageName());
                                    if (iBinder.transact(1, obtain, obtain2, 1)) {
                                        obtain2.readException();
                                    }
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            } finally {
                            }
                        }
                        l.await(400L, TimeUnit.MILLISECONDS);
                        return d;
                    } catch (InterruptedException unused2) {
                        return d;
                    }
                case 35:
                    if (b == null) {
                        return null;
                    }
                    b i3 = i(b);
                    if (i3.b.isEmpty()) {
                        if (i3.a != 0 && h(b) == 0) {
                            i3 = i(b);
                        }
                        if (i3.b.isEmpty() && i3.a == 0) {
                            i3 = g(b);
                            if (i3.a != 0 && f(b) == 0) {
                                i3 = g(b);
                            }
                        }
                    }
                    str = i3.b;
                    return str;
                case 36:
                    return com.alibaba.one.sdk.b.b(a);
                case 37:
                    try {
                        IBinder iBinder2 = i;
                        a aVar2 = p;
                        if (iBinder2 != null && aVar2 != null) {
                            obtain = Parcel.obtain();
                            obtain2 = Parcel.obtain();
                            try {
                                try {
                                    obtain.writeInterfaceToken("com.unionpay.tsm.vendorservice.IVendorTsmService");
                                    obtain.writeStrongBinder(aVar2);
                                    iBinder2.transact(1, obtain, obtain2, 0);
                                    obtain2.readException();
                                } catch (RemoteException e3) {
                                    e3.printStackTrace();
                                }
                            } finally {
                            }
                        }
                        o.await(400L, TimeUnit.MILLISECONDS);
                        return e;
                    } catch (InterruptedException unused3) {
                        return e;
                    }
            }
        } catch (Exception unused4) {
            return null;
        }
    }

    private static String e() {
        Method method;
        boolean z = false;
        try {
            Class<?> cls = Class.forName("com.alibaba.wireless.security.framework.ApmMonitorAdapter");
            if (cls != null && (method = cls.getMethod("isForeground", new Class[0])) != null) {
                z = ((Boolean) method.invoke(null, new Object[0])).booleanValue();
            }
        } catch (Exception unused) {
        }
        return z ? "1" : "0";
    }

    private static int f(IBinder iBinder) {
        int i2 = 0;
        if (iBinder == null) {
            return 0;
        }
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            try {
                obtain.writeInterfaceToken(iBinder.getInterfaceDescriptor());
                obtain.writeInt(0);
                obtain.writeString("abcdefghijklmn");
                if (iBinder.transact(4, obtain, obtain2, 0)) {
                    obtain2.readException();
                    i2 = obtain2.readInt();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return i2;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    private static String f() {
        Method method;
        try {
            Class<?> cls = Class.forName("com.taobao.login4android.Login");
            if (cls == null || (method = cls.getMethod("getNick", new Class[0])) == null) {
                return null;
            }
            return (String) method.invoke(null, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    private static b g(IBinder iBinder) {
        b bVar = new b("");
        if (iBinder == null) {
            return bVar;
        }
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            try {
                obtain.writeInterfaceToken(iBinder.getInterfaceDescriptor());
                obtain.writeInt(0);
                obtain.writeString("abcdefghijklmn");
                if (iBinder.transact(6, obtain, obtain2, 0)) {
                    obtain2.readException();
                    if (obtain2.readInt() == 1) {
                        int readInt = obtain2.readInt();
                        byte[] createByteArray = obtain2.createByteArray();
                        obtain2.readInt();
                        bVar.a = readInt;
                        if (readInt == 0) {
                            byte[] bArr = new byte[4];
                            System.arraycopy(createByteArray, 0, bArr, 0, 4);
                            int byteArrayToInt = byteArrayToInt(bArr);
                            byte[] bArr2 = new byte[byteArrayToInt];
                            System.arraycopy(createByteArray, 4, bArr2, 0, byteArrayToInt);
                            JSONObject jSONObject = new JSONObject(new String(bArr2));
                            if (jSONObject.has("cpu_id")) {
                                bVar.b = jSONObject.getString("cpu_id");
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return bVar;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    private static String g() {
        Method declaredMethod;
        Object invoke;
        Method declaredMethod2;
        try {
            Class<?> cls = Class.forName("com.alibaba.wireless.security.open.SecurityGuardManager");
            if (cls == null || (declaredMethod = cls.getDeclaredMethod("getInstance", Context.class)) == null) {
                return null;
            }
            Object invoke2 = declaredMethod.invoke(cls, a);
            Method declaredMethod3 = cls.getDeclaredMethod("getStaticDataStoreComp", new Class[0]);
            if (invoke2 == null || declaredMethod3 == null || (invoke = declaredMethod3.invoke(invoke2, new Object[0])) == null || (declaredMethod2 = invoke.getClass().getDeclaredMethod("getAppKeyByIndex", Integer.TYPE, String.class)) == null) {
                return null;
            }
            return (String) declaredMethod2.invoke(invoke, 0, "");
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getAudioVolume() {
        Context context = a;
        if (context == null) {
            return null;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        return String.valueOf(audioManager.getStreamVolume(3) / audioManager.getStreamMaxVolume(3));
    }

    public static String getUid(String str) {
        Context context = a;
        if (context == null) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
            if (applicationInfo != null) {
                return String.valueOf(applicationInfo.uid);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private static int h(IBinder iBinder) {
        int i2 = 0;
        if (iBinder == null) {
            return 0;
        }
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            try {
                obtain.writeInterfaceToken(iBinder.getInterfaceDescriptor());
                obtain.writeInt(0);
                if (iBinder.transact(1, obtain, obtain2, 0)) {
                    obtain2.readException();
                    i2 = obtain2.readInt();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return i2;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002d A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String h() {
        long j2;
        PackageInfo packageInfo;
        if (Build.VERSION.SDK_INT > 8 && (packageInfo = a.getPackageManager().getPackageInfo(a.getPackageName(), 0)) != null) {
            j2 = System.currentTimeMillis() - packageInfo.firstInstallTime;
            if (j2 == -1) {
                return String.valueOf(j2);
            }
            return null;
        }
        j2 = -1;
        if (j2 == -1) {
        }
    }

    private static b i(IBinder iBinder) {
        b bVar = new b("");
        if (iBinder == null) {
            return bVar;
        }
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            try {
                obtain.writeInterfaceToken(iBinder.getInterfaceDescriptor());
                obtain.writeInt(0);
                if (iBinder.transact(2, obtain, obtain2, 0)) {
                    obtain2.readException();
                    if (obtain2.readInt() == 1) {
                        int readInt = obtain2.readInt();
                        byte[] createByteArray = obtain2.createByteArray();
                        obtain2.readInt();
                        bVar.a = readInt;
                        if (readInt == 0) {
                            byte[] bArr = new byte[4];
                            System.arraycopy(createByteArray, 0, bArr, 0, 4);
                            int byteArrayToInt = byteArrayToInt(bArr);
                            byte[] bArr2 = new byte[byteArrayToInt];
                            System.arraycopy(createByteArray, 4, bArr2, 0, byteArrayToInt);
                            JSONObject jSONObject = new JSONObject(new String(bArr2));
                            if (jSONObject.has("cpu_id")) {
                                bVar.b = jSONObject.getString("cpu_id");
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return bVar;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0026 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String i() {
        long j2;
        if (Build.VERSION.SDK_INT > 8) {
            j2 = a.getPackageManager().getPackageInfo(a.getPackageName(), 0).lastUpdateTime;
            if (j2 == -1) {
                return String.valueOf(j2);
            }
            return null;
        }
        j2 = -1;
        if (j2 == -1) {
        }
    }

    public static void initialize(Context context) {
        a = context;
        a(context, "com.tencent.soter.soterserver", "com.tencent.soter.soterserver.ISoterService");
        if (Build.BRAND.equalsIgnoreCase("oppo")) {
            o = new CountDownLatch(1);
            a(a, "com.finshell.wallet", "com.unionpay.tsm.VENDOR_SERVICE");
        }
        if (Build.BRAND.equalsIgnoreCase("xiaomi")) {
            l = new CountDownLatch(1);
            a(a, "com.xiaomi.account", "com.xiaomi.account.action.SECURITY_DEVICE_SIGN");
        }
        if (context.getPackageManager().checkPermission("cn.org.ifaa.permission.USE_IFAA_MANAGER", a.getPackageName()) == 0) {
            if (Build.BRAND.equalsIgnoreCase("huawei") || Build.BRAND.equalsIgnoreCase("honor")) {
                k = new CountDownLatch(1);
                a(a, "com.huawei.hwpanpayservice", "com.huawei.hwpanpayservice.HwIFAAService");
                a(a, "com.hihonor.hnpanpayservice", "com.hihonor.hnpanpayservice.HwIFAAService");
            }
        }
    }

    public static byte[] intToBytesLowAhead(int i2) {
        return new byte[]{(byte) (i2 & 255), (byte) ((i2 >> 8) & 255), (byte) ((i2 >> 16) & 255), (byte) ((i2 >> 24) & 255)};
    }

    private static String j() {
        try {
            TimeZone timeZone = TimeZone.getDefault();
            return timeZone.getID() + " " + timeZone.getDisplayName(false, 0);
        } catch (AssertionError | Exception unused) {
            return null;
        }
    }

    private static String k() {
        Method declaredMethod;
        try {
            Class<?> cls = Class.forName("com.alibaba.wireless.security.open.SecurityGuardManager");
            if (cls == null || (declaredMethod = cls.getDeclaredMethod("getGlobalUserData", new Class[0])) == null) {
                return null;
            }
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    private static String l() {
        try {
            if (Build.VERSION.SDK_INT >= 18 && Build.VERSION.SDK_INT < 30) {
                MediaDrm mediaDrm = new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L));
                byte[] propertyByteArray = mediaDrm.getPropertyByteArray("deviceUniqueId");
                r0 = propertyByteArray != null ? Base64.encodeToString(propertyByteArray, 2) : null;
                mediaDrm.release();
            }
        } catch (Throwable unused) {
        }
        return r0;
    }

    private static String m() {
        if (Build.VERSION.SDK_INT >= 16) {
            try {
                PackageInfo packageInfo = a.getPackageManager().getPackageInfo(a.getPackageName(), 4096);
                if (packageInfo != null && packageInfo.requestedPermissions != null && packageInfo.requestedPermissions.length != 0) {
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < packageInfo.requestedPermissions.length; i2++) {
                        String str = packageInfo.requestedPermissions[i2];
                        if (str != null) {
                            if (str.startsWith("android.permission.")) {
                                str = str.substring(19);
                            }
                            if ((packageInfo.requestedPermissionsFlags[i2] & 2) != 0) {
                                sb.append(str);
                                sb.append(",");
                            }
                        }
                    }
                    return sb.toString();
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:24|(10:25|(3:27|28|29)(1:54)|32|33|34|35|36|37|(2:40|41)|(1:49)(2:47|48))|55|32|33|34|35|36|37|(2:40|41)|(2:45|49)(1:50)) */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String n() {
        int i2;
        String str;
        String str2;
        KeyStore keyStore;
        String str3;
        Certificate[] certificateChain;
        int length;
        String str4;
        byte[] bArr = {110, 111, 53, 48, 54, 98, 51, 56, 50, 50, 119, 98};
        byte[] bArr2 = {65, 110, 100, 114, 111, 105, 100, 75, 101, 121, 83, 116, 111, 114, 101};
        byte[] bArr3 = {49, 46, 51, 46, 54, 46, 49, 46, 52, 46, 49, 46, 49, 49, 49, 50, 57, 46, 50, 46, 49, 46, 49, 55};
        KeyStore keyStore2 = null;
        if (a != null && (i2 = Build.VERSION.SDK_INT) >= 24 && i2 >= 28) {
            try {
                byte[] bArr4 = new byte[8];
                new Random().nextBytes(bArr4);
                String str5 = new String(bArr2);
                str = new String(bArr);
                try {
                    str3 = new String(bArr3);
                    keyStore = KeyStore.getInstance(str5);
                    try {
                        keyStore.load(null);
                        if (keyStore.containsAlias(str)) {
                            keyStore.deleteEntry(str);
                        }
                        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(str, 12);
                        builder.setAttestationChallenge(bArr4);
                        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", str5);
                        keyPairGenerator.initialize(builder.build());
                        keyPairGenerator.generateKeyPair();
                        certificateChain = keyStore.getCertificateChain(str);
                        length = certificateChain.length;
                    } catch (Throwable unused) {
                        keyStore2 = keyStore;
                        str2 = "0e|";
                        keyStore = keyStore2;
                        if (str != null) {
                        }
                        if (str2 != null) {
                        }
                    }
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                str = null;
            }
            if (length < 2) {
                return "0f|";
            }
            int i3 = 1;
            while (true) {
                String str6 = "1";
                if (i3 >= length) {
                    break;
                }
                try {
                    PublicKey publicKey = certificateChain[i3].getPublicKey();
                    int i4 = i3 - 1;
                    ((X509Certificate) certificateChain[i4]).checkValidity();
                    certificateChain[i4].verify(publicKey);
                    i3++;
                } catch (Throwable unused4) {
                    str4 = "1";
                }
                int i5 = length - 1;
                ((X509Certificate) certificateChain[i5]).checkValidity();
                certificateChain[i5].verify(certificateChain[i5].getPublicKey());
                str6 = str4;
                str2 = str6 + "|" + Base64.encodeToString(((X509Certificate) certificateChain[0]).getExtensionValue(str3), 2);
                if (str != null && keyStore != null) {
                    try {
                        keyStore.deleteEntry(str);
                    } catch (Throwable unused5) {
                    }
                }
                if (str2 != null && str2.length() > 400) {
                    return "0a|" + str2.length();
                }
            }
            str4 = "0";
            int i52 = length - 1;
            ((X509Certificate) certificateChain[i52]).checkValidity();
            certificateChain[i52].verify(certificateChain[i52].getPublicKey());
            str6 = str4;
            str2 = str6 + "|" + Base64.encodeToString(((X509Certificate) certificateChain[0]).getExtensionValue(str3), 2);
            if (str != null) {
                keyStore.deleteEntry(str);
            }
            return str2 != null ? str2 : str2;
        }
        return null;
    }

    public static String toHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder("");
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString);
        }
        return sb.toString().toLowerCase();
    }
}
