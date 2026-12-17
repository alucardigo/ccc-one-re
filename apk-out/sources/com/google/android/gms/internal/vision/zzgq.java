package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzgq implements zzhz {
    private static final zzgq zzwe = new zzgq();

    private zzgq() {
    }

    public static zzgq zzfw() {
        return zzwe;
    }

    @Override // com.google.android.gms.internal.vision.zzhz
    public final boolean zza(Class<?> cls) {
        return zzgs.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.vision.zzhz
    public final zzia zzb(Class<?> cls) {
        if (!zzgs.class.isAssignableFrom(cls)) {
            String strValueOf = String.valueOf(cls.getName());
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unsupported message type: ".concat(strValueOf) : new String("Unsupported message type: "));
        }
        try {
            return (zzia) zzgs.zzd(cls.asSubclass(zzgs.class)).zza(zzgs.zzf.zzwt, (Object) null, (Object) null);
        } catch (Exception e) {
            String strValueOf2 = String.valueOf(cls.getName());
            throw new RuntimeException(strValueOf2.length() != 0 ? "Unable to get message info for ".concat(strValueOf2) : new String("Unable to get message info for "), e);
        }
    }
}
