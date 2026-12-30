package com.alibaba.wireless.security.open.edgecomputing;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.provider.MediaStore;
import com.alibaba.wireless.security.framework.IRouterComponent;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class ECMiscInfo {

    /* renamed from: а  reason: contains not printable characters */
    static Handler f352 = null;

    /* renamed from: б  reason: contains not printable characters */
    private static final boolean f353 = false;

    /* renamed from: в  reason: contains not printable characters */
    private static final String f354 = "ECMiscInfo";

    /* renamed from: г  reason: contains not printable characters */
    private static final int f355 = 0;

    /* renamed from: д  reason: contains not printable characters */
    private static final int f356 = 1;

    /* renamed from: е  reason: contains not printable characters */
    private static final int f357 = 2;

    /* renamed from: ж  reason: contains not printable characters */
    private static final int f358 = 4;

    /* renamed from: з  reason: contains not printable characters */
    private static final int f359 = 5;

    /* renamed from: и  reason: contains not printable characters */
    private static C0060 f360 = null;

    /* renamed from: й  reason: contains not printable characters */
    private static C0060 f361 = null;

    /* renamed from: ё  reason: contains not printable characters */
    private static final int f362 = 3;

    /* renamed from: com.alibaba.wireless.security.open.edgecomputing.ECMiscInfo$а  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    private static class C0059 implements Application.ActivityLifecycleCallbacks {
        C0059(Context context) {
            if (ECMiscInfo.f352 == null) {
                HandlerThread handlerThread = new HandlerThread("EC-ALFC");
                handlerThread.start();
                Looper looper = handlerThread.getLooper();
                if (looper != null) {
                    ECMiscInfo.f352 = new Handler(looper);
                }
            }
            ProxyUtil.init(ECMiscInfo.f352);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            ECMiscInfo.m190(activity, 0);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            ECMiscInfo.m190(activity, ECMiscInfo.f359);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            ECMiscInfo.m190(activity, 3);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            ECMiscInfo.m190(activity, 2);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            ECMiscInfo.m190(activity, 1);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            ECMiscInfo.m190(activity, 4);
        }
    }

    /* renamed from: com.alibaba.wireless.security.open.edgecomputing.ECMiscInfo$б  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    private static class C0060 extends ContentObserver {

        /* renamed from: г  reason: contains not printable characters */
        private static final String f363 = "date_added DESC";

        /* renamed from: а  reason: contains not printable characters */
        private Uri f364;

        /* renamed from: б  reason: contains not printable characters */
        private int f365;

        /* renamed from: в  reason: contains not printable characters */
        private final String[] f366;

        public C0060(Uri uri, Handler handler, int i) {
            super(handler);
            this.f366 = new String[]{"_data", "date_added", "_display_name"};
            this.f364 = uri;
            this.f365 = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
        @Override // android.database.ContentObserver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onChange(boolean z) {
            String str;
            String string;
            IRouterComponent m198;
            super.onChange(z);
            Context m196 = C0064.m196();
            if (m196 == null) {
                return;
            }
            Cursor query = m196.getContentResolver().query(this.f364, this.f366, null, null, f363);
            str = "null";
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        int columnIndex = query.getColumnIndex("_data");
                        String string2 = columnIndex >= 0 ? query.getString(columnIndex) : "null";
                        int columnIndex2 = query.getColumnIndex("_display_name");
                        String str2 = string2;
                        string = columnIndex2 >= 0 ? query.getString(columnIndex2) : "null";
                        str = str2;
                        if (query != null) {
                            query.close();
                        }
                        m198 = C0064.m198();
                        if (m198 == null) {
                            try {
                                m198.doCommand(13815, new Object[]{0, Boolean.valueOf(z), Integer.valueOf(this.f365), str, string});
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        return;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        if (query != null) {
                            try {
                                query.close();
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
            }
            string = "null";
            if (query != null) {
            }
            m198 = C0064.m198();
            if (m198 == null) {
            }
        }
    }

    public static void registerAppLifeCyCleCallBack() {
        Context m196;
        if (Build.VERSION.SDK_INT >= 14 && (m196 = C0064.m196()) != null) {
            Application application = m196 instanceof Application ? (Application) m196 : (Application) m196.getApplicationContext();
            if (application != null) {
                application.registerActivityLifecycleCallbacks(new C0059(m196));
            }
        }
    }

    public static void startListenScreenShot() {
        Context m196 = C0064.m196();
        if (m196 == null) {
            return;
        }
        f361 = new C0060(MediaStore.Images.Media.INTERNAL_CONTENT_URI, f352, 1);
        f360 = new C0060(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, f352, 2);
        m196.getContentResolver().registerContentObserver(MediaStore.Images.Media.INTERNAL_CONTENT_URI, Build.VERSION.SDK_INT >= 29, f361);
        m196.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, Build.VERSION.SDK_INT >= 29, f360);
    }

    public static void stopListenScreenShot() {
        Context m196 = C0064.m196();
        if (m196 == null) {
            return;
        }
        if (f360 != null) {
            m196.getContentResolver().unregisterContentObserver(f360);
            f360 = null;
        }
        if (f361 != null) {
            m196.getContentResolver().unregisterContentObserver(f361);
            f361 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: б  reason: contains not printable characters */
    public static void m190(Activity activity, int i) {
        try {
            C0064.m198().doCommand(12611, new Object[]{activity, Integer.valueOf(i), activity.getClass().getCanonicalName(), f352});
        } catch (Exception unused) {
        }
    }
}
