package com.google.android.gms.internal.gtm;

/* JADX INFO: compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzwg {
    private static final zzwf zza;
    private static final zzwf zzb;

    static {
        zzwf zzwfVar = null;
        try {
            zzwfVar = (zzwf) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        zza = zzwfVar;
        zzb = new zzwf();
    }

    static zzwf zza() {
        return zza;
    }

    static zzwf zzb() {
        return zzb;
    }
}
