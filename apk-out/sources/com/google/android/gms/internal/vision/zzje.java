package com.google.android.gms.internal.vision;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzje<K, V> implements Iterator<Map.Entry<K, V>> {
    private int pos;
    private final /* synthetic */ zziw zzaah;
    private Iterator<Map.Entry<K, V>> zzaai;
    private boolean zzaam;

    private zzje(zziw zziwVar) {
        this.zzaah = zziwVar;
        this.pos = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.pos + 1 < this.zzaah.zzaac.size() || (!this.zzaah.zzaad.isEmpty() && zzic().hasNext());
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.zzaam) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.zzaam = false;
        this.zzaah.zzia();
        if (this.pos < this.zzaah.zzaac.size()) {
            zziw zziwVar = this.zzaah;
            int i = this.pos;
            this.pos = i - 1;
            zziwVar.zzbw(i);
            return;
        }
        zzic().remove();
    }

    private final Iterator<Map.Entry<K, V>> zzic() {
        if (this.zzaai == null) {
            this.zzaai = this.zzaah.zzaad.entrySet().iterator();
        }
        return this.zzaai;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.zzaam = true;
        int i = this.pos + 1;
        this.pos = i;
        if (i >= this.zzaah.zzaac.size()) {
            return zzic().next();
        }
        return (Map.Entry) this.zzaah.zzaac.get(this.pos);
    }

    /* synthetic */ zzje(zziw zziwVar, zziv zzivVar) {
        this(zziwVar);
    }
}
