package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzwp extends zzwq<zzwz.zzf> {
    zzwp() {
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzwq
    final boolean zze(zzyk zzykVar) {
        return zzykVar instanceof zzwz.zzc;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzwq
    final zzwr<zzwz.zzf> zzo(Object obj) {
        return ((zzwz.zzc) obj).zzclq;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzwq
    final zzwr<zzwz.zzf> zzp(Object obj) {
        return ((zzwz.zzc) obj).zzvc();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzwq
    final void zzq(Object obj) {
        zzo(obj).zztm();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzwq
    final int zza(Map.Entry<?, ?> entry) {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzwq
    final void zza(zzaat zzaatVar, Map.Entry<?, ?> entry) throws IOException {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzwq
    final Object zza(zzwo zzwoVar, zzyk zzykVar, int i) {
        return zzwoVar.zza(zzykVar, i);
    }
}
