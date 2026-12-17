package com.google.android.gms.internal.firebase_ml;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
class zzzj<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    private boolean zzcim;
    private final int zzcpn;
    private List<zzzo> zzcpo;
    private Map<K, V> zzcpp;
    private volatile zzzq zzcpq;
    private Map<K, V> zzcpr;
    private volatile zzzk zzcps;

    static <FieldDescriptorType extends zzwt<FieldDescriptorType>> zzzj<FieldDescriptorType, Object> zzeb(int i) {
        return new zzzi(i);
    }

    private zzzj(int i) {
        this.zzcpn = i;
        this.zzcpo = Collections.EMPTY_LIST;
        this.zzcpp = Collections.EMPTY_MAP;
        this.zzcpr = Collections.EMPTY_MAP;
    }

    public void zztm() {
        Map<K, V> mapUnmodifiableMap;
        Map<K, V> mapUnmodifiableMap2;
        if (this.zzcim) {
            return;
        }
        if (this.zzcpp.isEmpty()) {
            mapUnmodifiableMap = Collections.EMPTY_MAP;
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(this.zzcpp);
        }
        this.zzcpp = mapUnmodifiableMap;
        if (this.zzcpr.isEmpty()) {
            mapUnmodifiableMap2 = Collections.EMPTY_MAP;
        } else {
            mapUnmodifiableMap2 = Collections.unmodifiableMap(this.zzcpr);
        }
        this.zzcpr = mapUnmodifiableMap2;
        this.zzcim = true;
    }

    public final boolean isImmutable() {
        return this.zzcim;
    }

    public final int zzwq() {
        return this.zzcpo.size();
    }

    public final Map.Entry<K, V> zzec(int i) {
        return this.zzcpo.get(i);
    }

    public final Iterable<Map.Entry<K, V>> zzwr() {
        if (this.zzcpp.isEmpty()) {
            return zzzn.zzww();
        }
        return this.zzcpp.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.zzcpo.size() + this.zzcpp.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return zza(comparable) >= 0 || this.zzcpp.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iZza = zza(comparable);
        if (iZza >= 0) {
            return (V) this.zzcpo.get(iZza).getValue();
        }
        return this.zzcpp.get(comparable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final V put(K k, V v) {
        zzwt();
        int iZza = zza(k);
        if (iZza >= 0) {
            return (V) this.zzcpo.get(iZza).setValue(v);
        }
        zzwt();
        if (this.zzcpo.isEmpty() && !(this.zzcpo instanceof ArrayList)) {
            this.zzcpo = new ArrayList(this.zzcpn);
        }
        int i = -(iZza + 1);
        if (i >= this.zzcpn) {
            return zzwu().put(k, v);
        }
        int size = this.zzcpo.size();
        int i2 = this.zzcpn;
        if (size == i2) {
            zzzo zzzoVarRemove = this.zzcpo.remove(i2 - 1);
            zzwu().put((Comparable) zzzoVarRemove.getKey(), zzzoVarRemove.getValue());
        }
        this.zzcpo.add(i, new zzzo(this, k, v));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        zzwt();
        if (!this.zzcpo.isEmpty()) {
            this.zzcpo.clear();
        }
        if (this.zzcpp.isEmpty()) {
            return;
        }
        this.zzcpp.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        zzwt();
        Comparable comparable = (Comparable) obj;
        int iZza = zza(comparable);
        if (iZza >= 0) {
            return zzed(iZza);
        }
        if (this.zzcpp.isEmpty()) {
            return null;
        }
        return this.zzcpp.remove(comparable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V zzed(int i) {
        zzwt();
        V v = (V) this.zzcpo.remove(i).getValue();
        if (!this.zzcpp.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = zzwu().entrySet().iterator();
            this.zzcpo.add(new zzzo(this, it.next()));
            it.remove();
        }
        return v;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:17:0x0045  */
    /* JADX WARN: Code duplicated, block: B:21:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0040 A[SYNTHETIC] */
    private final int zza(K k) {
        int i;
        int i2;
        int i3;
        int iCompareTo;
        int size = this.zzcpo.size();
        int i4 = size - 1;
        if (i4 < 0) {
            i = 0;
            while (i <= i4) {
                i3 = (i + i4) / 2;
                iCompareTo = k.compareTo((Comparable) this.zzcpo.get(i3).getKey());
                if (iCompareTo < 0) {
                    i4 = i3 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i3;
                    }
                    i = i3 + 1;
                }
            }
            i2 = i + 1;
        } else {
            int iCompareTo2 = k.compareTo((Comparable) this.zzcpo.get(i4).getKey());
            if (iCompareTo2 > 0) {
                i2 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i4;
                }
                i = 0;
                while (i <= i4) {
                    i3 = (i + i4) / 2;
                    iCompareTo = k.compareTo((Comparable) this.zzcpo.get(i3).getKey());
                    if (iCompareTo < 0) {
                        i4 = i3 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i3;
                        }
                        i = i3 + 1;
                    }
                }
                i2 = i + 1;
            }
        }
        return -i2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.zzcpq == null) {
            this.zzcpq = new zzzq(this, null);
        }
        return this.zzcpq;
    }

    final Set<Map.Entry<K, V>> zzws() {
        if (this.zzcps == null) {
            this.zzcps = new zzzk(this, null);
        }
        return this.zzcps;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzwt() {
        if (this.zzcim) {
            throw new UnsupportedOperationException();
        }
    }

    private final SortedMap<K, V> zzwu() {
        zzwt();
        if (this.zzcpp.isEmpty() && !(this.zzcpp instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.zzcpp = treeMap;
            this.zzcpr = treeMap.descendingMap();
        }
        return (SortedMap) this.zzcpp;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzzj)) {
            return super.equals(obj);
        }
        zzzj zzzjVar = (zzzj) obj;
        int size = size();
        if (size != zzzjVar.size()) {
            return false;
        }
        int iZzwq = zzwq();
        if (iZzwq != zzzjVar.zzwq()) {
            return entrySet().equals(zzzjVar.entrySet());
        }
        for (int i = 0; i < iZzwq; i++) {
            if (!zzec(i).equals(zzzjVar.zzec(i))) {
                return false;
            }
        }
        if (iZzwq != size) {
            return this.zzcpp.equals(zzzjVar.zzcpp);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iZzwq = zzwq();
        int iHashCode = 0;
        for (int i = 0; i < iZzwq; i++) {
            iHashCode += this.zzcpo.get(i).hashCode();
        }
        return this.zzcpp.size() > 0 ? iHashCode + this.zzcpp.hashCode() : iHashCode;
    }

    /* synthetic */ zzzj(int i, zzzi zzziVar) {
        this(i);
    }
}
