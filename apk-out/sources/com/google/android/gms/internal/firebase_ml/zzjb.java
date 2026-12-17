package com.google.android.gms.internal.firebase_ml;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzjb extends AbstractSet<Map.Entry<String, Object>> {
    private final /* synthetic */ zzja zzahg;

    zzjb(zzja zzjaVar) {
        this.zzahg = zzjaVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Iterator<String> it = this.zzahg.zzacg.zzagq.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (this.zzahg.zzacg.zzao(it.next()).zzh(this.zzahg.object) != null) {
                i++;
            }
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        Iterator<String> it = this.zzahg.zzacg.zzagq.iterator();
        while (it.hasNext()) {
            this.zzahg.zzacg.zzao(it.next()).zzb(this.zzahg.object, null);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        Iterator<String> it = this.zzahg.zzacg.zzagq.iterator();
        while (it.hasNext()) {
            if (this.zzahg.zzacg.zzao(it.next()).zzh(this.zzahg.object) != null) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new zzjc(this.zzahg);
    }
}
