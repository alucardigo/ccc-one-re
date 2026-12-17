package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzvr {
    static int zza(byte[] bArr, int i, zzvq zzvqVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zza(b, bArr, i2, zzvqVar);
        }
        zzvqVar.zzchj = b;
        return i2;
    }

    static int zza(int i, byte[] bArr, int i2, zzvq zzvqVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            zzvqVar.zzchj = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            zzvqVar.zzchj = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzvqVar.zzchj = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzvqVar.zzchj = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzvqVar.zzchj = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    static int zzb(byte[] bArr, int i, zzvq zzvqVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            zzvqVar.zzchk = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        zzvqVar.zzchk = j2;
        return i3;
    }

    static int zza(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    static long zzb(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    static double zzc(byte[] bArr, int i) {
        return Double.longBitsToDouble(zzb(bArr, i));
    }

    static float zzd(byte[] bArr, int i) {
        return Float.intBitsToFloat(zza(bArr, i));
    }

    static int zzc(byte[] bArr, int i, zzvq zzvqVar) throws zzxk {
        int iZza = zza(bArr, i, zzvqVar);
        int i2 = zzvqVar.zzchj;
        if (i2 < 0) {
            throw zzxk.zzvf();
        }
        if (i2 == 0) {
            zzvqVar.zzchl = "";
            return iZza;
        }
        zzvqVar.zzchl = new String(bArr, iZza, i2, zzxd.UTF_8);
        return iZza + i2;
    }

    static int zzd(byte[] bArr, int i, zzvq zzvqVar) throws zzxk {
        int iZza = zza(bArr, i, zzvqVar);
        int i2 = zzvqVar.zzchj;
        if (i2 < 0) {
            throw zzxk.zzvf();
        }
        if (i2 == 0) {
            zzvqVar.zzchl = "";
            return iZza;
        }
        zzvqVar.zzchl = zzaaf.zzh(bArr, iZza, i2);
        return iZza + i2;
    }

    static int zze(byte[] bArr, int i, zzvq zzvqVar) throws zzxk {
        int iZza = zza(bArr, i, zzvqVar);
        int i2 = zzvqVar.zzchj;
        if (i2 < 0) {
            throw zzxk.zzvf();
        }
        if (i2 > bArr.length - iZza) {
            throw zzxk.zzve();
        }
        if (i2 == 0) {
            zzvqVar.zzchl = zzvv.zzchp;
            return iZza;
        }
        zzvqVar.zzchl = zzvv.zzc(bArr, iZza, i2);
        return iZza + i2;
    }

    static int zza(zzze zzzeVar, byte[] bArr, int i, int i2, zzvq zzvqVar) throws IOException {
        int iZza = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iZza = zza(i3, bArr, iZza, zzvqVar);
            i3 = zzvqVar.zzchj;
        }
        int i4 = iZza;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzxk.zzve();
        }
        Object objNewInstance = zzzeVar.newInstance();
        int i5 = i4 + i3;
        zzzeVar.zza(objNewInstance, bArr, i4, i5, zzvqVar);
        zzzeVar.zzq(objNewInstance);
        zzvqVar.zzchl = objNewInstance;
        return i5;
    }

    static int zza(zzze zzzeVar, byte[] bArr, int i, int i2, int i3, zzvq zzvqVar) throws IOException {
        zzyo zzyoVar = (zzyo) zzzeVar;
        Object objNewInstance = zzyoVar.newInstance();
        int iZza = zzyoVar.zza(objNewInstance, bArr, i, i2, i3, zzvqVar);
        zzyoVar.zzq(objNewInstance);
        zzvqVar.zzchl = objNewInstance;
        return iZza;
    }

    static int zza(int i, byte[] bArr, int i2, int i3, zzxl<?> zzxlVar, zzvq zzvqVar) {
        zzxb zzxbVar = (zzxb) zzxlVar;
        int iZza = zza(bArr, i2, zzvqVar);
        zzxbVar.zzds(zzvqVar.zzchj);
        while (iZza < i3) {
            int iZza2 = zza(bArr, iZza, zzvqVar);
            if (i != zzvqVar.zzchj) {
                break;
            }
            iZza = zza(bArr, iZza2, zzvqVar);
            zzxbVar.zzds(zzvqVar.zzchj);
        }
        return iZza;
    }

    static int zza(byte[] bArr, int i, zzxl<?> zzxlVar, zzvq zzvqVar) throws IOException {
        zzxb zzxbVar = (zzxb) zzxlVar;
        int iZza = zza(bArr, i, zzvqVar);
        int i2 = zzvqVar.zzchj + iZza;
        while (iZza < i2) {
            iZza = zza(bArr, iZza, zzvqVar);
            zzxbVar.zzds(zzvqVar.zzchj);
        }
        if (iZza == i2) {
            return iZza;
        }
        throw zzxk.zzve();
    }

    static int zza(zzze<?> zzzeVar, int i, byte[] bArr, int i2, int i3, zzxl<?> zzxlVar, zzvq zzvqVar) throws IOException {
        int iZza = zza(zzzeVar, bArr, i2, i3, zzvqVar);
        zzxlVar.add(zzvqVar.zzchl);
        while (iZza < i3) {
            int iZza2 = zza(bArr, iZza, zzvqVar);
            if (i != zzvqVar.zzchj) {
                break;
            }
            iZza = zza(zzzeVar, bArr, iZza2, i3, zzvqVar);
            zzxlVar.add(zzvqVar.zzchl);
        }
        return iZza;
    }

    static int zza(int i, byte[] bArr, int i2, int i3, zzzz zzzzVar, zzvq zzvqVar) throws zzxk {
        if ((i >>> 3) == 0) {
            throw zzxk.zzvg();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iZzb = zzb(bArr, i2, zzvqVar);
            zzzzVar.zzb(i, Long.valueOf(zzvqVar.zzchk));
            return iZzb;
        }
        if (i4 == 1) {
            zzzzVar.zzb(i, Long.valueOf(zzb(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iZza = zza(bArr, i2, zzvqVar);
            int i5 = zzvqVar.zzchj;
            if (i5 < 0) {
                throw zzxk.zzvf();
            }
            if (i5 > bArr.length - iZza) {
                throw zzxk.zzve();
            }
            if (i5 == 0) {
                zzzzVar.zzb(i, zzvv.zzchp);
            } else {
                zzzzVar.zzb(i, zzvv.zzc(bArr, iZza, i5));
            }
            return iZza + i5;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                zzzzVar.zzb(i, Integer.valueOf(zza(bArr, i2)));
                return i2 + 4;
            }
            throw zzxk.zzvg();
        }
        zzzz zzzzVarZzxa = zzzz.zzxa();
        int i6 = (i & (-8)) | 4;
        int i7 = 0;
        while (i2 < i3) {
            int iZza2 = zza(bArr, i2, zzvqVar);
            i7 = zzvqVar.zzchj;
            if (i7 == i6) {
                i2 = iZza2;
                break;
            }
            i2 = zza(i7, bArr, iZza2, i3, zzzzVarZzxa, zzvqVar);
        }
        if (i2 > i3 || i7 != i6) {
            throw zzxk.zzvi();
        }
        zzzzVar.zzb(i, zzzzVarZzxa);
        return i2;
    }

    static int zza(int i, byte[] bArr, int i2, int i3, zzvq zzvqVar) throws zzxk {
        if ((i >>> 3) == 0) {
            throw zzxk.zzvg();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return zzb(bArr, i2, zzvqVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return zza(bArr, i2, zzvqVar) + zzvqVar.zzchj;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw zzxk.zzvg();
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = zza(bArr, i2, zzvqVar);
            i6 = zzvqVar.zzchj;
            if (i6 == i5) {
                break;
            }
            i2 = zza(i6, bArr, i2, i3, zzvqVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw zzxk.zzvi();
        }
        return i2;
    }
}
