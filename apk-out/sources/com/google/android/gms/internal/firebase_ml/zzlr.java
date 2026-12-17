package com.google.android.gms.internal.firebase_ml;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
abstract class zzlr<T> implements Iterator<T> {
    private int zzajm = zzlt.zzajq;

    @NullableDecl
    private T zzajn;

    protected zzlr() {
    }

    protected abstract T zzjc();

    @NullableDecl
    protected final T zzjd() {
        this.zzajm = zzlt.zzajr;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        zzml.checkState(this.zzajm != zzlt.zzajs);
        int i = zzlu.zzaju[this.zzajm - 1];
        if (i == 1) {
            return false;
        }
        if (i == 2) {
            return true;
        }
        this.zzajm = zzlt.zzajs;
        this.zzajn = zzjc();
        if (this.zzajm == zzlt.zzajr) {
            return false;
        }
        this.zzajm = zzlt.zzajp;
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.zzajm = zzlt.zzajq;
        T t = this.zzajn;
        this.zzajn = null;
        return t;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
