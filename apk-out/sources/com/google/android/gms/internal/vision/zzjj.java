package com.google.android.gms.internal.vision;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
abstract class zzjj<T, B> {
    zzjj() {
    }

    abstract void zza(B b, int i, long j);

    abstract void zza(B b, int i, zzfh zzfhVar);

    abstract void zza(B b, int i, T t);

    abstract void zza(T t, zzkg zzkgVar) throws IOException;

    abstract boolean zza(zzis zzisVar);

    abstract void zzb(B b, int i, long j);

    abstract void zzc(B b, int i, int i2);

    abstract void zzc(T t, zzkg zzkgVar) throws IOException;

    abstract void zzf(Object obj, T t);

    abstract void zzg(Object obj, B b);

    abstract T zzh(T t, T t2);

    abstract void zzh(Object obj);

    abstract B zzif();

    abstract T zzo(B b);

    abstract int zzs(T t);

    abstract T zzw(Object obj);

    abstract B zzx(Object obj);

    abstract int zzy(T t);

    final boolean zza(B b, zzis zzisVar) throws IOException {
        int tag = zzisVar.getTag();
        int i = tag >>> 3;
        int i2 = tag & 7;
        if (i2 == 0) {
            zza(b, i, zzisVar.zzdx());
            return true;
        }
        if (i2 == 1) {
            zzb(b, i, zzisVar.zzdz());
            return true;
        }
        if (i2 == 2) {
            zza((Object) b, i, zzisVar.zzed());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw zzhc.zzgr();
            }
            zzc(b, i, zzisVar.zzea());
            return true;
        }
        B bZzif = zzif();
        int i3 = 4 | (i << 3);
        while (zzisVar.zzdu() != Integer.MAX_VALUE && zza(bZzif, zzisVar)) {
        }
        if (i3 != zzisVar.getTag()) {
            throw zzhc.zzgq();
        }
        zza(b, i, zzo(bZzif));
        return true;
    }
}
