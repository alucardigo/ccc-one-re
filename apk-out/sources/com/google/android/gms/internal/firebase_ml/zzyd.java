package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzyd implements zzyl {
    private zzyl[] zzcnq;

    zzyd(zzyl... zzylVarArr) {
        this.zzcnq = zzylVarArr;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzyl
    public final boolean zzi(Class<?> cls) {
        for (zzyl zzylVar : this.zzcnq) {
            if (zzylVar.zzi(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzyl
    public final zzyi zzj(Class<?> cls) {
        for (zzyl zzylVar : this.zzcnq) {
            if (zzylVar.zzi(cls)) {
                return zzylVar.zzj(cls);
            }
        }
        String strValueOf = String.valueOf(cls.getName());
        throw new UnsupportedOperationException(strValueOf.length() != 0 ? "No factory is available for message type: ".concat(strValueOf) : new String("No factory is available for message type: "));
    }
}
