package com.google.android.gms.internal.vision;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzhn extends zzhm {
    private zzhn() {
        super();
    }

    @Override // com.google.android.gms.internal.vision.zzhm
    final <L> List<L> zza(Object obj, long j) {
        zzgz zzgzVarZzc = zzc(obj, j);
        if (zzgzVarZzc.zzdo()) {
            return zzgzVarZzc;
        }
        int size = zzgzVarZzc.size();
        zzgz zzgzVarZzah = zzgzVarZzc.zzah(size == 0 ? 10 : size << 1);
        zzjp.zza(obj, j, zzgzVarZzah);
        return zzgzVarZzah;
    }

    @Override // com.google.android.gms.internal.vision.zzhm
    final void zzb(Object obj, long j) {
        zzc(obj, j).zzdp();
    }

    @Override // com.google.android.gms.internal.vision.zzhm
    final <E> void zza(Object obj, Object obj2, long j) {
        zzgz zzgzVarZzc = zzc(obj, j);
        zzgz zzgzVarZzc2 = zzc(obj2, j);
        int size = zzgzVarZzc.size();
        int size2 = zzgzVarZzc2.size();
        if (size > 0 && size2 > 0) {
            if (!zzgzVarZzc.zzdo()) {
                zzgzVarZzc = zzgzVarZzc.zzah(size2 + size);
            }
            zzgzVarZzc.addAll(zzgzVarZzc2);
        }
        if (size > 0) {
            zzgzVarZzc2 = zzgzVarZzc;
        }
        zzjp.zza(obj, j, zzgzVarZzc2);
    }

    private static <E> zzgz<E> zzc(Object obj, long j) {
        return (zzgz) zzjp.zzp(obj, j);
    }
}
