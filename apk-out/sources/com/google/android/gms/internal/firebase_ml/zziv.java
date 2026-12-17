package com.google.android.gms.internal.firebase_ml;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zziv {
    private static final ConcurrentMap<Class<?>, zziv> zzagl = new ConcurrentHashMap();
    private static final ConcurrentMap<Class<?>, zziv> zzagm = new ConcurrentHashMap();
    private final Class<?> zzagn;
    private final boolean zzago;
    private final IdentityHashMap<String, zzjd> zzagp = new IdentityHashMap<>();
    final List<String> zzagq;

    public static zziv zzc(Class<?> cls) {
        return zza(cls, false);
    }

    public static zziv zza(Class<?> cls, boolean z) {
        if (cls == null) {
            return null;
        }
        ConcurrentMap<Class<?>, zziv> concurrentMap = z ? zzagm : zzagl;
        zziv zzivVar = concurrentMap.get(cls);
        if (zzivVar != null) {
            return zzivVar;
        }
        zziv zzivVar2 = new zziv(cls, z);
        zziv zzivVarPutIfAbsent = concurrentMap.putIfAbsent(cls, zzivVar2);
        return zzivVarPutIfAbsent == null ? zzivVar2 : zzivVarPutIfAbsent;
    }

    public final boolean zzhy() {
        return this.zzago;
    }

    public final zzjd zzao(String str) {
        if (str != null) {
            if (this.zzago) {
                str = str.toLowerCase(Locale.US);
            }
            str = str.intern();
        }
        return this.zzagp.get(str);
    }

    public final boolean isEnum() {
        return this.zzagn.isEnum();
    }

    private zziv(Class<?> cls, boolean z) {
        List<String> listUnmodifiableList;
        this.zzagn = cls;
        this.zzago = z;
        boolean z2 = (z && cls.isEnum()) ? false : true;
        String strValueOf = String.valueOf(cls);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 31);
        sb.append("cannot ignore case on an enum: ");
        sb.append(strValueOf);
        zzml.checkArgument(z2, sb.toString());
        TreeSet treeSet = new TreeSet(new zziy(this));
        for (Field field : cls.getDeclaredFields()) {
            zzjd zzjdVarZza = zzjd.zza(field);
            if (zzjdVarZza != null) {
                String name = zzjdVarZza.getName();
                name = z ? name.toLowerCase(Locale.US).intern() : name;
                zzjd zzjdVar = this.zzagp.get(name);
                boolean z3 = zzjdVar == null;
                Object[] objArr = {z ? "case-insensitive " : "", name, field, zzjdVar == null ? null : zzjdVar.zzia()};
                if (!z3) {
                    throw new IllegalArgumentException(zzms.zzb("two fields have the same %sname <%s>: %s and %s", objArr));
                }
                this.zzagp.put(name, zzjdVarZza);
                treeSet.add(name);
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null) {
            zziv zzivVarZza = zza(superclass, z);
            treeSet.addAll(zzivVarZza.zzagq);
            for (Map.Entry<String, zzjd> entry : zzivVarZza.zzagp.entrySet()) {
                String key = entry.getKey();
                if (!this.zzagp.containsKey(key)) {
                    this.zzagp.put(key, entry.getValue());
                }
            }
        }
        if (treeSet.isEmpty()) {
            listUnmodifiableList = Collections.EMPTY_LIST;
        } else {
            listUnmodifiableList = Collections.unmodifiableList(new ArrayList(treeSet));
        }
        this.zzagq = listUnmodifiableList;
    }

    public final Collection<zzjd> zzhz() {
        return Collections.unmodifiableCollection(this.zzagp.values());
    }
}
