package com.google.android.gms.internal.firebase_ml;

import java.util.ListIterator;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzaaa implements ListIterator<String> {
    private ListIterator<String> zzcqd;
    private final /* synthetic */ int zzcqe;
    private final /* synthetic */ zzaab zzcqf;

    zzaaa(zzaab zzaabVar, int i) {
        this.zzcqf = zzaabVar;
        this.zzcqe = i;
        this.zzcqd = zzaabVar.zzcqg.listIterator(i);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.zzcqd.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.zzcqd.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.zzcqd.nextIndex();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.zzcqd.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ String previous() {
        return this.zzcqd.previous();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.zzcqd.next();
    }
}
