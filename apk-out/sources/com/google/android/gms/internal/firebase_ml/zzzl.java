package com.google.android.gms.internal.firebase_ml;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzzl<K, V> implements Iterator<Map.Entry<K, V>> {
    private int pos;
    private final /* synthetic */ zzzj zzcpt;
    private Iterator<Map.Entry<K, V>> zzcpu;

    private zzzl(zzzj zzzjVar) {
        this.zzcpt = zzzjVar;
        this.pos = zzzjVar.zzcpo.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.pos;
        return (i > 0 && i <= this.zzcpt.zzcpo.size()) || zzwv().hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    private final Iterator<Map.Entry<K, V>> zzwv() {
        if (this.zzcpu == null) {
            this.zzcpu = this.zzcpt.zzcpr.entrySet().iterator();
        }
        return this.zzcpu;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        if (zzwv().hasNext()) {
            return zzwv().next();
        }
        List list = this.zzcpt.zzcpo;
        int i = this.pos - 1;
        this.pos = i;
        return (Map.Entry) list.get(i);
    }

    /* synthetic */ zzzl(zzzj zzzjVar, zzzi zzziVar) {
        this(zzzjVar);
    }
}
