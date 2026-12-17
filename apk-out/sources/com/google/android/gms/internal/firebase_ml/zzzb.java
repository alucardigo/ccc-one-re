package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzzb implements zzyi {
    private final int flags;
    private final String info;
    private final Object[] zzcob;
    private final zzyk zzcoe;

    zzzb(zzyk zzykVar, String str, Object[] objArr) {
        this.zzcoe = zzykVar;
        this.info = str;
        this.zzcob = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.flags = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.flags = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    final String zzwi() {
        return this.info;
    }

    final Object[] zzwj() {
        return this.zzcob;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzyi
    public final zzyk zzvz() {
        return this.zzcoe;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzyi
    public final int zzvx() {
        return (this.flags & 1) == 1 ? zzwz.zzg.zzcmb : zzwz.zzg.zzcmc;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzyi
    public final boolean zzvy() {
        return (this.flags & 2) == 2;
    }
}
