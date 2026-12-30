package com.alibaba.one.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public final class g {
    private static String a = "";

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    static final class a implements ServiceConnection {
        boolean a;
        final LinkedBlockingQueue<IBinder> b;

        private a() {
            this.a = false;
            this.b = new LinkedBlockingQueue<>(10);
        }

        /* synthetic */ a(byte b) {
            this();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            this.b.offer(iBinder);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    static final class b implements IInterface {
        private IBinder a;

        public b(IBinder iBinder) {
            this.a = iBinder;
        }

        public final String a() throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.a;
        }
    }

    public static String a(final Context context) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(a)) {
            if (TextUtils.equals(Build.FINGERPRINT, new String(Base64.decode("RE9PVi9mdWxsX2JpcmRfNjc1MF9jNjZfbS9iaXJkXzY3NTBfYzY2X206Ni4wL01SQTU4Sy8xNDk5NDI5MTMyOnVzZXIvdGVzdC1rZXlzCg==", 0), "UTF-8"))) {
                return a;
            }
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new Runnable() { // from class: com.alibaba.one.sdk.g.1
                /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
                    if (r2 != false) goto L9;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
                    r1.unbindService(r0);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:23:0x0060, code lost:
                    if (r1 == false) goto L6;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:25:0x0063, code lost:
                    r2.countDown();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
                    return;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    Throwable th;
                    boolean z;
                    boolean z2 = false;
                    a aVar = new a((byte) 0);
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        z = context.bindService(intent, aVar, 1);
                        if (z) {
                            try {
                                context.getPackageManager().getPackageInfo("com.android.vending", 0);
                                if (aVar.a) {
                                    throw new IllegalStateException();
                                }
                                aVar.a = true;
                                IBinder take = aVar.b.take();
                                if (take != null) {
                                    String unused = g.a = new b(take).a();
                                }
                            } catch (Exception unused2) {
                                z2 = z;
                            } catch (Throwable th2) {
                                th = th2;
                                if (z) {
                                    try {
                                        context.unbindService(aVar);
                                    } catch (Exception unused3) {
                                    }
                                }
                                throw th;
                            }
                        }
                    } catch (Exception unused4) {
                    } catch (Throwable th3) {
                        th = th3;
                        z = false;
                    }
                }
            }).start();
            try {
                countDownLatch.await(50L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
            }
            return a;
        }
        return a;
    }
}
