package com.taobao.wireless.security.adapter.datacollection;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.media.MediaDrm;
import android.os.Build;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.wireless.security.mainplugin.SecurityGuardMainPlugin;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.open.umid.IUMIDComponent;
import com.taobao.wireless.security.adapter.datacollection.IOpenDeviceIdentifierService;
import java.io.File;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.TimeZone;
import java.util.UUID;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class DeviceInfoCapturer {
    private static Context a = null;
    private static b b = null;
    private static SecurityGuardMainPlugin c = null;
    private static boolean d = false;
    private static Object e;
    private static String f;

    private DeviceInfoCapturer() {
    }

    private static String a() {
        Context context = a;
        try {
            return ((IUMIDComponent) c.getInterface(IUMIDComponent.class)).getSecurityToken();
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    private static void a(Context context) {
        List<ResolveInfo> queryIntentServices;
        try {
            if ("Huawei".equalsIgnoreCase(Build.BRAND) || "honor".equalsIgnoreCase(Build.BRAND)) {
                Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
                intent.setPackage("com.huawei.hwid");
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null || (queryIntentServices = packageManager.queryIntentServices(intent, 0)) == null || queryIntentServices.isEmpty()) {
                    return;
                }
                context.bindService(intent, new ServiceConnection() { // from class: com.taobao.wireless.security.adapter.datacollection.DeviceInfoCapturer.1
                    @Override // android.content.ServiceConnection
                    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                        try {
                            IOpenDeviceIdentifierService a2 = IOpenDeviceIdentifierService.a.a(iBinder);
                            String oaid = a2.getOaid();
                            boolean isOaidTrackLimited = a2.isOaidTrackLimited();
                            if (TextUtils.isEmpty(oaid) || isOaidTrackLimited) {
                                String unused = DeviceInfoCapturer.f = "0";
                            } else {
                                String unused2 = DeviceInfoCapturer.f = oaid;
                            }
                        } catch (Throwable unused3) {
                        }
                    }

                    @Override // android.content.ServiceConnection
                    public void onServiceDisconnected(ComponentName componentName) {
                    }
                }, 1);
            }
        } catch (Throwable unused) {
        }
    }

    private static String b() {
        b bVar = b;
        if (bVar != null) {
            return bVar.a();
        }
        return null;
    }

    private static String c() {
        b bVar = b;
        if (bVar != null) {
            return bVar.a(64);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x003e -> B:15:0x003f). Please submit an issue!!! */
    private static String d() {
        long j;
        String str;
        ?? r0 = -1;
        r0 = -1;
        r0 = -1;
        long j2 = -1;
        r0 = -1;
        r0 = -1;
        if (Build.VERSION.SDK_INT > 8) {
            PackageInfo packageInfo = a.getPackageManager().getPackageInfo(a.getPackageName(), 0);
            if (packageInfo != null) {
                j = packageInfo.firstInstallTime;
            }
            j = r0;
            j2 = r0;
        } else {
            ApplicationInfo applicationInfo = a.getPackageManager().getApplicationInfo(a.getPackageName(), 0);
            if (applicationInfo != null && (str = applicationInfo.sourceDir) != null) {
                j = new File(str).lastModified();
            }
            j = r0;
            j2 = r0;
        }
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        r0 = 0;
        if (i != 0) {
            try {
                return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(Long.valueOf(j));
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x01e9, code lost:
        if (com.taobao.wireless.security.adapter.datacollection.f.a("android.hardware.wifi") != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x017b, code lost:
        if (com.taobao.wireless.security.adapter.datacollection.f.e() != false) goto L80;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String doCommandForString(int i) {
        String str;
        if (!d) {
            synchronized (e) {
                if (!d) {
                    f.a(a);
                    g.a(a);
                    h.a(a);
                    a.a(a);
                    j.a(a);
                    e.a(a);
                    c.a(a);
                    i.a(a);
                    d = true;
                }
            }
        }
        switch (i) {
            case 0:
                break;
            case 1:
                if (f.a("android.hardware.bluetooth")) {
                    str = "1";
                    break;
                }
                str = "0";
                break;
            case 2:
                if (f.a("android.hardware.bluetooth_le")) {
                    str = "1";
                    break;
                }
                str = "0";
                break;
            case 3:
                if (f.a("android.hardware.telephony")) {
                    str = "1";
                    break;
                }
                str = "0";
                break;
            case 4:
                if (f.a("android.hardware.usb.accessory")) {
                    str = "1";
                    break;
                }
                str = "0";
                break;
            case 5:
                if (f.a("android.hardware.location.gps")) {
                    str = "1";
                    break;
                }
                str = "0";
                break;
            case 6:
                if (f.a("android.hardware.nfc")) {
                    str = "1";
                    break;
                }
                str = "0";
                break;
            case 7:
                if (g.a(1)) {
                    str = "1";
                    break;
                }
                str = "0";
                break;
            case 8:
                if (g.a(9)) {
                    str = "1";
                    break;
                }
                str = "0";
                break;
            case 9:
                if (g.a(4)) {
                    str = "1";
                    break;
                }
                str = "0";
                break;
            case 10:
                if (g.a(2)) {
                    str = "1";
                    break;
                }
                str = "0";
                break;
            case 11:
                if (j.d()) {
                    str = "1";
                    break;
                }
                str = "0";
                break;
            case 12:
                if (f.d()) {
                    str = "1";
                    break;
                }
                str = "0";
                break;
            case 13:
                break;
            default:
                switch (i) {
                    case 100:
                        str = g.b(1);
                        break;
                    case 101:
                        str = g.c(1);
                        break;
                    case 102:
                        str = g.b(9);
                        break;
                    case 103:
                        str = g.c(9);
                        break;
                    case 104:
                        str = h.a();
                        break;
                    case 105:
                        str = h.b();
                        break;
                    case 106:
                        str = h.d();
                        break;
                    case 107:
                        str = h.e();
                        break;
                    case 108:
                    case 149:
                        return null;
                    case 109:
                        str = j.g();
                        break;
                    case 110:
                        str = j.a();
                        break;
                    case 111:
                        str = j.b();
                        break;
                    case 112:
                        str = e.a();
                        break;
                    case 113:
                        str = a.b();
                        break;
                    case 114:
                        str = c.b();
                        break;
                    case 115:
                        str = c.e();
                        break;
                    case 116:
                        str = c.g();
                        break;
                    case 117:
                        str = c.h();
                        break;
                    case 118:
                        str = c.i();
                        break;
                    case 119:
                        str = c.j();
                        break;
                    case 120:
                        str = a();
                        break;
                    case 121:
                        str = b();
                        break;
                    case 122:
                        str = f.a();
                        break;
                    case 123:
                        str = f.c();
                        break;
                    case 124:
                        str = j.c();
                        break;
                    case 125:
                        str = e.b();
                        break;
                    case 126:
                        str = c();
                        break;
                    case 127:
                        str = e();
                        break;
                    case 128:
                        str = e.c();
                        break;
                    case 129:
                        str = c.d();
                        break;
                    case 130:
                        str = c.k();
                        break;
                    case 131:
                        str = c.l();
                        break;
                    case 132:
                        str = c.m();
                        break;
                    case 133:
                        str = c.n();
                        break;
                    case 134:
                        str = h.c();
                        break;
                    case 135:
                        str = i.a();
                        break;
                    case 136:
                        str = g.b(4);
                        break;
                    case 137:
                        str = g.c(4);
                        break;
                    case 138:
                        str = g.b(2);
                        break;
                    case 139:
                        str = g.c(2);
                        break;
                    case 140:
                        str = c.o();
                        break;
                    case 141:
                        str = c.a();
                        break;
                    case 142:
                        str = g.a();
                        break;
                    case 143:
                        str = f.b();
                        break;
                    case 144:
                        str = f.f();
                        break;
                    case 145:
                        str = f();
                        break;
                    case 146:
                        str = c.f();
                        break;
                    case 147:
                        str = g();
                        break;
                    case 148:
                        str = c.c();
                        break;
                    case 150:
                        str = c.p();
                        break;
                    case 151:
                        str = d();
                        break;
                    case 152:
                        str = j.e();
                        break;
                    case 153:
                        str = a.a();
                        break;
                    case 154:
                        str = h();
                        break;
                    case 155:
                        str = f;
                        break;
                    default:
                        return null;
                }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String e() {
        long j;
        String str;
        long currentTimeMillis;
        long lastModified;
        if (Build.VERSION.SDK_INT > 8) {
            PackageInfo packageInfo = a.getPackageManager().getPackageInfo(a.getPackageName(), 0);
            if (packageInfo != null) {
                currentTimeMillis = System.currentTimeMillis();
                lastModified = packageInfo.firstInstallTime;
            }
            j = -1;
            if (j != -1) {
                return String.valueOf(j);
            }
            return null;
        }
        ApplicationInfo applicationInfo = a.getPackageManager().getApplicationInfo(a.getPackageName(), 0);
        if (applicationInfo != null && (str = applicationInfo.sourceDir) != null) {
            currentTimeMillis = System.currentTimeMillis();
            lastModified = new File(str).lastModified();
        }
        j = -1;
        if (j != -1) {
        }
        j = currentTimeMillis - lastModified;
        if (j != -1) {
        }
    }

    private static String f() {
        try {
            TimeZone timeZone = TimeZone.getDefault();
            return timeZone.getID() + " " + timeZone.getDisplayName(false, 0);
        } catch (AssertionError | Exception unused) {
            return null;
        }
    }

    private static String g() {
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

    private static String h() {
        MediaDrm mediaDrm;
        try {
            if (Build.VERSION.SDK_INT >= 18 && (mediaDrm = new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L))) != null) {
                byte[] propertyByteArray = mediaDrm.getPropertyByteArray("deviceUniqueId");
                r0 = propertyByteArray != null ? Base64.encodeToString(propertyByteArray, 2) : null;
                mediaDrm.release();
            }
        } catch (Throwable unused) {
        }
        return r0;
    }

    public static void initialize(ISecurityGuardPlugin iSecurityGuardPlugin, b bVar) {
        c = (SecurityGuardMainPlugin) iSecurityGuardPlugin;
        a = c.getContext();
        b = bVar;
        e = new Object();
        a(a);
    }
}
