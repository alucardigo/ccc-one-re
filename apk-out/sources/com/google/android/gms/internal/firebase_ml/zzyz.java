package com.google.android.gms.internal.firebase_ml;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzyz {
    private static final zzyz zzcou = new zzyz();
    private final ConcurrentMap<Class<?>, zzze<?>> zzcow = new ConcurrentHashMap();
    private final zzzh zzcov = new zzyb();

    public static zzyz zzwh() {
        return zzcou;
    }

    public final <T> zzze<T> zzl(Class<T> cls) {
        zzxd.checkNotNull(cls, "messageType");
        zzze<T> zzzeVarZzk = (zzze) this.zzcow.get(cls);
        if (zzzeVarZzk == null) {
            zzzeVarZzk = this.zzcov.zzk(cls);
            zzxd.checkNotNull(cls, "messageType");
            zzxd.checkNotNull(zzzeVarZzk, "schema");
            zzze<T> zzzeVar = (zzze) this.zzcow.putIfAbsent(cls, zzzeVarZzk);
            if (zzzeVar != null) {
                return zzzeVar;
            }
        }
        return zzzeVarZzk;
    }

    public final <T> zzze<T> zzad(T t) {
        return zzl(t.getClass());
    }

    private zzyz() {
    }
}
