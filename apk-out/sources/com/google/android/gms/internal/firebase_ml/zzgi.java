package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
final class zzgi implements zzhi {
    private final /* synthetic */ zzhi zzabj;
    private final /* synthetic */ zzhc zzabk;
    private final /* synthetic */ zzgg zzabl;

    zzgi(zzgg zzggVar, zzhi zzhiVar, zzhc zzhcVar) {
        this.zzabl = zzggVar;
        this.zzabj = zzhiVar;
        this.zzabk = zzhcVar;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhi
    public final void zzb(zzhd zzhdVar) throws IOException {
        zzhi zzhiVar = this.zzabj;
        if (zzhiVar != null) {
            zzhiVar.zzb(zzhdVar);
        }
        if (!zzhdVar.zzgg() && this.zzabk.zzge()) {
            throw this.zzabl.zza(zzhdVar);
        }
    }
}
