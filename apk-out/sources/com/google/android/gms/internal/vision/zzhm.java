package com.google.android.gms.internal.vision;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
abstract class zzhm {
    private static final zzhm zzyk;
    private static final zzhm zzyl;

    private zzhm() {
    }

    abstract <L> List<L> zza(Object obj, long j);

    abstract <L> void zza(Object obj, Object obj2, long j);

    abstract void zzb(Object obj, long j);

    static zzhm zzgz() {
        return zzyk;
    }

    static zzhm zzha() {
        return zzyl;
    }

    static {
        zzhl zzhlVar = null;
        zzyk = new zzho();
        zzyl = new zzhn();
    }
}
