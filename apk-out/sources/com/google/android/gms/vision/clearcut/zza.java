package com.google.android.gms.vision.clearcut;

import com.google.android.gms.internal.vision.zzea;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zza implements Runnable {
    private final /* synthetic */ int zzbr;
    private final /* synthetic */ zzea.zzo zzbs;
    private final /* synthetic */ DynamiteClearcutLogger zzbt;

    zza(DynamiteClearcutLogger dynamiteClearcutLogger, int i, zzea.zzo zzoVar) {
        this.zzbt = dynamiteClearcutLogger;
        this.zzbr = i;
        this.zzbs = zzoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzbt.zzbq.zzb(this.zzbr, this.zzbs);
    }
}
