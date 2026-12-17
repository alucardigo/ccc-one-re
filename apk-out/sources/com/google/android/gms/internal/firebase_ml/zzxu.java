package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
abstract class zzxu {
    private static final zzxu zzcnh;
    private static final zzxu zzcni;

    private zzxu() {
    }

    abstract <L> void zza(Object obj, Object obj2, long j);

    abstract void zzb(Object obj, long j);

    static zzxu zzvp() {
        return zzcnh;
    }

    static zzxu zzvq() {
        return zzcni;
    }

    static {
        zzxx zzxxVar = null;
        zzcnh = new zzxw();
        zzcni = new zzxz();
    }
}
