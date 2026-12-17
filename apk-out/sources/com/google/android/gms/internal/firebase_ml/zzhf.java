package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzhf {
    String content;
    String message;
    int statusCode;
    zzgx zzack;
    String zznl;

    public zzhf(int i, String str, zzgx zzgxVar) {
        zzml.checkArgument(i >= 0);
        this.statusCode = i;
        this.zznl = str;
        this.zzack = (zzgx) zzml.checkNotNull(zzgxVar);
    }

    public zzhf(zzhd zzhdVar) {
        this(zzhdVar.getStatusCode(), zzhdVar.getStatusMessage(), zzhdVar.zzga());
        try {
            String strZzgh = zzhdVar.zzgh();
            this.content = strZzgh;
            if (strZzgh.length() == 0) {
                this.content = null;
            }
        } catch (IOException e) {
            zzne.zzb(e);
        }
        StringBuilder sbZzc = zzhg.zzc(zzhdVar);
        if (this.content != null) {
            sbZzc.append(zzjt.zzaig);
            sbZzc.append(this.content);
        }
        this.message = sbZzc.toString();
    }

    public final zzhf zzah(String str) {
        this.message = str;
        return this;
    }

    public final zzhf zzai(String str) {
        this.content = str;
        return this;
    }
}
