package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzhr implements zzhz {
    private zzhz[] zzyr;

    zzhr(zzhz... zzhzVarArr) {
        this.zzyr = zzhzVarArr;
    }

    @Override // com.google.android.gms.internal.vision.zzhz
    public final boolean zza(Class<?> cls) {
        for (zzhz zzhzVar : this.zzyr) {
            if (zzhzVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.vision.zzhz
    public final zzia zzb(Class<?> cls) {
        for (zzhz zzhzVar : this.zzyr) {
            if (zzhzVar.zza(cls)) {
                return zzhzVar.zzb(cls);
            }
        }
        String strValueOf = String.valueOf(cls.getName());
        throw new UnsupportedOperationException(strValueOf.length() != 0 ? "No factory is available for message type: ".concat(strValueOf) : new String("No factory is available for message type: "));
    }
}
