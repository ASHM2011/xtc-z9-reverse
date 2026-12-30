package com.alibaba.wireless.security.open.umid;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.concurrent.LinkedBlockingQueue;
/* renamed from: com.alibaba.wireless.security.open.umid.а  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0066 {

    /* renamed from: com.alibaba.wireless.security.open.umid.а$б  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    private static final class ServiceConnectionC0068 implements ServiceConnection {

        /* renamed from: а  reason: contains not printable characters */
        boolean f392;

        /* renamed from: б  reason: contains not printable characters */
        private final LinkedBlockingQueue<IBinder> f393;

        private ServiceConnectionC0068() {
            this.f392 = false;
            this.f393 = new LinkedBlockingQueue<>(1);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f393.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        /* renamed from: а  reason: contains not printable characters */
        public IBinder m208() throws InterruptedException {
            if (this.f392) {
                throw new IllegalStateException();
            }
            this.f392 = true;
            return this.f393.take();
        }
    }

    /* renamed from: com.alibaba.wireless.security.open.umid.а$в  reason: contains not printable characters */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
    private static final class C0069 implements IInterface {

        /* renamed from: а  reason: contains not printable characters */
        private IBinder f394;

        public C0069(IBinder iBinder) {
            this.f394 = iBinder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f394;
        }

        /* renamed from: а  reason: contains not printable characters */
        public String m209() throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f394.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        /* renamed from: б  reason: contains not printable characters */
        public boolean m210(boolean z) throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                obtain.writeInt(z ? 1 : 0);
                this.f394.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readInt() != 0;
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    /* renamed from: а  reason: contains not printable characters */
    public static String m207(Context context) throws Exception {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return "Cannot call in the main thread, You must call in the other thread";
        }
        context.getPackageManager().getPackageInfo("com.android.vending", 0);
        ServiceConnectionC0068 serviceConnectionC0068 = new ServiceConnectionC0068();
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        if (context.bindService(intent, serviceConnectionC0068, 1)) {
            try {
                return new C0069(serviceConnectionC0068.m208()).m209();
            } finally {
                context.unbindService(serviceConnectionC0068);
            }
        }
        return "";
    }
}
