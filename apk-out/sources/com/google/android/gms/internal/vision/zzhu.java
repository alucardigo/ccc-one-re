package com.google.android.gms.internal.vision;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzhu<K, V> {
    static <K, V> void zza(zzga zzgaVar, zzht<K, V> zzhtVar, K k, V v) throws IOException {
        zzgi.zza(zzgaVar, zzhtVar.zzys, 1, k);
        zzgi.zza(zzgaVar, zzhtVar.zzyu, 2, v);
    }

    static <K, V> int zza(zzht<K, V> zzhtVar, K k, V v) {
        return zzgi.zza(zzhtVar.zzys, 1, k) + zzgi.zza(zzhtVar.zzyu, 2, v);
    }
}
