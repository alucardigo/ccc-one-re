package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class zzkd extends zzjz {
    protected abstract int zza(CharSequence charSequence, int i, int i2);

    protected abstract char[] zzam(int i);

    protected final String zza(String str, int i) {
        int codePoint;
        int length = str.length();
        char[] cArrZzig = zzkb.zzig();
        int i2 = 0;
        int length2 = 0;
        while (i < length) {
            if (i >= length) {
                throw new IndexOutOfBoundsException("Index exceeds specified range");
            }
            int i3 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt >= 55296 && cCharAt <= 57343) {
                if (cCharAt > 56319) {
                    codePoint = cCharAt;
                    codePoint = cCharAt;
                    StringBuilder sb = new StringBuilder(82);
                    sb.append("Unexpected low surrogate character '");
                    sb.append(cCharAt);
                    sb.append("' with value ");
                    sb.append((int) cCharAt);
                    sb.append(" at index ");
                    sb.append(i);
                    throw new IllegalArgumentException(sb.toString());
                }
                if (i3 == length) {
                    codePoint = -cCharAt;
                } else {
                    char cCharAt2 = str.charAt(i3);
                    if (!Character.isLowSurrogate(cCharAt2)) {
                        StringBuilder sb2 = new StringBuilder(83);
                        sb2.append("Expected low surrogate but got char '");
                        sb2.append(cCharAt2);
                        sb2.append("' with value ");
                        sb2.append((int) cCharAt2);
                        sb2.append(" at index ");
                        sb2.append(i3);
                        throw new IllegalArgumentException(sb2.toString());
                    }
                    codePoint = Character.toCodePoint(cCharAt, cCharAt2);
                }
            }
            if (codePoint < 0) {
                throw new IllegalArgumentException("Trailing high surrogate at end of input");
            }
            char[] cArrZzam = zzam(codePoint);
            int i4 = (Character.isSupplementaryCodePoint(codePoint) ? 2 : 1) + i;
            if (cArrZzam != null) {
                int i5 = i - i2;
                int i6 = length2 + i5;
                int length3 = cArrZzam.length + i6;
                if (cArrZzig.length < length3) {
                    cArrZzig = zza(cArrZzig, length2, ((length3 + length) - i) + 32);
                }
                if (i5 > 0) {
                    str.getChars(i2, i, cArrZzig, length2);
                    length2 = i6;
                }
                if (cArrZzam.length > 0) {
                    System.arraycopy(cArrZzam, 0, cArrZzig, length2, cArrZzam.length);
                    length2 += cArrZzam.length;
                }
                i2 = i4;
            }
            i = zza(str, i4, length);
        }
        int i7 = length - i2;
        if (i7 > 0) {
            int i8 = i7 + length2;
            if (cArrZzig.length < i8) {
                cArrZzig = zza(cArrZzig, length2, i8);
            }
            str.getChars(i2, length, cArrZzig, length2);
            length2 = i8;
        }
        return new String(cArrZzig, 0, length2);
    }

    private static char[] zza(char[] cArr, int i, int i2) {
        char[] cArr2 = new char[i2];
        if (i > 0) {
            System.arraycopy(cArr, 0, cArr2, 0, i);
        }
        return cArr2;
    }
}
