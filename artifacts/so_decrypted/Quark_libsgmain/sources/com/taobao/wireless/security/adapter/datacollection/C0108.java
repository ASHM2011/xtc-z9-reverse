package com.taobao.wireless.security.adapter.datacollection;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.alibaba.wireless.security.framework.IRouterComponent;
import com.alibaba.wireless.security.open.edgecomputing.ProxyUtil;
import org.json.JSONException;
import org.json.JSONObject;
/* renamed from: com.taobao.wireless.security.adapter.datacollection.г  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0108 {

    /* renamed from: а  reason: contains not printable characters */
    private static final String f622 = "SGNTF";

    /* renamed from: б  reason: contains not printable characters */
    static IRouterComponent f623 = null;

    /* renamed from: в  reason: contains not printable characters */
    private static final boolean f624 = false;

    /* renamed from: г  reason: contains not printable characters */
    private static boolean f625 = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.taobao.wireless.security.adapter.datacollection.г$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    public static class C0109 extends BroadcastReceiver {

        /* renamed from: com.taobao.wireless.security.adapter.datacollection.г$а$а  reason: contains not printable characters */
        /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
        class RunnableC0110 implements Runnable {

            /* renamed from: а  reason: contains not printable characters */
            final /* synthetic */ String f626;

            /* renamed from: б  reason: contains not printable characters */
            final /* synthetic */ JSONObject f627;

            RunnableC0110(String str, JSONObject jSONObject) {
                this.f626 = str;
                this.f627 = jSONObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0108.f623.doCommand(13802, new Object[]{this.f626, this.f627.toString()});
            }
        }

        C0109() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                String action = intent.getAction();
                Bundle extras = intent.getExtras();
                JSONObject jSONObject = new JSONObject();
                if (extras != null) {
                    for (String str : extras.keySet()) {
                        try {
                            if (Build.VERSION.SDK_INT >= 19) {
                                jSONObject.put(str, JSONObject.wrap(extras.get(str)));
                            }
                        } catch (JSONException unused) {
                        }
                    }
                }
                if (!C0108.f625) {
                    C0108.f623.doCommand(13802, new Object[]{action, jSONObject.toString()});
                    return;
                }
                Handler handler = ProxyUtil.getHandler();
                if (handler != null) {
                    handler.post(new RunnableC0110(action, jSONObject));
                }
            } catch (Throwable unused2) {
            }
        }
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: б  reason: contains not printable characters */
    public static void m347(Context context, IRouterComponent iRouterComponent) {
        String[] split;
        if (context == null || iRouterComponent == null) {
            return;
        }
        f623 = iRouterComponent;
        f625 = m349();
        String str = (String) f623.doCommand(13805, new Object[0]);
        if (str == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        for (String str2 : str.split(";")) {
            if (!TextUtils.isEmpty(str2)) {
                intentFilter.addAction(str2);
            }
        }
        C0109 c0109 = new C0109();
        if (Build.VERSION.SDK_INT < 34 || !m348()) {
            context.registerReceiver(c0109, intentFilter);
        } else {
            context.registerReceiver(c0109, intentFilter, 4);
        }
    }

    /* renamed from: в  reason: contains not printable characters */
    private static boolean m348() {
        Object obj;
        try {
            obj = f623.doCommand(13204, new Object[]{0, "atsk14", 0, 1});
        } catch (Exception e) {
            e.printStackTrace();
            obj = null;
        }
        return (obj instanceof Integer) && ((Integer) obj).intValue() > 0;
    }

    /* renamed from: г  reason: contains not printable characters */
    private static boolean m349() {
        Object obj;
        try {
            obj = f623.doCommand(13204, new Object[]{0, "ntf_async", 0, 1});
        } catch (Exception e) {
            e.printStackTrace();
            obj = null;
        }
        return (obj instanceof Integer) && ((Integer) obj).intValue() > 0;
    }
}
