package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzmz<E> extends zzmu<E> {
    private final zzmw<E> zzals;

    zzmz(zzmw<E> zzmwVar, int i) {
        super(zzmwVar.size(), i);
        this.zzals = zzmwVar;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzmu
    protected final E get(int i) {
        return this.zzals.get(i);
    }
}
