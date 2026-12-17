package com.google.android.gms.internal.vision;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzez {
    static int zza(byte[] bArr, int i, zzfb zzfbVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zza(b, bArr, i2, zzfbVar);
        }
        zzfbVar.zzru = b;
        return i2;
    }

    static int zza(int i, byte[] bArr, int i2, zzfb zzfbVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            zzfbVar.zzru = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            zzfbVar.zzru = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzfbVar.zzru = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzfbVar.zzru = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzfbVar.zzru = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    static int zzb(byte[] bArr, int i, zzfb zzfbVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            zzfbVar.zzrv = j;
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
        zzfbVar.zzrv = j2;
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

    static int zzc(byte[] bArr, int i, zzfb zzfbVar) throws zzhc {
        int iZza = zza(bArr, i, zzfbVar);
        int i2 = zzfbVar.zzru;
        if (i2 < 0) {
            throw zzhc.zzgn();
        }
        if (i2 == 0) {
            zzfbVar.zzrw = "";
            return iZza;
        }
        zzfbVar.zzrw = new String(bArr, iZza, i2, zzgt.UTF_8);
        return iZza + i2;
    }

    static int zzd(byte[] bArr, int i, zzfb zzfbVar) throws zzhc {
        int iZza = zza(bArr, i, zzfbVar);
        int i2 = zzfbVar.zzru;
        if (i2 < 0) {
            throw zzhc.zzgn();
        }
        if (i2 == 0) {
            zzfbVar.zzrw = "";
            return iZza;
        }
        zzfbVar.zzrw = zzjs.zzh(bArr, iZza, i2);
        return iZza + i2;
    }

    static int zze(byte[] bArr, int i, zzfb zzfbVar) throws zzhc {
        int iZza = zza(bArr, i, zzfbVar);
        int i2 = zzfbVar.zzru;
        if (i2 < 0) {
            throw zzhc.zzgn();
        }
        if (i2 > bArr.length - iZza) {
            throw zzhc.zzgm();
        }
        if (i2 == 0) {
            zzfbVar.zzrw = zzfh.zzsd;
            return iZza;
        }
        zzfbVar.zzrw = zzfh.zza(bArr, iZza, i2);
        return iZza + i2;
    }

    static int zza(zzir zzirVar, byte[] bArr, int i, int i2, zzfb zzfbVar) throws IOException {
        int iZza = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iZza = zza(i3, bArr, iZza, zzfbVar);
            i3 = zzfbVar.zzru;
        }
        int i4 = iZza;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzhc.zzgm();
        }
        Object objNewInstance = zzirVar.newInstance();
        int i5 = i4 + i3;
        zzirVar.zza(objNewInstance, bArr, i4, i5, zzfbVar);
        zzirVar.zzh(objNewInstance);
        zzfbVar.zzrw = objNewInstance;
        return i5;
    }

    static int zza(zzir zzirVar, byte[] bArr, int i, int i2, int i3, zzfb zzfbVar) throws IOException {
        zzig zzigVar = (zzig) zzirVar;
        Object objNewInstance = zzigVar.newInstance();
        int iZza = zzigVar.zza(objNewInstance, bArr, i, i2, i3, zzfbVar);
        zzigVar.zzh(objNewInstance);
        zzfbVar.zzrw = objNewInstance;
        return iZza;
    }

    static int zza(int i, byte[] bArr, int i2, int i3, zzgz<?> zzgzVar, zzfb zzfbVar) {
        zzgu zzguVar = (zzgu) zzgzVar;
        int iZza = zza(bArr, i2, zzfbVar);
        zzguVar.zzbm(zzfbVar.zzru);
        while (iZza < i3) {
            int iZza2 = zza(bArr, iZza, zzfbVar);
            if (i != zzfbVar.zzru) {
                break;
            }
            iZza = zza(bArr, iZza2, zzfbVar);
            zzguVar.zzbm(zzfbVar.zzru);
        }
        return iZza;
    }

    static int zza(byte[] bArr, int i, zzgz<?> zzgzVar, zzfb zzfbVar) throws IOException {
        zzgu zzguVar = (zzgu) zzgzVar;
        int iZza = zza(bArr, i, zzfbVar);
        int i2 = zzfbVar.zzru + iZza;
        while (iZza < i2) {
            iZza = zza(bArr, iZza, zzfbVar);
            zzguVar.zzbm(zzfbVar.zzru);
        }
        if (iZza == i2) {
            return iZza;
        }
        throw zzhc.zzgm();
    }

    static int zzb(byte[] bArr, int i, zzgz<?> zzgzVar, zzfb zzfbVar) throws IOException {
        zzhq zzhqVar = (zzhq) zzgzVar;
        int iZza = zza(bArr, i, zzfbVar);
        int i2 = zzfbVar.zzru + iZza;
        while (iZza < i2) {
            iZza = zzb(bArr, iZza, zzfbVar);
            zzhqVar.zzac(zzfbVar.zzrv);
        }
        if (iZza == i2) {
            return iZza;
        }
        throw zzhc.zzgm();
    }

    static int zzc(byte[] bArr, int i, zzgz<?> zzgzVar, zzfb zzfbVar) throws IOException {
        zzgu zzguVar = (zzgu) zzgzVar;
        int iZza = zza(bArr, i, zzfbVar);
        int i2 = zzfbVar.zzru + iZza;
        while (iZza < i2) {
            zzguVar.zzbm(zza(bArr, iZza));
            iZza += 4;
        }
        if (iZza == i2) {
            return iZza;
        }
        throw zzhc.zzgm();
    }

    static int zzd(byte[] bArr, int i, zzgz<?> zzgzVar, zzfb zzfbVar) throws IOException {
        zzhq zzhqVar = (zzhq) zzgzVar;
        int iZza = zza(bArr, i, zzfbVar);
        int i2 = zzfbVar.zzru + iZza;
        while (iZza < i2) {
            zzhqVar.zzac(zzb(bArr, iZza));
            iZza += 8;
        }
        if (iZza == i2) {
            return iZza;
        }
        throw zzhc.zzgm();
    }

    static int zze(byte[] bArr, int i, zzgz<?> zzgzVar, zzfb zzfbVar) throws IOException {
        zzgo zzgoVar = (zzgo) zzgzVar;
        int iZza = zza(bArr, i, zzfbVar);
        int i2 = zzfbVar.zzru + iZza;
        while (iZza < i2) {
            zzgoVar.zzu(zzd(bArr, iZza));
            iZza += 4;
        }
        if (iZza == i2) {
            return iZza;
        }
        throw zzhc.zzgm();
    }

    static int zzf(byte[] bArr, int i, zzgz<?> zzgzVar, zzfb zzfbVar) throws IOException {
        zzgb zzgbVar = (zzgb) zzgzVar;
        int iZza = zza(bArr, i, zzfbVar);
        int i2 = zzfbVar.zzru + iZza;
        while (iZza < i2) {
            zzgbVar.zzc(zzc(bArr, iZza));
            iZza += 8;
        }
        if (iZza == i2) {
            return iZza;
        }
        throw zzhc.zzgm();
    }

    static int zzg(byte[] bArr, int i, zzgz<?> zzgzVar, zzfb zzfbVar) throws IOException {
        zzff zzffVar = (zzff) zzgzVar;
        int iZza = zza(bArr, i, zzfbVar);
        int i2 = zzfbVar.zzru + iZza;
        while (iZza < i2) {
            iZza = zzb(bArr, iZza, zzfbVar);
            zzffVar.addBoolean(zzfbVar.zzrv != 0);
        }
        if (iZza == i2) {
            return iZza;
        }
        throw zzhc.zzgm();
    }

    static int zzh(byte[] bArr, int i, zzgz<?> zzgzVar, zzfb zzfbVar) throws IOException {
        zzgu zzguVar = (zzgu) zzgzVar;
        int iZza = zza(bArr, i, zzfbVar);
        int i2 = zzfbVar.zzru + iZza;
        while (iZza < i2) {
            iZza = zza(bArr, iZza, zzfbVar);
            zzguVar.zzbm(zzft.zzav(zzfbVar.zzru));
        }
        if (iZza == i2) {
            return iZza;
        }
        throw zzhc.zzgm();
    }

    static int zzi(byte[] bArr, int i, zzgz<?> zzgzVar, zzfb zzfbVar) throws IOException {
        zzhq zzhqVar = (zzhq) zzgzVar;
        int iZza = zza(bArr, i, zzfbVar);
        int i2 = zzfbVar.zzru + iZza;
        while (iZza < i2) {
            iZza = zzb(bArr, iZza, zzfbVar);
            zzhqVar.zzac(zzft.zzr(zzfbVar.zzrv));
        }
        if (iZza == i2) {
            return iZza;
        }
        throw zzhc.zzgm();
    }

    static int zza(zzir<?> zzirVar, int i, byte[] bArr, int i2, int i3, zzgz<?> zzgzVar, zzfb zzfbVar) throws IOException {
        int iZza = zza(zzirVar, bArr, i2, i3, zzfbVar);
        zzgzVar.add(zzfbVar.zzrw);
        while (iZza < i3) {
            int iZza2 = zza(bArr, iZza, zzfbVar);
            if (i != zzfbVar.zzru) {
                break;
            }
            iZza = zza(zzirVar, bArr, iZza2, i3, zzfbVar);
            zzgzVar.add(zzfbVar.zzrw);
        }
        return iZza;
    }

    static int zza(int i, byte[] bArr, int i2, int i3, zzjm zzjmVar, zzfb zzfbVar) throws zzhc {
        if ((i >>> 3) == 0) {
            throw zzhc.zzgp();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iZzb = zzb(bArr, i2, zzfbVar);
            zzjmVar.zzb(i, Long.valueOf(zzfbVar.zzrv));
            return iZzb;
        }
        if (i4 == 1) {
            zzjmVar.zzb(i, Long.valueOf(zzb(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iZza = zza(bArr, i2, zzfbVar);
            int i5 = zzfbVar.zzru;
            if (i5 < 0) {
                throw zzhc.zzgn();
            }
            if (i5 > bArr.length - iZza) {
                throw zzhc.zzgm();
            }
            if (i5 == 0) {
                zzjmVar.zzb(i, zzfh.zzsd);
            } else {
                zzjmVar.zzb(i, zzfh.zza(bArr, iZza, i5));
            }
            return iZza + i5;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                zzjmVar.zzb(i, Integer.valueOf(zza(bArr, i2)));
                return i2 + 4;
            }
            throw zzhc.zzgp();
        }
        zzjm zzjmVarZzih = zzjm.zzih();
        int i6 = (i & (-8)) | 4;
        int i7 = 0;
        while (i2 < i3) {
            int iZza2 = zza(bArr, i2, zzfbVar);
            i7 = zzfbVar.zzru;
            if (i7 == i6) {
                i2 = iZza2;
                break;
            }
            i2 = zza(i7, bArr, iZza2, i3, zzjmVarZzih, zzfbVar);
        }
        if (i2 > i3 || i7 != i6) {
            throw zzhc.zzgs();
        }
        zzjmVar.zzb(i, zzjmVarZzih);
        return i2;
    }

    static int zza(int i, byte[] bArr, int i2, int i3, zzfb zzfbVar) throws zzhc {
        if ((i >>> 3) == 0) {
            throw zzhc.zzgp();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return zzb(bArr, i2, zzfbVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return zza(bArr, i2, zzfbVar) + zzfbVar.zzru;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw zzhc.zzgp();
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = zza(bArr, i2, zzfbVar);
            i6 = zzfbVar.zzru;
            if (i6 == i5) {
                break;
            }
            i2 = zza(i6, bArr, i2, i3, zzfbVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw zzhc.zzgs();
        }
        return i2;
    }
}
