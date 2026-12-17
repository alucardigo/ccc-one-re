package com.google.firebase.ml.vision.barcode.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class zzh extends com.google.android.gms.internal.firebase_ml.zza implements zzi {
    public zzh() {
        super("com.google.firebase.ml.vision.barcode.internal.IBarcodeDetectorCreator");
    }

    public static zzi asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.ml.vision.barcode.internal.IBarcodeDetectorCreator");
        if (iInterfaceQueryLocalInterface instanceof zzi) {
            return (zzi) iInterfaceQueryLocalInterface;
        }
        return new zzj(iBinder);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zza
    protected final boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        IBarcodeDetector iBarcodeDetectorNewBarcodeDetector = newBarcodeDetector((BarcodeDetectorOptionsParcel) com.google.android.gms.internal.firebase_ml.zzd.zza(parcel, BarcodeDetectorOptionsParcel.CREATOR));
        parcel2.writeNoException();
        com.google.android.gms.internal.firebase_ml.zzd.zza(parcel2, iBarcodeDetectorNewBarcodeDetector);
        return true;
    }
}
