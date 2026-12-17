package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzhx {
    private static final zzhv zzyw = zzhh();
    private static final zzhv zzyx = new zzhy();

    static zzhv zzhf() {
        return zzyw;
    }

    static zzhv zzhg() {
        return zzyx;
    }

    private static zzhv zzhh() {
        try {
            return (zzhv) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
