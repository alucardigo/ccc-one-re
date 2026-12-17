package com.google.android.gms.internal.firebase_ml;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzzf implements Iterator<zzwc> {
    private final ArrayDeque<zzza> zzcph;
    private zzwc zzcpi;

    private zzzf(zzvv zzvvVar) {
        if (!(zzvvVar instanceof zzza)) {
            this.zzcph = null;
            this.zzcpi = (zzwc) zzvvVar;
            return;
        }
        zzza zzzaVar = (zzza) zzvvVar;
        ArrayDeque<zzza> arrayDeque = new ArrayDeque<>(zzzaVar.zztr());
        this.zzcph = arrayDeque;
        arrayDeque.push(zzzaVar);
        this.zzcpi = zzg(zzzaVar.zzcoz);
    }

    private final zzwc zzg(zzvv zzvvVar) {
        while (zzvvVar instanceof zzza) {
            zzza zzzaVar = (zzza) zzvvVar;
            this.zzcph.push(zzzaVar);
            zzvvVar = zzzaVar.zzcoz;
        }
        return (zzwc) zzvvVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzcpi != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ zzwc next() {
        zzwc zzwcVarZzg;
        zzwc zzwcVar = this.zzcpi;
        if (zzwcVar == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque<zzza> arrayDeque = this.zzcph;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                zzwcVarZzg = null;
                break;
            }
            zzwcVarZzg = zzg(this.zzcph.pop().zzcpa);
        } while (zzwcVarZzg.size() == 0);
        this.zzcpi = zzwcVarZzg;
        return zzwcVar;
    }

    /* synthetic */ zzzf(zzvv zzvvVar, zzzd zzzdVar) {
        this(zzvvVar);
    }
}
