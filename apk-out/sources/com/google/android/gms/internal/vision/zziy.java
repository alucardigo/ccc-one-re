package com.google.android.gms.internal.vision;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zziy<K, V> implements Iterator<Map.Entry<K, V>> {
    private int pos;
    private final /* synthetic */ zziw zzaah;
    private Iterator<Map.Entry<K, V>> zzaai;

    private zziy(zziw zziwVar) {
        this.zzaah = zziwVar;
        this.pos = zziwVar.zzaac.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.pos;
        return (i > 0 && i <= this.zzaah.zzaac.size()) || zzic().hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    private final Iterator<Map.Entry<K, V>> zzic() {
        if (this.zzaai == null) {
            this.zzaai = this.zzaah.zzaaf.entrySet().iterator();
        }
        return this.zzaai;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        if (zzic().hasNext()) {
            return zzic().next();
        }
        List list = this.zzaah.zzaac;
        int i = this.pos - 1;
        this.pos = i;
        return (Map.Entry) list.get(i);
    }

    /* synthetic */ zziy(zziw zziwVar, zziv zzivVar) {
        this(zziwVar);
    }
}
