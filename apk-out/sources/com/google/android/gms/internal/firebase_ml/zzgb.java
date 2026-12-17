package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzgb implements zzgy, zzhe {
    private final boolean zzaai;

    public zzgb() {
        this(false);
    }

    private zzgb(boolean z) {
        this.zzaai = false;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhe
    public final void zza(zzhc zzhcVar) {
        zzhcVar.zza(this);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzgy
    public final void zzb(zzhc zzhcVar) throws IOException {
        String requestMethod = zzhcVar.getRequestMethod();
        if (requestMethod.equals("POST")) {
            return;
        }
        if ((!requestMethod.equals("GET") || zzhcVar.zzfw().zzft().length() <= 2048) && zzhcVar.zzfv().zzaj(requestMethod)) {
            return;
        }
        String requestMethod2 = zzhcVar.getRequestMethod();
        zzhcVar.zzaf("POST");
        if (requestMethod2.equals("GET")) {
            zzhcVar.zza(new zzho((zzgu) zzhcVar.zzfw().clone()));
            zzhcVar.zzfw().clear();
        } else if (zzhcVar.zzfx() == null) {
            zzhcVar.zza(new zzgp());
        }
    }
}
