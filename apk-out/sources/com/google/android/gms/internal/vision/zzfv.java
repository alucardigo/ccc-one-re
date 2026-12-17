package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzfv extends zzft {
    private final byte[] buffer;
    private int limit;
    private int pos;
    private final boolean zzsq;
    private int zzsr;
    private int zzss;
    private int zzst;
    private int zzsu;

    private zzfv(byte[] bArr, int i, int i2, boolean z) {
        super();
        this.zzsu = Integer.MAX_VALUE;
        this.buffer = bArr;
        this.limit = i2 + i;
        this.pos = i;
        this.zzss = i;
        this.zzsq = z;
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final int zzex() throws IOException {
        if (zzdt()) {
            this.zzst = 0;
            return 0;
        }
        int iZzfa = zzfa();
        this.zzst = iZzfa;
        if ((iZzfa >>> 3) != 0) {
            return iZzfa;
        }
        throw zzhc.zzgp();
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final void zzar(int i) throws zzhc {
        if (this.zzst != i) {
            throw zzhc.zzgq();
        }
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final boolean zzas(int i) throws IOException {
        int iZzex;
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            if (this.limit - this.pos >= 10) {
                while (i3 < 10) {
                    byte[] bArr = this.buffer;
                    int i4 = this.pos;
                    this.pos = i4 + 1;
                    if (bArr[i4] < 0) {
                        i3++;
                    }
                }
                throw zzhc.zzgo();
            }
            while (i3 < 10) {
                if (zzff() < 0) {
                    i3++;
                }
            }
            throw zzhc.zzgo();
            return true;
        }
        if (i2 == 1) {
            zzaw(8);
            return true;
        }
        if (i2 == 2) {
            zzaw(zzfa());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 == 5) {
                zzaw(4);
                return true;
            }
            throw zzhc.zzgr();
        }
        do {
            iZzex = zzex();
            if (iZzex == 0) {
                break;
            }
        } while (zzas(iZzex));
        zzar(((i >>> 3) << 3) | 4);
        return true;
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final double readDouble() throws IOException {
        return Double.longBitsToDouble(zzfd());
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final float readFloat() throws IOException {
        return Float.intBitsToFloat(zzfc());
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final long zzdw() throws IOException {
        return zzfb();
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final long zzdx() throws IOException {
        return zzfb();
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final int zzdy() throws IOException {
        return zzfa();
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final long zzdz() throws IOException {
        return zzfd();
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final int zzea() throws IOException {
        return zzfc();
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final boolean zzeb() throws IOException {
        return zzfb() != 0;
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final String readString() throws IOException {
        int iZzfa = zzfa();
        if (iZzfa > 0 && iZzfa <= this.limit - this.pos) {
            String str = new String(this.buffer, this.pos, iZzfa, zzgt.UTF_8);
            this.pos += iZzfa;
            return str;
        }
        if (iZzfa == 0) {
            return "";
        }
        if (iZzfa < 0) {
            throw zzhc.zzgn();
        }
        throw zzhc.zzgm();
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final String zzec() throws IOException {
        int iZzfa = zzfa();
        if (iZzfa > 0) {
            int i = this.limit;
            int i2 = this.pos;
            if (iZzfa <= i - i2) {
                String strZzh = zzjs.zzh(this.buffer, i2, iZzfa);
                this.pos += iZzfa;
                return strZzh;
            }
        }
        if (iZzfa == 0) {
            return "";
        }
        if (iZzfa <= 0) {
            throw zzhc.zzgn();
        }
        throw zzhc.zzgm();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0041  */
    @Override // com.google.android.gms.internal.vision.zzft
    public final zzfh zzed() throws IOException {
        byte[] bArrCopyOfRange;
        int iZzfa = zzfa();
        if (iZzfa > 0) {
            int i = this.limit;
            int i2 = this.pos;
            if (iZzfa <= i - i2) {
                zzfh zzfhVarZza = zzfh.zza(this.buffer, i2, iZzfa);
                this.pos += iZzfa;
                return zzfhVarZza;
            }
        }
        if (iZzfa == 0) {
            return zzfh.zzsd;
        }
        if (iZzfa > 0) {
            int i3 = this.limit;
            int i4 = this.pos;
            if (iZzfa <= i3 - i4) {
                int i5 = iZzfa + i4;
                this.pos = i5;
                bArrCopyOfRange = Arrays.copyOfRange(this.buffer, i4, i5);
            } else {
                if (iZzfa <= 0) {
                    throw zzhc.zzgm();
                }
                if (iZzfa == 0) {
                    bArrCopyOfRange = zzgt.zzxi;
                } else {
                    throw zzhc.zzgn();
                }
            }
        } else {
            if (iZzfa <= 0) {
                throw zzhc.zzgm();
            }
            if (iZzfa == 0) {
                bArrCopyOfRange = zzgt.zzxi;
            } else {
                throw zzhc.zzgn();
            }
        }
        return zzfh.zzd(bArrCopyOfRange);
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final int zzee() throws IOException {
        return zzfa();
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final int zzef() throws IOException {
        return zzfa();
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final int zzeg() throws IOException {
        return zzfc();
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final long zzeh() throws IOException {
        return zzfd();
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final int zzei() throws IOException {
        return zzav(zzfa());
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final long zzej() throws IOException {
        return zzr(zzfb());
    }

    private final int zzfa() throws IOException {
        int i;
        int i2 = this.pos;
        int i3 = this.limit;
        if (i3 != i2) {
            byte[] bArr = this.buffer;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.pos = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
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
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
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
        }
        return (int) zzey();
    }

    private final long zzfb() throws IOException {
        long j;
        long j2;
        long j3;
        int i = this.pos;
        int i2 = this.limit;
        if (i2 != i) {
            byte[] bArr = this.buffer;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.pos = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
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
                                                if (bArr[i4] >= 0) {
                                                    i4 = i11;
                                                }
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
        }
        return zzey();
    }

    @Override // com.google.android.gms.internal.vision.zzft
    final long zzey() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bZzff = zzff();
            j |= ((long) (bZzff & 127)) << i;
            if ((bZzff & 128) == 0) {
                return j;
            }
        }
        throw zzhc.zzgo();
    }

    private final int zzfc() throws IOException {
        int i = this.pos;
        if (this.limit - i < 4) {
            throw zzhc.zzgm();
        }
        byte[] bArr = this.buffer;
        this.pos = i + 4;
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    private final long zzfd() throws IOException {
        int i = this.pos;
        if (this.limit - i < 8) {
            throw zzhc.zzgm();
        }
        byte[] bArr = this.buffer;
        this.pos = i + 8;
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final int zzat(int i) throws zzhc {
        if (i < 0) {
            throw zzhc.zzgn();
        }
        int iZzez = i + zzez();
        int i2 = this.zzsu;
        if (iZzez > i2) {
            throw zzhc.zzgm();
        }
        this.zzsu = iZzez;
        zzfe();
        return i2;
    }

    private final void zzfe() {
        int i = this.limit + this.zzsr;
        this.limit = i;
        int i2 = i - this.zzss;
        int i3 = this.zzsu;
        if (i2 > i3) {
            int i4 = i2 - i3;
            this.zzsr = i4;
            this.limit = i - i4;
            return;
        }
        this.zzsr = 0;
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final void zzau(int i) {
        this.zzsu = i;
        zzfe();
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final boolean zzdt() throws IOException {
        return this.pos == this.limit;
    }

    @Override // com.google.android.gms.internal.vision.zzft
    public final int zzez() {
        return this.pos - this.zzss;
    }

    private final byte zzff() throws IOException {
        int i = this.pos;
        if (i == this.limit) {
            throw zzhc.zzgm();
        }
        byte[] bArr = this.buffer;
        this.pos = i + 1;
        return bArr[i];
    }

    private final void zzaw(int i) throws IOException {
        if (i >= 0) {
            int i2 = this.limit;
            int i3 = this.pos;
            if (i <= i2 - i3) {
                this.pos = i3 + i;
                return;
            }
        }
        if (i < 0) {
            throw zzhc.zzgn();
        }
        throw zzhc.zzgm();
    }
}
