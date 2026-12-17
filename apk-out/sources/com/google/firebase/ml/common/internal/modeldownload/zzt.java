package com.google.firebase.ml.common.internal.modeldownload;

import com.google.android.gms.internal.firebase_ml.zzns;
import com.google.android.gms.internal.firebase_ml.zzwz;
import com.google.firebase.ml.common.modeldownload.FirebaseRemoteModel;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzt {
    public static zzns.zzak zza(FirebaseRemoteModel firebaseRemoteModel, zzn zznVar) {
        String modelHash = firebaseRemoteModel.getModelHash();
        zzns.zzaj.zzb zzbVarZzow = zznVar.zzow();
        zzns.zzak.zza zzaVarZzmn = zzns.zzak.zzmn();
        zzns.zzaj.zza zzaVarZza = zzns.zzaj.zzml().zzbd(firebaseRemoteModel.getModelNameForBackend()).zza(zzns.zzaj.zzc.CLOUD);
        if (modelHash == null) {
            modelHash = "";
        }
        return (zzns.zzak) ((zzwz) zzaVarZzmn.zza(zzaVarZza.zzbf(modelHash).zzd(zzbVarZzow)).zzvb());
    }
}
