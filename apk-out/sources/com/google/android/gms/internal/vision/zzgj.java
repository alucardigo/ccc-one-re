package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzgj {
    private static final zzgf<?> zztl = new zzgh();
    private static final zzgf<?> zztm = zzfp();

    private static zzgf<?> zzfp() {
        try {
            return (zzgf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    static zzgf<?> zzfq() {
        return zztl;
    }

    static zzgf<?> zzfr() {
        zzgf<?> zzgfVar = zztm;
        if (zzgfVar != null) {
            return zzgfVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
