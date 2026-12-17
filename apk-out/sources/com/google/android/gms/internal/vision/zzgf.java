package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzgk;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
abstract class zzgf<T extends zzgk<T>> {
    zzgf() {
    }

    abstract int zza(Map.Entry<?, ?> entry);

    abstract Object zza(zzgd zzgdVar, zzic zzicVar, int i);

    abstract <UT, UB> UB zza(zzis zzisVar, Object obj, zzgd zzgdVar, zzgi<T> zzgiVar, UB ub, zzjj<UT, UB> zzjjVar) throws IOException;

    abstract void zza(zzfh zzfhVar, Object obj, zzgd zzgdVar, zzgi<T> zzgiVar) throws IOException;

    abstract void zza(zzis zzisVar, Object obj, zzgd zzgdVar, zzgi<T> zzgiVar) throws IOException;

    abstract void zza(zzkg zzkgVar, Map.Entry<?, ?> entry) throws IOException;

    abstract boolean zze(zzic zzicVar);

    abstract zzgi<T> zzf(Object obj);

    abstract zzgi<T> zzg(Object obj);

    abstract void zzh(Object obj);
}
