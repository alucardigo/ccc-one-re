package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzhw extends zzgq {
    private final Object data;
    private final zzhx zzaeg;
    private String zzaeh;

    public zzhw(zzhx zzhxVar, Object obj) {
        super("application/json; charset=UTF-8");
        this.zzaeg = (zzhx) zzml.checkNotNull(zzhxVar);
        this.data = zzml.checkNotNull(obj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzjq
    public final void writeTo(OutputStream outputStream) throws IOException {
        zzia zziaVarZza = this.zzaeg.zza(outputStream, zzfs());
        if (this.zzaeh != null) {
            zziaVarZza.zzgx();
            zziaVarZza.zzan(this.zzaeh);
        }
        zziaVarZza.zzd(this.data);
        if (this.zzaeh != null) {
            zziaVarZza.zzgy();
        }
        zziaVarZza.flush();
    }

    public final zzhw zzal(String str) {
        this.zzaeh = str;
        return this;
    }
}
