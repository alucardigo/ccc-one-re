package com.google.android.gms.internal.vision;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzho extends zzhm {
    private static final Class<?> zzym = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    private zzho() {
        super();
    }

    @Override // com.google.android.gms.internal.vision.zzhm
    final <L> List<L> zza(Object obj, long j) {
        return zza(obj, j, 10);
    }

    @Override // com.google.android.gms.internal.vision.zzhm
    final void zzb(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zzjp.zzp(obj, j);
        if (list instanceof zzhj) {
            objUnmodifiableList = ((zzhj) list).zzgy();
        } else {
            if (zzym.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzio) && (list instanceof zzgz)) {
                zzgz zzgzVar = (zzgz) list;
                if (zzgzVar.zzdo()) {
                    zzgzVar.zzdp();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzjp.zza(obj, j, objUnmodifiableList);
    }

    private static <L> List<L> zza(Object obj, long j, int i) {
        List<L> arrayList;
        List<L> listZzd = zzd(obj, j);
        if (listZzd.isEmpty()) {
            if (listZzd instanceof zzhj) {
                arrayList = new zzhk(i);
            } else if ((listZzd instanceof zzio) && (listZzd instanceof zzgz)) {
                arrayList = ((zzgz) listZzd).zzah(i);
            } else {
                arrayList = new ArrayList<>(i);
            }
            zzjp.zza(obj, j, arrayList);
            return arrayList;
        }
        if (zzym.isAssignableFrom(listZzd.getClass())) {
            ArrayList arrayList2 = new ArrayList(listZzd.size() + i);
            arrayList2.addAll(listZzd);
            zzjp.zza(obj, j, arrayList2);
            return arrayList2;
        }
        if (listZzd instanceof zzjo) {
            zzhk zzhkVar = new zzhk(listZzd.size() + i);
            zzhkVar.addAll((zzjo) listZzd);
            zzjp.zza(obj, j, zzhkVar);
            return zzhkVar;
        }
        if ((listZzd instanceof zzio) && (listZzd instanceof zzgz)) {
            zzgz zzgzVar = (zzgz) listZzd;
            if (!zzgzVar.zzdo()) {
                zzgz zzgzVarZzah = zzgzVar.zzah(listZzd.size() + i);
                zzjp.zza(obj, j, zzgzVarZzah);
                return zzgzVarZzah;
            }
        }
        return listZzd;
    }

    @Override // com.google.android.gms.internal.vision.zzhm
    final <E> void zza(Object obj, Object obj2, long j) {
        List listZzd = zzd(obj2, j);
        List listZza = zza(obj, j, listZzd.size());
        int size = listZza.size();
        int size2 = listZzd.size();
        if (size > 0 && size2 > 0) {
            listZza.addAll(listZzd);
        }
        if (size > 0) {
            listZzd = listZza;
        }
        zzjp.zza(obj, j, listZzd);
    }

    private static <E> List<E> zzd(Object obj, long j) {
        return (List) zzjp.zzp(obj, j);
    }
}
