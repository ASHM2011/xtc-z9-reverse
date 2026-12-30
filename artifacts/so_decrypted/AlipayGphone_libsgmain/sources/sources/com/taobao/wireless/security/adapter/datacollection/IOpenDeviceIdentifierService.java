package com.taobao.wireless.security.adapter.datacollection;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public interface IOpenDeviceIdentifierService extends IInterface {

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
    public static abstract class a extends Binder implements IOpenDeviceIdentifierService {

        /* renamed from: com.taobao.wireless.security.adapter.datacollection.IOpenDeviceIdentifierService$a$a  reason: collision with other inner class name */
        /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
        private static class C0000a implements IOpenDeviceIdentifierService {
            private IBinder a;

            C0000a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // com.taobao.wireless.security.adapter.datacollection.IOpenDeviceIdentifierService
            public String getOaid() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                    this.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.taobao.wireless.security.adapter.datacollection.IOpenDeviceIdentifierService
            public boolean isOaidTrackLimited() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                    this.a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static IOpenDeviceIdentifierService a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IOpenDeviceIdentifierService)) ? new C0000a(iBinder) : (IOpenDeviceIdentifierService) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            String str;
            if (i != 1598968902) {
                switch (i) {
                    case 1:
                        parcel.enforceInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                        str = getOaid();
                        parcel2.writeNoException();
                        break;
                    case 2:
                        parcel.enforceInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                        boolean isOaidTrackLimited = isOaidTrackLimited();
                        parcel2.writeNoException();
                        parcel2.writeInt(isOaidTrackLimited ? 1 : 0);
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            } else {
                str = "com.uodis.opendevice.aidl.OpenDeviceIdentifierService";
            }
            parcel2.writeString(str);
            return true;
        }
    }

    String getOaid() throws RemoteException;

    boolean isOaidTrackLimited() throws RemoteException;
}
