package com.google.android.gms.internal.vision;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzhi<K> implements Iterator<Map.Entry<K, Object>> {
    private Iterator<Map.Entry<K, Object>> zzyg;

    public zzhi(Iterator<Map.Entry<K, Object>> it) {
        this.zzyg = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzyg.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.zzyg.remove();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry<K, Object> next = this.zzyg.next();
        return next.getValue() instanceof zzhd ? new zzhf(next) : next;
    }
}
