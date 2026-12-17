package com.google.firebase.ml.vision.automl.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class zzj extends com.google.android.gms.internal.firebase_ml.zza implements zzg {
    public zzj() {
        super("com.google.firebase.ml.vision.automl.internal.IOnDeviceAutoMLImageLabelerCreator");
    }

    public static zzg asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.ml.vision.automl.internal.IOnDeviceAutoMLImageLabelerCreator");
        if (iInterfaceQueryLocalInterface instanceof zzg) {
            return (zzg) iInterfaceQueryLocalInterface;
        }
        return new zzi(iBinder);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zza
    protected final boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        IOnDeviceAutoMLImageLabeler iOnDeviceAutoMLImageLabelerNewOnDeviceAutoMLImageLabeler = newOnDeviceAutoMLImageLabeler(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), (OnDeviceAutoMLImageLabelerOptionsParcel) com.google.android.gms.internal.firebase_ml.zzd.zza(parcel, OnDeviceAutoMLImageLabelerOptionsParcel.CREATOR));
        parcel2.writeNoException();
        com.google.android.gms.internal.firebase_ml.zzd.zza(parcel2, iOnDeviceAutoMLImageLabelerNewOnDeviceAutoMLImageLabeler);
        return true;
    }
}
