package com.google.android.gms.internal.firebase_ml;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final /* synthetic */ class zzqj implements Callable {
    static final Callable zzbjx = new zzqj();

    private zzqj() {
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzpv.zzod().getVersion("firebase-ml-common");
    }
}
