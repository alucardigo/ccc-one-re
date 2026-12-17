package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public class zzhy extends zzjf implements Cloneable {
    private zzhx zzaeg;

    public final void zza(zzhx zzhxVar) {
        this.zzaeg = zzhxVar;
    }

    @Override // java.util.AbstractMap
    public String toString() {
        zzhx zzhxVar = this.zzaeg;
        if (zzhxVar != null) {
            try {
                return zzhxVar.toString(this);
            } catch (IOException e) {
                throw zzmv.zza(e);
            }
        }
        return super.toString();
    }

    public final String zzgt() throws IOException {
        zzhx zzhxVar = this.zzaeg;
        if (zzhxVar != null) {
            return zzhxVar.zzc(this);
        }
        return super.toString();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzjf, java.util.AbstractMap
    /* JADX INFO: renamed from: zzfc, reason: merged with bridge method [inline-methods] */
    public zzhy clone() {
        return (zzhy) super.clone();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzjf
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public zzhy zzb(String str, Object obj) {
        return (zzhy) super.zzb(str, obj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzjf
    /* JADX INFO: renamed from: zzfd */
    public /* synthetic */ zzjf clone() {
        return (zzhy) clone();
    }
}
