package com.alibaba.wireless.security.middletierplugin.open.fc;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import android.os.SystemClock;
import android.util.Base64;
import com.alibaba.wireless.security.framework.utils.UserTrackMethodJniBridge;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import java.util.HashMap;
import java.util.List;
/* renamed from: com.alibaba.wireless.security.middletierplugin.open.fc.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0032 {

    /* renamed from: а  reason: contains not printable characters */
    private static volatile int f181 = 0;

    /* renamed from: б  reason: contains not printable characters */
    private static ISecurityGuardPlugin f182 = null;

    /* renamed from: в  reason: contains not printable characters */
    public static volatile Handler f183 = null;

    /* renamed from: г  reason: contains not printable characters */
    public static final int f184 = 1;

    /* renamed from: д  reason: contains not printable characters */
    public static final int f185 = 2;

    /* renamed from: е  reason: contains not printable characters */
    public static final int f186 = 4;

    /* renamed from: ж  reason: contains not printable characters */
    public static final int f187 = 7;

    /* renamed from: ё  reason: contains not printable characters */
    public static final int f188 = 3;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alibaba.wireless.security.middletierplugin.open.fc.а$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public static class RunnableC0033 implements Runnable {

        /* renamed from: а  reason: contains not printable characters */
        final /* synthetic */ int f189;

        /* renamed from: б  reason: contains not printable characters */
        final /* synthetic */ int f190;

        /* renamed from: в  reason: contains not printable characters */
        final /* synthetic */ long f191;

        /* renamed from: г  reason: contains not printable characters */
        final /* synthetic */ String f192;

        /* renamed from: д  reason: contains not printable characters */
        final /* synthetic */ String f193;

        /* renamed from: е  reason: contains not printable characters */
        final /* synthetic */ String f194;

        /* renamed from: ж  reason: contains not printable characters */
        final /* synthetic */ String f195;

        /* renamed from: з  reason: contains not printable characters */
        final /* synthetic */ boolean f196;

        /* renamed from: ё  reason: contains not printable characters */
        final /* synthetic */ String f197;

        RunnableC0033(int i, int i2, long j, String str, String str2, String str3, String str4, String str5, boolean z) {
            this.f189 = i;
            this.f190 = i2;
            this.f191 = j;
            this.f192 = str;
            this.f193 = str2;
            this.f194 = str3;
            this.f197 = str4;
            this.f195 = str5;
            this.f196 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0032.m106(this.f189, this.f190, this.f191, this.f192, this.f193, this.f194, this.f197, this.f195, this.f196);
        }
    }

    /* renamed from: а  reason: contains not printable characters */
    public static void m96() {
        try {
            f182.getRouter().doCommand(70503, new Object[0]);
        } catch (Exception e) {
            String str = "deleteSampleLog : " + e.getMessage();
        }
    }

    /* renamed from: б  reason: contains not printable characters */
    private static int m97() {
        if (f181 == 0) {
            synchronized (C0032.class) {
                if (f181 == 0) {
                    try {
                        f181 = Process.myPid();
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return f181;
    }

    /* renamed from: в  reason: contains not printable characters */
    public static void m98(ISecurityGuardPlugin iSecurityGuardPlugin) {
        f182 = iSecurityGuardPlugin;
    }

    /* renamed from: г  reason: contains not printable characters */
    public static int m99() {
        int i = 2;
        try {
            if (f182 != null) {
                i = ((Integer) f182.getRouter().doCommand(12610, new Object[0])).intValue();
                String str = "BXLOG isBackground ret1 = : " + i;
            }
        } catch (Exception e) {
            String str2 = "isBackground : " + e.getMessage();
        }
        String str3 = "isBackground ret2 = : " + i;
        return i + 1;
    }

    /* renamed from: д  reason: contains not printable characters */
    public static int m100(Context context) {
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.processName.equals(context.getPackageName())) {
                return runningAppProcessInfo.importance == 400 ? 1 : 0;
            }
        }
        return 99;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002c A[RETURN] */
    /* renamed from: е  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m101(int i, HashMap hashMap) {
        String str;
        if (hashMap != null) {
            if (hashMap.containsKey(C0036.f203)) {
                Object obj = hashMap.get(C0036.f203);
                if (i == 0) {
                    str = (String) obj;
                } else if (i == 1) {
                    str = (String) ((List) obj).get(0);
                }
                return !C0036.f223.equals(str);
            }
        }
        str = "";
        if (!C0036.f223.equals(str)) {
        }
    }

    /* renamed from: ж  reason: contains not printable characters */
    public static void m102(int i, int i2, long j, String str, String str2, String str3, String str4, String str5) {
        m103("{mn:" + i + ",ec:" + i2 + ",msg:" + str + ",tc:" + j + ",cp:" + str2 + ",ext:" + str3 + ",sid:" + str4 + ",bxuid:" + str5 + "}");
    }

    /* renamed from: з  reason: contains not printable characters */
    public static void m103(String str) {
        try {
            f182.getRouter().doCommand(70501, new Object[]{new String(Base64.encode(("BXREPORT=1|BackGroud=" + m99() + "|BackGroundNew=" + m100(f182.getContext()) + "|Pid=" + m97() + "|Content=" + str).getBytes(), 0))});
        } catch (Exception e) {
            String str2 = "reportBy9006Impl : " + e.getMessage();
        }
    }

    /* renamed from: и  reason: contains not printable characters */
    public static void m104(int i, int i2, long j, String str, String str2, String str3, String str4, String str5) {
        UserTrackMethodJniBridge.addUtRecord("" + i, i2, 7, FCComponent.getPluginVersion(), j, "BXREPORT=1|BackGroud=" + m99() + "|BackGroundNew=" + m100(f182.getContext()) + "|Pid=" + m97() + "|Errmsg=" + str, str2, str3, str4, str5);
    }

    /* renamed from: й  reason: contains not printable characters */
    public static int m105(String str, boolean z) {
        try {
            String str2 = "";
            String str3 = "saveAndReportLocalLogBy9006---> content = " + str;
            if (str != null && !str.isEmpty()) {
                str2 = new String(Base64.encode(("BXREPORT=2|BackGroud=" + m99() + "|BackGroundNew=" + m100(f182.getContext()) + "|Pid=" + m97() + "|Content=" + str).getBytes(), 0));
            }
            return ((Integer) f182.getRouter().doCommand(70502, new Object[]{str2, Boolean.valueOf(z)})).intValue();
        } catch (Exception e) {
            String str4 = "reportBy9006Impl : " + e.getMessage();
            return -1;
        }
    }

    /* renamed from: к  reason: contains not printable characters */
    public static void m106(int i, int i2, long j, String str, String str2, String str3, String str4, String str5, boolean z) {
        m105("{mn:" + i + ",ec:" + i2 + ",msg:" + str + ",tc:" + j + ",cp:" + str2 + ",ext:" + str3 + ",sid:" + str4 + ",bxuid:" + str5 + "}", z);
    }

    /* renamed from: л  reason: contains not printable characters */
    public static int m107() {
        return m105("", true);
    }

    /* renamed from: м  reason: contains not printable characters */
    public static void m108(boolean z, int i, String str) {
        try {
            String str2 = "[UIBridge] start updating sampling status is status=" + i + " isSample=" + z + " bxuuid=" + str;
            if (f182 == null || !z) {
                return;
            }
            f182.getRouter().doCommand(71501, new Object[]{Integer.valueOf(i), Long.valueOf(SystemClock.elapsedRealtime()), str});
        } catch (Exception unused) {
        }
    }

    /* renamed from: н  reason: contains not printable characters */
    public static void m109(String str) {
        try {
            if (f182 != null) {
                f182.getRouter().doCommand(70505, new Object[]{str});
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: ё  reason: contains not printable characters */
    public static void m110(int i, int i2, long j, String str, String str2, String str3, String str4, String str5, int i3, boolean z) {
        if ((i3 & 1) == 1) {
            try {
                m104(i, i2, j, str, str2, str3, str4, str5);
            } catch (Exception e) {
                String str6 = "makeBXMutiReport : " + e.getMessage();
                return;
            }
        }
        if ((i3 & 2) == 2) {
            m102(i, i2, j, str, str2, str3, str4, str5);
        }
        if ((i3 & 4) == 4) {
            if (f183 == null) {
                synchronized (C0032.class) {
                    if (f183 == null) {
                        HandlerThread handlerThread = new HandlerThread("FC-SampleHandler");
                        handlerThread.start();
                        f183 = new Handler(handlerThread.getLooper());
                    }
                }
            }
            if (f183 != null) {
                f183.post(new RunnableC0033(i, i2, j, str, str2, str3, str4, str5, z));
            }
        }
    }
}
