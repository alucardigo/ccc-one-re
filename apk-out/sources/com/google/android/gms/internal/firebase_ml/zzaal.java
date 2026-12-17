package com.google.android.gms.internal.firebase_ml;

import androidx.window.core.layout.WindowSizeClass;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzaal extends zzaag {
    zzaal() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        if (com.google.android.gms.internal.firebase_ml.zzaac.zza(r24, r4) > (-65)) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        if (com.google.android.gms.internal.firebase_ml.zzaac.zza(r24, r4) > (-65)) goto L32;
     */
    @Override // com.google.android.gms.internal.firebase_ml.zzaag
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final int zzb(int r23, byte[] r24, int r25, int r26) {
        /*
            Method dump skipped, instruction units count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.firebase_ml.zzaal.zzb(int, byte[], int, int):int");
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaag
    final String zzh(byte[] bArr, int i, int i2) throws zzxk {
        if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        int i3 = i + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (i < i3) {
            byte bZza = zzaac.zza(bArr, i);
            if (!zzaah.zze(bZza)) {
                break;
            }
            i++;
            zzaah.zza(bZza, cArr, i4);
            i4++;
        }
        int i5 = i4;
        while (i < i3) {
            int i6 = i + 1;
            byte bZza2 = zzaac.zza(bArr, i);
            if (zzaah.zze(bZza2)) {
                int i7 = i5 + 1;
                zzaah.zza(bZza2, cArr, i5);
                while (i6 < i3) {
                    byte bZza3 = zzaac.zza(bArr, i6);
                    if (!zzaah.zze(bZza3)) {
                        break;
                    }
                    i6++;
                    zzaah.zza(bZza3, cArr, i7);
                    i7++;
                }
                i5 = i7;
                i = i6;
            } else if (zzaah.zzf(bZza2)) {
                if (i6 >= i3) {
                    throw zzxk.zzvj();
                }
                i += 2;
                zzaah.zza(bZza2, zzaac.zza(bArr, i6), cArr, i5);
                i5++;
            } else if (zzaah.zzg(bZza2)) {
                if (i6 < i3 - 1) {
                    int i8 = i + 2;
                    i += 3;
                    zzaah.zza(bZza2, zzaac.zza(bArr, i6), zzaac.zza(bArr, i8), cArr, i5);
                    i5++;
                } else {
                    throw zzxk.zzvj();
                }
            } else {
                if (i6 >= i3 - 2) {
                    throw zzxk.zzvj();
                }
                byte bZza4 = zzaac.zza(bArr, i6);
                int i9 = i + 3;
                byte bZza5 = zzaac.zza(bArr, i + 2);
                i += 4;
                zzaah.zza(bZza2, bZza4, bZza5, zzaac.zza(bArr, i9), cArr, i5);
                i5 += 2;
            }
        }
        return new String(cArr, 0, i5);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaag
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
            zzaac.zza(bArr, j4, (byte) cCharAt);
            i4++;
            j4 = 1 + j4;
        }
        if (i4 == length) {
            return (int) j4;
        }
        while (i4 < length) {
            char cCharAt3 = charSequence.charAt(i4);
            if (cCharAt3 < 128 && j4 < j5) {
                zzaac.zza(bArr, j4, (byte) cCharAt3);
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
                                zzaac.zza(bArr, j4, (byte) ((codePoint >>> 18) | 240));
                                zzaac.zza(bArr, j4 + j2, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j6 = j4 + 3;
                                zzaac.zza(bArr, j4 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j4 += 4;
                                zzaac.zza(bArr, j6, (byte) ((codePoint & 63) | 128));
                                i4 = i5;
                            } else {
                                i4 = i5;
                            }
                        }
                        throw new zzaai(i4 - 1, length);
                    }
                    if (55296 > cCharAt3 || cCharAt3 > 57343 || ((i3 = i4 + 1) != length && Character.isSurrogatePair(cCharAt3, charSequence.charAt(i3)))) {
                        StringBuilder sb2 = new StringBuilder(46);
                        sb2.append("Failed writing ");
                        sb2.append(cCharAt3);
                        sb2.append(" at index ");
                        sb2.append(j4);
                        throw new ArrayIndexOutOfBoundsException(sb2.toString());
                    }
                    throw new zzaai(i4, length);
                }
                zzaac.zza(bArr, j4, (byte) ((cCharAt3 >>> '\f') | WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND));
                long j7 = j4 + 2;
                j3 = j5;
                zzaac.zza(bArr, j4 + j2, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                j4 += 3;
                zzaac.zza(bArr, j7, (byte) ((cCharAt3 & '?') | 128));
            } else {
                j2 = j;
                long j8 = j4 + j2;
                zzaac.zza(bArr, j4, (byte) ((cCharAt3 >>> 6) | 960));
                j4 += 2;
                zzaac.zza(bArr, j8, (byte) ((cCharAt3 & '?') | 128));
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
            return zzaaf.zzee(i);
        }
        if (i2 == 1) {
            return zzaaf.zzv(i, zzaac.zza(bArr, j));
        }
        if (i2 == 2) {
            return zzaaf.zze(i, zzaac.zza(bArr, j), zzaac.zza(bArr, j + 1));
        }
        throw new AssertionError();
    }
}
