package com.google.firebase.ml.vision.objects.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class zzb extends com.google.android.gms.internal.firebase_ml.zza implements zzc {
    public zzb() {
        super("com.google.firebase.ml.vision.objects.internal.IObjectDetectorCreator");
    }

    public static zzc asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.ml.vision.objects.internal.IObjectDetectorCreator");
        if (iInterfaceQueryLocalInterface instanceof zzc) {
            return (zzc) iInterfaceQueryLocalInterface;
        }
        return new zzd(iBinder);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zza
    protected final boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        IObjectDetector iObjectDetectorNewObjectDetector = newObjectDetector(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), (ObjectDetectorOptionsParcel) com.google.android.gms.internal.firebase_ml.zzd.zza(parcel, ObjectDetectorOptionsParcel.CREATOR));
        parcel2.writeNoException();
        com.google.android.gms.internal.firebase_ml.zzd.zza(parcel2, iObjectDetectorNewObjectDetector);
        return true;
    }
}
