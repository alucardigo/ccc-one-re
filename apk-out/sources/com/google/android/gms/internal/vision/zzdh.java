package com.google.android.gms.internal.vision;

import java.util.List;

/* JADX INFO: Add missing generic type declarations: [E] */
/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzdh<E> extends zzdf<E> {
    private final transient int length;
    private final transient int offset;
    private final /* synthetic */ zzdf zzlw;

    zzdh(zzdf zzdfVar, int i, int i2) {
        this.zzlw = zzdfVar;
        this.offset = i;
        this.length = i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.length;
    }

    @Override // com.google.android.gms.internal.vision.zzdc
    final Object[] zzbz() {
        return this.zzlw.zzbz();
    }

    @Override // com.google.android.gms.internal.vision.zzdc
    final int zzca() {
        return this.zzlw.zzca() + this.offset;
    }

    @Override // com.google.android.gms.internal.vision.zzdc
    final int zzcb() {
        return this.zzlw.zzca() + this.offset + this.length;
    }

    @Override // java.util.List
    public final E get(int i) {
        zzct.zzc(i, this.length);
        return this.zzlw.get(i + this.offset);
    }

    @Override // com.google.android.gms.internal.vision.zzdf
    /* JADX INFO: renamed from: zze */
    public final zzdf<E> subList(int i, int i2) {
        zzct.zza(i, i2, this.length);
        zzdf zzdfVar = this.zzlw;
        int i3 = this.offset;
        return (zzdf) zzdfVar.subList(i + i3, i2 + i3);
    }

    @Override // com.google.android.gms.internal.vision.zzdf, java.util.List
    public final /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
