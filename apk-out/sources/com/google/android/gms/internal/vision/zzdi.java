package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzdi<E> extends zzdf<E> {
    static final zzdf<Object> zzlx = new zzdi(new Object[0], 0);
    private final transient int size;
    private final transient Object[] zzly;

    zzdi(Object[] objArr, int i) {
        this.zzly = objArr;
        this.size = i;
    }

    @Override // com.google.android.gms.internal.vision.zzdc
    final int zzca() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.size;
    }

    @Override // com.google.android.gms.internal.vision.zzdc
    final Object[] zzbz() {
        return this.zzly;
    }

    @Override // com.google.android.gms.internal.vision.zzdc
    final int zzcb() {
        return this.size;
    }

    @Override // com.google.android.gms.internal.vision.zzdf, com.google.android.gms.internal.vision.zzdc
    final int zza(Object[] objArr, int i) {
        System.arraycopy(this.zzly, 0, objArr, i, this.size);
        return i + this.size;
    }

    @Override // java.util.List
    public final E get(int i) {
        zzct.zzc(i, this.size);
        return (E) this.zzly[i];
    }
}
