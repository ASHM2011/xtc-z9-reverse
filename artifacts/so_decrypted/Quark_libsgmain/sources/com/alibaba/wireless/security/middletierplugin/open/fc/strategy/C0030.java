package com.alibaba.wireless.security.middletierplugin.open.fc.strategy;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.alibaba.wireless.security.middletierplugin.open.fc.C0032;
import com.alibaba.wireless.security.middletierplugin.open.fc.C0036;
import com.alibaba.wireless.security.middletierplugin.open.fc.C0039;
import com.alibaba.wireless.security.middletierplugin.open.fc.InterfaceC0038;
import com.alibaba.wireless.security.open.middletier.fc.ui.ContainerActivity;
import com.alibaba.wireless.security.open.middletier.fc.ui.IUIBridge;
import java.util.HashMap;
/* renamed from: com.alibaba.wireless.security.middletierplugin.open.fc.strategy.в  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0030 extends BroadcastReceiver implements IUIBridge {

    /* renamed from: б  reason: contains not printable characters */
    private static final String f175 = "BXLOG";

    /* renamed from: в  reason: contains not printable characters */
    private static volatile C0030 f176;

    /* renamed from: а  reason: contains not printable characters */
    private HashMap f177 = new HashMap();

    /* renamed from: com.alibaba.wireless.security.middletierplugin.open.fc.strategy.в$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    class RunnableC0031 implements Runnable {

        /* renamed from: а  reason: contains not printable characters */
        final /* synthetic */ String f178;

        /* renamed from: б  reason: contains not printable characters */
        final /* synthetic */ boolean f179;

        RunnableC0031(String str, boolean z) {
            this.f178 = str;
            this.f179 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = "==============content================" + this.f178;
            C0032.m105(this.f178, this.f179);
        }
    }

    private C0030() {
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: а  reason: contains not printable characters */
    public static C0030 m92(Context context) {
        if (f176 == null) {
            synchronized (C0030.class) {
                if (f176 == null) {
                    f176 = new C0030();
                    IntentFilter intentFilter = new IntentFilter("com.alibaba.wireless.security.open.middletier.fc.ui.BXIntentCreate4323");
                    intentFilter.addAction("com.alibaba.wireless.security.open.middletier.fc.ui.BXIntentResult4323");
                    intentFilter.addAction("com.alibaba.wireless.security.open.middletier.fc.ui.BXIntentLog4323");
                    Class<?> cls = Class.forName("com.alibaba.wireless.security.open.middletier.fc.ui.LocalBroadcastManager");
                    cls.getMethod("registerReceiver", BroadcastReceiver.class, IntentFilter.class).invoke(cls.getMethod("getInstance", Context.class).invoke(null, context), f176, intentFilter);
                }
            }
        }
        return f176;
    }

    /* renamed from: г  reason: contains not printable characters */
    private void m93(boolean z, long j) {
        HashMap hashMap = this.f177;
        C0029 c0029 = (C0029) hashMap.get("" + j);
        C0032.m108(z, 0, c0029 != null ? c0029.m73() : null);
    }

    public void addUIItem(long j, Object obj) {
        HashMap hashMap = this.f177;
        hashMap.put("" + j, obj);
    }

    public void clearTimeoutItem(long j) {
        String str = "" + j;
        if (this.f177.containsKey(str)) {
            String str2 = "[UIBridge][clearTimeoutItem] start activity-timeout: SessionID: " + j + " not start the activity !!!";
            C0029 c0029 = (C0029) this.f177.get(str);
            C0032.m110(InterfaceC0038.f242, 0, 0L, "", "Clearactivitystarttimeoutitem", "", "" + j, c0029.m73(), c0029.m87() ? 7 : 1, false);
            String str3 = "[UIBridge][clearTimeoutItem] start activity-timeout: SessionID: " + j + "   BXUserReport: Clearactivitystarttimeoutitem";
            C0032.m108(c0029.m87(), 3, c0029.m73());
            this.f177.clear();
            StrategyCenter.m64(j, 2, true, null);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        StringBuilder sb;
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[UIBridge][onReceive] SessionID: ");
        sb2.append(intent != null ? Long.valueOf(intent.getLongExtra("BXExtraInfoSession4323", 0L)) : "");
        sb2.append("BXUserReport: onReceive BRCAST : ");
        sb2.append(intent != null ? intent.getAction() : "");
        sb2.toString();
        if (intent != null) {
            String action = intent.getAction();
            boolean booleanExtra = intent.getBooleanExtra("BXExtraInfoUIIsSample4323", false);
            String stringExtra = intent.getStringExtra("BXExtraInfoUILog4323");
            if (stringExtra != null) {
                C0032.m109(stringExtra);
            }
            String str2 = "[UIBridge] @@@@@ isSample=" + booleanExtra + " and intent=" + intent.toString();
            if ("com.alibaba.wireless.security.open.middletier.fc.ui.BXIntentCreate4323".equals(action)) {
                long longExtra = intent.getLongExtra("BXExtraInfoSession4323", 0L);
                removeUIItem(longExtra);
                m93(booleanExtra, longExtra);
                sb = new StringBuilder();
                sb.append("[UIBridge][onReceive] SessionID: ");
                sb.append(intent.getLongExtra("BXExtraInfoSession4323", 0L));
                str = " create";
            } else if (!"com.alibaba.wireless.security.open.middletier.fc.ui.BXIntentResult4323".equals(action)) {
                if ("com.alibaba.wireless.security.open.middletier.fc.ui.BXIntentLog4323".equals(action)) {
                    String stringExtra2 = intent.getStringExtra("BXExtraInfoUILog4323");
                    int intExtra = intent.getIntExtra("BXExtraInfoUILogWay4323", 0);
                    if ((intExtra & 2) == 2) {
                        C0032.m103(stringExtra2);
                    }
                    String str3 = "[UIBridge][onReceive] SessionID: " + intent.getLongExtra("BXExtraInfoSession4323", 0L) + " send log";
                    if ((intExtra & 4) == 4 && C0032.f183 != null) {
                        C0032.f183.post(new RunnableC0031(stringExtra2, intent.getBooleanExtra("BXExtraInfoUILogSend4323", false)));
                    }
                    String stringExtra3 = intent.getStringExtra("BXExtraInfoUIInfo4323");
                    String str4 = "[UIBridge][onReceive] sendlog =" + stringExtra3;
                    if (stringExtra3 != null) {
                        String[] split = stringExtra3.split("&");
                        if (split == null || split.length < 2) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(" list length=");
                            sb3.append(split != null ? split.length : 0);
                            sb3.toString();
                            return;
                        }
                        int parseInt = Integer.parseInt(split[0]);
                        String str5 = split[1];
                        String str6 = " status=" + parseInt + " bxuuid=" + str5;
                        C0032.m108(booleanExtra, parseInt, str5);
                        return;
                    }
                    return;
                }
                return;
            } else {
                long longExtra2 = intent.getLongExtra("BXExtraInfoSession4323", 0L);
                StrategyCenter.m64(longExtra2, intent.getIntExtra("BXExtraInfoUIResult4323", 0), true, null);
                m93(booleanExtra, longExtra2);
                sb = new StringBuilder();
                sb.append("[UIBridge][onReceive] SessionID: ");
                sb.append(intent.getLongExtra("BXExtraInfoSession4323", 0L));
                str = " activity_result";
            }
            sb.append(str);
            sb.toString();
        }
    }

    public void removeUIItem(long j) {
        String str = "[UIBridge][removeUIItem] SessionID: " + j + "   BXUserReport: removeactivitystartitem";
        if (this.f177.containsKey("" + j)) {
            this.f177.clear();
        }
    }

    /* renamed from: б  reason: contains not printable characters */
    public C0029 m94(long j) {
        return (C0029) this.f177.get("" + j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045 A[Catch: all -> 0x0052, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x00e4, blocks: (B:3:0x0007, B:30:0x0062, B:32:0x00ba, B:33:0x00bf, B:29:0x005a, B:26:0x0045), top: B:54:0x0007 }] */
    /* renamed from: в  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m95(Context context, C0029 c0029) {
        String str;
        String str2;
        Intent intent;
        boolean z;
        boolean z2 = false;
        try {
            float m80 = c0029.m80();
            float m81 = c0029.m81();
            boolean z3 = (m80 > 0.0f && m80 < 1.0f) || (m81 > 0.0f && m81 < 1.0f);
            boolean z4 = m81 > 0.0f && m81 < 1.0f;
            if (z3) {
                if (z4) {
                    try {
                        intent = new Intent(context, Class.forName("com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity"));
                        z = true;
                    } catch (Throwable unused) {
                    }
                    if (intent == null) {
                        intent = new Intent(context, Class.forName("com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity"));
                    }
                }
                intent = null;
                z = false;
                if (intent == null) {
                }
            } else {
                intent = new Intent(context, ContainerActivity.class);
                z = false;
            }
            intent.putExtra(C0036.f208, c0029.m77());
            intent.putExtra("sessionId", c0029.m78());
            intent.putExtra("bxUUID", c0029.m73());
            intent.putExtra("needUT", c0029.m89());
            intent.putExtra("hideCloseBtn", c0029.m84());
            intent.putExtra("isSample", c0029.m87());
            intent.putExtra("apiTimeOut", c0029.m69());
            intent.putExtra("downloadConfig", c0029.m83());
            intent.putExtra("windowHeight", m80);
            intent.putExtra("closeOverLaySw", c0029.m82());
            if (z) {
                intent.putExtra("windowHeightNew", m81);
            }
            intent.setFlags(268435456);
        } catch (Exception e) {
            e = e;
        }
        try {
            addUIItem(c0029.m78(), c0029);
            context.startActivity(intent);
            C0032.m108(c0029.m87(), 1, c0029.m73());
            C0039.m119(InterfaceC0038.f242);
        } catch (Exception e2) {
            e = e2;
            if (c0029 != null) {
                str2 = c0029.m73();
                str = "" + c0029.m78();
                z2 = c0029.m87();
            } else {
                str = "";
                str2 = str;
            }
            e.printStackTrace();
            e.getMessage();
            C0032.m110(InterfaceC0038.f237, 2303, 0L, e.getMessage(), "Startcontaineractivity", "", str, str2, z2 ? 7 : 1, false);
            StrategyCenter.m64(c0029.m78(), 2, true, null);
            C0039.m119(InterfaceC0038.f237);
        }
    }
}
