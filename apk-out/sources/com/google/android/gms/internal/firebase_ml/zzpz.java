package com.google.android.gms.internal.firebase_ml;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
enum zzpz implements Executor {
    INSTANCE;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        zzpx.zzof().handler.post(runnable);
    }
}
