package com.google.android.gms.internal.firebase_ml;

import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzni extends zznh {
    private final zzng zzama = new zzng();

    zzni() {
    }

    @Override // com.google.android.gms.internal.firebase_ml.zznh
    public final void zza(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        if (th2 == null) {
            throw new NullPointerException("The suppressed exception cannot be null.");
        }
        this.zzama.zza(th, true).add(th2);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zznh
    public final void zzb(Throwable th) {
        th.printStackTrace();
        List<Throwable> listZza = this.zzama.zza(th, false);
        if (listZza == null) {
            return;
        }
        synchronized (listZza) {
            for (Throwable th2 : listZza) {
                System.err.print("Suppressed: ");
                th2.printStackTrace();
            }
        }
    }
}
