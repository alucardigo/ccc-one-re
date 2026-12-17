package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class zzga extends zzfi {
    private static final Logger logger = Logger.getLogger(zzga.class.getName());
    private static final boolean zzsx = zzjp.zzij();
    zzgc zzsy;

    private static long zzaa(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int zzb(double d) {
        return 8;
    }

    public static int zzbd(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int zzbf(int i) {
        return 4;
    }

    public static int zzbg(int i) {
        return 4;
    }

    private static int zzbi(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public static zzga zze(byte[] bArr) {
        return new zzb(bArr, 0, bArr.length);
    }

    public static int zzl(boolean z) {
        return 1;
    }

    public static int zzt(float f) {
        return 4;
    }

    public static int zzw(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static int zzy(long j) {
        return 8;
    }

    public static int zzz(long j) {
        return 8;
    }

    public abstract void writeTag(int i, int i2) throws IOException;

    public abstract void zza(int i, long j) throws IOException;

    public abstract void zza(int i, zzfh zzfhVar) throws IOException;

    public abstract void zza(int i, zzic zzicVar) throws IOException;

    abstract void zza(int i, zzic zzicVar, zzir zzirVar) throws IOException;

    public abstract void zza(int i, String str) throws IOException;

    public abstract void zza(int i, boolean z) throws IOException;

    public abstract void zza(zzfh zzfhVar) throws IOException;

    public abstract void zzax(int i) throws IOException;

    public abstract void zzay(int i) throws IOException;

    public abstract void zzb(int i, zzfh zzfhVar) throws IOException;

    public abstract void zzb(zzic zzicVar) throws IOException;

    public abstract void zzba(int i) throws IOException;

    public abstract void zzc(byte b) throws IOException;

    public abstract void zzc(int i, long j) throws IOException;

    abstract void zze(byte[] bArr, int i, int i2) throws IOException;

    public abstract int zzfg();

    public abstract void zzg(int i, int i2) throws IOException;

    public abstract void zzh(int i, int i2) throws IOException;

    public abstract void zzj(int i, int i2) throws IOException;

    public abstract void zzs(long j) throws IOException;

    public abstract void zzu(long j) throws IOException;

    public abstract void zzx(String str) throws IOException;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static class zza extends IOException {
        zza() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        zza(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        zza(String str, Throwable th) {
            String strValueOf = String.valueOf(str);
            super(strValueOf.length() != 0 ? "CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(strValueOf) : new String("CodedOutputStream was writing to a flat byte array and ran out of space.: "), th);
        }
    }

    private zzga() {
    }

    public final void zzi(int i, int i2) throws IOException {
        zzh(i, zzbi(i2));
    }

    public final void zzb(int i, long j) throws IOException {
        zza(i, zzaa(j));
    }

    public final void zza(int i, float f) throws IOException {
        zzj(i, Float.floatToRawIntBits(f));
    }

    public final void zza(int i, double d) throws IOException {
        zzc(i, Double.doubleToRawLongBits(d));
    }

    public final void zzaz(int i) throws IOException {
        zzay(zzbi(i));
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    static class zzb extends zzga {
        private final byte[] buffer;
        private final int limit;
        private final int offset;
        private int position;

        zzb(byte[] bArr, int i, int i2) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            if (((bArr.length - i2) | i2) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i2)));
            }
            this.buffer = bArr;
            this.offset = 0;
            this.position = 0;
            this.limit = i2;
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void writeTag(int i, int i2) throws IOException {
            zzay((i << 3) | i2);
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zzg(int i, int i2) throws IOException {
            writeTag(i, 0);
            zzax(i2);
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zzh(int i, int i2) throws IOException {
            writeTag(i, 0);
            zzay(i2);
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zzj(int i, int i2) throws IOException {
            writeTag(i, 5);
            zzba(i2);
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zza(int i, long j) throws IOException {
            writeTag(i, 0);
            zzs(j);
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zzc(int i, long j) throws IOException {
            writeTag(i, 1);
            zzu(j);
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zza(int i, boolean z) throws IOException {
            writeTag(i, 0);
            zzc(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zza(int i, String str) throws IOException {
            writeTag(i, 2);
            zzx(str);
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zza(int i, zzfh zzfhVar) throws IOException {
            writeTag(i, 2);
            zza(zzfhVar);
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zza(zzfh zzfhVar) throws IOException {
            zzay(zzfhVar.size());
            zzfhVar.zza(this);
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zze(byte[] bArr, int i, int i2) throws IOException {
            zzay(i2);
            write(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.vision.zzga
        final void zza(int i, zzic zzicVar, zzir zzirVar) throws IOException {
            writeTag(i, 2);
            zzet zzetVar = (zzet) zzicVar;
            int iZzdl = zzetVar.zzdl();
            if (iZzdl == -1) {
                iZzdl = zzirVar.zzs(zzetVar);
                zzetVar.zzae(iZzdl);
            }
            zzay(iZzdl);
            zzirVar.zza(zzicVar, this.zzsy);
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zza(int i, zzic zzicVar) throws IOException {
            writeTag(1, 3);
            zzh(2, i);
            writeTag(3, 2);
            zzb(zzicVar);
            writeTag(1, 4);
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zzb(int i, zzfh zzfhVar) throws IOException {
            writeTag(1, 3);
            zzh(2, i);
            zza(3, zzfhVar);
            writeTag(1, 4);
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zzb(zzic zzicVar) throws IOException {
            zzay(zzicVar.zzgf());
            zzicVar.zzb(this);
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zzc(byte b) throws IOException {
            try {
                byte[] bArr = this.buffer;
                int i = this.position;
                this.position = i + 1;
                bArr[i] = b;
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zzax(int i) throws IOException {
            if (i >= 0) {
                zzay(i);
            } else {
                zzs(i);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zzay(int i) throws IOException {
            if (!zzga.zzsx || zzfa.zzdr() || zzfg() < 5) {
                while (true) {
                    int i2 = i & (-128);
                    byte[] bArr = this.buffer;
                    if (i2 == 0) {
                        int i3 = this.position;
                        this.position = i3 + 1;
                        bArr[i3] = (byte) i;
                        return;
                    } else {
                        try {
                            int i4 = this.position;
                            this.position = i4 + 1;
                            bArr[i4] = (byte) ((i & 127) | 128);
                            i >>>= 7;
                        } catch (IndexOutOfBoundsException e) {
                            throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e);
                        }
                    }
                    throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e);
                }
            }
            int i5 = i & (-128);
            byte[] bArr2 = this.buffer;
            if (i5 == 0) {
                int i6 = this.position;
                this.position = i6 + 1;
                zzjp.zza(bArr2, i6, (byte) i);
                return;
            }
            int i7 = this.position;
            this.position = i7 + 1;
            zzjp.zza(bArr2, i7, (byte) (i | 128));
            int i8 = i >>> 7;
            int i9 = i8 & (-128);
            byte[] bArr3 = this.buffer;
            if (i9 == 0) {
                int i10 = this.position;
                this.position = i10 + 1;
                zzjp.zza(bArr3, i10, (byte) i8);
                return;
            }
            int i11 = this.position;
            this.position = i11 + 1;
            zzjp.zza(bArr3, i11, (byte) (i8 | 128));
            int i12 = i >>> 14;
            int i13 = i12 & (-128);
            byte[] bArr4 = this.buffer;
            if (i13 == 0) {
                int i14 = this.position;
                this.position = i14 + 1;
                zzjp.zza(bArr4, i14, (byte) i12);
                return;
            }
            int i15 = this.position;
            this.position = i15 + 1;
            zzjp.zza(bArr4, i15, (byte) (i12 | 128));
            int i16 = i >>> 21;
            int i17 = i16 & (-128);
            byte[] bArr5 = this.buffer;
            if (i17 == 0) {
                int i18 = this.position;
                this.position = i18 + 1;
                zzjp.zza(bArr5, i18, (byte) i16);
                return;
            }
            int i19 = this.position;
            this.position = i19 + 1;
            zzjp.zza(bArr5, i19, (byte) (i16 | 128));
            byte[] bArr6 = this.buffer;
            int i20 = this.position;
            this.position = i20 + 1;
            zzjp.zza(bArr6, i20, (byte) (i >>> 28));
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zzba(int i) throws IOException {
            try {
                byte[] bArr = this.buffer;
                int i2 = this.position;
                int i3 = i2 + 1;
                this.position = i3;
                bArr[i2] = (byte) i;
                int i4 = i2 + 2;
                this.position = i4;
                bArr[i3] = (byte) (i >> 8);
                int i5 = i2 + 3;
                this.position = i5;
                bArr[i4] = (byte) (i >> 16);
                this.position = i2 + 4;
                bArr[i5] = (byte) (i >>> 24);
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zzs(long j) throws IOException {
            if (!zzga.zzsx || zzfg() < 10) {
                while (true) {
                    long j2 = j & (-128);
                    byte[] bArr = this.buffer;
                    if (j2 == 0) {
                        int i = this.position;
                        this.position = i + 1;
                        bArr[i] = (byte) j;
                        return;
                    } else {
                        try {
                            int i2 = this.position;
                            this.position = i2 + 1;
                            bArr[i2] = (byte) ((((int) j) & 127) | 128);
                            j >>>= 7;
                        } catch (IndexOutOfBoundsException e) {
                            throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e);
                        }
                    }
                    throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e);
                }
            }
            while (true) {
                long j3 = j & (-128);
                byte[] bArr2 = this.buffer;
                if (j3 == 0) {
                    int i3 = this.position;
                    this.position = i3 + 1;
                    zzjp.zza(bArr2, i3, (byte) j);
                    return;
                } else {
                    int i4 = this.position;
                    this.position = i4 + 1;
                    zzjp.zza(bArr2, i4, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
            }
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zzu(long j) throws IOException {
            try {
                byte[] bArr = this.buffer;
                int i = this.position;
                int i2 = i + 1;
                this.position = i2;
                bArr[i] = (byte) j;
                int i3 = i + 2;
                this.position = i3;
                bArr[i2] = (byte) (j >> 8);
                int i4 = i + 3;
                this.position = i4;
                bArr[i3] = (byte) (j >> 16);
                int i5 = i + 4;
                this.position = i5;
                bArr[i4] = (byte) (j >> 24);
                int i6 = i + 5;
                this.position = i6;
                bArr[i5] = (byte) (j >> 32);
                int i7 = i + 6;
                this.position = i7;
                bArr[i6] = (byte) (j >> 40);
                int i8 = i + 7;
                this.position = i8;
                bArr[i7] = (byte) (j >> 48);
                this.position = i + 8;
                bArr[i8] = (byte) (j >> 56);
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e);
            }
        }

        private final void write(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.buffer, this.position, i2);
                this.position += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), Integer.valueOf(i2)), e);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfi
        public final void zzc(byte[] bArr, int i, int i2) throws IOException {
            write(bArr, i, i2);
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final void zzx(String str) throws IOException {
            int i = this.position;
            try {
                int iZzbd = zzbd(str.length() * 3);
                int iZzbd2 = zzbd(str.length());
                if (iZzbd2 == iZzbd) {
                    int i2 = i + iZzbd2;
                    this.position = i2;
                    int iZza = zzjs.zza(str, this.buffer, i2, zzfg());
                    this.position = i;
                    zzay((iZza - i) - iZzbd2);
                    this.position = iZza;
                    return;
                }
                zzay(zzjs.zza(str));
                this.position = zzjs.zza(str, this.buffer, this.position, zzfg());
            } catch (zzjv e) {
                this.position = i;
                zza(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new zza(e2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzga
        public final int zzfg() {
            return this.limit - this.position;
        }
    }

    public final void zzt(long j) throws IOException {
        zzs(zzaa(j));
    }

    public final void zzs(float f) throws IOException {
        zzba(Float.floatToRawIntBits(f));
    }

    public final void zza(double d) throws IOException {
        zzu(Double.doubleToRawLongBits(d));
    }

    public final void zzk(boolean z) throws IOException {
        zzc(z ? (byte) 1 : (byte) 0);
    }

    public static int zzk(int i, int i2) {
        return zzbb(i) + zzbc(i2);
    }

    public static int zzl(int i, int i2) {
        return zzbb(i) + zzbd(i2);
    }

    public static int zzm(int i, int i2) {
        return zzbb(i) + zzbd(zzbi(i2));
    }

    public static int zzn(int i, int i2) {
        return zzbb(i) + 4;
    }

    public static int zzo(int i, int i2) {
        return zzbb(i) + 4;
    }

    public static int zzd(int i, long j) {
        return zzbb(i) + zzw(j);
    }

    public static int zze(int i, long j) {
        return zzbb(i) + zzw(j);
    }

    public static int zzf(int i, long j) {
        return zzbb(i) + zzw(zzaa(j));
    }

    public static int zzg(int i, long j) {
        return zzbb(i) + 8;
    }

    public static int zzh(int i, long j) {
        return zzbb(i) + 8;
    }

    public static int zzb(int i, float f) {
        return zzbb(i) + 4;
    }

    public static int zzb(int i, double d) {
        return zzbb(i) + 8;
    }

    public static int zzb(int i, boolean z) {
        return zzbb(i) + 1;
    }

    public static int zzp(int i, int i2) {
        return zzbb(i) + zzbc(i2);
    }

    public static int zzb(int i, String str) {
        return zzbb(i) + zzy(str);
    }

    public static int zzc(int i, zzfh zzfhVar) {
        int iZzbb = zzbb(i);
        int size = zzfhVar.size();
        return iZzbb + zzbd(size) + size;
    }

    public static int zza(int i, zzhh zzhhVar) {
        int iZzbb = zzbb(i);
        int iZzgf = zzhhVar.zzgf();
        return iZzbb + zzbd(iZzgf) + iZzgf;
    }

    static int zzb(int i, zzic zzicVar, zzir zzirVar) {
        return zzbb(i) + zza(zzicVar, zzirVar);
    }

    public static int zzb(int i, zzic zzicVar) {
        return (zzbb(1) << 1) + zzl(2, i) + zzbb(3) + zzc(zzicVar);
    }

    public static int zzd(int i, zzfh zzfhVar) {
        return (zzbb(1) << 1) + zzl(2, i) + zzc(3, zzfhVar);
    }

    public static int zzb(int i, zzhh zzhhVar) {
        return (zzbb(1) << 1) + zzl(2, i) + zza(3, zzhhVar);
    }

    public static int zzbb(int i) {
        return zzbd(i << 3);
    }

    public static int zzbc(int i) {
        if (i >= 0) {
            return zzbd(i);
        }
        return 10;
    }

    public static int zzbe(int i) {
        return zzbd(zzbi(i));
    }

    public static int zzv(long j) {
        return zzw(j);
    }

    public static int zzx(long j) {
        return zzw(zzaa(j));
    }

    public static int zzbh(int i) {
        return zzbc(i);
    }

    public static int zzy(String str) {
        int length;
        try {
            length = zzjs.zza(str);
        } catch (zzjv unused) {
            length = str.getBytes(zzgt.UTF_8).length;
        }
        return zzbd(length) + length;
    }

    public static int zza(zzhh zzhhVar) {
        int iZzgf = zzhhVar.zzgf();
        return zzbd(iZzgf) + iZzgf;
    }

    public static int zzb(zzfh zzfhVar) {
        int size = zzfhVar.size();
        return zzbd(size) + size;
    }

    public static int zzf(byte[] bArr) {
        int length = bArr.length;
        return zzbd(length) + length;
    }

    public static int zzc(zzic zzicVar) {
        int iZzgf = zzicVar.zzgf();
        return zzbd(iZzgf) + iZzgf;
    }

    static int zza(zzic zzicVar, zzir zzirVar) {
        zzet zzetVar = (zzet) zzicVar;
        int iZzdl = zzetVar.zzdl();
        if (iZzdl == -1) {
            iZzdl = zzirVar.zzs(zzetVar);
            zzetVar.zzae(iZzdl);
        }
        return zzbd(iZzdl) + iZzdl;
    }

    public final void zzfh() {
        if (zzfg() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void zza(String str, zzjv zzjvVar) throws IOException {
        logger.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzjvVar);
        byte[] bytes = str.getBytes(zzgt.UTF_8);
        try {
            zzay(bytes.length);
            zzc(bytes, 0, bytes.length);
        } catch (zza e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new zza(e2);
        }
    }

    @Deprecated
    static int zzc(int i, zzic zzicVar, zzir zzirVar) {
        int iZzbb = zzbb(i) << 1;
        zzet zzetVar = (zzet) zzicVar;
        int iZzdl = zzetVar.zzdl();
        if (iZzdl == -1) {
            iZzdl = zzirVar.zzs(zzetVar);
            zzetVar.zzae(iZzdl);
        }
        return iZzbb + iZzdl;
    }

    @Deprecated
    public static int zzd(zzic zzicVar) {
        return zzicVar.zzgf();
    }

    @Deprecated
    public static int zzbj(int i) {
        return zzbd(i);
    }
}
