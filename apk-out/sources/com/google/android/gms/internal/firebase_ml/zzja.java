package com.google.android.gms.internal.firebase_ml;

import java.util.AbstractMap;
import java.util.Set;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzja extends AbstractMap<String, Object> {
    final Object object;
    final zziv zzacg;

    zzja(Object obj, boolean z) {
        this.object = obj;
        zziv zzivVarZza = zziv.zza(obj.getClass(), z);
        this.zzacg = zzivVarZza;
        zzml.checkArgument(!zzivVarZza.isEnum());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        zzjd zzjdVarZzao;
        if ((obj instanceof String) && (zzjdVarZzao = this.zzacg.zzao((String) obj)) != null) {
            return zzjdVarZzao.zzh(this.object);
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* synthetic */ Set entrySet() {
        return new zzjb(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* synthetic */ Object put(Object obj, Object obj2) {
        String str = (String) obj;
        zzjd zzjdVarZzao = this.zzacg.zzao(str);
        String strValueOf = String.valueOf(str);
        zzml.checkNotNull(zzjdVarZzao, strValueOf.length() != 0 ? "no field of key ".concat(strValueOf) : new String("no field of key "));
        Object objZzh = zzjdVarZzao.zzh(this.object);
        zzjdVarZzao.zzb(this.object, zzml.checkNotNull(obj2));
        return objZzh;
    }
}
