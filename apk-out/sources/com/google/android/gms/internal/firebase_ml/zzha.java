package com.google.android.gms.internal.firebase_ml;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzha {
    final zzis zzace;
    final StringBuilder zzacf;
    final zziv zzacg;
    final List<Type> zzach;

    public zzha(zzgx zzgxVar, StringBuilder sb) {
        Class<?> cls = zzgxVar.getClass();
        this.zzach = Arrays.asList(cls);
        this.zzacg = zziv.zza(cls, true);
        this.zzacf = sb;
        this.zzace = new zzis(zzgxVar);
    }
}
