package com.google.android.gms.internal.firebase_ml;

import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzjv<T> implements Iterable<T> {
    final /* synthetic */ Object zzaii;

    zzjv(Object obj) {
        this.zzaii = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        return new zzju(this);
    }
}
