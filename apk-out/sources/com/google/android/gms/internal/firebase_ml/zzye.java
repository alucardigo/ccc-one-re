package com.google.android.gms.internal.firebase_ml;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzye<K, V> extends LinkedHashMap<K, V> {
    private static final zzye zzcnr;
    private boolean zzchf;

    private zzye() {
        this.zzchf = true;
    }

    private zzye(Map<K, V> map) {
        super(map);
        this.zzchf = true;
    }

    public static <K, V> zzye<K, V> zzvu() {
        return zzcnr;
    }

    public final void zza(zzye<K, V> zzyeVar) {
        zzvw();
        if (zzyeVar.isEmpty()) {
            return;
        }
        putAll(zzyeVar);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzvw();
        super.clear();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V put(K k, V v) {
        zzvw();
        zzxd.checkNotNull(k);
        zzxd.checkNotNull(v);
        return (V) super.put(k, v);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        zzvw();
        for (K k : map.keySet()) {
            zzxd.checkNotNull(k);
            zzxd.checkNotNull(map.get(k));
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        zzvw();
        return (V) super.remove(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        for (Map.Entry<K, V> entry : entrySet()) {
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            V value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if ((value instanceof byte[]) && (obj2 instanceof byte[])) {
                zEquals = Arrays.equals((byte[]) value, (byte[]) obj2);
            } else {
                zEquals = value.equals(obj2);
            }
            if (!zEquals) {
                return false;
            }
        }
        return true;
    }

    private static int zzt(Object obj) {
        if (obj instanceof byte[]) {
            return zzxd.hashCode((byte[]) obj);
        }
        if (obj instanceof zzxc) {
            throw new UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iZzt = 0;
        for (Map.Entry<K, V> entry : entrySet()) {
            iZzt += zzt(entry.getValue()) ^ zzt(entry.getKey());
        }
        return iZzt;
    }

    public final zzye<K, V> zzvv() {
        return isEmpty() ? new zzye<>() : new zzye<>(this);
    }

    public final void zztm() {
        this.zzchf = false;
    }

    public final boolean isMutable() {
        return this.zzchf;
    }

    private final void zzvw() {
        if (!this.zzchf) {
            throw new UnsupportedOperationException();
        }
    }

    static {
        zzye zzyeVar = new zzye();
        zzcnr = zzyeVar;
        zzyeVar.zzchf = false;
    }
}
