package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzna<E> extends zzmw<E> {
    static final zzmw<Object> zzalt = new zzna(new Object[0], 0);
    private final transient int size;
    private final transient Object[] zzalu;

    zzna(Object[] objArr, int i) {
        this.zzalu = objArr;
        this.size = i;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzmx
    final int zzjm() {
        return 0;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzmx
    final boolean zzjo() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.size;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzmx
    final Object[] zzjl() {
        return this.zzalu;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzmx
    final int zzjn() {
        return this.size;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzmw, com.google.android.gms.internal.firebase_ml.zzmx
    final int zza(Object[] objArr, int i) {
        System.arraycopy(this.zzalu, 0, objArr, 0, this.size);
        return this.size;
    }

    @Override // java.util.List
    public final E get(int i) {
        zzml.zzb(i, this.size);
        return (E) this.zzalu[i];
    }
}
