package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
class zzfr extends zzfs {
    protected final byte[] zzsk;

    zzfr(byte[] bArr) {
        bArr.getClass();
        this.zzsk = bArr;
    }

    protected int zzeu() {
        return 0;
    }

    @Override // com.google.android.gms.internal.vision.zzfh
    public byte zzao(int i) {
        return this.zzsk[i];
    }

    @Override // com.google.android.gms.internal.vision.zzfh
    byte zzap(int i) {
        return this.zzsk[i];
    }

    @Override // com.google.android.gms.internal.vision.zzfh
    public int size() {
        return this.zzsk.length;
    }

    @Override // com.google.android.gms.internal.vision.zzfh
    public final zzfh zzf(int i, int i2) {
        int iZzc = zzc(0, i2, size());
        if (iZzc == 0) {
            return zzfh.zzsd;
        }
        return new zzfo(this.zzsk, zzeu(), iZzc);
    }

    @Override // com.google.android.gms.internal.vision.zzfh
    protected void zza(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zzsk, 0, bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.vision.zzfh
    final void zza(zzfi zzfiVar) throws IOException {
        zzfiVar.zzc(this.zzsk, zzeu(), size());
    }

    @Override // com.google.android.gms.internal.vision.zzfh
    protected final String zza(Charset charset) {
        return new String(this.zzsk, zzeu(), size(), charset);
    }

    @Override // com.google.android.gms.internal.vision.zzfh
    public final boolean zzes() {
        int iZzeu = zzeu();
        return zzjs.zzf(this.zzsk, iZzeu, size() + iZzeu);
    }

    @Override // com.google.android.gms.internal.vision.zzfh
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfh) || size() != ((zzfh) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof zzfr) {
            zzfr zzfrVar = (zzfr) obj;
            int iZzet = zzet();
            int iZzet2 = zzfrVar.zzet();
            if (iZzet == 0 || iZzet2 == 0 || iZzet == iZzet2) {
                return zza(zzfrVar, 0, size());
            }
            return false;
        }
        return obj.equals(this);
    }

    @Override // com.google.android.gms.internal.vision.zzfs
    final boolean zza(zzfh zzfhVar, int i, int i2) {
        if (i2 > zzfhVar.size()) {
            int size = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(size);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i2 > zzfhVar.size()) {
            int size2 = zzfhVar.size();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i2);
            sb2.append(", ");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (zzfhVar instanceof zzfr) {
            zzfr zzfrVar = (zzfr) zzfhVar;
            byte[] bArr = this.zzsk;
            byte[] bArr2 = zzfrVar.zzsk;
            int iZzeu = zzeu() + i2;
            int iZzeu2 = zzeu();
            int iZzeu3 = zzfrVar.zzeu();
            while (iZzeu2 < iZzeu) {
                if (bArr[iZzeu2] != bArr2[iZzeu3]) {
                    return false;
                }
                iZzeu2++;
                iZzeu3++;
            }
            return true;
        }
        return zzfhVar.zzf(0, i2).equals(zzf(0, i2));
    }

    @Override // com.google.android.gms.internal.vision.zzfh
    protected final int zzb(int i, int i2, int i3) {
        return zzgt.zza(i, this.zzsk, zzeu(), i3);
    }
}
