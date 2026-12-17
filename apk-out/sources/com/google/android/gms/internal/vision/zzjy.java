package com.google.android.gms.internal.vision;

import androidx.window.core.layout.WindowSizeClass;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzjy extends zzjt {
    zzjy() {
    }

    @Override // com.google.android.gms.internal.vision.zzjt
    final int zzb(int i, byte[] bArr, int i2, int i3) {
        int i4;
        long j;
        if ((i2 | i3 | (bArr.length - i3)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        long j2 = i2;
        int i5 = (int) (((long) i3) - j2);
        byte b = 0;
        long j3 = 1;
        if (i5 >= 16) {
            long j4 = j2;
            i4 = 0;
            while (true) {
                if (i4 >= i5) {
                    i4 = i5;
                    break;
                }
                long j5 = j4 + 1;
                if (zzjp.zza(bArr, j4) < 0) {
                    break;
                }
                i4++;
                j4 = j5;
            }
        } else {
            i4 = 0;
        }
        int i6 = i5 - i4;
        long j6 = j2 + ((long) i4);
        while (true) {
            byte bZza = b;
            while (i6 > 0) {
                long j7 = j6 + j3;
                bZza = zzjp.zza(bArr, j6);
                if (bZza < 0) {
                    j6 = j7;
                    break;
                }
                i6--;
                j6 = j7;
            }
            if (i6 == 0) {
                return b;
            }
            int i7 = i6 - 1;
            if (bZza < -32) {
                if (i7 == 0) {
                    return bZza;
                }
                i6 -= 2;
                if (bZza >= -62) {
                    long j8 = j6 + j3;
                    if (zzjp.zza(bArr, j6) <= -65) {
                        j = j3;
                        j6 = j8;
                    }
                }
                return -1;
            }
            if (bZza >= -16) {
                j = j3;
                if (i7 < 3) {
                    return zza(bArr, bZza, j6, i7);
                }
                i6 -= 4;
                long j9 = j6 + j;
                byte bZza2 = zzjp.zza(bArr, j6);
                if (bZza2 <= -65 && (((bZza << 28) + (bZza2 + BuiltinOptions.ReadVariableOptions)) >> 30) == 0) {
                    long j10 = 2 + j6;
                    if (zzjp.zza(bArr, j9) <= -65) {
                        j6 += 3;
                        if (zzjp.zza(bArr, j10) > -65) {
                        }
                    }
                }
                return -1;
            }
            if (i7 < 2) {
                return zza(bArr, bZza, j6, i7);
            }
            i6 -= 3;
            j = j3;
            long j11 = j6 + j;
            byte bZza3 = zzjp.zza(bArr, j6);
            if (bZza3 <= -65 && ((bZza != -32 || bZza3 >= -96) && (bZza != -19 || bZza3 < -96))) {
                j6 += 2;
                if (zzjp.zza(bArr, j11) > -65) {
                }
            }
            return -1;
            j3 = j;
            b = 0;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzjt
    final String zzh(byte[] bArr, int i, int i2) throws zzhc {
        if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        int i3 = i + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (i < i3) {
            byte bZza = zzjp.zza(bArr, i);
            if (!zzju.zzd(bZza)) {
                break;
            }
            i++;
            zzju.zza(bZza, cArr, i4);
            i4++;
        }
        int i5 = i4;
        while (i < i3) {
            int i6 = i + 1;
            byte bZza2 = zzjp.zza(bArr, i);
            if (zzju.zzd(bZza2)) {
                int i7 = i5 + 1;
                zzju.zza(bZza2, cArr, i5);
                while (i6 < i3) {
                    byte bZza3 = zzjp.zza(bArr, i6);
                    if (!zzju.zzd(bZza3)) {
                        break;
                    }
                    i6++;
                    zzju.zza(bZza3, cArr, i7);
                    i7++;
                }
                i5 = i7;
                i = i6;
            } else if (zzju.zze(bZza2)) {
                if (i6 >= i3) {
                    throw zzhc.zzgt();
                }
                i += 2;
                zzju.zza(bZza2, zzjp.zza(bArr, i6), cArr, i5);
                i5++;
            } else if (zzju.zzf(bZza2)) {
                if (i6 < i3 - 1) {
                    int i8 = i + 2;
                    i += 3;
                    zzju.zza(bZza2, zzjp.zza(bArr, i6), zzjp.zza(bArr, i8), cArr, i5);
                    i5++;
                } else {
                    throw zzhc.zzgt();
                }
            } else {
                if (i6 >= i3 - 2) {
                    throw zzhc.zzgt();
                }
                byte bZza4 = zzjp.zza(bArr, i6);
                int i9 = i + 3;
                byte bZza5 = zzjp.zza(bArr, i + 2);
                i += 4;
                zzju.zza(bZza2, bZza4, bZza5, zzjp.zza(bArr, i9), cArr, i5);
                i5 += 2;
            }
        }
        return new String(cArr, 0, i5);
    }

    @Override // com.google.android.gms.internal.vision.zzjt
    final int zzb(CharSequence charSequence, byte[] bArr, int i, int i2) {
        long j;
        long j2;
        long j3;
        int i3;
        char cCharAt;
        long j4 = i;
        long j5 = ((long) i2) + j4;
        int length = charSequence.length();
        if (length > i2 || bArr.length - i2 < i) {
            char cCharAt2 = charSequence.charAt(length - 1);
            StringBuilder sb = new StringBuilder(37);
            sb.append("Failed writing ");
            sb.append(cCharAt2);
            sb.append(" at index ");
            sb.append(i + i2);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        int i4 = 0;
        while (true) {
            j = 1;
            if (i4 >= length || (cCharAt = charSequence.charAt(i4)) >= 128) {
                break;
            }
            zzjp.zza(bArr, j4, (byte) cCharAt);
            i4++;
            j4 = 1 + j4;
        }
        if (i4 == length) {
            return (int) j4;
        }
        while (i4 < length) {
            char cCharAt3 = charSequence.charAt(i4);
            if (cCharAt3 < 128 && j4 < j5) {
                zzjp.zza(bArr, j4, (byte) cCharAt3);
                j3 = j5;
                j2 = j;
                j4 += j;
            } else if (cCharAt3 >= 2048 || j4 > j5 - 2) {
                j2 = j;
                if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || j4 > j5 - 3) {
                    j3 = j5;
                    if (j4 <= j3 - 4) {
                        int i5 = i4 + 1;
                        if (i5 != length) {
                            char cCharAt4 = charSequence.charAt(i5);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                zzjp.zza(bArr, j4, (byte) ((codePoint >>> 18) | 240));
                                zzjp.zza(bArr, j4 + j2, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j6 = j4 + 3;
                                zzjp.zza(bArr, j4 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j4 += 4;
                                zzjp.zza(bArr, j6, (byte) ((codePoint & 63) | 128));
                                i4 = i5;
                            } else {
                                i4 = i5;
                            }
                        }
                        throw new zzjv(i4 - 1, length);
                    }
                    if (55296 > cCharAt3 || cCharAt3 > 57343 || ((i3 = i4 + 1) != length && Character.isSurrogatePair(cCharAt3, charSequence.charAt(i3)))) {
                        StringBuilder sb2 = new StringBuilder(46);
                        sb2.append("Failed writing ");
                        sb2.append(cCharAt3);
                        sb2.append(" at index ");
                        sb2.append(j4);
                        throw new ArrayIndexOutOfBoundsException(sb2.toString());
                    }
                    throw new zzjv(i4, length);
                }
                zzjp.zza(bArr, j4, (byte) ((cCharAt3 >>> '\f') | WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND));
                long j7 = j4 + 2;
                j3 = j5;
                zzjp.zza(bArr, j4 + j2, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                j4 += 3;
                zzjp.zza(bArr, j7, (byte) ((cCharAt3 & '?') | 128));
            } else {
                j2 = j;
                long j8 = j4 + j2;
                zzjp.zza(bArr, j4, (byte) ((cCharAt3 >>> 6) | 960));
                j4 += 2;
                zzjp.zza(bArr, j8, (byte) ((cCharAt3 & '?') | 128));
                j3 = j5;
            }
            i4++;
            j = j2;
            j5 = j3;
        }
        return (int) j4;
    }

    private static int zza(byte[] bArr, int i, long j, int i2) {
        if (i2 == 0) {
            return zzjs.zzbx(i);
        }
        if (i2 == 1) {
            return zzjs.zzu(i, zzjp.zza(bArr, j));
        }
        if (i2 == 2) {
            return zzjs.zzd(i, zzjp.zza(bArr, j), zzjp.zza(bArr, j + 1));
        }
        throw new AssertionError();
    }
}
