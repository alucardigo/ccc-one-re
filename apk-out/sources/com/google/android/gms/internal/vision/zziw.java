package com.google.android.gms.internal.vision;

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

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
class zziw<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    private final int zzaab;
    private List<zzjb> zzaac;
    private Map<K, V> zzaad;
    private volatile zzjd zzaae;
    private Map<K, V> zzaaf;
    private volatile zzix zzaag;
    private boolean zzti;

    static <FieldDescriptorType extends zzgk<FieldDescriptorType>> zziw<FieldDescriptorType, Object> zzbu(int i) {
        return new zziv(i);
    }

    private zziw(int i) {
        this.zzaab = i;
        this.zzaac = Collections.EMPTY_LIST;
        this.zzaad = Collections.EMPTY_MAP;
        this.zzaaf = Collections.EMPTY_MAP;
    }

    public void zzdp() {
        Map<K, V> mapUnmodifiableMap;
        Map<K, V> mapUnmodifiableMap2;
        if (this.zzti) {
            return;
        }
        if (this.zzaad.isEmpty()) {
            mapUnmodifiableMap = Collections.EMPTY_MAP;
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(this.zzaad);
        }
        this.zzaad = mapUnmodifiableMap;
        if (this.zzaaf.isEmpty()) {
            mapUnmodifiableMap2 = Collections.EMPTY_MAP;
        } else {
            mapUnmodifiableMap2 = Collections.unmodifiableMap(this.zzaaf);
        }
        this.zzaaf = mapUnmodifiableMap2;
        this.zzti = true;
    }

    public final boolean isImmutable() {
        return this.zzti;
    }

    public final int zzhx() {
        return this.zzaac.size();
    }

    public final Map.Entry<K, V> zzbv(int i) {
        return this.zzaac.get(i);
    }

    public final Iterable<Map.Entry<K, V>> zzhy() {
        if (this.zzaad.isEmpty()) {
            return zzja.zzid();
        }
        return this.zzaad.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.zzaac.size() + this.zzaad.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return zza(comparable) >= 0 || this.zzaad.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iZza = zza(comparable);
        if (iZza >= 0) {
            return (V) this.zzaac.get(iZza).getValue();
        }
        return this.zzaad.get(comparable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final V put(K k, V v) {
        zzia();
        int iZza = zza(k);
        if (iZza >= 0) {
            return (V) this.zzaac.get(iZza).setValue(v);
        }
        zzia();
        if (this.zzaac.isEmpty() && !(this.zzaac instanceof ArrayList)) {
            this.zzaac = new ArrayList(this.zzaab);
        }
        int i = -(iZza + 1);
        if (i >= this.zzaab) {
            return zzib().put(k, v);
        }
        int size = this.zzaac.size();
        int i2 = this.zzaab;
        if (size == i2) {
            zzjb zzjbVarRemove = this.zzaac.remove(i2 - 1);
            zzib().put((Comparable) zzjbVarRemove.getKey(), zzjbVarRemove.getValue());
        }
        this.zzaac.add(i, new zzjb(this, k, v));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        zzia();
        if (!this.zzaac.isEmpty()) {
            this.zzaac.clear();
        }
        if (this.zzaad.isEmpty()) {
            return;
        }
        this.zzaad.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        zzia();
        Comparable comparable = (Comparable) obj;
        int iZza = zza(comparable);
        if (iZza >= 0) {
            return zzbw(iZza);
        }
        if (this.zzaad.isEmpty()) {
            return null;
        }
        return this.zzaad.remove(comparable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V zzbw(int i) {
        zzia();
        V v = (V) this.zzaac.remove(i).getValue();
        if (!this.zzaad.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = zzib().entrySet().iterator();
            this.zzaac.add(new zzjb(this, it.next()));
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
        int size = this.zzaac.size();
        int i4 = size - 1;
        if (i4 < 0) {
            i = 0;
            while (i <= i4) {
                i3 = (i + i4) / 2;
                iCompareTo = k.compareTo((Comparable) this.zzaac.get(i3).getKey());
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
            int iCompareTo2 = k.compareTo((Comparable) this.zzaac.get(i4).getKey());
            if (iCompareTo2 > 0) {
                i2 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i4;
                }
                i = 0;
                while (i <= i4) {
                    i3 = (i + i4) / 2;
                    iCompareTo = k.compareTo((Comparable) this.zzaac.get(i3).getKey());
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
        if (this.zzaae == null) {
            this.zzaae = new zzjd(this, null);
        }
        return this.zzaae;
    }

    final Set<Map.Entry<K, V>> zzhz() {
        if (this.zzaag == null) {
            this.zzaag = new zzix(this, null);
        }
        return this.zzaag;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzia() {
        if (this.zzti) {
            throw new UnsupportedOperationException();
        }
    }

    private final SortedMap<K, V> zzib() {
        zzia();
        if (this.zzaad.isEmpty() && !(this.zzaad instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.zzaad = treeMap;
            this.zzaaf = treeMap.descendingMap();
        }
        return (SortedMap) this.zzaad;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zziw)) {
            return super.equals(obj);
        }
        zziw zziwVar = (zziw) obj;
        int size = size();
        if (size != zziwVar.size()) {
            return false;
        }
        int iZzhx = zzhx();
        if (iZzhx != zziwVar.zzhx()) {
            return entrySet().equals(zziwVar.entrySet());
        }
        for (int i = 0; i < iZzhx; i++) {
            if (!zzbv(i).equals(zziwVar.zzbv(i))) {
                return false;
            }
        }
        if (iZzhx != size) {
            return this.zzaad.equals(zziwVar.zzaad);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iZzhx = zzhx();
        int iHashCode = 0;
        for (int i = 0; i < iZzhx; i++) {
            iHashCode += this.zzaac.get(i).hashCode();
        }
        return this.zzaad.size() > 0 ? iHashCode + this.zzaad.hashCode() : iHashCode;
    }

    /* synthetic */ zziw(int i, zziv zzivVar) {
        this(i);
    }
}
