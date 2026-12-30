package com.alibaba.wireless.security.middletierplugin.open.fc.strategy;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.alibaba.wireless.security.middletierplugin.open.fc.C0032;
import com.alibaba.wireless.security.middletierplugin.open.fc.C0034;
import com.alibaba.wireless.security.middletierplugin.open.fc.C0036;
import com.alibaba.wireless.security.middletierplugin.open.fc.C0039;
import com.alibaba.wireless.security.middletierplugin.open.fc.FCComponent;
import com.alibaba.wireless.security.middletierplugin.open.fc.InterfaceC0038;
import com.alibaba.wireless.security.middletierplugin.open.fc.strategy.C0026;
import com.alibaba.wireless.security.middletierplugin.д.в.C0057;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class StrategyCenter {

    /* renamed from: ж  reason: contains not printable characters */
    private static final String f101 = "BXLOG";

    /* renamed from: з  reason: contains not printable characters */
    private static HashMap<Long, C0029> f102;

    /* renamed from: й  reason: contains not printable characters */
    private static Handler f104;

    /* renamed from: к  reason: contains not printable characters */
    private static Handler f105;

    /* renamed from: л  reason: contains not printable characters */
    private static long f106;

    /* renamed from: н  reason: contains not printable characters */
    static volatile int f108;

    /* renamed from: о  reason: contains not printable characters */
    static volatile int f109;

    /* renamed from: а  reason: contains not printable characters */
    private Context f110;

    /* renamed from: б  reason: contains not printable characters */
    private C0030 f111;

    /* renamed from: в  reason: contains not printable characters */
    private ISecurityGuardPlugin f112 = null;

    /* renamed from: г  reason: contains not printable characters */
    private String f113 = "key_login_module";

    /* renamed from: д  reason: contains not printable characters */
    private volatile int f114 = 0;

    /* renamed from: е  reason: contains not printable characters */
    private volatile long f115;

    /* renamed from: ё  reason: contains not printable characters */
    private volatile int f116;

    /* renamed from: и  reason: contains not printable characters */
    private static Object f103 = new Object();

    /* renamed from: м  reason: contains not printable characters */
    private static final Object f107 = new Object();

    /* renamed from: com.alibaba.wireless.security.middletierplugin.open.fc.strategy.StrategyCenter$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    class RunnableC0021 implements Runnable {
        RunnableC0021() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int m107 = C0032.m107();
            if ((m107 != 6 && m107 != 7) || StrategyCenter.f108 >= 10) {
                C0032.m96();
                return;
            }
            StrategyCenter.f104.postDelayed(this, 30000L);
            StrategyCenter.f108++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alibaba.wireless.security.middletierplugin.open.fc.strategy.StrategyCenter$б  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public class RunnableC0022 implements Runnable {

        /* renamed from: а  reason: contains not printable characters */
        final /* synthetic */ String f118;

        RunnableC0022(String str) {
            this.f118 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                StrategyCenter.this.f112.getRouter().doCommand(13426, new Object[]{this.f118, Integer.valueOf(C0057.m184())});
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alibaba.wireless.security.middletierplugin.open.fc.strategy.StrategyCenter$в  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public class RunnableC0023 implements Runnable {

        /* renamed from: а  reason: contains not printable characters */
        final /* synthetic */ long f120;

        RunnableC0023(long j) {
            this.f120 = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                int m99 = C0032.m99();
                if (m99 == 2) {
                    StrategyCenter.f104.postDelayed(this, 3000L);
                } else {
                    String str = "[StrategyCenter][processFCContent] start activity-timeout-check: backgroudState=" + m99 + " app not in background we start check now";
                    StrategyCenter.this.f111.clearTimeoutItem(this.f120);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alibaba.wireless.security.middletierplugin.open.fc.strategy.StrategyCenter$г  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public class RunnableC0024 implements Runnable {

        /* renamed from: а  reason: contains not printable characters */
        final /* synthetic */ long f122;

        /* renamed from: б  reason: contains not printable characters */
        final /* synthetic */ boolean f123;

        /* renamed from: в  reason: contains not printable characters */
        final /* synthetic */ String f124;

        /* renamed from: г  reason: contains not printable characters */
        final /* synthetic */ boolean f125;

        /* renamed from: д  reason: contains not printable characters */
        final /* synthetic */ int f126;

        RunnableC0024(long j, boolean z, String str, boolean z2, int i) {
            this.f122 = j;
            this.f123 = z;
            this.f124 = str;
            this.f125 = z2;
            this.f126 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (StrategyCenter.f103) {
                String str = "[StrategyCenter][processFCContent] api-timeout-thread: check enter and sessionId=" + this.f122;
                if (StrategyCenter.f102 != null && StrategyCenter.f102.containsKey(Long.valueOf(this.f122))) {
                    C0032.m108(this.f123, 4, this.f124);
                    StrategyCenter.m63(this.f122, 8, this.f125, null);
                    C0032.m110(InterfaceC0038.f241, 0, 0L, "", "Apitimeout", "" + this.f126, "" + this.f122, this.f124, this.f123 ? 7 : 1, false);
                    String str2 = "[StrategyCenter][processFCContent] api-timeout-thread: SesseionID: " + this.f122 + "   BXUserReport: Apitimeout=";
                }
                C0032.m108(this.f123, 0, this.f124);
                int m107 = C0032.m107();
                if ((m107 == 6 || m107 == 7) && StrategyCenter.f109 < 10) {
                    StrategyCenter.f104.postDelayed(this, 3000L);
                    StrategyCenter.f109++;
                }
            }
        }
    }

    /* renamed from: com.alibaba.wireless.security.middletierplugin.open.fc.strategy.StrategyCenter$д  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    static class RunnableC0025 implements Runnable {

        /* renamed from: а  reason: contains not printable characters */
        final /* synthetic */ int f128;

        /* renamed from: б  reason: contains not printable characters */
        final /* synthetic */ long f129;

        /* renamed from: в  reason: contains not printable characters */
        final /* synthetic */ boolean f130;

        /* renamed from: г  reason: contains not printable characters */
        final /* synthetic */ HashMap f131;

        RunnableC0025(int i, long j, boolean z, HashMap hashMap) {
            this.f128 = i;
            this.f129 = j;
            this.f130 = z;
            this.f131 = hashMap;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (StrategyCenter.f103) {
                try {
                    if (this.f128 == 1) {
                        if (Build.VERSION.SDK_INT < 21) {
                            CookieSyncManager.getInstance().sync();
                        } else {
                            CookieManager.getInstance().flush();
                        }
                    }
                } catch (Exception e) {
                    String str = "[StrategyCenter][processStrategyList] CookieManager : " + e.getMessage();
                }
                StrategyCenter.m63(this.f129, this.f128, this.f130, this.f131);
            }
        }
    }

    public StrategyCenter(Context context, HashMap hashMap) {
        this.f110 = null;
        this.f111 = null;
        this.f115 = 0L;
        this.f116 = 0;
        this.f110 = context;
        try {
            f102 = new HashMap<>();
            this.f111 = C0030.m92(context.getApplicationContext());
            HandlerThread handlerThread = new HandlerThread("FC-StrategyCenter");
            handlerThread.start();
            f104 = new Handler(handlerThread.getLooper());
            if (hashMap != null && hashMap.containsKey(this.f113)) {
                C0036.m117(((Boolean) hashMap.get(this.f113)).booleanValue());
            }
            f104.postDelayed(new RunnableC0021(), 10000L);
        } catch (Exception e) {
            this.f116 = 2303;
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder();
            sb.append("mUIBrige=");
            sb.append(this.f111 == null ? "0" : "1");
            sb.append(",mHandler=");
            sb.append(f104 != null ? "1" : "0");
            C0032.m110(InterfaceC0038.f234, 0, 7L, message, "Strategycenter", sb.toString(), C0036.m114() ? "true" : "false", "", 1, false);
        }
        this.f115 = System.currentTimeMillis();
    }

    public static boolean isLoginBxViewIntervalCheckPassLocked(C0029 c0029) {
        if (c0029.m91() == 0) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = f106;
        return j <= 0 || currentTimeMillis >= j;
    }

    /* renamed from: е  reason: contains not printable characters */
    private void m62(C0029 c0029) {
        String m72 = c0029.m72();
        if (this.f112 == null || m72.isEmpty()) {
            return;
        }
        if (f105 == null) {
            HandlerThread handlerThread = new HandlerThread("FC-Subtype");
            handlerThread.start();
            f105 = new Handler(handlerThread.getLooper());
        }
        f105.post(new RunnableC0022(m72));
    }

    /* renamed from: ж  reason: contains not printable characters */
    static void m63(long j, int i, boolean z, HashMap hashMap) {
        StringBuilder sb;
        C0026.EnumC0027 enumC0027;
        Iterator<Long> it;
        String str;
        String str2;
        HashMap hashMap2 = hashMap;
        try {
            String str3 = "[StrategyCenter][processStrategyListLocked] enter sessionid=" + j + " and uiResult=" + i + " processAll=" + z + " extraInfo=" + hashMap2;
            String str4 = " mAction=";
            String str5 = "result_extra";
            boolean z2 = true;
            if (!z) {
                C0029 c0029 = f102.get(Long.valueOf(j));
                if (c0029 != null && !c0029.m68(true)) {
                    String str6 = "[StrategyCenter][processStrategyListLocked] find the sessionId=" + j + " and process single one";
                    C0026.EnumC0027 enumC00272 = C0026.EnumC0027.FAIL;
                    if (i == 1) {
                        C0039.m119(InterfaceC0038.f245);
                        enumC0027 = c0029.m74();
                    } else if (i == 4) {
                        C0039.m119(InterfaceC0038.f246);
                        enumC0027 = C0026.EnumC0027.CANCEL;
                    } else if (i == 8) {
                        C0039.m119(InterfaceC0038.f248);
                        enumC0027 = C0026.EnumC0027.TIMEOUT;
                    } else {
                        C0039.m119(InterfaceC0038.f247);
                        enumC0027 = C0026.EnumC0027.FAIL;
                    }
                    if (hashMap != null) {
                        c0029.m76().put("result_extra", hashMap);
                    }
                    String str7 = "[StrategyCenter][processStrategyListLocked] onStrategy3 sessionId=" + j + " mAction=" + c0029.m74() + " subAction=" + c0029.m75() + " extra=" + c0029.m76();
                    c0029.m79().onStrategy(j, enumC0027, c0029.m75(), c0029.m76());
                    if (c0029.m89()) {
                        C0032.m110(InterfaceC0038.f243, 0, 0L, "", "Processstrategylistlockedonatrategysingleself", "" + enumC0027.m65() + "|" + c0029.m75() + "|" + (c0029.m76() == null ? "" : c0029.m76().toString()), "" + j, c0029.m73(), c0029.m87() ? 7 : 1, true);
                        String str8 = "[StrategyCenter][processStrategyListLocked] SesseionID: " + j + "   BXUserReport: Processstrategylistlockedonatrategysingleself";
                    }
                    C0039.m119(InterfaceC0038.f243);
                    f102.remove(Long.valueOf(j));
                    return;
                }
                sb = new StringBuilder();
                sb.append("[StrategyCenter][processStrategyListLocked] Error: not find the sessionId=");
                sb.append(j);
                sb.append(" to process single one");
            } else if (f102.get(Long.valueOf(j)) != null) {
                String str9 = "[StrategyCenter][processStrategyListLocked] find the sessionId=" + j + " and process all session";
                Iterator<Long> it2 = f102.keySet().iterator();
                while (it2.hasNext()) {
                    Long next = it2.next();
                    C0029 c00292 = f102.get(next);
                    String str10 = "[StrategyCenter][processStrategyListLocked] key=" + next;
                    if (c00292.m68(z2)) {
                        it = it2;
                        str = str4;
                        str2 = str5;
                    } else {
                        C0026.EnumC0027 enumC00273 = C0026.EnumC0027.FAIL;
                        if (i == z2) {
                            C0039.m119(InterfaceC0038.f245);
                            enumC00273 = c00292.m74();
                        } else if (i == 4) {
                            C0039.m119(InterfaceC0038.f246);
                            enumC00273 = C0026.EnumC0027.CANCEL;
                        } else if (i == 8) {
                            C0039.m119(InterfaceC0038.f248);
                            enumC00273 = C0026.EnumC0027.TIMEOUT;
                        } else {
                            C0039.m119(InterfaceC0038.f247);
                        }
                        if (hashMap2 != null) {
                            c00292.m76().put(str5, hashMap2);
                        }
                        if (i != z2) {
                            C0036.m116(c00292);
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("[StrategyCenter][processStrategyListLocked] onStrategy1 key=");
                        sb2.append(next);
                        sb2.append(str4);
                        sb2.append(enumC00273);
                        sb2.append(" item=");
                        str = str4;
                        str2 = str5;
                        sb2.append(c00292.m75());
                        sb2.append(" extra=");
                        sb2.append(c00292.m76());
                        sb2.toString();
                        c00292.m79().onStrategy(next.longValue(), enumC00273, c00292.m75(), c00292.m76());
                        if (c00292.m89()) {
                            String hashMap3 = c00292.m76() == null ? "" : c00292.m76().toString();
                            String str11 = next.longValue() == j ? "Processstrategylistlockedonstrategyallself" : "Processstrategylistlockedonstrategyallother";
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("");
                            sb3.append(enumC00273.m65());
                            sb3.append("|");
                            it = it2;
                            sb3.append(c00292.m75());
                            sb3.append("|");
                            sb3.append(hashMap3);
                            C0032.m110(InterfaceC0038.f243, 0, 0L, "", str11, sb3.toString(), "" + j, c00292.m73(), c00292.m87() ? 7 : 1, true);
                            String str12 = "[StrategyCenter][processStrategyListLocked] SesseionID: " + j + "   BXUserReport: Processstrategylistlockedonstrategyallself";
                        } else {
                            it = it2;
                        }
                        C0039.m119(InterfaceC0038.f243);
                    }
                    it2 = it;
                    hashMap2 = hashMap;
                    str4 = str;
                    str5 = str2;
                    z2 = true;
                }
                f102.clear();
                return;
            } else {
                C0039.m119(InterfaceC0038.f238);
                sb = new StringBuilder();
                sb.append("[StrategyCenter][processStrategyListLocked] Error: not find the sessionId=");
                sb.append(j);
                sb.append(" to process all");
            }
            sb.toString();
        } catch (Exception e) {
            C0032.m110(InterfaceC0038.f238, 2303, 0L, "" + e.getMessage(), "Processstrategylistlockedexception", null, "" + j, null, 3, false);
            String str13 = "[StrategyCenter][processStrategyListLocked] Exception SesseionID: " + j + "   BXUserReport: Processstrategylistlockedexception";
            String str14 = "[StrategyCenter][processStrategyListLocked] Exception=" + e.getMessage();
            C0039.m119(InterfaceC0038.f238);
            f102.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ё  reason: contains not printable characters */
    public static void m64(long j, int i, boolean z, HashMap hashMap) {
        RunnableC0025 runnableC0025 = new RunnableC0025(i, j, z, hashMap);
        Handler handler = f104;
        if (handler != null) {
            handler.post(runnableC0025);
        }
    }

    public boolean needFCProcessOrNot(int i, HashMap hashMap) {
        return i == C0034.EnumC0035.NC.m111() || i == C0034.EnumC0035.FL.m111() || i == C0034.EnumC0035.SG.m111();
    }

    public boolean needFCProcessOrNotV2(int i, String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        try {
            int i2 = new JSONObject(str).getInt("httpCode");
            if (i2 != C0034.EnumC0035.NC.m111() && i2 != C0034.EnumC0035.FL.m111()) {
                if (i2 != C0034.EnumC0035.SG.m111()) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            String str2 = "needFCProcessOrNot Exception: " + e.getMessage();
            return false;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:26|27|(13:(24:114|115|(2:209|210)|117|(1:119)|123|124|(3:126|127|126)(1:207)|(4:170|171|91|(7:96|(1:98)(1:109)|99|100|101|102|104)(1:95))|172|173|174|175|(1:180)(1:178)|171|91|(1:93)|96|(0)(0)|99|100|101|102|104)|33|34|(3:37|38|(6:72|73|74|75|76|77)(2:46|31c))|91|(0)|96|(0)(0)|99|100|101|102|104)|29|30|31|32) */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x04b8, code lost:
        r2 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c8, code lost:
        if (com.alibaba.wireless.security.middletierplugin.open.fc.C0036.m114() == false) goto L117;
     */
    /* JADX WARN: Removed duplicated region for block: B:152:0x046a A[Catch: Exception -> 0x0471, TRY_ENTER, TRY_LEAVE, TryCatch #14 {Exception -> 0x0471, blocks: (B:152:0x046a, B:114:0x02fa, B:116:0x0300, B:118:0x0306, B:120:0x030c, B:122:0x031a, B:123:0x031c, B:142:0x03ce, B:143:0x03cf), top: B:207:0x02fa }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void processFCContent(int i, HashMap hashMap, IStrategyCallback iStrategyCallback, int i2) {
        String str;
        String str2;
        String str3;
        String str4;
        long j;
        C0029 c0029;
        boolean z;
        String str5;
        C0029 c00292;
        String str6;
        boolean z2;
        String str7;
        String str8;
        long currentTimeMillis = System.currentTimeMillis();
        boolean m101 = C0032.m101(i2, hashMap);
        if (this.f114 == 0) {
            synchronized (StrategyCenter.class) {
                if (this.f114 == 0) {
                    int i3 = this.f116;
                    str6 = "";
                    C0032.m110(InterfaceC0038.f250, i3, 0L, "", "ProcessfccontentStrategycenter", C0036.m114() ? "true" : "false", "" + this.f115, C0036.m113(i2, hashMap, null, C0036.f214, C0036.f216), 1, false);
                    this.f114 = 1;
                }
            }
        }
        String str9 = "Processfccontent";
        String str10 = "";
        String str11 = "";
        try {
            String str12 = "[StrategyCenter][processFCContent] enter content=" + hashMap;
            C0029 c00293 = new C0029(i, hashMap, iStrategyCallback, i2);
            str9 = "Processfccontent|Strategyitem";
            String str13 = "" + c00293.m90();
            try {
                String str14 = "" + c00293.m78();
                try {
                    try {
                        try {
                            if (c00293.m86()) {
                                try {
                                    if (c00293.m85()) {
                                        try {
                                        } catch (Exception unused) {
                                            str10 = str14;
                                            str2 = "";
                                            str = str13;
                                            C0032.m110(InterfaceC0038.f236, 0, System.currentTimeMillis() - currentTimeMillis, "", str9, str, str10, str2, !m101 ? 7 : 1, false);
                                            String str15 = "[StrategyCenter][processFCContent] SesseionID: " + str10 + "   BXUserReport: " + str9;
                                            return;
                                        }
                                    }
                                    str9 = str9 + "|Showui";
                                    if (iStrategyCallback != null) {
                                        iStrategyCallback.onPreStrategy(c00293.m78(), true);
                                        str9 = (str9 + "|Onprestrategybegin" + System.currentTimeMillis()) + "|Onprestrategyend" + System.currentTimeMillis();
                                    }
                                    long m78 = c00293.m78();
                                    try {
                                        if (f102 != null) {
                                            try {
                                                synchronized (f103) {
                                                    try {
                                                        if (C0036.m115(c00293, f102.size() >= 1)) {
                                                            f102.put(Long.valueOf(m78), c00293);
                                                            try {
                                                                if (f102.size() == 1) {
                                                                    if (FCComponent.getFcbxstSwitch() > 0) {
                                                                        m62(c00293);
                                                                    }
                                                                    this.f111.m95(this.f110, c00293);
                                                                    RunnableC0023 runnableC0023 = new RunnableC0023(m78);
                                                                    if (f104 != null) {
                                                                        str6 = str14;
                                                                        f104.postDelayed(runnableC0023, 3000L);
                                                                    } else {
                                                                        str6 = str14;
                                                                    }
                                                                    str9 = str9 + "|Startactivity";
                                                                } else {
                                                                    str6 = str14;
                                                                    String str16 = "[StrategyCenter][processFCContent] mStrategyItemList.size() != 1 equal=" + f102.size();
                                                                    if (!c00293.m88()) {
                                                                        str9 = str9 + "|Removeitem";
                                                                        f102.remove(Long.valueOf(m78));
                                                                        z2 = false;
                                                                        if (z2 || c00293.m69() <= 0) {
                                                                            j = m78;
                                                                            str4 = str6;
                                                                            c0029 = c00293;
                                                                            z = z2;
                                                                        } else {
                                                                            String str17 = str9 + "|Startapitimeoutmonitor";
                                                                            try {
                                                                                boolean z3 = f102.size() == 1;
                                                                                String m73 = c00293.m73();
                                                                                C0032.m108(m101, 2, c00293.m73());
                                                                                j = m78;
                                                                                str4 = str6;
                                                                                c0029 = c00293;
                                                                                try {
                                                                                    RunnableC0024 runnableC0024 = new RunnableC0024(j, m101, m73, z3, i);
                                                                                    if (f104 != null) {
                                                                                        f104.postDelayed(runnableC0024, c0029.m69());
                                                                                        String str18 = "[StrategyCenter][processFCContent] timeoutRunable postDelay=" + c0029.m69();
                                                                                    }
                                                                                    z = z2;
                                                                                    str9 = str17;
                                                                                } catch (Throwable th) {
                                                                                    th = th;
                                                                                    throw th;
                                                                                }
                                                                            } catch (Throwable th2) {
                                                                                th = th2;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                z2 = true;
                                                                if (z2) {
                                                                }
                                                                j = m78;
                                                                str4 = str6;
                                                                c0029 = c00293;
                                                                z = z2;
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                            }
                                                        } else {
                                                            j = m78;
                                                            str4 = str14;
                                                            c0029 = c00293;
                                                            z = false;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                    }
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                            }
                                        } else {
                                            j = m78;
                                            str4 = str14;
                                            c0029 = c00293;
                                            z = false;
                                        }
                                        try {
                                            if (z && c0029.m88()) {
                                                c00292 = c0029;
                                                str11 = c00292.m73();
                                                if (!C0032.m101(i2, hashMap) || c00292.m89()) {
                                                    C0032.m110(InterfaceC0038.f241, 0, System.currentTimeMillis() - currentTimeMillis, "", str9, str13, str4, str11, m101 ? 7 : 1, false);
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append("[StrategyCenter][processFCContent] SesseionID: ");
                                                    str3 = str4;
                                                    sb.append(str3);
                                                    sb.append("   BXUserReport: ");
                                                    sb.append(str9);
                                                    sb.toString();
                                                    return;
                                                }
                                                return;
                                            }
                                            if (c00292.m68(true) || iStrategyCallback == null) {
                                                str9 = str5;
                                            } else {
                                                String str19 = "[StrategyCenter][processFCContent] Faildirect and sessionId=" + c00292.m78() + " mainAction=" + c00292.m74() + " subAction=" + c00292.m75();
                                                iStrategyCallback.onStrategy(j, C0026.EnumC0027.FAIL, c00292.m75(), c00292.m76());
                                                str9 = str5 + "Onstrategy";
                                            }
                                            str11 = c00292.m73();
                                            if (C0032.m101(i2, hashMap)) {
                                            }
                                            C0032.m110(InterfaceC0038.f241, 0, System.currentTimeMillis() - currentTimeMillis, "", str9, str13, str4, str11, m101 ? 7 : 1, false);
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append("[StrategyCenter][processFCContent] SesseionID: ");
                                            str3 = str4;
                                            sb2.append(str3);
                                            sb2.append("   BXUserReport: ");
                                            sb2.append(str9);
                                            sb2.toString();
                                            return;
                                        } catch (Exception unused2) {
                                            str9 = str5;
                                            str2 = "";
                                            str = str13;
                                            str10 = str4;
                                            C0032.m110(InterfaceC0038.f236, 0, System.currentTimeMillis() - currentTimeMillis, "", str9, str, str10, str2, !m101 ? 7 : 1, false);
                                            String str152 = "[StrategyCenter][processFCContent] SesseionID: " + str10 + "   BXUserReport: " + str9;
                                            return;
                                        }
                                        str5 = str9 + "Faildirect";
                                        c00292 = c0029;
                                    } catch (Exception unused3) {
                                    }
                                } catch (Exception unused4) {
                                    str4 = str14;
                                }
                            }
                            sb2.append(str3);
                            sb2.append("   BXUserReport: ");
                            sb2.append(str9);
                            sb2.toString();
                            return;
                        } catch (Exception unused5) {
                            str10 = str3;
                            str2 = str11;
                            str = str13;
                            C0032.m110(InterfaceC0038.f236, 0, System.currentTimeMillis() - currentTimeMillis, "", str9, str, str10, str2, !m101 ? 7 : 1, false);
                            String str1522 = "[StrategyCenter][processFCContent] SesseionID: " + str10 + "   BXUserReport: " + str9;
                            return;
                        }
                        if (!c00292.m68(true) && iStrategyCallback != null) {
                            try {
                                if (FCComponent.getLoginBxViewIntervalSwitch() > 0 && c00292.m85() && C0036.m114() && "me.ele".equals(this.f110.getPackageName())) {
                                    synchronized (f107) {
                                        try {
                                            if (isLoginBxViewIntervalCheckPassLocked(c00292)) {
                                                String str20 = "[StrategyCenter][processFCContent] not bxui directcallback and sessionId=" + c00292.m78() + " mainAction=" + c00292.m74() + " subAction=" + c00292.m75();
                                                iStrategyCallback.onPreStrategy(c00292.m78(), false);
                                                String str21 = (str9 + "Onprestrategybegin" + System.currentTimeMillis()) + "Onprestrategyend" + System.currentTimeMillis();
                                                try {
                                                    str8 = str21;
                                                    try {
                                                        iStrategyCallback.onStrategy(c00292.m78(), c00292.m74(), c00292.m75(), c00292.m76());
                                                        str9 = str8 + "Onstrategy";
                                                        if (c00292.m91() > 0) {
                                                            f106 = System.currentTimeMillis() + c00292.m91();
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        throw th;
                                                    }
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    str8 = str21;
                                                }
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                        }
                                    }
                                } else {
                                    String str22 = "[StrategyCenter][processFCContent] not bxui directcallback and sessionId=" + c00292.m78() + " mainAction=" + c00292.m74() + " subAction=" + c00292.m75();
                                    iStrategyCallback.onPreStrategy(c00292.m78(), false);
                                    String str23 = (str9 + "Onprestrategybegin" + System.currentTimeMillis()) + "Onprestrategyend" + System.currentTimeMillis();
                                    try {
                                        str7 = str23;
                                        try {
                                            iStrategyCallback.onStrategy(c00292.m78(), c00292.m74(), c00292.m75(), c00292.m76());
                                            str9 = str7 + "Onstrategy";
                                        } catch (Exception unused6) {
                                            str9 = str7;
                                            str2 = "";
                                            str = str13;
                                            str10 = str4;
                                            C0032.m110(InterfaceC0038.f236, 0, System.currentTimeMillis() - currentTimeMillis, "", str9, str, str10, str2, !m101 ? 7 : 1, false);
                                            String str15222 = "[StrategyCenter][processFCContent] SesseionID: " + str10 + "   BXUserReport: " + str9;
                                            return;
                                        }
                                    } catch (Exception unused7) {
                                        str7 = str23;
                                    }
                                }
                            } catch (Exception unused8) {
                            }
                        }
                        str11 = c00292.m73();
                        if (C0032.m101(i2, hashMap)) {
                        }
                        C0032.m110(InterfaceC0038.f241, 0, System.currentTimeMillis() - currentTimeMillis, "", str9, str13, str4, str11, m101 ? 7 : 1, false);
                        StringBuilder sb22 = new StringBuilder();
                        sb22.append("[StrategyCenter][processFCContent] SesseionID: ");
                        str3 = str4;
                    } catch (Exception unused9) {
                        str3 = str4;
                        str10 = str3;
                        str2 = str11;
                        str = str13;
                        C0032.m110(InterfaceC0038.f236, 0, System.currentTimeMillis() - currentTimeMillis, "", str9, str, str10, str2, !m101 ? 7 : 1, false);
                        String str152222 = "[StrategyCenter][processFCContent] SesseionID: " + str10 + "   BXUserReport: " + str9;
                        return;
                    }
                    str4 = str14;
                    c00292 = c00293;
                    str9 = str9 + "Directcallback";
                } catch (Exception unused10) {
                    str3 = str14;
                }
            } catch (Exception unused11) {
            }
        } catch (Exception unused12) {
            str = "";
            str2 = "";
        }
    }

    public void processFCContentV2(String str, IStrategyCallback iStrategyCallback) {
        if (str == null || str.length() <= 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt("httpCode");
            String string = jSONObject.getString("header");
            if (string != null) {
                processFCContent(i, C0036.m112(new JSONObject(string)), iStrategyCallback, 0);
            }
        } catch (Exception e) {
            String str2 = "[StrategyCenter][processFCContentV2] Exception: " + e.getMessage();
        }
    }

    public void setPlugin(ISecurityGuardPlugin iSecurityGuardPlugin) {
        this.f112 = iSecurityGuardPlugin;
    }
}
