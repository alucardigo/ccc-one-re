package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
class zzwf extends zzwc {
    protected final byte[] bytes;

    zzwf(byte[] bArr) {
        bArr.getClass();
        this.bytes = bArr;
    }

    protected int zztu() {
        return 0;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    public byte zzcw(int i) {
        return this.bytes[i];
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    byte zzcx(int i) {
        return this.bytes[i];
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    public int size() {
        return this.bytes.length;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    public final zzvv zzf(int i, int i2) {
        int iZzd = zzd(i, i2, size());
        if (iZzd == 0) {
            return zzvv.zzchp;
        }
        return new zzvy(this.bytes, zztu() + i, iZzd);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    protected void zzb(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.bytes, i, bArr, i2, i3);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    final void zza(zzvs zzvsVar) throws IOException {
        zzvsVar.zzb(this.bytes, zztu(), size());
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    protected final String zzb(Charset charset) {
        return new String(this.bytes, zztu(), size(), charset);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    public final boolean zztq() {
        int iZztu = zztu();
        return zzaaf.zzf(this.bytes, iZztu, size() + iZztu);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    protected final int zzb(int i, int i2, int i3) {
        int iZztu = zztu() + i2;
        return zzaaf.zzb(i, this.bytes, iZztu, i3 + iZztu);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzvv) || size() != ((zzvv) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof zzwf) {
            zzwf zzwfVar = (zzwf) obj;
            int iZztt = zztt();
            int iZztt2 = zzwfVar.zztt();
            if (iZztt == 0 || iZztt2 == 0 || iZztt == iZztt2) {
                return zza(zzwfVar, 0, size());
            }
            return false;
        }
        return obj.equals(this);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzwc
    final boolean zza(zzvv zzvvVar, int i, int i2) {
        if (i2 > zzvvVar.size()) {
            int size = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(size);
            throw new IllegalArgumentException(sb.toString());
        }
        int i3 = i + i2;
        if (i3 > zzvvVar.size()) {
            int size2 = zzvvVar.size();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            sb2.append(", ");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (zzvvVar instanceof zzwf) {
            zzwf zzwfVar = (zzwf) zzvvVar;
            byte[] bArr = this.bytes;
            byte[] bArr2 = zzwfVar.bytes;
            int iZztu = zztu() + i2;
            int iZztu2 = zztu();
            int iZztu3 = zzwfVar.zztu() + i;
            while (iZztu2 < iZztu) {
                if (bArr[iZztu2] != bArr2[iZztu3]) {
                    return false;
                }
                iZztu2++;
                iZztu3++;
            }
            return true;
        }
        return zzvvVar.zzf(i, i3).equals(zzf(0, i2));
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvv
    protected final int zzc(int i, int i2, int i3) {
        return zzxd.zza(i, this.bytes, zztu() + i2, i3);
    }
}
