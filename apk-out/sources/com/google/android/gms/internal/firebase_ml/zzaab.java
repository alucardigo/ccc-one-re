package com.google.android.gms.internal.firebase_ml;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzaab extends AbstractList<String> implements zzxv, RandomAccess {
    private final zzxv zzcqg;

    public zzaab(zzxv zzxvVar) {
        this.zzcqg = zzxvVar;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzxv
    public final zzxv zzvo() {
        return this;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzxv
    public final Object getRaw(int i) {
        return this.zzcqg.getRaw(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzcqg.size();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzxv
    public final void zze(zzvv zzvvVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i) {
        return new zzaaa(this, i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new zzaad(this);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzxv
    public final List<?> zzvn() {
        return this.zzcqg.zzvn();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.zzcqg.get(i);
    }
}
