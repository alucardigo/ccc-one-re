package com.google.android.gms.internal.vision;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
interface zzir<T> {
    boolean equals(T t, T t2);

    int hashCode(T t);

    T newInstance();

    void zza(T t, zzis zzisVar, zzgd zzgdVar) throws IOException;

    void zza(T t, zzkg zzkgVar) throws IOException;

    void zza(T t, byte[] bArr, int i, int i2, zzfb zzfbVar) throws IOException;

    void zzd(T t, T t2);

    void zzh(T t);

    int zzs(T t);

    boolean zzu(T t);
}
