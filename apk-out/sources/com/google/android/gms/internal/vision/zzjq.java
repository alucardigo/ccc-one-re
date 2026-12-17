package com.google.android.gms.internal.vision;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzjq implements Iterator<String> {
    private final /* synthetic */ zzjo zzaat;
    private Iterator<String> zzabp;

    zzjq(zzjo zzjoVar) {
        this.zzaat = zzjoVar;
        this.zzabp = zzjoVar.zzaau.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzabp.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.zzabp.next();
    }
}
