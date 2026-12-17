package com.google.android.gms.internal.firebase_ml;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzaad implements Iterator<String> {
    private final /* synthetic */ zzaab zzcqf;
    private Iterator<String> zzcrb;

    zzaad(zzaab zzaabVar) {
        this.zzcqf = zzaabVar;
        this.zzcrb = zzaabVar.zzcqg.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzcrb.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.zzcrb.next();
    }
}
