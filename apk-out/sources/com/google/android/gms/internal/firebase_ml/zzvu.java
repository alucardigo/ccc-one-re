package com.google.android.gms.internal.firebase_ml;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzvu extends zzvw {
    private final int limit;
    private int position = 0;
    private final /* synthetic */ zzvv zzcho;

    zzvu(zzvv zzvvVar) {
        this.zzcho = zzvvVar;
        this.limit = zzvvVar.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.position < this.limit;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzwa
    public final byte nextByte() {
        int i = this.position;
        if (i >= this.limit) {
            throw new NoSuchElementException();
        }
        this.position = i + 1;
        return this.zzcho.zzcx(i);
    }
}
