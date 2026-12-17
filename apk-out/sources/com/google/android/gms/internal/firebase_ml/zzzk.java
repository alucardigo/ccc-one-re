package com.google.android.gms.internal.firebase_ml;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzzk extends zzzq {
    private final /* synthetic */ zzzj zzcpt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private zzzk(zzzj zzzjVar) {
        super(zzzjVar, null);
        this.zzcpt = zzzjVar;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzzq, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new zzzl(this.zzcpt, null);
    }

    /* synthetic */ zzzk(zzzj zzzjVar, zzzi zzziVar) {
        this(zzzjVar);
    }
}
