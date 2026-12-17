package com.google.android.gms.internal.firebase_ml;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzza extends zzvv {
    static final int[] zzcox = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private final int zzcoy;
    private final zzvv zzcoz;
    private final zzvv zzcpa;
    private final int zzcpb;
    private final int zzcpc;

    private zzza(zzvv zzvvVar, zzvv zzvvVar2) {
        this.zzcoz = zzvvVar;
        this.zzcpa = zzvvVar2;
        int size = zzvvVar.size();
        this.zzcpb = size;
        this.zzcoy = size + zzvvVar2.size();
        this.zzcpc = Math.max(zzvvVar.zztr(), zzvvVar2.zztr()) + 1;
    }

    static zzvv zza(zzvv zzvvVar, zzvv zzvvVar2) {
        if (zzvvVar2.size() == 0) {
            return zzvvVar;
        }
        if (zzvvVar.size() == 0) {
            return zzvvVar2;
        }
        int size = zzvvVar.size() + zzvvVar2.size();
        if (size < 128) {
            return zzb(zzvvVar, zzvvVar2);
        }
        if (zzvvVar instanceof zzza) {
            zzza zzzaVar = (zzza) zzvvVar;
            if (zzzaVar.zzcpa.size() + zzvvVar2.size() < 128) {
                return new zzza(zzzaVar.zzcoz, zzb(zzzaVar.zzcpa, zzvvVar2));
            }
            if (zzzaVar.zzcoz.zztr() > zzzaVar.zzcpa.zztr() && zzzaVar.zztr() > zzvvVar2.zztr()) {
                return new zzza(zzzaVar.zzcoz, new zzza(zzzaVar.zzcpa, zzvvVar2));
            }
        }
        if (size >= zzdz(Math.max(zzvvVar.zztr(), zzvvVar2.zztr()) + 1)) {
            return new zzza(zzvvVar, zzvvVar2);
        }
        return new zzzc(null).zzc(zzvvVar, zzvvVar2);
    }

    private static zzvv zzb(zzvv zzvvVar, zzvv zzvvVar2) {
        int size = zzvvVar.size();
        int size2 = zzvvVar2.size();
        byte[] bArr = new byte[size + size2];
        zzvvVar.zza(bArr, 0, 0, size);
        zzvvVar2.zza(bArr, 0, size, size2);
        return new zzwf(bArr);
    }

    static int zzdz(int i) {
        int[] iArr = zzcox;
        if (i >= iArr.length) {
            return Integer.MAX_VALUE;
        }
        return iArr[i];
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    public final byte zzcw(int i) {
        zzg(i, this.zzcoy);
        return zzcx(i);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    final byte zzcx(int i) {
        int i2 = this.zzcpb;
        if (i < i2) {
            return this.zzcoz.zzcx(i);
        }
        return this.zzcpa.zzcx(i - i2);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    public final int size() {
        return this.zzcoy;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    /* JADX INFO: renamed from: zzto */
    public final zzwa iterator() {
        return new zzzd(this);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    protected final int zztr() {
        return this.zzcpc;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    protected final boolean zzts() {
        return this.zzcoy >= zzdz(this.zzcpc);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    public final zzvv zzf(int i, int i2) {
        int iZzd = zzd(i, i2, this.zzcoy);
        if (iZzd == 0) {
            return zzvv.zzchp;
        }
        if (iZzd == this.zzcoy) {
            return this;
        }
        int i3 = this.zzcpb;
        if (i2 <= i3) {
            return this.zzcoz.zzf(i, i2);
        }
        if (i >= i3) {
            return this.zzcpa.zzf(i - i3, i2 - i3);
        }
        zzvv zzvvVar = this.zzcoz;
        return new zzza(zzvvVar.zzf(i, zzvvVar.size()), this.zzcpa.zzf(0, i2 - this.zzcpb));
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    protected final void zzb(byte[] bArr, int i, int i2, int i3) {
        int i4 = i + i3;
        int i5 = this.zzcpb;
        if (i4 <= i5) {
            this.zzcoz.zzb(bArr, i, i2, i3);
        } else {
            if (i >= i5) {
                this.zzcpa.zzb(bArr, i - i5, i2, i3);
                return;
            }
            int i6 = i5 - i;
            this.zzcoz.zzb(bArr, i, i2, i6);
            this.zzcpa.zzb(bArr, 0, i2 + i6, i3 - i6);
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    final void zza(zzvs zzvsVar) throws IOException {
        this.zzcoz.zza(zzvsVar);
        this.zzcpa.zza(zzvsVar);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    protected final String zzb(Charset charset) {
        byte[] bArr;
        int size = size();
        if (size == 0) {
            bArr = zzxd.zzcmh;
        } else {
            byte[] bArr2 = new byte[size];
            zzb(bArr2, 0, 0, size);
            bArr = bArr2;
        }
        return new String(bArr, charset);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    public final boolean zztq() {
        int iZzb = this.zzcoz.zzb(0, 0, this.zzcpb);
        zzvv zzvvVar = this.zzcpa;
        return zzvvVar.zzb(iZzb, 0, zzvvVar.size()) == 0;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    protected final int zzb(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i5 = this.zzcpb;
        if (i4 <= i5) {
            return this.zzcoz.zzb(i, i2, i3);
        }
        if (i2 >= i5) {
            return this.zzcpa.zzb(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return this.zzcpa.zzb(this.zzcoz.zzb(i, i2, i6), 0, i3 - i6);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    public final boolean equals(Object obj) {
        boolean zZza;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzvv)) {
            return false;
        }
        zzvv zzvvVar = (zzvv) obj;
        if (this.zzcoy != zzvvVar.size()) {
            return false;
        }
        if (this.zzcoy == 0) {
            return true;
        }
        int iZztt = zztt();
        int iZztt2 = zzvvVar.zztt();
        if (iZztt != 0 && iZztt2 != 0 && iZztt != iZztt2) {
            return false;
        }
        zzzd zzzdVar = null;
        zzzf zzzfVar = new zzzf(this, zzzdVar);
        zzwc next = zzzfVar.next();
        zzzf zzzfVar2 = new zzzf(zzvvVar, zzzdVar);
        zzwc next2 = zzzfVar2.next();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = next.size() - i;
            int size2 = next2.size() - i2;
            int iMin = Math.min(size, size2);
            if (i == 0) {
                zZza = next.zza(next2, i2, iMin);
            } else {
                zZza = next2.zza(next, i, iMin);
            }
            if (!zZza) {
                return false;
            }
            i3 += iMin;
            int i4 = this.zzcoy;
            if (i3 >= i4) {
                if (i3 == i4) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                next = zzzfVar.next();
                i = 0;
            } else {
                i += iMin;
            }
            if (iMin == size2) {
                next = next;
                next2 = zzzfVar2.next();
                i2 = 0;
            } else {
                next = next;
                i2 += iMin;
            }
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    protected final int zzc(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i5 = this.zzcpb;
        if (i4 <= i5) {
            return this.zzcoz.zzc(i, i2, i3);
        }
        if (i2 >= i5) {
            return this.zzcpa.zzc(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return this.zzcpa.zzc(this.zzcoz.zzc(i, i2, i6), 0, i3 - i6);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv, java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return iterator();
    }

    /* synthetic */ zzza(zzvv zzvvVar, zzvv zzvvVar2, zzzd zzzdVar) {
        this(zzvvVar, zzvvVar2);
    }
}
