package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
final class zzrw extends zzkj {
    private final /* synthetic */ zzrt zzbro;

    zzrw(zzrt zzrtVar) {
        this.zzbro = zzrtVar;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzkj
    protected final void zza(zzkg<?> zzkgVar) throws IOException {
        super.zza(zzkgVar);
        zzkgVar.zzfl().put("X-Goog-Spatula", this.zzbro.zzbrh);
    }
}
