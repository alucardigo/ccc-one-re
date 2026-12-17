package com.google.android.gms.vision.clearcut;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzb {
    private final Object lock = new Object();
    private long zzbv = Long.MIN_VALUE;
    private final long zzbu = Math.round(30000.0d);

    public zzb(double d) {
    }

    public final boolean tryAcquire() {
        synchronized (this.lock) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.zzbv + this.zzbu > jCurrentTimeMillis) {
                return false;
            }
            this.zzbv = jCurrentTimeMillis;
            return true;
        }
    }
}
