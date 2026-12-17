package com.google.android.gms.internal.firebase_ml;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final /* synthetic */ class zzqi implements Callable {
    private final zzqu zzbjw;

    private zzqi(zzqu zzquVar) {
        this.zzbjw = zzquVar;
    }

    static Callable zza(zzqu zzquVar) {
        return new zzqi(zzquVar);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.zzbjw.zzos();
    }
}
