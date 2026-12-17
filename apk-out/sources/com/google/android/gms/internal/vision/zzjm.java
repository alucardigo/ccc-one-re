package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzjm {
    private static final zzjm zzaap = new zzjm(0, new int[0], new Object[0], false);
    private int count;
    private int[] zzaaq;
    private boolean zzrp;
    private int zzwk;
    private Object[] zzzb;

    public static zzjm zzig() {
        return zzaap;
    }

    static zzjm zzih() {
        return new zzjm();
    }

    static zzjm zza(zzjm zzjmVar, zzjm zzjmVar2) {
        int i = zzjmVar.count + zzjmVar2.count;
        int[] iArrCopyOf = Arrays.copyOf(zzjmVar.zzaaq, i);
        System.arraycopy(zzjmVar2.zzaaq, 0, iArrCopyOf, zzjmVar.count, zzjmVar2.count);
        Object[] objArrCopyOf = Arrays.copyOf(zzjmVar.zzzb, i);
        System.arraycopy(zzjmVar2.zzzb, 0, objArrCopyOf, zzjmVar.count, zzjmVar2.count);
        return new zzjm(i, iArrCopyOf, objArrCopyOf, true);
    }

    private zzjm() {
        this(0, new int[8], new Object[8], true);
    }

    private zzjm(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zzwk = -1;
        this.count = i;
        this.zzaaq = iArr;
        this.zzzb = objArr;
        this.zzrp = z;
    }

    public final void zzdp() {
        this.zzrp = false;
    }

    final void zza(zzkg zzkgVar) throws IOException {
        if (zzkgVar.zzfj() == zzgs.zzf.zzxd) {
            for (int i = this.count - 1; i >= 0; i--) {
                zzkgVar.zza(this.zzaaq[i] >>> 3, this.zzzb[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.count; i2++) {
            zzkgVar.zza(this.zzaaq[i2] >>> 3, this.zzzb[i2]);
        }
    }

    public final void zzb(zzkg zzkgVar) throws IOException {
        if (this.count == 0) {
            return;
        }
        if (zzkgVar.zzfj() == zzgs.zzf.zzxc) {
            for (int i = 0; i < this.count; i++) {
                zzb(this.zzaaq[i], this.zzzb[i], zzkgVar);
            }
            return;
        }
        for (int i2 = this.count - 1; i2 >= 0; i2--) {
            zzb(this.zzaaq[i2], this.zzzb[i2], zzkgVar);
        }
    }

    private static void zzb(int i, Object obj, zzkg zzkgVar) throws IOException {
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            zzkgVar.zzi(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 1) {
            zzkgVar.zzc(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 2) {
            zzkgVar.zza(i2, (zzfh) obj);
            return;
        }
        if (i3 != 3) {
            if (i3 == 5) {
                zzkgVar.zzj(i2, ((Integer) obj).intValue());
                return;
            }
            throw new RuntimeException(zzhc.zzgr());
        }
        if (zzkgVar.zzfj() == zzgs.zzf.zzxc) {
            zzkgVar.zzbk(i2);
            ((zzjm) obj).zzb(zzkgVar);
            zzkgVar.zzbl(i2);
        } else {
            zzkgVar.zzbl(i2);
            ((zzjm) obj).zzb(zzkgVar);
            zzkgVar.zzbk(i2);
        }
    }

    public final int zzii() {
        int i = this.zzwk;
        if (i != -1) {
            return i;
        }
        int iZzd = 0;
        for (int i2 = 0; i2 < this.count; i2++) {
            iZzd += zzga.zzd(this.zzaaq[i2] >>> 3, (zzfh) this.zzzb[i2]);
        }
        this.zzwk = iZzd;
        return iZzd;
    }

    public final int zzgf() {
        int iZze;
        int i = this.zzwk;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.count; i3++) {
            int i4 = this.zzaaq[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                iZze = zzga.zze(i5, ((Long) this.zzzb[i3]).longValue());
            } else if (i6 == 1) {
                iZze = zzga.zzg(i5, ((Long) this.zzzb[i3]).longValue());
            } else if (i6 == 2) {
                iZze = zzga.zzc(i5, (zzfh) this.zzzb[i3]);
            } else if (i6 == 3) {
                iZze = (zzga.zzbb(i5) << 1) + ((zzjm) this.zzzb[i3]).zzgf();
            } else if (i6 == 5) {
                iZze = zzga.zzn(i5, ((Integer) this.zzzb[i3]).intValue());
            } else {
                throw new IllegalStateException(zzhc.zzgr());
            }
            i2 += iZze;
        }
        this.zzwk = i2;
        return i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzjm)) {
            return false;
        }
        zzjm zzjmVar = (zzjm) obj;
        int i = this.count;
        if (i == zzjmVar.count) {
            int[] iArr = this.zzaaq;
            int[] iArr2 = zzjmVar.zzaaq;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.zzzb;
            Object[] objArr2 = zzjmVar.zzzb;
            int i3 = this.count;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.count;
        int i2 = (i + 527) * 31;
        int[] iArr = this.zzaaq;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.zzzb;
        int i6 = this.count;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    final void zza(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.count; i2++) {
            zzid.zza(sb, i, String.valueOf(this.zzaaq[i2] >>> 3), this.zzzb[i2]);
        }
    }

    final void zzb(int i, Object obj) {
        if (!this.zzrp) {
            throw new UnsupportedOperationException();
        }
        int i2 = this.count;
        int[] iArr = this.zzaaq;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.zzaaq = Arrays.copyOf(iArr, i3);
            this.zzzb = Arrays.copyOf(this.zzzb, i3);
        }
        int[] iArr2 = this.zzaaq;
        int i4 = this.count;
        iArr2[i4] = i;
        this.zzzb[i4] = obj;
        this.count = i4 + 1;
    }
}
