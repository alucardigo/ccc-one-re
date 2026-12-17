package com.google.android.gms.internal.firebase_ml;

import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzyg implements zzyh {
    zzyg() {
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzyh
    public final Map<?, ?> zzu(Object obj) {
        return (zzye) obj;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzyh
    public final zzyf<?, ?> zzv(Object obj) {
        return ((zzyc) obj).zzvt();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzyh
    public final Map<?, ?> zzw(Object obj) {
        return (zzye) obj;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzyh
    public final boolean zzx(Object obj) {
        return !((zzye) obj).isMutable();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzyh
    public final Object zzy(Object obj) {
        ((zzye) obj).zztm();
        return obj;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzyh
    public final Object zzz(Object obj) {
        return zzye.zzvu().zzvv();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzyh
    public final Object zzd(Object obj, Object obj2) {
        zzye zzyeVarZzvv = (zzye) obj;
        zzye zzyeVar = (zzye) obj2;
        if (!zzyeVar.isEmpty()) {
            if (!zzyeVarZzvv.isMutable()) {
                zzyeVarZzvv = zzyeVarZzvv.zzvv();
            }
            zzyeVarZzvv.zza(zzyeVar);
        }
        return zzyeVarZzvv;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzyh
    public final int zzd(int i, Object obj, Object obj2) {
        zzye zzyeVar = (zzye) obj;
        zzyc zzycVar = (zzyc) obj2;
        int iZzc = 0;
        if (zzyeVar.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : zzyeVar.entrySet()) {
            iZzc += zzycVar.zzc(i, entry.getKey(), entry.getValue());
        }
        return iZzc;
    }
}
