package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzyu {
    private static final zzys zzcor = zzwf();
    private static final zzys zzcos = new zzyv();

    static zzys zzwd() {
        return zzcor;
    }

    static zzys zzwe() {
        return zzcos;
    }

    private static zzys zzwf() {
        try {
            return (zzys) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
