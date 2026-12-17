package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzip implements zzia {
    private final int flags;
    private final String info;
    private final Object[] zzzb;
    private final zzic zzze;

    zzip(zzic zzicVar, String str, Object[] objArr) {
        this.zzze = zzicVar;
        this.info = str;
        this.zzzb = objArr;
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

    final String zzhp() {
        return this.info;
    }

    final Object[] zzhq() {
        return this.zzzb;
    }

    @Override // com.google.android.gms.internal.vision.zzia
    public final zzic zzhk() {
        return this.zzze;
    }

    @Override // com.google.android.gms.internal.vision.zzia
    public final int zzhi() {
        return (this.flags & 1) == 1 ? zzgs.zzf.zzwz : zzgs.zzf.zzxa;
    }

    @Override // com.google.android.gms.internal.vision.zzia
    public final boolean zzhj() {
        return (this.flags & 2) == 2;
    }
}
