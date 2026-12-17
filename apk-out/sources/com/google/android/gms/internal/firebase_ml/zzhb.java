package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzhb {
    private final zzhh zzabf;
    private final zzhe zzaci;

    zzhb(zzhh zzhhVar, zzhe zzheVar) {
        this.zzabf = zzhhVar;
        this.zzaci = zzheVar;
    }

    public final zzhc zza(String str, zzgu zzguVar, zzgt zzgtVar) throws IOException {
        zzhc zzhcVar = new zzhc(this.zzabf, null);
        zzhe zzheVar = this.zzaci;
        if (zzheVar != null) {
            zzheVar.zza(zzhcVar);
        }
        zzhcVar.zzaf(str);
        zzhcVar.zza(zzguVar);
        if (zzgtVar != null) {
            zzhcVar.zza(zzgtVar);
        }
        return zzhcVar;
    }
}
