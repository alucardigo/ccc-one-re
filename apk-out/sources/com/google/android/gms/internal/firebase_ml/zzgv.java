package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzgv implements zzjq {
    private final zzjq zzabv;
    private final zzgw zzabw;

    public zzgv(zzjq zzjqVar, zzgw zzgwVar) {
        this.zzabv = (zzjq) zzml.checkNotNull(zzjqVar);
        this.zzabw = (zzgw) zzml.checkNotNull(zzgwVar);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzjq
    public final void writeTo(OutputStream outputStream) throws IOException {
        this.zzabw.zza(this.zzabv, outputStream);
    }
}
