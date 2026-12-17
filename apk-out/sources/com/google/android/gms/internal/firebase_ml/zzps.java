package com.google.android.gms.internal.firebase_ml;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class zzps<K, V> {
    private final Map<K, V> zzbim = new HashMap();

    protected abstract V create(K k);

    public final V get(K k) {
        synchronized (this.zzbim) {
            if (this.zzbim.containsKey(k)) {
                return this.zzbim.get(k);
            }
            V vCreate = create(k);
            this.zzbim.put(k, vCreate);
            return vCreate;
        }
    }
}
