package com.google.android.gms.internal.firebase_ml;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzxw extends zzxu {
    private static final Class<?> zzcnj = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    private zzxw() {
        super();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzxu
    final void zzb(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zzaac.zzp(obj, j);
        if (list instanceof zzxv) {
            objUnmodifiableList = ((zzxv) list).zzvo();
        } else {
            if (zzcnj.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzyw) && (list instanceof zzxl)) {
                zzxl zzxlVar = (zzxl) list;
                if (zzxlVar.zztl()) {
                    zzxlVar.zztm();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzaac.zza(obj, j, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzxu
    final <E> void zza(Object obj, Object obj2, long j) {
        List list;
        List list2;
        List listZzcv;
        List listZzc = zzc(obj2, j);
        int size = listZzc.size();
        List listZzc2 = zzc(obj, j);
        if (listZzc2.isEmpty()) {
            if (listZzc2 instanceof zzxv) {
                listZzcv = new zzxs(size);
            } else if ((listZzc2 instanceof zzyw) && (listZzc2 instanceof zzxl)) {
                listZzcv = ((zzxl) listZzc2).zzcv(size);
            } else {
                listZzcv = new ArrayList(size);
            }
            zzaac.zza(obj, j, listZzcv);
            list2 = listZzcv;
        } else {
            if (zzcnj.isAssignableFrom(listZzc2.getClass())) {
                ArrayList arrayList = new ArrayList(listZzc2.size() + size);
                arrayList.addAll(listZzc2);
                zzaac.zza(obj, j, arrayList);
                list = arrayList;
            } else if (listZzc2 instanceof zzaab) {
                zzxs zzxsVar = new zzxs(listZzc2.size() + size);
                zzxsVar.addAll((zzaab) listZzc2);
                zzaac.zza(obj, j, zzxsVar);
                list = zzxsVar;
            } else if ((listZzc2 instanceof zzyw) && (listZzc2 instanceof zzxl)) {
                zzxl zzxlVar = (zzxl) listZzc2;
                if (!zzxlVar.zztl()) {
                    list2 = listZzc2;
                    list2 = listZzc2;
                    list2 = listZzc2;
                    zzxl<E> zzxlVarZzcv = zzxlVar.zzcv(listZzc2.size() + size);
                    zzaac.zza(obj, j, zzxlVarZzcv);
                    list2 = zzxlVarZzcv;
                }
            }
            list2 = list;
        }
        list2 = listZzc2;
        list2 = listZzc2;
        list2 = listZzc2;
        list2 = listZzc2;
        list2 = listZzc2;
        list2 = listZzc2;
        int size2 = list2.size();
        int size3 = listZzc.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(listZzc);
        }
        if (size2 > 0) {
            listZzc = list2;
        }
        zzaac.zza(obj, j, listZzc);
    }

    private static <E> List<E> zzc(Object obj, long j) {
        return (List) zzaac.zzp(obj, j);
    }
}
