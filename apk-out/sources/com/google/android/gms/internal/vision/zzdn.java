package com.google.android.gms.internal.vision;

import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzdn<K, V> extends zzdf<Map.Entry<K, V>> {
    private final /* synthetic */ zzdk zzmf;

    zzdn(zzdk zzdkVar) {
        this.zzmf = zzdkVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzmf.size;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        zzct.zzc(i, this.zzmf.size);
        int i2 = i * 2;
        return new AbstractMap.SimpleImmutableEntry(this.zzmf.zzmb[i2], this.zzmf.zzmb[i2 + 1]);
    }
}
