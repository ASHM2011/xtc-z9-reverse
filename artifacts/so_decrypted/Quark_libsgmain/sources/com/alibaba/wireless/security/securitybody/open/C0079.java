package com.alibaba.wireless.security.securitybody.open;

import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alibaba.wireless.security.securitybody.C0093;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
/* renamed from: com.alibaba.wireless.security.securitybody.open.в  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0079 {

    /* renamed from: б  reason: contains not printable characters */
    private static volatile Object f466 = null;

    /* renamed from: в  reason: contains not printable characters */
    private static C0079 f467 = null;

    /* renamed from: г  reason: contains not printable characters */
    private static ISecurityGuardPlugin f468 = null;

    /* renamed from: д  reason: contains not printable characters */
    private static final String f469 = "onPageStart";

    /* renamed from: е  reason: contains not printable characters */
    private static final String f470 = "onPageDestroy";

    /* renamed from: ж  reason: contains not printable characters */
    private static final String f471 = "addScrollEvent";

    /* renamed from: з  reason: contains not printable characters */
    private static final String f472 = "addKeyEvent";

    /* renamed from: и  reason: contains not printable characters */
    private static InvocationHandler f473 = new C0080();

    /* renamed from: ё  reason: contains not printable characters */
    private static final String f474 = "addTouchEvent";

    /* renamed from: а  reason: contains not printable characters */
    public final String f475 = "PageTrackLog";

    /* renamed from: com.alibaba.wireless.security.securitybody.open.в$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    static class C0080 implements InvocationHandler {
        C0080() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            String str = (String) objArr[0];
            if (name.equals(C0079.f469)) {
                C0079.f467.m242(str);
                return null;
            } else if (name.equals(C0079.f470)) {
                C0079.f467.m241(str);
                return null;
            } else if (name.equals(C0079.f474)) {
                C0079.f467.m240(str, (MotionEvent) objArr[1]);
                return null;
            } else if (name.equals(C0079.f471)) {
                C0079.f467.m239(str, ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue(), ((Integer) objArr[4]).intValue());
                return null;
            } else if (name.equals(C0079.f472)) {
                C0079.f467.m238(str, (KeyEvent) objArr[1]);
                return null;
            } else {
                return null;
            }
        }
    }

    /* renamed from: д  reason: contains not printable characters */
    public static Object m237(Class cls, ISecurityGuardPlugin iSecurityGuardPlugin) {
        if (f466 == null) {
            synchronized (C0079.class) {
                if (f466 == null) {
                    f466 = C0093.m283(cls, f473);
                    f467 = new C0079();
                    f468 = iSecurityGuardPlugin;
                }
            }
        }
        return f466;
    }

    /* renamed from: б  reason: contains not printable characters */
    void m238(String str, KeyEvent keyEvent) throws SecException {
        Log.d("PageTrackLog", "come into addKeyEvent");
        if (str != null) {
            Log.d("PageTrackLog", "pageID=" + str);
            Log.d("PageTrackLog", keyEvent.toString());
            f468.getRouter().doCommand(20401, new Object[]{str, 3});
        }
        Log.d("PageTrackLog", "finish addKeyEvent");
    }

    /* renamed from: в  reason: contains not printable characters */
    void m239(String str, int i, int i2, int i3, int i4) throws SecException {
        Log.d("PageTrackLog", "come into addScrollEvent--Scroll");
        if (str != null) {
            Log.d("PageTrackLog", "pageID=" + str);
            Log.d("PageTrackLog", String.format("after scroll x=%d y=%d, before scroll x=%d y=%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)));
            f468.getRouter().doCommand(20401, new Object[]{str, 2, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
        }
        Log.d("PageTrackLog", "finish addScrollEvent--Scroll");
    }

    /* renamed from: г  reason: contains not printable characters */
    void m240(String str, MotionEvent motionEvent) throws SecException {
        Log.d("PageTrackLog", "come into addTouchEvent--Touch");
        if (str != null) {
            Log.d("PageTrackLog", "pageID=" + str);
            Log.d("PageTrackLog", String.format("x=%d, y=%d, rawX=%d, rawY=%d", Integer.valueOf((int) motionEvent.getX()), Integer.valueOf((int) motionEvent.getY()), Integer.valueOf((int) motionEvent.getRawX()), Integer.valueOf((int) motionEvent.getRawY())));
            f468.getRouter().doCommand(20401, new Object[]{str, 1, Integer.valueOf((int) motionEvent.getX()), Integer.valueOf((int) motionEvent.getY()), Integer.valueOf((int) motionEvent.getRawX()), Integer.valueOf((int) motionEvent.getRawY())});
        }
        Log.d("PageTrackLog", "finish addTouchEvent--Touch");
    }

    /* renamed from: е  reason: contains not printable characters */
    void m241(String str) throws SecException {
        Log.d("PageTrackLog", "come into onPageDestroy");
        if (str != null) {
            Log.d("PageTrackLog", "pageID=" + str);
            f468.getRouter().doCommand(20401, new Object[]{str, 4});
        }
        Log.d("PageTrackLog", "finish onPageDestroy");
    }

    /* renamed from: ё  reason: contains not printable characters */
    void m242(String str) throws SecException {
        Log.d("PageTrackLog", "come into onPageStart");
        if (str != null) {
            Log.d("PageTrackLog", "pageID=" + str);
            f468.getRouter().doCommand(20401, new Object[]{str, 0});
        }
        Log.d("PageTrackLog", "finish onPageStart");
    }
}
