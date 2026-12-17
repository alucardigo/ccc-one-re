package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzxz extends zzxu {
    private zzxz() {
        super();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzxu
    final void zzb(Object obj, long j) {
        zzd(obj, j).zztm();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzxu
    final <E> void zza(Object obj, Object obj2, long j) {
        zzxl zzxlVarZzd = zzd(obj, j);
        zzxl zzxlVarZzd2 = zzd(obj2, j);
        int size = zzxlVarZzd.size();
        int size2 = zzxlVarZzd2.size();
        if (size > 0 && size2 > 0) {
            if (!zzxlVarZzd.zztl()) {
                zzxlVarZzd = zzxlVarZzd.zzcv(size2 + size);
            }
            zzxlVarZzd.addAll(zzxlVarZzd2);
        }
        if (size > 0) {
            zzxlVarZzd2 = zzxlVarZzd;
        }
        zzaac.zza(obj, j, zzxlVarZzd2);
    }

    private static <E> zzxl<E> zzd(Object obj, long j) {
        return (zzxl) zzaac.zzp(obj, j);
    }
}
