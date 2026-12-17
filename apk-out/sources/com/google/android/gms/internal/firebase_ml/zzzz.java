package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzzz {
    private static final zzzz zzcqb = new zzzz(0, new int[0], new Object[0], false);
    private int count;
    private boolean zzchf;
    private int zzclk;
    private Object[] zzcob;
    private int[] zzcqc;

    public static zzzz zzwz() {
        return zzcqb;
    }

    static zzzz zzxa() {
        return new zzzz();
    }

    static zzzz zza(zzzz zzzzVar, zzzz zzzzVar2) {
        int i = zzzzVar.count + zzzzVar2.count;
        int[] iArrCopyOf = Arrays.copyOf(zzzzVar.zzcqc, i);
        System.arraycopy(zzzzVar2.zzcqc, 0, iArrCopyOf, zzzzVar.count, zzzzVar2.count);
        Object[] objArrCopyOf = Arrays.copyOf(zzzzVar.zzcob, i);
        System.arraycopy(zzzzVar2.zzcob, 0, objArrCopyOf, zzzzVar.count, zzzzVar2.count);
        return new zzzz(i, iArrCopyOf, objArrCopyOf, true);
    }

    private zzzz() {
        this(0, new int[8], new Object[8], true);
    }

    private zzzz(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zzclk = -1;
        this.count = i;
        this.zzcqc = iArr;
        this.zzcob = objArr;
        this.zzchf = z;
    }

    public final void zztm() {
        this.zzchf = false;
    }

    final void zza(zzaat zzaatVar) throws IOException {
        if (zzaatVar.zzub() == zzwz.zzg.zzcmf) {
            for (int i = this.count - 1; i >= 0; i--) {
                zzaatVar.zza(this.zzcqc[i] >>> 3, this.zzcob[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.count; i2++) {
            zzaatVar.zza(this.zzcqc[i2] >>> 3, this.zzcob[i2]);
        }
    }

    public final void zzb(zzaat zzaatVar) throws IOException {
        if (this.count == 0) {
            return;
        }
        if (zzaatVar.zzub() == zzwz.zzg.zzcme) {
            for (int i = 0; i < this.count; i++) {
                zzb(this.zzcqc[i], this.zzcob[i], zzaatVar);
            }
            return;
        }
        for (int i2 = this.count - 1; i2 >= 0; i2--) {
            zzb(this.zzcqc[i2], this.zzcob[i2], zzaatVar);
        }
    }

    private static void zzb(int i, Object obj, zzaat zzaatVar) throws IOException {
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            zzaatVar.zzi(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 1) {
            zzaatVar.zzc(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 2) {
            zzaatVar.zza(i2, (zzvv) obj);
            return;
        }
        if (i3 != 3) {
            if (i3 == 5) {
                zzaatVar.zzk(i2, ((Integer) obj).intValue());
                return;
            }
            throw new RuntimeException(zzxk.zzvh());
        }
        if (zzaatVar.zzub() == zzwz.zzg.zzcme) {
            zzaatVar.zzdp(i2);
            ((zzzz) obj).zzb(zzaatVar);
            zzaatVar.zzdq(i2);
        } else {
            zzaatVar.zzdq(i2);
            ((zzzz) obj).zzb(zzaatVar);
            zzaatVar.zzdp(i2);
        }
    }

    public final int zzxb() {
        int i = this.zzclk;
        if (i != -1) {
            return i;
        }
        int iZzd = 0;
        for (int i2 = 0; i2 < this.count; i2++) {
            iZzd += zzwi.zzd(this.zzcqc[i2] >>> 3, (zzvv) this.zzcob[i2]);
        }
        this.zzclk = iZzd;
        return iZzd;
    }

    public final int zzuo() {
        int iZze;
        int i = this.zzclk;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.count; i3++) {
            int i4 = this.zzcqc[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                iZze = zzwi.zze(i5, ((Long) this.zzcob[i3]).longValue());
            } else if (i6 == 1) {
                iZze = zzwi.zzg(i5, ((Long) this.zzcob[i3]).longValue());
            } else if (i6 == 2) {
                iZze = zzwi.zzc(i5, (zzvv) this.zzcob[i3]);
            } else if (i6 == 3) {
                iZze = (zzwi.zzdf(i5) << 1) + ((zzzz) this.zzcob[i3]).zzuo();
            } else if (i6 == 5) {
                iZze = zzwi.zzo(i5, ((Integer) this.zzcob[i3]).intValue());
            } else {
                throw new IllegalStateException(zzxk.zzvh());
            }
            i2 += iZze;
        }
        this.zzclk = i2;
        return i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzzz)) {
            return false;
        }
        zzzz zzzzVar = (zzzz) obj;
        int i = this.count;
        if (i == zzzzVar.count) {
            int[] iArr = this.zzcqc;
            int[] iArr2 = zzzzVar.zzcqc;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.zzcob;
            Object[] objArr2 = zzzzVar.zzcob;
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
        int[] iArr = this.zzcqc;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.zzcob;
        int i6 = this.count;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    final void zzb(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.count; i2++) {
            zzyp.zza(sb, i, String.valueOf(this.zzcqc[i2] >>> 3), this.zzcob[i2]);
        }
    }

    final void zzb(int i, Object obj) {
        if (!this.zzchf) {
            throw new UnsupportedOperationException();
        }
        int i2 = this.count;
        int[] iArr = this.zzcqc;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.zzcqc = Arrays.copyOf(iArr, i3);
            this.zzcob = Arrays.copyOf(this.zzcob, i3);
        }
        int[] iArr2 = this.zzcqc;
        int i4 = this.count;
        iArr2[i4] = i;
        this.zzcob[i4] = obj;
        this.count = i4 + 1;
    }
}
