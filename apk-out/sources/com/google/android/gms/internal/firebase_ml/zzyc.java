package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzyc<K, V> {
    private final V value;
    private final zzyf<K, V> zzcno;
    private final K zzcnp;

    private zzyc(zzaan zzaanVar, K k, zzaan zzaanVar2, V v) {
        this.zzcno = new zzyf<>(zzaanVar, k, zzaanVar2, v);
        this.zzcnp = k;
        this.value = v;
    }

    public static <K, V> zzyc<K, V> zza(zzaan zzaanVar, K k, zzaan zzaanVar2, V v) {
        return new zzyc<>(zzaanVar, k, zzaanVar2, v);
    }

    static <K, V> void zza(zzwi zzwiVar, zzyf<K, V> zzyfVar, K k, V v) throws IOException {
        zzwr.zza(zzwiVar, zzyfVar.zzcns, 1, k);
        zzwr.zza(zzwiVar, zzyfVar.zzcnu, 2, v);
    }

    static <K, V> int zza(zzyf<K, V> zzyfVar, K k, V v) {
        return zzwr.zza(zzyfVar.zzcns, 1, k) + zzwr.zza(zzyfVar.zzcnu, 2, v);
    }

    public final int zzc(int i, K k, V v) {
        return zzwi.zzdf(i) + zzwi.zzdm(zza(this.zzcno, k, v));
    }

    final zzyf<K, V> zzvt() {
        return this.zzcno;
    }
}
