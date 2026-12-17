package com.google.android.gms.internal.firebase_ml;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzsz implements Closeable {
    private static final char[] zzbvf = ")]}'\n".toCharArray();
    private final Reader in;
    private long zzbvl;
    private int zzbvm;
    private String zzbvn;
    private int[] zzbvo;
    private String[] zzbvq;
    private int[] zzbvr;
    private boolean zzbvg = false;
    private final char[] zzbvh = new char[1024];
    private int pos = 0;
    private int limit = 0;
    private int zzbvi = 0;
    private int zzbvj = 0;
    private int zzbvk = 0;
    private int zzbvp = 1;

    public zzsz(Reader reader) {
        int[] iArr = new int[32];
        this.zzbvo = iArr;
        iArr[0] = 6;
        this.zzbvq = new String[32];
        this.zzbvr = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.in = reader;
    }

    public final void setLenient(boolean z) {
        this.zzbvg = true;
    }

    public final void beginArray() throws IOException {
        int iZzrc = this.zzbvk;
        if (iZzrc == 0) {
            iZzrc = zzrc();
        }
        if (iZzrc == 3) {
            zzcb(1);
            this.zzbvr[this.zzbvp - 1] = 0;
            this.zzbvk = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + zzrb() + zzrg());
        }
    }

    public final void endArray() throws IOException {
        int iZzrc = this.zzbvk;
        if (iZzrc == 0) {
            iZzrc = zzrc();
        }
        if (iZzrc == 4) {
            int i = this.zzbvp;
            this.zzbvp = i - 1;
            int[] iArr = this.zzbvr;
            int i2 = i - 2;
            iArr[i2] = iArr[i2] + 1;
            this.zzbvk = 0;
            return;
        }
        throw new IllegalStateException("Expected END_ARRAY but was " + zzrb() + zzrg());
    }

    public final void beginObject() throws IOException {
        int iZzrc = this.zzbvk;
        if (iZzrc == 0) {
            iZzrc = zzrc();
        }
        if (iZzrc == 1) {
            zzcb(3);
            this.zzbvk = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + zzrb() + zzrg());
        }
    }

    public final void endObject() throws IOException {
        int iZzrc = this.zzbvk;
        if (iZzrc == 0) {
            iZzrc = zzrc();
        }
        if (iZzrc == 2) {
            int i = this.zzbvp;
            int i2 = i - 1;
            this.zzbvp = i2;
            this.zzbvq[i2] = null;
            int[] iArr = this.zzbvr;
            int i3 = i - 2;
            iArr[i3] = iArr[i3] + 1;
            this.zzbvk = 0;
            return;
        }
        throw new IllegalStateException("Expected END_OBJECT but was " + zzrb() + zzrg());
    }

    public final zztb zzrb() throws IOException {
        int iZzrc = this.zzbvk;
        if (iZzrc == 0) {
            iZzrc = zzrc();
        }
        switch (iZzrc) {
            case 1:
                return zztb.BEGIN_OBJECT;
            case 2:
                return zztb.END_OBJECT;
            case 3:
                return zztb.BEGIN_ARRAY;
            case 4:
                return zztb.END_ARRAY;
            case 5:
            case 6:
                return zztb.BOOLEAN;
            case 7:
                return zztb.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return zztb.STRING;
            case 12:
            case 13:
            case 14:
                return zztb.NAME;
            case 15:
            case 16:
                return zztb.NUMBER;
            case 17:
                return zztb.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0171 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x0172  */
    /* JADX WARN: Code duplicated, block: B:109:0x0184  */
    /* JADX WARN: Code duplicated, block: B:111:0x0187  */
    /* JADX WARN: Code duplicated, block: B:113:0x018f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0198 A[PHI: r2 r3
  0x0198: PHI (r2v29 int) = (r2v28 int), (r2v34 int) binds: [B:108:0x0182, B:113:0x018f] A[DONT_GENERATE, DONT_INLINE]
  0x0198: PHI (r3v7 int) = (r3v6 int), (r3v8 int) binds: [B:108:0x0182, B:113:0x018f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:160:0x0212 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:172:0x0234 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:173:0x0236  */
    /* JADX WARN: Code duplicated, block: B:188:0x0254  */
    /* JADX WARN: Code duplicated, block: B:190:0x0257  */
    /* JADX WARN: Code duplicated, block: B:193:0x025c  */
    /* JADX WARN: Code duplicated, block: B:198:0x0268 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:199:0x0269  */
    /* JADX WARN: Code duplicated, block: B:201:0x0275  */
    /* JADX WARN: Code duplicated, block: B:203:0x027d  */
    /* JADX WARN: Code duplicated, block: B:264:0x023d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x023d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x0194 A[SYNTHETIC] */
    private final int zzrc() throws IOException {
        int iZzav;
        int i;
        String str;
        String str2;
        int i2;
        char c;
        char[] cArr;
        int i3;
        int i4;
        char c2;
        int i5;
        char c3;
        char c4;
        int i6;
        int[] iArr = this.zzbvo;
        int i7 = this.zzbvp;
        int i8 = iArr[i7 - 1];
        boolean z = true;
        if (i8 == 1) {
            iArr[i7 - 1] = 2;
        } else if (i8 == 2) {
            int iZzav2 = zzav(true);
            if (iZzav2 != 44) {
                if (iZzav2 != 59) {
                    if (iZzav2 == 93) {
                        this.zzbvk = 4;
                        return 4;
                    }
                    throw zzce("Unterminated array");
                }
                zzre();
            }
        } else {
            if (i8 == 3 || i8 == 5) {
                iArr[i7 - 1] = 4;
                if (i8 == 5 && (iZzav = zzav(true)) != 44) {
                    if (iZzav != 59) {
                        if (iZzav == 125) {
                            this.zzbvk = 2;
                            return 2;
                        }
                        throw zzce("Unterminated object");
                    }
                    zzre();
                }
                int iZzav3 = zzav(true);
                if (iZzav3 == 34) {
                    this.zzbvk = 13;
                    return 13;
                }
                if (iZzav3 == 39) {
                    zzre();
                    this.zzbvk = 12;
                    return 12;
                }
                if (iZzav3 == 125) {
                    if (i8 != 5) {
                        this.zzbvk = 2;
                        return 2;
                    }
                    throw zzce("Expected name");
                }
                zzre();
                this.pos--;
                if (zze((char) iZzav3)) {
                    this.zzbvk = 14;
                    return 14;
                }
                throw zzce("Expected name");
            }
            if (i8 == 4) {
                iArr[i7 - 1] = 5;
                int iZzav4 = zzav(true);
                if (iZzav4 != 58) {
                    if (iZzav4 == 61) {
                        zzre();
                        if (this.pos < this.limit || zzcc(1)) {
                            char[] cArr2 = this.zzbvh;
                            int i9 = this.pos;
                            if (cArr2[i9] == '>') {
                                this.pos = i9 + 1;
                            }
                        }
                    } else {
                        throw zzce("Expected ':'");
                    }
                }
            } else if (i8 == 6) {
                if (this.zzbvg) {
                    zzav(true);
                    int i10 = this.pos - 1;
                    this.pos = i10;
                    char[] cArr3 = zzbvf;
                    if (i10 + cArr3.length <= this.limit || zzcc(cArr3.length)) {
                        int i11 = 0;
                        while (true) {
                            char[] cArr4 = zzbvf;
                            if (i11 < cArr4.length) {
                                if (this.zzbvh[this.pos + i11] != cArr4[i11]) {
                                    break;
                                }
                                i11++;
                            } else {
                                this.pos += cArr4.length;
                                break;
                            }
                        }
                    }
                }
                this.zzbvo[this.zzbvp - 1] = 7;
            } else if (i8 == 7) {
                if (zzav(false) == -1) {
                    this.zzbvk = 17;
                    return 17;
                }
                zzre();
                this.pos--;
            } else if (i8 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iZzav5 = zzav(true);
        if (iZzav5 == 34) {
            this.zzbvk = 9;
            return 9;
        }
        if (iZzav5 == 39) {
            zzre();
            this.zzbvk = 8;
            return 8;
        }
        if (iZzav5 == 44 || iZzav5 == 59) {
            i = 1;
        } else {
            if (iZzav5 == 91) {
                this.zzbvk = 3;
                return 3;
            }
            if (iZzav5 != 93) {
                if (iZzav5 == 123) {
                    this.zzbvk = 1;
                    return 1;
                }
                int i12 = this.pos - 1;
                this.pos = i12;
                char c5 = this.zzbvh[i12];
                if (c5 == 't' || c5 == 'T') {
                    str = "true";
                    str2 = "TRUE";
                    i2 = 5;
                } else {
                    if (c5 != 'f' && c5 != 'F') {
                        if (c5 != 'n' && c5 != 'N') {
                            i2 = 0;
                            break;
                        }
                        str = AbstractJsonLexerKt.NULL;
                        str2 = "NULL";
                        i2 = 7;
                        if (i2 != 0) {
                            return i2;
                        }
                        cArr = this.zzbvh;
                        i3 = this.pos;
                        i4 = this.limit;
                        c2 = 0;
                        i5 = 0;
                        boolean z2 = false;
                        boolean z3 = true;
                        long j = 0;
                        while (true) {
                            if (i3 + i5 != i4) {
                                if (i5 == cArr.length) {
                                    if (zzcc(i5 + 1)) {
                                        i3 = this.pos;
                                        i4 = this.limit;
                                        c3 = cArr[i3 + i5];
                                        if (c3 != '+') {
                                            if (c3 != 'E') {
                                                if (c2 != 2) {
                                                }
                                                c2 = 5;
                                                i5++;
                                                z = true;
                                            } else {
                                                if (c2 != 2) {
                                                }
                                                c2 = 5;
                                                i5++;
                                                z = true;
                                            }
                                            if (i6 != 0) {
                                                return i6;
                                            }
                                            if (zze(this.zzbvh[this.pos])) {
                                                throw zzce("Expected value");
                                            }
                                            zzre();
                                            this.zzbvk = 10;
                                            return 10;
                                        }
                                        c4 = 6;
                                        if (c2 != 5) {
                                        }
                                        c2 = c4;
                                        i5++;
                                        z = true;
                                    }
                                    if (c2 != 2) {
                                        if (c2 != 2) {
                                        }
                                        this.zzbvm = i5;
                                        i6 = 16;
                                        this.zzbvk = 16;
                                    } else {
                                        if (c2 != 2) {
                                        }
                                        this.zzbvm = i5;
                                        i6 = 16;
                                        this.zzbvk = 16;
                                    }
                                    if (i6 != 0) {
                                        return i6;
                                    }
                                    if (zze(this.zzbvh[this.pos])) {
                                        throw zzce("Expected value");
                                    }
                                    zzre();
                                    this.zzbvk = 10;
                                    return 10;
                                }
                            } else {
                                c3 = cArr[i3 + i5];
                                if (c3 != '+') {
                                    if (c3 != 'E' || c3 == 'e') {
                                        if (c2 != 2 || c2 == 4) {
                                            c2 = 5;
                                            i5++;
                                            z = true;
                                        }
                                    } else if (c3 == '-') {
                                        c4 = 6;
                                        if (c2 == 0) {
                                            c2 = 1;
                                            z2 = true;
                                        } else {
                                            if (c2 != 5) {
                                            }
                                            c2 = c4;
                                        }
                                        i5++;
                                        z = true;
                                    } else if (c3 != '.') {
                                        if (c3 >= '0' && c3 <= '9') {
                                            if (c2 == z || c2 == 0) {
                                                j = -(c3 - '0');
                                                c2 = 2;
                                            } else if (c2 != 2) {
                                                long j2 = j;
                                                if (c2 == 3) {
                                                    j = j2;
                                                    c2 = 4;
                                                } else if (c2 == 5 || c2 == 6) {
                                                    j = j2;
                                                    c2 = 7;
                                                } else {
                                                    j = j2;
                                                }
                                            } else if (j != 0) {
                                                long j3 = j;
                                                long j4 = (10 * j) - ((long) (c3 - '0'));
                                                z3 &= j3 > -922337203685477580L || (j3 == -922337203685477580L && j4 < j3);
                                                j = j4;
                                            }
                                            i5++;
                                            z = true;
                                        } else if (!zze(c3)) {
                                            if (c2 != 2 && z3 && ((j != Long.MIN_VALUE || z2) && (j != 0 || !z2))) {
                                                long j5 = j;
                                                if (!z2) {
                                                    j5 = -j5;
                                                }
                                                this.zzbvl = j5;
                                                this.pos += i5;
                                                i6 = 15;
                                                this.zzbvk = 15;
                                            } else if (c2 != 2 || c2 == 4 || c2 == 7) {
                                                this.zzbvm = i5;
                                                i6 = 16;
                                                this.zzbvk = 16;
                                            }
                                        }
                                    } else if (c2 == 2) {
                                        c2 = 3;
                                        i5++;
                                        z = true;
                                    }
                                    if (i6 != 0) {
                                        return i6;
                                    }
                                    if (zze(this.zzbvh[this.pos])) {
                                        throw zzce("Expected value");
                                    }
                                    zzre();
                                    this.zzbvk = 10;
                                    return 10;
                                }
                                c4 = 6;
                                if (c2 != 5) {
                                }
                                c2 = c4;
                                i5++;
                                z = true;
                            }
                            i6 = 0;
                            if (i6 != 0) {
                                return i6;
                            }
                            if (zze(this.zzbvh[this.pos])) {
                                throw zzce("Expected value");
                            }
                            zzre();
                            this.zzbvk = 10;
                            return 10;
                        }
                    }
                    str = "false";
                    str2 = "FALSE";
                    i2 = 6;
                }
                int length = str.length();
                int i13 = 1;
                while (true) {
                    int i14 = this.pos;
                    if (i13 < length) {
                        if ((i14 + i13 < this.limit || zzcc(i13 + 1)) && ((c = this.zzbvh[this.pos + i13]) == str.charAt(i13) || c == str2.charAt(i13))) {
                            i13++;
                        }
                    } else {
                        if ((i14 + length >= this.limit && !zzcc(length + 1)) || !zze(this.zzbvh[this.pos + length])) {
                            this.pos += length;
                            this.zzbvk = i2;
                            break;
                        }
                        break;
                    }
                    i2 = 0;
                    break;
                }
                if (i2 != 0) {
                    return i2;
                }
                cArr = this.zzbvh;
                i3 = this.pos;
                i4 = this.limit;
                c2 = 0;
                i5 = 0;
                boolean z4 = false;
                boolean z5 = true;
                long j6 = 0;
                while (true) {
                    if (i3 + i5 != i4) {
                        if (i5 == cArr.length) {
                            if (zzcc(i5 + 1)) {
                                i3 = this.pos;
                                i4 = this.limit;
                                c3 = cArr[i3 + i5];
                                if (c3 != '+') {
                                    if (c3 != 'E') {
                                        if (c2 != 2) {
                                        }
                                        c2 = 5;
                                        i5++;
                                        z = true;
                                    } else {
                                        if (c2 != 2) {
                                        }
                                        c2 = 5;
                                        i5++;
                                        z = true;
                                    }
                                    if (i6 != 0) {
                                        return i6;
                                    }
                                    if (zze(this.zzbvh[this.pos])) {
                                        throw zzce("Expected value");
                                    }
                                    zzre();
                                    this.zzbvk = 10;
                                    return 10;
                                }
                                c4 = 6;
                                if (c2 != 5) {
                                }
                                c2 = c4;
                                i5++;
                                z = true;
                            }
                            if (c2 != 2) {
                                if (c2 != 2) {
                                }
                                this.zzbvm = i5;
                                i6 = 16;
                                this.zzbvk = 16;
                            } else {
                                if (c2 != 2) {
                                }
                                this.zzbvm = i5;
                                i6 = 16;
                                this.zzbvk = 16;
                            }
                            if (i6 != 0) {
                                return i6;
                            }
                            if (zze(this.zzbvh[this.pos])) {
                                throw zzce("Expected value");
                            }
                            zzre();
                            this.zzbvk = 10;
                            return 10;
                        }
                    } else {
                        c3 = cArr[i3 + i5];
                        if (c3 != '+') {
                            if (c3 != 'E') {
                                if (c2 != 2) {
                                }
                                c2 = 5;
                                i5++;
                                z = true;
                            } else {
                                if (c2 != 2) {
                                }
                                c2 = 5;
                                i5++;
                                z = true;
                            }
                            if (i6 != 0) {
                                return i6;
                            }
                            if (zze(this.zzbvh[this.pos])) {
                                throw zzce("Expected value");
                            }
                            zzre();
                            this.zzbvk = 10;
                            return 10;
                        }
                        c4 = 6;
                        if (c2 != 5) {
                        }
                        c2 = c4;
                        i5++;
                        z = true;
                    }
                    i6 = 0;
                    if (i6 != 0) {
                        return i6;
                    }
                    if (zze(this.zzbvh[this.pos])) {
                        throw zzce("Expected value");
                    }
                    zzre();
                    this.zzbvk = 10;
                    return 10;
                }
            }
            i = 1;
            if (i8 == 1) {
                this.zzbvk = 4;
                return 4;
            }
        }
        if (i8 == i || i8 == 2) {
            zzre();
            this.pos -= i;
            this.zzbvk = 7;
            return 7;
        }
        throw zzce("Unexpected value");
    }

    private final boolean zze(char c) throws IOException {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        zzre();
        return false;
    }

    public final String nextName() throws IOException {
        String strZzf;
        int iZzrc = this.zzbvk;
        if (iZzrc == 0) {
            iZzrc = zzrc();
        }
        if (iZzrc == 14) {
            strZzf = zzrd();
        } else if (iZzrc == 12) {
            strZzf = zzf('\'');
        } else if (iZzrc == 13) {
            strZzf = zzf('\"');
        } else {
            throw new IllegalStateException("Expected a name but was " + zzrb() + zzrg());
        }
        this.zzbvk = 0;
        this.zzbvq[this.zzbvp - 1] = strZzf;
        return strZzf;
    }

    public final String nextString() throws IOException {
        String str;
        int iZzrc = this.zzbvk;
        if (iZzrc == 0) {
            iZzrc = zzrc();
        }
        if (iZzrc == 10) {
            str = zzrd();
        } else if (iZzrc == 8) {
            str = zzf('\'');
        } else if (iZzrc == 9) {
            str = zzf('\"');
        } else if (iZzrc == 11) {
            str = null;
            this.zzbvn = null;
        } else if (iZzrc == 15) {
            str = Long.toString(this.zzbvl);
        } else if (iZzrc == 16) {
            str = new String(this.zzbvh, this.pos, this.zzbvm);
            this.pos += this.zzbvm;
        } else {
            throw new IllegalStateException("Expected a string but was " + zzrb() + zzrg());
        }
        this.zzbvk = 0;
        int[] iArr = this.zzbvr;
        int i = this.zzbvp - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    public final boolean nextBoolean() throws IOException {
        int iZzrc = this.zzbvk;
        if (iZzrc == 0) {
            iZzrc = zzrc();
        }
        if (iZzrc == 5) {
            this.zzbvk = 0;
            int[] iArr = this.zzbvr;
            int i = this.zzbvp - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iZzrc == 6) {
            this.zzbvk = 0;
            int[] iArr2 = this.zzbvr;
            int i2 = this.zzbvp - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + zzrb() + zzrg());
    }

    public final void nextNull() throws IOException {
        int iZzrc = this.zzbvk;
        if (iZzrc == 0) {
            iZzrc = zzrc();
        }
        if (iZzrc == 7) {
            this.zzbvk = 0;
            int[] iArr = this.zzbvr;
            int i = this.zzbvp - 1;
            iArr[i] = iArr[i] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + zzrb() + zzrg());
    }

    private final String zzf(char c) throws IOException {
        char[] cArr = this.zzbvh;
        StringBuilder sb = null;
        while (true) {
            int i = this.pos;
            int i2 = this.limit;
            int i3 = i;
            while (true) {
                if (i3 < i2) {
                    int i4 = i3 + 1;
                    char c2 = cArr[i3];
                    if (c2 == c) {
                        this.pos = i4;
                        int i5 = (i4 - i) - 1;
                        if (sb == null) {
                            return new String(cArr, i, i5);
                        }
                        sb.append(cArr, i, i5);
                        return sb.toString();
                    }
                    if (c2 == '\\') {
                        this.pos = i4;
                        int i6 = i4 - i;
                        int i7 = i6 - 1;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max(i6 << 1, 16));
                        }
                        sb.append(cArr, i, i7);
                        sb.append(zzrh());
                        break;
                    }
                    if (c2 == '\n') {
                        this.zzbvi++;
                        this.zzbvj = i4;
                    }
                    i3 = i4;
                } else {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i3 - i) << 1, 16));
                    }
                    sb.append(cArr, i, i3 - i);
                    this.pos = i3;
                    if (zzcc(1)) {
                        break;
                    }
                    throw zzce("Unterminated string");
                }
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    private final String zzrd() throws IOException {
        String string;
        StringBuilder sb = null;
        int i = 0;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.pos;
                int i4 = i3 + i2;
                int i5 = this.limit;
                char[] cArr = this.zzbvh;
                if (i4 < i5) {
                    char c = cArr[i3 + i2];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        zzre();
                    }
                    i = i2;
                } else if (i2 < cArr.length) {
                    if (!zzcc(i2 + 1)) {
                        i = i2;
                    }
                } else {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(this.zzbvh, this.pos, i2);
                    this.pos += i2;
                    if (!zzcc(1)) {
                    }
                }
                char[] cArr2 = this.zzbvh;
                if (sb == null) {
                    string = new String(cArr2, this.pos, i);
                } else {
                    sb.append(cArr2, this.pos, i);
                    string = sb.toString();
                }
                this.pos += i;
                return string;
            }
        }
    }

    private final void zzg(char c) throws IOException {
        char[] cArr = this.zzbvh;
        while (true) {
            int i = this.pos;
            int i2 = this.limit;
            while (true) {
                if (i < i2) {
                    int i3 = i + 1;
                    char c2 = cArr[i];
                    if (c2 == c) {
                        this.pos = i3;
                        return;
                    }
                    if (c2 == '\\') {
                        this.pos = i3;
                        zzrh();
                        break;
                    } else {
                        if (c2 == '\n') {
                            this.zzbvi++;
                            this.zzbvj = i3;
                        }
                        i = i3;
                    }
                } else {
                    this.pos = i;
                    if (!zzcc(1)) {
                        throw zzce("Unterminated string");
                    }
                    break;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zzbvk = 0;
        this.zzbvo[0] = 8;
        this.zzbvp = 1;
        this.in.close();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:61:0x009d. Please report as an issue. */
    public final void skipValue() throws IOException {
        int i = 0;
        do {
            int iZzrc = this.zzbvk;
            if (iZzrc == 0) {
                iZzrc = zzrc();
            }
            if (iZzrc == 3) {
                zzcb(1);
            } else {
                if (iZzrc == 1) {
                    zzcb(3);
                } else if (iZzrc == 4 || iZzrc == 2) {
                    this.zzbvp--;
                    i--;
                } else if (iZzrc == 14 || iZzrc == 10) {
                    while (true) {
                        int i2 = 0;
                        while (true) {
                            int i3 = this.pos;
                            if (i3 + i2 < this.limit) {
                                char c = this.zzbvh[i3 + i2];
                                if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                                    if (c != '#') {
                                        if (c != ',') {
                                            if (c != '/' && c != '=') {
                                                if (c != '{' && c != '}' && c != ':') {
                                                    if (c != ';') {
                                                        switch (c) {
                                                            case '[':
                                                            case ']':
                                                                break;
                                                            case '\\':
                                                                break;
                                                            default:
                                                                i2++;
                                                                break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    zzre();
                                }
                                this.pos += i2;
                            } else {
                                this.pos = i3 + i2;
                                if (!zzcc(1)) {
                                }
                            }
                        }
                    }
                } else if (iZzrc == 8 || iZzrc == 12) {
                    zzg('\'');
                } else if (iZzrc == 9 || iZzrc == 13) {
                    zzg('\"');
                } else if (iZzrc == 16) {
                    this.pos += this.zzbvm;
                }
                this.zzbvk = 0;
            }
            i++;
            this.zzbvk = 0;
        } while (i != 0);
        int[] iArr = this.zzbvr;
        int i4 = this.zzbvp;
        int i5 = i4 - 1;
        iArr[i5] = iArr[i5] + 1;
        this.zzbvq[i4 - 1] = AbstractJsonLexerKt.NULL;
    }

    private final void zzcb(int i) {
        int i2 = this.zzbvp;
        int[] iArr = this.zzbvo;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 << 1];
            int[] iArr3 = new int[i2 << 1];
            String[] strArr = new String[i2 << 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.zzbvr, 0, iArr3, 0, this.zzbvp);
            System.arraycopy(this.zzbvq, 0, strArr, 0, this.zzbvp);
            this.zzbvo = iArr2;
            this.zzbvr = iArr3;
            this.zzbvq = strArr;
        }
        int[] iArr4 = this.zzbvo;
        int i3 = this.zzbvp;
        this.zzbvp = i3 + 1;
        iArr4[i3] = i;
    }

    private final boolean zzcc(int i) throws IOException {
        int i2;
        int i3;
        char[] cArr = this.zzbvh;
        int i4 = this.zzbvj;
        int i5 = this.pos;
        this.zzbvj = i4 - i5;
        int i6 = this.limit;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.limit = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.limit = 0;
        }
        this.pos = 0;
        do {
            Reader reader = this.in;
            int i8 = this.limit;
            int i9 = reader.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.limit + i9;
            this.limit = i2;
            if (this.zzbvi == 0 && (i3 = this.zzbvj) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.pos++;
                this.zzbvj = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    private final int zzav(boolean z) throws IOException {
        char[] cArr = this.zzbvh;
        int i = this.pos;
        int i2 = this.limit;
        while (true) {
            if (i == i2) {
                this.pos = i;
                if (!zzcc(1)) {
                    if (!z) {
                        return -1;
                    }
                    throw new EOFException("End of input" + zzrg());
                }
                i = this.pos;
                i2 = this.limit;
            }
            int i3 = i + 1;
            char c = cArr[i];
            if (c == '\n') {
                this.zzbvi++;
                this.zzbvj = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.pos = i3;
                    if (i3 == i2) {
                        this.pos = i;
                        boolean zZzcc = zzcc(2);
                        this.pos++;
                        if (!zZzcc) {
                        }
                        return c;
                    }
                    zzre();
                    int i4 = this.pos;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.pos = i4 + 1;
                        while (true) {
                            if (this.pos + 2 <= this.limit || zzcc(2)) {
                                char[] cArr2 = this.zzbvh;
                                int i5 = this.pos;
                                if (cArr2[i5] != '\n') {
                                    int i6 = 0;
                                    while (true) {
                                        if (i6 < 2) {
                                            if (this.zzbvh[this.pos + i6] != "*/".charAt(i6)) {
                                                break;
                                            }
                                            i6++;
                                        } else {
                                            i = this.pos + 2;
                                            i2 = this.limit;
                                            break;
                                        }
                                    }
                                } else {
                                    this.zzbvi++;
                                    this.zzbvj = i5 + 1;
                                }
                                this.pos++;
                            } else {
                                throw zzce("Unterminated comment");
                            }
                        }
                    } else {
                        if (c2 != '/') {
                            return c;
                        }
                        this.pos = i4 + 1;
                        zzrf();
                        i = this.pos;
                        i2 = this.limit;
                    }
                } else if (c == '#') {
                    this.pos = i3;
                    zzre();
                    zzrf();
                    i = this.pos;
                    i2 = this.limit;
                } else {
                    this.pos = i3;
                    return c;
                }
            }
            i = i3;
        }
    }

    private final void zzre() throws IOException {
        if (!this.zzbvg) {
            throw zzce("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private final void zzrf() throws IOException {
        char c;
        do {
            if (this.pos >= this.limit && !zzcc(1)) {
                return;
            }
            char[] cArr = this.zzbvh;
            int i = this.pos;
            int i2 = i + 1;
            this.pos = i2;
            c = cArr[i];
            if (c == '\n') {
                this.zzbvi++;
                this.zzbvj = i2;
                return;
            }
        } while (c != '\r');
    }

    public final String toString() {
        return getClass().getSimpleName() + zzrg();
    }

    private final String zzrg() {
        int i = this.zzbvi + 1;
        int i2 = (this.pos - this.zzbvj) + 1;
        StringBuilder sb = new StringBuilder(" at line ");
        sb.append(i);
        sb.append(" column ");
        sb.append(i2);
        sb.append(" path ");
        StringBuilder sb2 = new StringBuilder("$");
        int i3 = this.zzbvp;
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = this.zzbvo[i4];
            if (i5 == 1 || i5 == 2) {
                sb2.append(AbstractJsonLexerKt.BEGIN_LIST);
                sb2.append(this.zzbvr[i4]);
                sb2.append(AbstractJsonLexerKt.END_LIST);
            } else if (i5 == 3 || i5 == 4 || i5 == 5) {
                sb2.append('.');
                String str = this.zzbvq[i4];
                if (str != null) {
                    sb2.append(str);
                }
            }
        }
        sb.append(sb2.toString());
        return sb.toString();
    }

    private final char zzrh() throws IOException {
        int i;
        if (this.pos == this.limit && !zzcc(1)) {
            throw zzce("Unterminated escape sequence");
        }
        char[] cArr = this.zzbvh;
        int i2 = this.pos;
        int i3 = i2 + 1;
        this.pos = i3;
        char c = cArr[i2];
        if (c == '\n') {
            this.zzbvi++;
            this.zzbvj = i3;
            return c;
        }
        if (c == '\"' || c == '\'' || c == '/' || c == '\\') {
            return c;
        }
        if (c == 'b') {
            return '\b';
        }
        if (c == 'f') {
            return '\f';
        }
        if (c == 'n') {
            return '\n';
        }
        if (c == 'r') {
            return '\r';
        }
        if (c == 't') {
            return '\t';
        }
        if (c == 'u') {
            if (i2 + 5 > this.limit && !zzcc(4)) {
                throw zzce("Unterminated escape sequence");
            }
            int i4 = this.pos;
            int i5 = i4 + 4;
            char c2 = 0;
            while (i4 < i5) {
                char c3 = this.zzbvh[i4];
                char c4 = (char) (c2 << 4);
                if (c3 >= '0' && c3 <= '9') {
                    i = c3 - '0';
                } else if (c3 >= 'a' && c3 <= 'f') {
                    i = c3 - 'W';
                } else {
                    if (c3 < 'A' || c3 > 'F') {
                        throw new NumberFormatException("\\u".concat(new String(this.zzbvh, this.pos, 4)));
                    }
                    i = c3 - '7';
                }
                c2 = (char) (c4 + i);
                i4++;
            }
            this.pos += 4;
            return c2;
        }
        throw zzce("Invalid escape sequence");
    }

    private final IOException zzce(String str) throws IOException {
        throw new zztd(str + zzrg());
    }

    static {
        zzta.zzbvs = new zztc();
    }
}
