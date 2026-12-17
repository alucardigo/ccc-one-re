package com.google.android.gms.internal.vision;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzin {
    private static final zzin zzzt = new zzin();
    private final ConcurrentMap<Class<?>, zzir<?>> zzzv = new ConcurrentHashMap();
    private final zziu zzzu = new zzhp();

    public static zzin zzho() {
        return zzzt;
    }

    public final <T> zzir<T> zzf(Class<T> cls) {
        zzgt.zza(cls, "messageType");
        zzir<T> zzirVarZze = (zzir) this.zzzv.get(cls);
        if (zzirVarZze == null) {
            zzirVarZze = this.zzzu.zze(cls);
            zzgt.zza(cls, "messageType");
            zzgt.zza(zzirVarZze, "schema");
            zzir<T> zzirVar = (zzir) this.zzzv.putIfAbsent(cls, zzirVarZze);
            if (zzirVar != null) {
                return zzirVar;
            }
        }
        return zzirVarZze;
    }

    public final <T> zzir<T> zzv(T t) {
        return zzf(t.getClass());
    }

    private zzin() {
    }
}
