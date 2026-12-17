package com.google.android.gms.internal.firebase_ml;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public class zzjf extends AbstractMap<String, Object> implements Cloneable {
    final zziv zzacg;
    Map<String, Object> zzahw;

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
    public enum zzb {
        IGNORE_CASE
    }

    public zzjf() {
        this(EnumSet.noneOf(zzb.class));
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
    final class zzc extends AbstractSet<Map.Entry<String, Object>> {
        private final zzjb zzahz;

        zzc() {
            this.zzahz = (zzjb) new zzja(zzjf.this, zzjf.this.zzacg.zzhy()).entrySet();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<String, Object>> iterator() {
            return new zza(zzjf.this, this.zzahz);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return zzjf.this.zzahw.size() + this.zzahz.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            zzjf.this.zzahw.clear();
            this.zzahz.clear();
        }
    }

    public zzjf(EnumSet<zzb> enumSet) {
        this.zzahw = new zziq();
        this.zzacg = zziv.zza(getClass(), enumSet.contains(zzb.IGNORE_CASE));
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
    final class zza implements Iterator<Map.Entry<String, Object>> {
        private boolean zzaht;
        private final Iterator<Map.Entry<String, Object>> zzahu;
        private final Iterator<Map.Entry<String, Object>> zzahv;

        zza(zzjf zzjfVar, zzjb zzjbVar) {
            this.zzahu = (zzjc) zzjbVar.iterator();
            this.zzahv = zzjfVar.zzahw.entrySet().iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.zzahu.hasNext() || this.zzahv.hasNext();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (this.zzaht) {
                this.zzahv.remove();
            }
            this.zzahu.remove();
        }

        @Override // java.util.Iterator
        public final /* synthetic */ Map.Entry<String, Object> next() {
            if (!this.zzaht) {
                if (this.zzahu.hasNext()) {
                    return this.zzahu.next();
                }
                this.zzaht = true;
            }
            return this.zzahv.next();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String lowerCase = (String) obj;
        zzjd zzjdVarZzao = this.zzacg.zzao(lowerCase);
        if (zzjdVarZzao != null) {
            return zzjdVarZzao.zzh(this);
        }
        if (this.zzacg.zzhy()) {
            lowerCase = lowerCase.toLowerCase(Locale.US);
        }
        return this.zzahw.get(lowerCase);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final Object put(String str, Object obj) {
        zzjd zzjdVarZzao = this.zzacg.zzao(str);
        if (zzjdVarZzao != null) {
            Object objZzh = zzjdVarZzao.zzh(this);
            zzjdVarZzao.zzb(this, obj);
            return objZzh;
        }
        if (this.zzacg.zzhy()) {
            str = str.toLowerCase(Locale.US);
        }
        return this.zzahw.put(str, obj);
    }

    public zzjf zzb(String str, Object obj) {
        zzjd zzjdVarZzao = this.zzacg.zzao(str);
        if (zzjdVarZzao != null) {
            zzjdVarZzao.zzb(this, obj);
            return this;
        }
        if (this.zzacg.zzhy()) {
            str = str.toLowerCase(Locale.US);
        }
        this.zzahw.put(str, obj);
        return this;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends String, ?> map) {
        for (Map.Entry<? extends String, ?> entry : map.entrySet()) {
            zzb(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String lowerCase = (String) obj;
        if (this.zzacg.zzao(lowerCase) != null) {
            throw new UnsupportedOperationException();
        }
        if (this.zzacg.zzhy()) {
            lowerCase = lowerCase.toLowerCase(Locale.US);
        }
        return this.zzahw.remove(lowerCase);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<String, Object>> entrySet() {
        return new zzc();
    }

    @Override // java.util.AbstractMap
    /* JADX INFO: renamed from: zzfd, reason: merged with bridge method [inline-methods] */
    public zzjf clone() {
        try {
            zzjf zzjfVar = (zzjf) super.clone();
            zzix.zza(this, zzjfVar);
            zzjfVar.zzahw = (Map) zzix.clone(this.zzahw);
            return zzjfVar;
        } catch (CloneNotSupportedException e) {
            throw new IllegalStateException(e);
        }
    }

    public final zziv zzie() {
        return this.zzacg;
    }
}
