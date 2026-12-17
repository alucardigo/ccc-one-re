package com.google.firebase.ml.vision.automl.internal;

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.firebase_ml.zzsb;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes8.dex */
public interface IOnDeviceAutoMLImageLabeler extends IInterface {
    void close() throws RemoteException;

    zzl[] zza(IObjectWrapper iObjectWrapper, zzsb zzsbVar) throws RemoteException;

    void zzol() throws RemoteException;

    boolean zzou() throws RemoteException;

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
    public static abstract class zza extends com.google.android.gms.internal.firebase_ml.zza implements IOnDeviceAutoMLImageLabeler {
        public zza() {
            super("com.google.firebase.ml.vision.automl.internal.IOnDeviceAutoMLImageLabeler");
        }

        @Override // com.google.android.gms.internal.firebase_ml.zza
        protected final boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                zzl[] zzlVarArrZza = zza(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), (zzsb) com.google.android.gms.internal.firebase_ml.zzd.zza(parcel, zzsb.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedArray(zzlVarArrZza, 1);
            } else if (i == 2) {
                zzol();
                parcel2.writeNoException();
            } else if (i == 3) {
                close();
                parcel2.writeNoException();
            } else {
                if (i != 4) {
                    return false;
                }
                boolean zZzou = zzou();
                parcel2.writeNoException();
                com.google.android.gms.internal.firebase_ml.zzd.writeBoolean(parcel2, zZzou);
            }
            return true;
        }
    }
}
