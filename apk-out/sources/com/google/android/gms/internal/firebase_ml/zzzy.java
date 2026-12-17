package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzzy extends zzzw<zzzz, zzzz> {
    zzzy() {
    }

    private static void zza(Object obj, zzzz zzzzVar) {
        ((zzwz) obj).zzclj = zzzzVar;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzzw
    final void zzq(Object obj) {
        ((zzwz) obj).zzclj.zztm();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzzw
    final /* synthetic */ int zzaa(zzzz zzzzVar) {
        return zzzzVar.zzuo();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzzw
    final /* synthetic */ int zzaf(zzzz zzzzVar) {
        return zzzzVar.zzxb();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzzw
    final /* synthetic */ zzzz zzi(zzzz zzzzVar, zzzz zzzzVar2) {
        zzzz zzzzVar3 = zzzzVar;
        zzzz zzzzVar4 = zzzzVar2;
        return zzzzVar4.equals(zzzz.zzwz()) ? zzzzVar3 : zzzz.zza(zzzzVar3, zzzzVar4);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzzw
    final /* synthetic */ void zzc(zzzz zzzzVar, zzaat zzaatVar) throws IOException {
        zzzzVar.zza(zzaatVar);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzzw
    final /* synthetic */ void zza(zzzz zzzzVar, zzaat zzaatVar) throws IOException {
        zzzzVar.zzb(zzaatVar);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzzw
    final /* synthetic */ void zzh(Object obj, zzzz zzzzVar) {
        zza(obj, zzzzVar);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzzw
    final /* synthetic */ zzzz zzae(Object obj) {
        return ((zzwz) obj).zzclj;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzzw
    final /* synthetic */ void zzg(Object obj, zzzz zzzzVar) {
        zza(obj, zzzzVar);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzzw
    final /* synthetic */ zzzz zzwy() {
        return zzzz.zzxa();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzzw
    final /* synthetic */ void zza(zzzz zzzzVar, int i, zzvv zzvvVar) {
        zzzzVar.zzb((i << 3) | 2, zzvvVar);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzzw
    final /* synthetic */ void zza(zzzz zzzzVar, int i, long j) {
        zzzzVar.zzb(i << 3, Long.valueOf(j));
    }
}
