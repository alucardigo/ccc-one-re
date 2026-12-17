package com.google.firebase.ml.common.internal.modeldownload;

import com.google.android.gms.internal.firebase_ml.zzqf;
import com.google.firebase.ml.common.FirebaseMLException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzg {
    private final zzi zzbko;

    public zzg(zzqf zzqfVar) {
        this.zzbko = new zzi(zzqfVar);
    }

    public final void zza(String str, zzn zznVar) throws FirebaseMLException {
        this.zzbko.zza(str, zznVar);
    }

    public final boolean zza(zzaa zzaaVar) throws FirebaseMLException {
        return this.zzbko.zzb(zzaaVar.zzpl(), zzaaVar.zzpm());
    }

    public final boolean zzb(String str, zzn zznVar) throws FirebaseMLException {
        return this.zzbko.zzb(str, zznVar);
    }
}
