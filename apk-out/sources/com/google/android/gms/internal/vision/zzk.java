package com.google.android.gms.internal.vision;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision@@20.0.0 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzk extends zzb implements zzi {
    zzk(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
    }

    @Override // com.google.android.gms.internal.vision.zzi
    public final zzg zza(IObjectWrapper iObjectWrapper, zzf zzfVar) throws RemoteException {
        zzg zzjVar;
        Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
        zzd.zza(parcelObtainAndWriteInterfaceToken, iObjectWrapper);
        zzd.zza(parcelObtainAndWriteInterfaceToken, zzfVar);
        Parcel parcelZza = zza(1, parcelObtainAndWriteInterfaceToken);
        IBinder strongBinder = parcelZza.readStrongBinder();
        if (strongBinder == null) {
            zzjVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
            if (iInterfaceQueryLocalInterface instanceof zzg) {
                zzjVar = (zzg) iInterfaceQueryLocalInterface;
            } else {
                zzjVar = new zzj(strongBinder);
            }
        }
        parcelZza.recycle();
        return zzjVar;
    }
}
