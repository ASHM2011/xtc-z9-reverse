package com.alibaba.wireless.security.securitybody;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.lang.reflect.Method;
@TargetApi(SecurityBodyAdapter.f426)
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class SecurityBodyAdapter {

    /* renamed from: а  reason: contains not printable characters */
    private static String f418 = "SecurityBodyAdapter";

    /* renamed from: б  reason: contains not printable characters */
    private static final int f419 = 0;

    /* renamed from: в  reason: contains not printable characters */
    private static final int f420 = 1;

    /* renamed from: г  reason: contains not printable characters */
    private static final int f421 = 2;

    /* renamed from: д  reason: contains not printable characters */
    private static final int f422 = 3;

    /* renamed from: е  reason: contains not printable characters */
    private static final int f423 = 4;

    /* renamed from: ж  reason: contains not printable characters */
    private static final int f424 = 6;

    /* renamed from: з  reason: contains not printable characters */
    private static final int f425 = 8;

    /* renamed from: и  reason: contains not printable characters */
    private static final int f426 = 9;

    /* renamed from: й  reason: contains not printable characters */
    private static final int f427 = 10;

    /* renamed from: к  reason: contains not printable characters */
    private static final int f428 = 11;

    /* renamed from: л  reason: contains not printable characters */
    private static final int f429 = 12;

    /* renamed from: м  reason: contains not printable characters */
    private static final int f430 = 13;

    /* renamed from: н  reason: contains not printable characters */
    private static Context f431 = null;

    /* renamed from: о  reason: contains not printable characters */
    private static Object f432 = null;

    /* renamed from: п  reason: contains not printable characters */
    private static volatile boolean f433 = false;

    /* renamed from: р  reason: contains not printable characters */
    private static long f434 = 0;

    /* renamed from: с  reason: contains not printable characters */
    private static final int f435 = 1;

    /* renamed from: т  reason: contains not printable characters */
    private static final int f436 = 2;

    /* renamed from: у  reason: contains not printable characters */
    private static String f437 = null;

    /* renamed from: ф  reason: contains not printable characters */
    private static boolean f438 = false;

    /* renamed from: х  reason: contains not printable characters */
    private static Class f439 = null;

    /* renamed from: ц  reason: contains not printable characters */
    private static Method f440 = null;

    /* renamed from: ё  reason: contains not printable characters */
    private static final int f441 = 5;

    public static String doAdapter(int i) {
        if (!f433) {
            synchronized (f432) {
                if (!f433) {
                    C0086.m245(f431);
                    C0087.m247(f431);
                    try {
                        Class<?> cls = Class.forName("mtopsdk.mtop.global.SDKUtils");
                        f439 = cls;
                        f440 = cls.getMethod("getCorrectionTime", new Class[0]);
                    } catch (Exception unused) {
                    }
                    f433 = true;
                }
            }
        }
        if (i != f424) {
            if (i != f425) {
                if (i != f427) {
                    return null;
                }
                return m224();
            }
            return m222();
        }
        return m223();
    }

    public static void initialize(Context context) {
        f431 = context;
        f432 = new Object();
    }

    /* renamed from: а  reason: contains not printable characters */
    private static String m222() {
        m225(1);
        return f438 ? "1" : "0";
    }

    /* renamed from: б  reason: contains not printable characters */
    private static String m223() {
        m225(1);
        String str = f437;
        return str == null ? "-1" : str;
    }

    /* renamed from: в  reason: contains not printable characters */
    private static String m224() {
        Context context = f431;
        if (context != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.hardware.usb.action.USB_STATE");
            Intent registerReceiver = context.registerReceiver(null, intentFilter);
            return (registerReceiver == null || !registerReceiver.getBooleanExtra("connected", false)) ? "0" : "1";
        }
        return "0";
    }

    /* renamed from: г  reason: contains not printable characters */
    private static synchronized void m225(int i) {
        Intent registerReceiver;
        synchronized (SecurityBodyAdapter.class) {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                boolean z = true;
                if (f434 == 0 || currentTimeMillis - f434 >= 10000 || ((i != 1 || f437 == null) && i != 2)) {
                    f434 = currentTimeMillis;
                    Context context = f431;
                    if (context != null && (registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) != null) {
                        f437 = registerReceiver.getIntExtra("level", -1) + "";
                        int intExtra = registerReceiver.getIntExtra("status", 1);
                        if (intExtra != 2 && intExtra != f441) {
                            z = false;
                        }
                        f438 = z;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
