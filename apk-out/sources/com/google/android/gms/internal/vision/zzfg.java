package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzfg extends zzfe {
    private final byte[] buffer;
    private int limit;
    private int pos;
    private int tag;
    private final boolean zzsa;
    private final int zzsb;
    private int zzsc;

    public zzfg(ByteBuffer byteBuffer, boolean z) {
        super(null);
        this.zzsa = true;
        this.buffer = byteBuffer.array();
        int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
        this.pos = iArrayOffset;
        this.zzsb = iArrayOffset;
        this.limit = byteBuffer.arrayOffset() + byteBuffer.limit();
    }

    private final boolean zzdt() {
        return this.pos == this.limit;
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final int zzdu() throws IOException {
        if (zzdt()) {
            return Integer.MAX_VALUE;
        }
        int iZzek = zzek();
        this.tag = iZzek;
        if (iZzek == this.zzsc) {
            return Integer.MAX_VALUE;
        }
        return iZzek >>> 3;
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final int getTag() {
        return this.tag;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c A[LOOP:2: B:43:0x0074->B:46:0x007c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x007f A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.vision.zzis
    public final boolean zzdv() throws IOException {
        int i;
        int i2;
        if (zzdt() || (i = this.tag) == (i2 = this.zzsc)) {
            return false;
        }
        int i3 = i & 7;
        if (i3 != 0) {
            if (i3 == 1) {
                zzai(8);
                return true;
            }
            if (i3 == 2) {
                zzai(zzek());
                return true;
            }
            if (i3 != 3) {
                if (i3 == 5) {
                    zzai(4);
                    return true;
                }
                throw zzhc.zzgr();
            }
            this.zzsc = ((i >>> 3) << 3) | 4;
            while (zzdu() != Integer.MAX_VALUE && zzdv()) {
            }
            if (this.tag != this.zzsc) {
                throw zzhc.zzgs();
            }
            this.zzsc = i2;
            return true;
        }
        int i4 = this.limit;
        int i5 = this.pos;
        if (i4 - i5 >= 10) {
            byte[] bArr = this.buffer;
            int i6 = 0;
            while (i6 < 10) {
                int i7 = i5 + 1;
                if (bArr[i5] >= 0) {
                    this.pos = i7;
                } else {
                    i6++;
                    i5 = i7;
                }
            }
            for (int i8 = 0; i8 < 10; i8++) {
                if (readByte() < 0) {
                }
            }
            throw zzhc.zzgo();
        }
        while (i8 < 10) {
            if (readByte() < 0) {
            }
        }
        throw zzhc.zzgo();
        return true;
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final double readDouble() throws IOException {
        zzak(1);
        return Double.longBitsToDouble(zzeo());
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final float readFloat() throws IOException {
        zzak(5);
        return Float.intBitsToFloat(zzen());
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final long zzdw() throws IOException {
        zzak(0);
        return zzel();
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final long zzdx() throws IOException {
        zzak(0);
        return zzel();
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final int zzdy() throws IOException {
        zzak(0);
        return zzek();
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final long zzdz() throws IOException {
        zzak(1);
        return zzeo();
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final int zzea() throws IOException {
        zzak(5);
        return zzen();
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final boolean zzeb() throws IOException {
        zzak(0);
        return zzek() != 0;
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final String readString() throws IOException {
        return zzj(false);
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final String zzec() throws IOException {
        return zzj(true);
    }

    private final String zzj(boolean z) throws IOException {
        zzak(2);
        int iZzek = zzek();
        if (iZzek == 0) {
            return "";
        }
        zzaj(iZzek);
        if (z) {
            byte[] bArr = this.buffer;
            int i = this.pos;
            if (!zzjs.zzf(bArr, i, i + iZzek)) {
                throw zzhc.zzgt();
            }
        }
        String str = new String(this.buffer, this.pos, iZzek, zzgt.UTF_8);
        this.pos += iZzek;
        return str;
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final <T> T zza(Class<T> cls, zzgd zzgdVar) throws IOException {
        zzak(2);
        return (T) zzb(zzin.zzho().zzf(cls), zzgdVar);
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final <T> T zza(zzir<T> zzirVar, zzgd zzgdVar) throws IOException {
        zzak(2);
        return (T) zzb(zzirVar, zzgdVar);
    }

    private final <T> T zzb(zzir<T> zzirVar, zzgd zzgdVar) throws IOException {
        int iZzek = zzek();
        zzaj(iZzek);
        int i = this.limit;
        int i2 = this.pos + iZzek;
        this.limit = i2;
        try {
            T tNewInstance = zzirVar.newInstance();
            zzirVar.zza(tNewInstance, this, zzgdVar);
            zzirVar.zzh(tNewInstance);
            if (this.pos != i2) {
                throw zzhc.zzgs();
            }
            this.limit = i;
            return tNewInstance;
        } catch (Throwable th) {
            this.limit = i;
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final <T> T zzb(Class<T> cls, zzgd zzgdVar) throws IOException {
        zzak(3);
        return (T) zzd(zzin.zzho().zzf(cls), zzgdVar);
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final <T> T zzc(zzir<T> zzirVar, zzgd zzgdVar) throws IOException {
        zzak(3);
        return (T) zzd(zzirVar, zzgdVar);
    }

    private final <T> T zzd(zzir<T> zzirVar, zzgd zzgdVar) throws IOException {
        int i = this.zzsc;
        this.zzsc = ((this.tag >>> 3) << 3) | 4;
        try {
            T tNewInstance = zzirVar.newInstance();
            zzirVar.zza(tNewInstance, this, zzgdVar);
            zzirVar.zzh(tNewInstance);
            if (this.tag != this.zzsc) {
                throw zzhc.zzgs();
            }
            this.zzsc = i;
            return tNewInstance;
        } catch (Throwable th) {
            this.zzsc = i;
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final zzfh zzed() throws IOException {
        zzfh zzfhVarZza;
        zzak(2);
        int iZzek = zzek();
        if (iZzek == 0) {
            return zzfh.zzsd;
        }
        zzaj(iZzek);
        boolean z = this.zzsa;
        byte[] bArr = this.buffer;
        if (z) {
            zzfhVarZza = zzfh.zzb(bArr, this.pos, iZzek);
        } else {
            zzfhVarZza = zzfh.zza(bArr, this.pos, iZzek);
        }
        this.pos += iZzek;
        return zzfhVarZza;
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final int zzee() throws IOException {
        zzak(0);
        return zzek();
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final int zzef() throws IOException {
        zzak(0);
        return zzek();
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final int zzeg() throws IOException {
        zzak(5);
        return zzen();
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final long zzeh() throws IOException {
        zzak(1);
        return zzeo();
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final int zzei() throws IOException {
        zzak(0);
        return zzft.zzav(zzek());
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final long zzej() throws IOException {
        zzak(0);
        return zzft.zzr(zzel());
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final void zza(List<Double> list) throws IOException {
        int i;
        int i2;
        if (list instanceof zzgb) {
            zzgb zzgbVar = (zzgb) list;
            int i3 = this.tag & 7;
            if (i3 == 1) {
                do {
                    zzgbVar.zzc(readDouble());
                    if (zzdt()) {
                        return;
                    } else {
                        i2 = this.pos;
                    }
                } while (zzek() == this.tag);
                this.pos = i2;
                return;
            }
            if (i3 == 2) {
                int iZzek = zzek();
                zzal(iZzek);
                int i4 = this.pos + iZzek;
                while (this.pos < i4) {
                    zzgbVar.zzc(Double.longBitsToDouble(zzeq()));
                }
                return;
            }
            throw zzhc.zzgr();
        }
        int i5 = this.tag & 7;
        if (i5 == 1) {
            do {
                list.add(Double.valueOf(readDouble()));
                if (zzdt()) {
                    return;
                } else {
                    i = this.pos;
                }
            } while (zzek() == this.tag);
            this.pos = i;
            return;
        }
        if (i5 == 2) {
            int iZzek2 = zzek();
            zzal(iZzek2);
            int i6 = this.pos + iZzek2;
            while (this.pos < i6) {
                list.add(Double.valueOf(Double.longBitsToDouble(zzeq())));
            }
            return;
        }
        throw zzhc.zzgr();
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final void zzb(List<Float> list) throws IOException {
        int i;
        int i2;
        if (list instanceof zzgo) {
            zzgo zzgoVar = (zzgo) list;
            int i3 = this.tag & 7;
            if (i3 == 2) {
                int iZzek = zzek();
                zzam(iZzek);
                int i4 = this.pos + iZzek;
                while (this.pos < i4) {
                    zzgoVar.zzu(Float.intBitsToFloat(zzep()));
                }
                return;
            }
            if (i3 == 5) {
                do {
                    zzgoVar.zzu(readFloat());
                    if (zzdt()) {
                        return;
                    } else {
                        i2 = this.pos;
                    }
                } while (zzek() == this.tag);
                this.pos = i2;
                return;
            }
            throw zzhc.zzgr();
        }
        int i5 = this.tag & 7;
        if (i5 == 2) {
            int iZzek2 = zzek();
            zzam(iZzek2);
            int i6 = this.pos + iZzek2;
            while (this.pos < i6) {
                list.add(Float.valueOf(Float.intBitsToFloat(zzep())));
            }
            return;
        }
        if (i5 == 5) {
            do {
                list.add(Float.valueOf(readFloat()));
                if (zzdt()) {
                    return;
                } else {
                    i = this.pos;
                }
            } while (zzek() == this.tag);
            this.pos = i;
            return;
        }
        throw zzhc.zzgr();
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final void zzc(List<Long> list) throws IOException {
        int i;
        int i2;
        if (list instanceof zzhq) {
            zzhq zzhqVar = (zzhq) list;
            int i3 = this.tag & 7;
            if (i3 == 0) {
                do {
                    zzhqVar.zzac(zzdw());
                    if (zzdt()) {
                        return;
                    } else {
                        i2 = this.pos;
                    }
                } while (zzek() == this.tag);
                this.pos = i2;
                return;
            }
            if (i3 == 2) {
                int iZzek = this.pos + zzek();
                while (this.pos < iZzek) {
                    zzhqVar.zzac(zzel());
                }
                zzan(iZzek);
                return;
            }
            throw zzhc.zzgr();
        }
        int i4 = this.tag & 7;
        if (i4 == 0) {
            do {
                list.add(Long.valueOf(zzdw()));
                if (zzdt()) {
                    return;
                } else {
                    i = this.pos;
                }
            } while (zzek() == this.tag);
            this.pos = i;
            return;
        }
        if (i4 == 2) {
            int iZzek2 = this.pos + zzek();
            while (this.pos < iZzek2) {
                list.add(Long.valueOf(zzel()));
            }
            zzan(iZzek2);
            return;
        }
        throw zzhc.zzgr();
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final void zzd(List<Long> list) throws IOException {
        int i;
        int i2;
        if (list instanceof zzhq) {
            zzhq zzhqVar = (zzhq) list;
            int i3 = this.tag & 7;
            if (i3 == 0) {
                do {
                    zzhqVar.zzac(zzdx());
                    if (zzdt()) {
                        return;
                    } else {
                        i2 = this.pos;
                    }
                } while (zzek() == this.tag);
                this.pos = i2;
                return;
            }
            if (i3 == 2) {
                int iZzek = this.pos + zzek();
                while (this.pos < iZzek) {
                    zzhqVar.zzac(zzel());
                }
                zzan(iZzek);
                return;
            }
            throw zzhc.zzgr();
        }
        int i4 = this.tag & 7;
        if (i4 == 0) {
            do {
                list.add(Long.valueOf(zzdx()));
                if (zzdt()) {
                    return;
                } else {
                    i = this.pos;
                }
            } while (zzek() == this.tag);
            this.pos = i;
            return;
        }
        if (i4 == 2) {
            int iZzek2 = this.pos + zzek();
            while (this.pos < iZzek2) {
                list.add(Long.valueOf(zzel()));
            }
            zzan(iZzek2);
            return;
        }
        throw zzhc.zzgr();
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final void zze(List<Integer> list) throws IOException {
        int i;
        int i2;
        if (list instanceof zzgu) {
            zzgu zzguVar = (zzgu) list;
            int i3 = this.tag & 7;
            if (i3 == 0) {
                do {
                    zzguVar.zzbm(zzdy());
                    if (zzdt()) {
                        return;
                    } else {
                        i2 = this.pos;
                    }
                } while (zzek() == this.tag);
                this.pos = i2;
                return;
            }
            if (i3 == 2) {
                int iZzek = this.pos + zzek();
                while (this.pos < iZzek) {
                    zzguVar.zzbm(zzek());
                }
                zzan(iZzek);
                return;
            }
            throw zzhc.zzgr();
        }
        int i4 = this.tag & 7;
        if (i4 == 0) {
            do {
                list.add(Integer.valueOf(zzdy()));
                if (zzdt()) {
                    return;
                } else {
                    i = this.pos;
                }
            } while (zzek() == this.tag);
            this.pos = i;
            return;
        }
        if (i4 == 2) {
            int iZzek2 = this.pos + zzek();
            while (this.pos < iZzek2) {
                list.add(Integer.valueOf(zzek()));
            }
            zzan(iZzek2);
            return;
        }
        throw zzhc.zzgr();
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final void zzf(List<Long> list) throws IOException {
        int i;
        int i2;
        if (list instanceof zzhq) {
            zzhq zzhqVar = (zzhq) list;
            int i3 = this.tag & 7;
            if (i3 == 1) {
                do {
                    zzhqVar.zzac(zzdz());
                    if (zzdt()) {
                        return;
                    } else {
                        i2 = this.pos;
                    }
                } while (zzek() == this.tag);
                this.pos = i2;
                return;
            }
            if (i3 == 2) {
                int iZzek = zzek();
                zzal(iZzek);
                int i4 = this.pos + iZzek;
                while (this.pos < i4) {
                    zzhqVar.zzac(zzeq());
                }
                return;
            }
            throw zzhc.zzgr();
        }
        int i5 = this.tag & 7;
        if (i5 == 1) {
            do {
                list.add(Long.valueOf(zzdz()));
                if (zzdt()) {
                    return;
                } else {
                    i = this.pos;
                }
            } while (zzek() == this.tag);
            this.pos = i;
            return;
        }
        if (i5 == 2) {
            int iZzek2 = zzek();
            zzal(iZzek2);
            int i6 = this.pos + iZzek2;
            while (this.pos < i6) {
                list.add(Long.valueOf(zzeq()));
            }
            return;
        }
        throw zzhc.zzgr();
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final void zzg(List<Integer> list) throws IOException {
        int i;
        int i2;
        if (list instanceof zzgu) {
            zzgu zzguVar = (zzgu) list;
            int i3 = this.tag & 7;
            if (i3 == 2) {
                int iZzek = zzek();
                zzam(iZzek);
                int i4 = this.pos + iZzek;
                while (this.pos < i4) {
                    zzguVar.zzbm(zzep());
                }
                return;
            }
            if (i3 == 5) {
                do {
                    zzguVar.zzbm(zzea());
                    if (zzdt()) {
                        return;
                    } else {
                        i2 = this.pos;
                    }
                } while (zzek() == this.tag);
                this.pos = i2;
                return;
            }
            throw zzhc.zzgr();
        }
        int i5 = this.tag & 7;
        if (i5 == 2) {
            int iZzek2 = zzek();
            zzam(iZzek2);
            int i6 = this.pos + iZzek2;
            while (this.pos < i6) {
                list.add(Integer.valueOf(zzep()));
            }
            return;
        }
        if (i5 == 5) {
            do {
                list.add(Integer.valueOf(zzea()));
                if (zzdt()) {
                    return;
                } else {
                    i = this.pos;
                }
            } while (zzek() == this.tag);
            this.pos = i;
            return;
        }
        throw zzhc.zzgr();
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final void zzh(List<Boolean> list) throws IOException {
        int i;
        int i2;
        if (list instanceof zzff) {
            zzff zzffVar = (zzff) list;
            int i3 = this.tag & 7;
            if (i3 != 0) {
                if (i3 == 2) {
                    int iZzek = this.pos + zzek();
                    while (this.pos < iZzek) {
                        zzffVar.addBoolean(zzek() != 0);
                    }
                    zzan(iZzek);
                    return;
                }
                throw zzhc.zzgr();
            }
            do {
                zzffVar.addBoolean(zzeb());
                if (zzdt()) {
                    return;
                } else {
                    i2 = this.pos;
                }
            } while (zzek() == this.tag);
            this.pos = i2;
            return;
        }
        int i4 = this.tag & 7;
        if (i4 != 0) {
            if (i4 == 2) {
                int iZzek2 = this.pos + zzek();
                while (this.pos < iZzek2) {
                    list.add(Boolean.valueOf(zzek() != 0));
                }
                zzan(iZzek2);
                return;
            }
            throw zzhc.zzgr();
        }
        do {
            list.add(Boolean.valueOf(zzeb()));
            if (zzdt()) {
                return;
            } else {
                i = this.pos;
            }
        } while (zzek() == this.tag);
        this.pos = i;
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final void readStringList(List<String> list) throws IOException {
        zza(list, false);
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final void zzi(List<String> list) throws IOException {
        zza(list, true);
    }

    private final void zza(List<String> list, boolean z) throws IOException {
        int i;
        int i2;
        if ((this.tag & 7) != 2) {
            throw zzhc.zzgr();
        }
        if ((list instanceof zzhj) && !z) {
            zzhj zzhjVar = (zzhj) list;
            do {
                zzhjVar.zzc(zzed());
                if (zzdt()) {
                    return;
                } else {
                    i2 = this.pos;
                }
            } while (zzek() == this.tag);
            this.pos = i2;
            return;
        }
        do {
            list.add(zzj(z));
            if (zzdt()) {
                return;
            } else {
                i = this.pos;
            }
        } while (zzek() == this.tag);
        this.pos = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.vision.zzis
    public final <T> void zza(List<T> list, zzir<T> zzirVar, zzgd zzgdVar) throws IOException {
        int i;
        int i2 = this.tag;
        if ((i2 & 7) != 2) {
            throw zzhc.zzgr();
        }
        do {
            list.add(zzb(zzirVar, zzgdVar));
            if (zzdt()) {
                return;
            } else {
                i = this.pos;
            }
        } while (zzek() == i2);
        this.pos = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.vision.zzis
    public final <T> void zzb(List<T> list, zzir<T> zzirVar, zzgd zzgdVar) throws IOException {
        int i;
        int i2 = this.tag;
        if ((i2 & 7) != 3) {
            throw zzhc.zzgr();
        }
        do {
            list.add(zzd(zzirVar, zzgdVar));
            if (zzdt()) {
                return;
            } else {
                i = this.pos;
            }
        } while (zzek() == i2);
        this.pos = i;
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final void zzj(List<zzfh> list) throws IOException {
        int i;
        if ((this.tag & 7) != 2) {
            throw zzhc.zzgr();
        }
        do {
            list.add(zzed());
            if (zzdt()) {
                return;
            } else {
                i = this.pos;
            }
        } while (zzek() == this.tag);
        this.pos = i;
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final void zzk(List<Integer> list) throws IOException {
        int i;
        int i2;
        if (list instanceof zzgu) {
            zzgu zzguVar = (zzgu) list;
            int i3 = this.tag & 7;
            if (i3 != 0) {
                if (i3 == 2) {
                    int iZzek = this.pos + zzek();
                    while (this.pos < iZzek) {
                        zzguVar.zzbm(zzek());
                    }
                    return;
                }
                throw zzhc.zzgr();
            }
            do {
                zzguVar.zzbm(zzee());
                if (zzdt()) {
                    return;
                } else {
                    i2 = this.pos;
                }
            } while (zzek() == this.tag);
            this.pos = i2;
            return;
        }
        int i4 = this.tag & 7;
        if (i4 != 0) {
            if (i4 == 2) {
                int iZzek2 = this.pos + zzek();
                while (this.pos < iZzek2) {
                    list.add(Integer.valueOf(zzek()));
                }
                return;
            }
            throw zzhc.zzgr();
        }
        do {
            list.add(Integer.valueOf(zzee()));
            if (zzdt()) {
                return;
            } else {
                i = this.pos;
            }
        } while (zzek() == this.tag);
        this.pos = i;
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final void zzl(List<Integer> list) throws IOException {
        int i;
        int i2;
        if (list instanceof zzgu) {
            zzgu zzguVar = (zzgu) list;
            int i3 = this.tag & 7;
            if (i3 != 0) {
                if (i3 == 2) {
                    int iZzek = this.pos + zzek();
                    while (this.pos < iZzek) {
                        zzguVar.zzbm(zzek());
                    }
                    return;
                }
                throw zzhc.zzgr();
            }
            do {
                zzguVar.zzbm(zzef());
                if (zzdt()) {
                    return;
                } else {
                    i2 = this.pos;
                }
            } while (zzek() == this.tag);
            this.pos = i2;
            return;
        }
        int i4 = this.tag & 7;
        if (i4 != 0) {
            if (i4 == 2) {
                int iZzek2 = this.pos + zzek();
                while (this.pos < iZzek2) {
                    list.add(Integer.valueOf(zzek()));
                }
                return;
            }
            throw zzhc.zzgr();
        }
        do {
            list.add(Integer.valueOf(zzef()));
            if (zzdt()) {
                return;
            } else {
                i = this.pos;
            }
        } while (zzek() == this.tag);
        this.pos = i;
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final void zzm(List<Integer> list) throws IOException {
        int i;
        int i2;
        if (list instanceof zzgu) {
            zzgu zzguVar = (zzgu) list;
            int i3 = this.tag & 7;
            if (i3 == 2) {
                int iZzek = zzek();
                zzam(iZzek);
                int i4 = this.pos + iZzek;
                while (this.pos < i4) {
                    zzguVar.zzbm(zzep());
                }
                return;
            }
            if (i3 == 5) {
                do {
                    zzguVar.zzbm(zzeg());
                    if (zzdt()) {
                        return;
                    } else {
                        i2 = this.pos;
                    }
                } while (zzek() == this.tag);
                this.pos = i2;
                return;
            }
            throw zzhc.zzgr();
        }
        int i5 = this.tag & 7;
        if (i5 == 2) {
            int iZzek2 = zzek();
            zzam(iZzek2);
            int i6 = this.pos + iZzek2;
            while (this.pos < i6) {
                list.add(Integer.valueOf(zzep()));
            }
            return;
        }
        if (i5 == 5) {
            do {
                list.add(Integer.valueOf(zzeg()));
                if (zzdt()) {
                    return;
                } else {
                    i = this.pos;
                }
            } while (zzek() == this.tag);
            this.pos = i;
            return;
        }
        throw zzhc.zzgr();
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final void zzn(List<Long> list) throws IOException {
        int i;
        int i2;
        if (list instanceof zzhq) {
            zzhq zzhqVar = (zzhq) list;
            int i3 = this.tag & 7;
            if (i3 == 1) {
                do {
                    zzhqVar.zzac(zzeh());
                    if (zzdt()) {
                        return;
                    } else {
                        i2 = this.pos;
                    }
                } while (zzek() == this.tag);
                this.pos = i2;
                return;
            }
            if (i3 == 2) {
                int iZzek = zzek();
                zzal(iZzek);
                int i4 = this.pos + iZzek;
                while (this.pos < i4) {
                    zzhqVar.zzac(zzeq());
                }
                return;
            }
            throw zzhc.zzgr();
        }
        int i5 = this.tag & 7;
        if (i5 == 1) {
            do {
                list.add(Long.valueOf(zzeh()));
                if (zzdt()) {
                    return;
                } else {
                    i = this.pos;
                }
            } while (zzek() == this.tag);
            this.pos = i;
            return;
        }
        if (i5 == 2) {
            int iZzek2 = zzek();
            zzal(iZzek2);
            int i6 = this.pos + iZzek2;
            while (this.pos < i6) {
                list.add(Long.valueOf(zzeq()));
            }
            return;
        }
        throw zzhc.zzgr();
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final void zzo(List<Integer> list) throws IOException {
        int i;
        int i2;
        if (list instanceof zzgu) {
            zzgu zzguVar = (zzgu) list;
            int i3 = this.tag & 7;
            if (i3 != 0) {
                if (i3 == 2) {
                    int iZzek = this.pos + zzek();
                    while (this.pos < iZzek) {
                        zzguVar.zzbm(zzft.zzav(zzek()));
                    }
                    return;
                }
                throw zzhc.zzgr();
            }
            do {
                zzguVar.zzbm(zzei());
                if (zzdt()) {
                    return;
                } else {
                    i2 = this.pos;
                }
            } while (zzek() == this.tag);
            this.pos = i2;
            return;
        }
        int i4 = this.tag & 7;
        if (i4 != 0) {
            if (i4 == 2) {
                int iZzek2 = this.pos + zzek();
                while (this.pos < iZzek2) {
                    list.add(Integer.valueOf(zzft.zzav(zzek())));
                }
                return;
            }
            throw zzhc.zzgr();
        }
        do {
            list.add(Integer.valueOf(zzei()));
            if (zzdt()) {
                return;
            } else {
                i = this.pos;
            }
        } while (zzek() == this.tag);
        this.pos = i;
    }

    @Override // com.google.android.gms.internal.vision.zzis
    public final void zzp(List<Long> list) throws IOException {
        int i;
        int i2;
        if (list instanceof zzhq) {
            zzhq zzhqVar = (zzhq) list;
            int i3 = this.tag & 7;
            if (i3 != 0) {
                if (i3 == 2) {
                    int iZzek = this.pos + zzek();
                    while (this.pos < iZzek) {
                        zzhqVar.zzac(zzft.zzr(zzel()));
                    }
                    return;
                }
                throw zzhc.zzgr();
            }
            do {
                zzhqVar.zzac(zzej());
                if (zzdt()) {
                    return;
                } else {
                    i2 = this.pos;
                }
            } while (zzek() == this.tag);
            this.pos = i2;
            return;
        }
        int i4 = this.tag & 7;
        if (i4 != 0) {
            if (i4 == 2) {
                int iZzek2 = this.pos + zzek();
                while (this.pos < iZzek2) {
                    list.add(Long.valueOf(zzft.zzr(zzel())));
                }
                return;
            }
            throw zzhc.zzgr();
        }
        do {
            list.add(Long.valueOf(zzej()));
            if (zzdt()) {
                return;
            } else {
                i = this.pos;
            }
        } while (zzek() == this.tag);
        this.pos = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.vision.zzis
    public final <K, V> void zza(Map<K, V> map, zzht<K, V> zzhtVar, zzgd zzgdVar) throws IOException {
        zzak(2);
        int iZzek = zzek();
        zzaj(iZzek);
        int i = this.limit;
        this.limit = this.pos + iZzek;
        try {
            Object objZza = zzhtVar.zzyt;
            Object objZza2 = zzhtVar.zzgd;
            while (true) {
                int iZzdu = zzdu();
                if (iZzdu == Integer.MAX_VALUE) {
                    map.put(objZza, objZza2);
                    this.limit = i;
                    return;
                } else if (iZzdu == 1) {
                    objZza = zza(zzhtVar.zzys, (Class<?>) null, (zzgd) null);
                } else if (iZzdu == 2) {
                    objZza2 = zza(zzhtVar.zzyu, zzhtVar.zzgd.getClass(), zzgdVar);
                } else {
                    try {
                        if (!zzdv()) {
                            throw new zzhc("Unable to parse map entry.");
                        }
                    } catch (zzhb unused) {
                        if (!zzdv()) {
                            throw new zzhc("Unable to parse map entry.");
                        }
                    }
                }
            }
        } catch (Throwable th) {
            this.limit = i;
            throw th;
        }
    }

    private final Object zza(zzka zzkaVar, Class<?> cls, zzgd zzgdVar) throws IOException {
        switch (zzfd.zzrx[zzkaVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(zzeb());
            case 2:
                return zzed();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(zzef());
            case 5:
                return Integer.valueOf(zzea());
            case 6:
                return Long.valueOf(zzdz());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(zzdy());
            case 9:
                return Long.valueOf(zzdx());
            case 10:
                return zza(cls, zzgdVar);
            case 11:
                return Integer.valueOf(zzeg());
            case 12:
                return Long.valueOf(zzeh());
            case 13:
                return Integer.valueOf(zzei());
            case 14:
                return Long.valueOf(zzej());
            case 15:
                return zzj(true);
            case 16:
                return Integer.valueOf(zzee());
            case 17:
                return Long.valueOf(zzdw());
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private final int zzek() throws IOException {
        int i;
        int i2 = this.pos;
        int i3 = this.limit;
        if (i3 == i2) {
            throw zzhc.zzgm();
        }
        byte[] bArr = this.buffer;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            this.pos = i4;
            return b;
        }
        if (i3 - i4 < 9) {
            return (int) zzem();
        }
        int i5 = i2 + 2;
        int i6 = (bArr[i4] << 7) ^ b;
        if (i6 < 0) {
            i = i6 ^ (-128);
        } else {
            int i7 = i2 + 3;
            int i8 = (bArr[i5] << 14) ^ i6;
            if (i8 >= 0) {
                i = i8 ^ 16256;
            } else {
                int i9 = i2 + 4;
                int i10 = i8 ^ (bArr[i7] << 21);
                if (i10 < 0) {
                    i = (-2080896) ^ i10;
                } else {
                    i7 = i2 + 5;
                    byte b2 = bArr[i9];
                    int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                    if (b2 < 0) {
                        i9 = i2 + 6;
                        if (bArr[i7] < 0) {
                            i7 = i2 + 7;
                            if (bArr[i9] < 0) {
                                i9 = i2 + 8;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 9;
                                    if (bArr[i9] < 0) {
                                        int i12 = i2 + 10;
                                        if (bArr[i7] < 0) {
                                            throw zzhc.zzgo();
                                        }
                                        i5 = i12;
                                        i = i11;
                                    }
                                }
                            }
                        }
                        i = i11;
                    }
                    i = i11;
                }
                i5 = i9;
            }
            i5 = i7;
        }
        this.pos = i5;
        return i;
    }

    private final long zzel() throws IOException {
        long j;
        long j2;
        long j3;
        int i = this.pos;
        int i2 = this.limit;
        if (i2 == i) {
            throw zzhc.zzgm();
        }
        byte[] bArr = this.buffer;
        int i3 = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            this.pos = i3;
            return b;
        }
        if (i2 - i3 < 9) {
            return zzem();
        }
        int i4 = i + 2;
        int i5 = (bArr[i3] << 7) ^ b;
        if (i5 < 0) {
            j = i5 ^ (-128);
        } else {
            int i6 = i + 3;
            int i7 = (bArr[i4] << 14) ^ i5;
            if (i7 >= 0) {
                j = i7 ^ 16256;
                i4 = i6;
            } else {
                int i8 = i + 4;
                int i9 = i7 ^ (bArr[i6] << 21);
                if (i9 < 0) {
                    long j4 = (-2080896) ^ i9;
                    i4 = i8;
                    j = j4;
                } else {
                    long j5 = i9;
                    i4 = i + 5;
                    long j6 = j5 ^ (((long) bArr[i8]) << 28);
                    if (j6 >= 0) {
                        j3 = 266354560;
                    } else {
                        int i10 = i + 6;
                        long j7 = j6 ^ (((long) bArr[i4]) << 35);
                        if (j7 < 0) {
                            j2 = -34093383808L;
                        } else {
                            i4 = i + 7;
                            j6 = j7 ^ (((long) bArr[i10]) << 42);
                            if (j6 >= 0) {
                                j3 = 4363953127296L;
                            } else {
                                i10 = i + 8;
                                j7 = j6 ^ (((long) bArr[i4]) << 49);
                                if (j7 < 0) {
                                    j2 = -558586000294016L;
                                } else {
                                    i4 = i + 9;
                                    long j8 = (j7 ^ (((long) bArr[i10]) << 56)) ^ 71499008037633920L;
                                    if (j8 < 0) {
                                        int i11 = i + 10;
                                        if (bArr[i4] < 0) {
                                            throw zzhc.zzgo();
                                        }
                                        i4 = i11;
                                    }
                                    j = j8;
                                }
                            }
                        }
                        j = j7 ^ j2;
                        i4 = i10;
                    }
                    j = j6 ^ j3;
                }
            }
        }
        this.pos = i4;
        return j;
    }

    private final long zzem() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte b = readByte();
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw zzhc.zzgo();
    }

    private final byte readByte() throws IOException {
        int i = this.pos;
        if (i == this.limit) {
            throw zzhc.zzgm();
        }
        byte[] bArr = this.buffer;
        this.pos = i + 1;
        return bArr[i];
    }

    private final int zzen() throws IOException {
        zzaj(4);
        return zzep();
    }

    private final long zzeo() throws IOException {
        zzaj(8);
        return zzeq();
    }

    private final int zzep() {
        int i = this.pos;
        byte[] bArr = this.buffer;
        this.pos = i + 4;
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    private final long zzeq() {
        int i = this.pos;
        byte[] bArr = this.buffer;
        this.pos = i + 8;
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    private final void zzai(int i) throws IOException {
        zzaj(i);
        this.pos += i;
    }

    private final void zzaj(int i) throws IOException {
        if (i < 0 || i > this.limit - this.pos) {
            throw zzhc.zzgm();
        }
    }

    private final void zzak(int i) throws IOException {
        if ((this.tag & 7) != i) {
            throw zzhc.zzgr();
        }
    }

    private final void zzal(int i) throws IOException {
        zzaj(i);
        if ((i & 7) != 0) {
            throw zzhc.zzgs();
        }
    }

    private final void zzam(int i) throws IOException {
        zzaj(i);
        if ((i & 3) != 0) {
            throw zzhc.zzgs();
        }
    }

    private final void zzan(int i) throws IOException {
        if (this.pos != i) {
            throw zzhc.zzgm();
        }
    }
}
