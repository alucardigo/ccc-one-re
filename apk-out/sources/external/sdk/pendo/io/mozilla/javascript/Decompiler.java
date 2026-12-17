package external.sdk.pendo.io.mozilla.javascript;

import com.squareup.otto.Bus;
import java.math.BigInteger;
import kotlinx.io.files.FileSystemKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes9.dex */
public class Decompiler {
    public static final int CASE_GAP_PROP = 3;
    private static final int FUNCTION_END = 175;
    public static final int INDENT_GAP_PROP = 2;
    public static final int INITIAL_INDENT_PROP = 1;
    public static final int ONLY_BODY_FLAG = 1;
    public static final int TO_SOURCE_FLAG = 2;
    private static final boolean printSource = false;
    private char[] sourceBuffer = new char[128];
    private int sourceTop;

    private void append(char c) {
        int i = this.sourceTop;
        if (i == this.sourceBuffer.length) {
            increaseSourceCapacity(i + 1);
        }
        char[] cArr = this.sourceBuffer;
        int i2 = this.sourceTop;
        cArr[i2] = c;
        this.sourceTop = i2 + 1;
    }

    private void appendString(String str) {
        int length = str.length();
        int i = this.sourceTop + (length >= 32768 ? 2 : 1) + length;
        if (i > this.sourceBuffer.length) {
            increaseSourceCapacity(i);
        }
        if (length >= 32768) {
            char[] cArr = this.sourceBuffer;
            int i2 = this.sourceTop;
            cArr[i2] = (char) (32768 | (length >>> 16));
            this.sourceTop = i2 + 1;
        }
        char[] cArr2 = this.sourceBuffer;
        int i3 = this.sourceTop;
        cArr2[i3] = (char) length;
        int i4 = i3 + 1;
        this.sourceTop = i4;
        str.getChars(0, length, cArr2, i4);
        this.sourceTop = i;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0169 A[PHI: r5 r6 r17
  0x0169: PHI (r5v17 int) = (r5v1 int), (r5v1 int), (r5v22 int), (r5v1 int), (r5v1 int) binds: [B:212:0x0336, B:123:0x0196, B:113:0x0168, B:150:0x0215, B:147:0x0208] A[DONT_GENERATE, DONT_INLINE]
  0x0169: PHI (r6v14 char) = (r6v12 char), (r6v51 char), (r6v55 char), (r6v60 char), (r6v60 char) binds: [B:212:0x0336, B:123:0x0196, B:113:0x0168, B:150:0x0215, B:147:0x0208] A[DONT_GENERATE, DONT_INLINE]
  0x0169: PHI (r17v6 int) = (r17v1 int), (r17v1 int), (r17v9 int), (r17v1 int), (r17v1 int) binds: [B:212:0x0336, B:123:0x0196, B:113:0x0168, B:150:0x0215, B:147:0x0208] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:115:0x016d  */
    /* JADX WARN: Code duplicated, block: B:170:0x0266  */
    /* JADX WARN: Code duplicated, block: B:172:0x026c  */
    /* JADX WARN: Code duplicated, block: B:174:0x0274  */
    /* JADX WARN: Code duplicated, block: B:217:0x0347 A[PHI: r5 r6 r13 r17
  0x0347: PHI (r5v15 int) = 
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v18 int)
  (r5v1 int)
  (r5v21 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
 binds: [B:216:0x0345, B:212:0x0336, B:204:0x0308, B:183:0x02a7, B:123:0x0196, B:115:0x016d, B:111:0x0164, B:103:0x014e, B:100:0x0141, B:129:0x01b4, B:150:0x0215, B:147:0x0208, B:175:0x0277] A[DONT_GENERATE, DONT_INLINE]
  0x0347: PHI (r6v11 char) = 
  (r6v10 char)
  (r6v12 char)
  (r6v24 char)
  (r6v49 char)
  (r6v51 char)
  (r6v55 char)
  (r6v55 char)
  (r6v55 char)
  (r6v56 char)
  (r6v60 char)
  (r6v60 char)
  (r6v60 char)
  (r6v60 char)
 binds: [B:216:0x0345, B:212:0x0336, B:204:0x0308, B:183:0x02a7, B:123:0x0196, B:115:0x016d, B:111:0x0164, B:103:0x014e, B:100:0x0141, B:129:0x01b4, B:150:0x0215, B:147:0x0208, B:175:0x0277] A[DONT_GENERATE, DONT_INLINE]
  0x0347: PHI (r13v8 int) = 
  (r13v3 int)
  (r13v3 int)
  (r13v3 int)
  (r13v3 int)
  (r13v3 int)
  (r13v3 int)
  (r13v3 int)
  (r13v3 int)
  (r13v3 int)
  (r13v14 int)
  (r13v3 int)
  (r13v3 int)
  (r13v16 int)
 binds: [B:216:0x0345, B:212:0x0336, B:204:0x0308, B:183:0x02a7, B:123:0x0196, B:115:0x016d, B:111:0x0164, B:103:0x014e, B:100:0x0141, B:129:0x01b4, B:150:0x0215, B:147:0x0208, B:175:0x0277] A[DONT_GENERATE, DONT_INLINE]
  0x0347: PHI (r17v4 int) = 
  (r17v1 int)
  (r17v1 int)
  (r17v1 int)
  (r17v7 int)
  (r17v1 int)
  (r17v9 int)
  (r17v9 int)
  (r17v9 int)
  (r17v1 int)
  (r17v1 int)
  (r17v1 int)
  (r17v1 int)
  (r17v1 int)
 binds: [B:216:0x0345, B:212:0x0336, B:204:0x0308, B:183:0x02a7, B:123:0x0196, B:115:0x016d, B:111:0x0164, B:103:0x014e, B:100:0x0141, B:129:0x01b4, B:150:0x0215, B:147:0x0208, B:175:0x0277] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Instruction removed from duplicated block: B:170:0x0266, please report this as an issue */
    public static String decompile(String str, int i, UintMap uintMap) {
        byte bCharAt;
        int iPrintSourceBigInt;
        char c;
        char c2;
        String str2;
        int i2;
        boolean z;
        char c3;
        String str3;
        char c4;
        String str4;
        String str5;
        int length = str.length();
        if (length == 0) {
            return "";
        }
        boolean z2 = true;
        int i3 = uintMap.getInt(1, 0);
        if (i3 < 0) {
            throw new IllegalArgumentException();
        }
        char c5 = 4;
        int i4 = uintMap.getInt(2, 4);
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
        int i5 = uintMap.getInt(3, 2);
        if (i5 < 0) {
            throw new IllegalArgumentException();
        }
        StringBuilder sb = new StringBuilder();
        boolean z3 = (i & 1) != 0;
        boolean z4 = (i & 2) != 0;
        if (str.charAt(0) == 140) {
            bCharAt = -1;
            iPrintSourceBigInt = 1;
        } else {
            bCharAt = str.charAt(1);
            iPrintSourceBigInt = 0;
        }
        if (!z4) {
            sb.append('\n');
            for (int i6 = 0; i6 < i3; i6++) {
                sb.append(' ');
            }
        } else if (bCharAt == 2) {
            sb.append('(');
        }
        boolean z5 = false;
        int i7 = 0;
        while (iPrintSourceBigInt < length) {
            char cCharAt = str.charAt(iPrintSourceBigInt);
            if (cCharAt == '4') {
                z2 = z2;
                c = '(';
                c2 = ' ';
                str2 = " in ";
            } else if (cCharAt == '5') {
                z2 = z2;
                c = '(';
                c2 = ' ';
                str2 = " instanceof ";
            } else if (cCharAt == 147) {
                z2 = z2;
                c = '(';
                c2 = ' ';
                str2 = "..";
            } else if (cCharAt == 148) {
                z2 = z2;
                c = '(';
                c2 = ' ';
                str2 = "::";
            } else if (cCharAt != 150) {
                if (cCharAt == 151) {
                    z2 = z2;
                    c = '(';
                    c2 = ' ';
                    sb.append('@');
                } else if (cCharAt == z2) {
                    c = '(';
                    if (z4) {
                        z2 = z2;
                        c2 = ' ';
                    } else {
                        if (z5) {
                            i2 = i3;
                            z = z2;
                        } else if (z3) {
                            sb.setLength(0);
                            z5 = z2;
                            i2 = i3 - i4;
                            z = false;
                        } else {
                            z5 = z2;
                            i2 = i3;
                            z = z5;
                        }
                        if (z) {
                            sb.append('\n');
                        }
                        int i8 = iPrintSourceBigInt + 1;
                        if (i8 < length) {
                            char cCharAt2 = str.charAt(i8);
                            int i9 = (cCharAt2 == 'w' || cCharAt2 == 'x') ? i4 - i5 : (cCharAt2 == 'Y' || (cCharAt2 == '\'' && str.charAt(getSourceStringEnd(str, iPrintSourceBigInt + 2)) == 'k')) ? i4 : 0;
                            while (true) {
                                c2 = ' ';
                                if (i9 < i2) {
                                    sb.append(' ');
                                    i9++;
                                }
                            }
                        } else {
                            c2 = ' ';
                        }
                        i3 = i2;
                    }
                } else if (cCharAt != c5) {
                    if (cCharAt == '2') {
                        c = '(';
                        str3 = "throw ";
                    } else if (cCharAt == 'C') {
                        c = '(';
                        str3 = ": ";
                    } else if (cCharAt == 'I') {
                        c = '(';
                        str3 = "yield ";
                    } else if (cCharAt == 'K') {
                        c = '(';
                        str3 = " ** ";
                    } else if (cCharAt == 164) {
                        c = '(';
                        str3 = "debugger;\n";
                    } else if (cCharAt != 174) {
                        if (cCharAt != FUNCTION_END) {
                            switch (cCharAt) {
                                case '\t':
                                    c = '(';
                                    str3 = " | ";
                                    break;
                                case '\n':
                                    c = '(';
                                    str3 = " ^ ";
                                    break;
                                case 11:
                                    c = '(';
                                    str3 = " & ";
                                    break;
                                case '\f':
                                    c = '(';
                                    str3 = " == ";
                                    break;
                                case '\r':
                                    c = '(';
                                    str3 = " != ";
                                    break;
                                case 14:
                                    c = '(';
                                    str3 = " < ";
                                    break;
                                case 15:
                                    c = '(';
                                    str3 = " <= ";
                                    break;
                                case 16:
                                    c = '(';
                                    str3 = " > ";
                                    break;
                                case 17:
                                    c = '(';
                                    str3 = " >= ";
                                    break;
                                case 18:
                                    c = '(';
                                    str3 = " << ";
                                    break;
                                case 19:
                                    c = '(';
                                    str3 = " >> ";
                                    break;
                                case 20:
                                    c = '(';
                                    str3 = " >>> ";
                                    break;
                                case 21:
                                    c = '(';
                                    str3 = " + ";
                                    break;
                                case 22:
                                    c = '(';
                                    str3 = " - ";
                                    break;
                                case 23:
                                    c = '(';
                                    str3 = " * ";
                                    break;
                                case 24:
                                    c = '(';
                                    str3 = " / ";
                                    break;
                                case 25:
                                    c = '(';
                                    str3 = " % ";
                                    break;
                                case 26:
                                    c = '(';
                                    c4 = '!';
                                    sb.append(c4);
                                    z2 = z2;
                                    c2 = ' ';
                                    break;
                                case 27:
                                    c = '(';
                                    c4 = '~';
                                    sb.append(c4);
                                    z2 = z2;
                                    c2 = ' ';
                                    break;
                                case 28:
                                    c = '(';
                                    c4 = '+';
                                    sb.append(c4);
                                    z2 = z2;
                                    c2 = ' ';
                                    break;
                                case 29:
                                    c = '(';
                                    c4 = '-';
                                    sb.append(c4);
                                    z2 = z2;
                                    c2 = ' ';
                                    break;
                                case 30:
                                    c = '(';
                                    str3 = "new ";
                                    break;
                                case 31:
                                    c = '(';
                                    str3 = "delete ";
                                    break;
                                case ' ':
                                    c = '(';
                                    str3 = "typeof ";
                                    break;
                                default:
                                    switch (cCharAt) {
                                        case '\'':
                                        case '0':
                                            c = '(';
                                            iPrintSourceBigInt = printSourceString(str, iPrintSourceBigInt + 1, false, sb);
                                            c5 = 4;
                                            break;
                                        case '(':
                                            iPrintSourceBigInt = printSourceNumber(str, iPrintSourceBigInt + 1, sb);
                                            c5 = 4;
                                            break;
                                        case ')':
                                            iPrintSourceBigInt = printSourceString(str, iPrintSourceBigInt + 1, z2, sb);
                                            c5 = 4;
                                            break;
                                        case '*':
                                            str4 = AbstractJsonLexerKt.NULL;
                                            z2 = z2;
                                            str2 = str4;
                                            c = '(';
                                            c2 = ' ';
                                            break;
                                        case '+':
                                            str4 = "this";
                                            z2 = z2;
                                            str2 = str4;
                                            c = '(';
                                            c2 = ' ';
                                            break;
                                        case ',':
                                            str4 = "false";
                                            z2 = z2;
                                            str2 = str4;
                                            c = '(';
                                            c2 = ' ';
                                            break;
                                        case '-':
                                            str4 = "true";
                                            z2 = z2;
                                            str2 = str4;
                                            c = '(';
                                            c2 = ' ';
                                            break;
                                        case '.':
                                            str4 = " === ";
                                            z2 = z2;
                                            str2 = str4;
                                            c = '(';
                                            c2 = ' ';
                                            break;
                                        case '/':
                                            str4 = " !== ";
                                            z2 = z2;
                                            str2 = str4;
                                            c = '(';
                                            c2 = ' ';
                                            break;
                                        default:
                                            switch (cCharAt) {
                                                case 'S':
                                                    c = '(';
                                                    iPrintSourceBigInt = printSourceBigInt(str, iPrintSourceBigInt + 1, sb);
                                                    c5 = 4;
                                                    break;
                                                case 'T':
                                                    c = '(';
                                                    str3 = "try ";
                                                    break;
                                                case 'U':
                                                    c = '(';
                                                    sb.append(';');
                                                    if (z2 != getNext(str, length, iPrintSourceBigInt)) {
                                                        c3 = ' ';
                                                        sb.append(c3);
                                                        z2 = z2;
                                                        c2 = c3;
                                                    } else {
                                                        z2 = z2;
                                                        c2 = ' ';
                                                    }
                                                    break;
                                                case 'V':
                                                    c = '(';
                                                    c4 = AbstractJsonLexerKt.BEGIN_LIST;
                                                    sb.append(c4);
                                                    z2 = z2;
                                                    c2 = ' ';
                                                    break;
                                                case 'W':
                                                    c = '(';
                                                    c4 = AbstractJsonLexerKt.END_LIST;
                                                    sb.append(c4);
                                                    z2 = z2;
                                                    c2 = ' ';
                                                    break;
                                                case 'X':
                                                    c = '(';
                                                    i7++;
                                                    if (z2 == getNext(str, length, iPrintSourceBigInt)) {
                                                        i3 += i4;
                                                    }
                                                    c4 = AbstractJsonLexerKt.BEGIN_OBJ;
                                                    sb.append(c4);
                                                    z2 = z2;
                                                    c2 = ' ';
                                                    break;
                                                case 'Y':
                                                    c = '(';
                                                    i7--;
                                                    if (!z3 || i7 != 0) {
                                                        sb.append(AbstractJsonLexerKt.END_OBJ);
                                                        int next = getNext(str, length, iPrintSourceBigInt);
                                                        if (next == z2) {
                                                            i3 -= i4;
                                                        } else if (next == 117 || next == 121) {
                                                            i3 -= i4;
                                                            c3 = ' ';
                                                            sb.append(c3);
                                                            z2 = z2;
                                                            c2 = c3;
                                                        } else if (next == FUNCTION_END) {
                                                            i3 -= i4;
                                                        }
                                                    }
                                                    z2 = z2;
                                                    c2 = ' ';
                                                    break;
                                                case 'Z':
                                                    c = '(';
                                                    sb.append('(');
                                                    z2 = z2;
                                                    c2 = ' ';
                                                    break;
                                                case '[':
                                                    sb.append(')');
                                                    if (88 == getNext(str, length, iPrintSourceBigInt)) {
                                                        c3 = ' ';
                                                        c = '(';
                                                        sb.append(c3);
                                                        z2 = z2;
                                                        c2 = c3;
                                                    }
                                                    break;
                                                case '\\':
                                                    str4 = ", ";
                                                    z2 = z2;
                                                    str2 = str4;
                                                    c = '(';
                                                    c2 = ' ';
                                                    break;
                                                case ']':
                                                    str4 = " = ";
                                                    z2 = z2;
                                                    str2 = str4;
                                                    c = '(';
                                                    c2 = ' ';
                                                    break;
                                                case '^':
                                                    str4 = " |= ";
                                                    z2 = z2;
                                                    str2 = str4;
                                                    c = '(';
                                                    c2 = ' ';
                                                    break;
                                                case '_':
                                                    str4 = " ^= ";
                                                    z2 = z2;
                                                    str2 = str4;
                                                    c = '(';
                                                    c2 = ' ';
                                                    break;
                                                case '`':
                                                    str4 = " &= ";
                                                    z2 = z2;
                                                    str2 = str4;
                                                    c = '(';
                                                    c2 = ' ';
                                                    break;
                                                case 'a':
                                                    str4 = " <<= ";
                                                    z2 = z2;
                                                    str2 = str4;
                                                    c = '(';
                                                    c2 = ' ';
                                                    break;
                                                case 'b':
                                                    str4 = " >>= ";
                                                    z2 = z2;
                                                    str2 = str4;
                                                    c = '(';
                                                    c2 = ' ';
                                                    break;
                                                case 'c':
                                                    str4 = " >>>= ";
                                                    z2 = z2;
                                                    str2 = str4;
                                                    c = '(';
                                                    c2 = ' ';
                                                    break;
                                                case 'd':
                                                    str4 = " += ";
                                                    z2 = z2;
                                                    str2 = str4;
                                                    c = '(';
                                                    c2 = ' ';
                                                    break;
                                                case 'e':
                                                    str4 = " -= ";
                                                    z2 = z2;
                                                    str2 = str4;
                                                    c = '(';
                                                    c2 = ' ';
                                                    break;
                                                case 'f':
                                                    str4 = " *= ";
                                                    z2 = z2;
                                                    str2 = str4;
                                                    c = '(';
                                                    c2 = ' ';
                                                    break;
                                                case 'g':
                                                    str4 = " /= ";
                                                    z2 = z2;
                                                    str2 = str4;
                                                    c = '(';
                                                    c2 = ' ';
                                                    break;
                                                case 'h':
                                                    str4 = " %= ";
                                                    z2 = z2;
                                                    str2 = str4;
                                                    c = '(';
                                                    c2 = ' ';
                                                    break;
                                                default:
                                                    c = '(';
                                                    switch (cCharAt) {
                                                        case 'j':
                                                            str3 = " ? ";
                                                            break;
                                                        case 'k':
                                                            if (z2 == getNext(str, length, iPrintSourceBigInt)) {
                                                                c4 = AbstractJsonLexerKt.COLON;
                                                                sb.append(c4);
                                                                z2 = z2;
                                                                c2 = ' ';
                                                            } else {
                                                                str3 = " : ";
                                                            }
                                                            break;
                                                        case 'l':
                                                            str3 = " || ";
                                                            break;
                                                        case 'm':
                                                            str3 = " && ";
                                                            break;
                                                        case 'n':
                                                            str3 = "++";
                                                            break;
                                                        case 'o':
                                                            str3 = "--";
                                                            break;
                                                        case 'p':
                                                            c4 = '.';
                                                            sb.append(c4);
                                                            z2 = z2;
                                                            c2 = ' ';
                                                            break;
                                                        case 'q':
                                                            int i10 = iPrintSourceBigInt + 1;
                                                            if (str.charAt(i10) == 23) {
                                                                sb.append("function* ");
                                                                iPrintSourceBigInt += 2;
                                                                z2 = z2;
                                                                c2 = ' ';
                                                            } else {
                                                                iPrintSourceBigInt = i10;
                                                                str2 = "function ";
                                                                c2 = ' ';
                                                            }
                                                            break;
                                                        default:
                                                            switch (cCharAt) {
                                                                case 't':
                                                                    str3 = "if ";
                                                                    break;
                                                                case 'u':
                                                                    str3 = "else ";
                                                                    break;
                                                                case 'v':
                                                                    str3 = "switch ";
                                                                    break;
                                                                case 'w':
                                                                    str3 = "case ";
                                                                    break;
                                                                case 'x':
                                                                    str3 = Bus.DEFAULT_IDENTIFIER;
                                                                    break;
                                                                case 'y':
                                                                    str3 = "while ";
                                                                    break;
                                                                case 'z':
                                                                    str3 = "do ";
                                                                    break;
                                                                case '{':
                                                                    str3 = "for ";
                                                                    break;
                                                                case '|':
                                                                    sb.append("break");
                                                                    if (39 == getNext(str, length, iPrintSourceBigInt)) {
                                                                        c3 = ' ';
                                                                        sb.append(c3);
                                                                        z2 = z2;
                                                                        c2 = c3;
                                                                    } else {
                                                                        z2 = z2;
                                                                        c2 = ' ';
                                                                    }
                                                                    break;
                                                                case '}':
                                                                    sb.append("continue");
                                                                    if (39 == getNext(str, length, iPrintSourceBigInt)) {
                                                                        c3 = ' ';
                                                                        sb.append(c3);
                                                                        z2 = z2;
                                                                        c2 = c3;
                                                                    } else {
                                                                        z2 = z2;
                                                                        c2 = ' ';
                                                                    }
                                                                    break;
                                                                case '~':
                                                                    str3 = "var ";
                                                                    break;
                                                                case 127:
                                                                    str3 = "with ";
                                                                    break;
                                                                case 128:
                                                                    str3 = "catch ";
                                                                    break;
                                                                case 129:
                                                                    str3 = "finally ";
                                                                    break;
                                                                case 130:
                                                                    str3 = "void ";
                                                                    break;
                                                                default:
                                                                    switch (cCharAt) {
                                                                        case 155:
                                                                        case 156:
                                                                            if (str.charAt(iPrintSourceBigInt) == 155) {
                                                                                str5 = str.charAt(iPrintSourceBigInt) == 156 ? "set " : "get ";
                                                                                iPrintSourceBigInt = printSourceString(str, iPrintSourceBigInt + 2, false, sb) + 1;
                                                                                z2 = z2;
                                                                                c2 = ' ';
                                                                                break;
                                                                            }
                                                                            sb.append(str5);
                                                                            iPrintSourceBigInt = printSourceString(str, iPrintSourceBigInt + 2, false, sb) + 1;
                                                                            z2 = z2;
                                                                            c2 = ' ';
                                                                            break;
                                                                        case 157:
                                                                            str3 = "let ";
                                                                            break;
                                                                        case 158:
                                                                            str3 = "const ";
                                                                            break;
                                                                        default:
                                                                            switch (cCharAt) {
                                                                                case Token.METHOD /* 167 */:
                                                                                    if (str.charAt(iPrintSourceBigInt) == 155) {
                                                                                        if (str.charAt(iPrintSourceBigInt) == 156) {
                                                                                        }
                                                                                        iPrintSourceBigInt = printSourceString(str, iPrintSourceBigInt + 2, false, sb) + 1;
                                                                                        z2 = z2;
                                                                                        c2 = ' ';
                                                                                        break;
                                                                                    }
                                                                                    sb.append(str5);
                                                                                    iPrintSourceBigInt = printSourceString(str, iPrintSourceBigInt + 2, false, sb) + 1;
                                                                                    z2 = z2;
                                                                                    c2 = ' ';
                                                                                    break;
                                                                                case Token.ARROW /* 168 */:
                                                                                    str3 = " => ";
                                                                                    break;
                                                                                case Token.YIELD_STAR /* 169 */:
                                                                                    str3 = "yield *";
                                                                                    break;
                                                                                case 170:
                                                                                    str3 = "`";
                                                                                    break;
                                                                                case Token.TEMPLATE_CHARS /* 171 */:
                                                                                    iPrintSourceBigInt = printSourceString(str, iPrintSourceBigInt + 1, false, sb);
                                                                                    c5 = 4;
                                                                                    break;
                                                                                case Token.TEMPLATE_LITERAL_SUBST /* 172 */:
                                                                                    str3 = "${";
                                                                                    break;
                                                                                default:
                                                                                    throw new RuntimeException("Token: " + Token.name(str.charAt(iPrintSourceBigInt)));
                                                                            }
                                                                            break;
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                        }
                        c = '(';
                        z2 = z2;
                        c2 = ' ';
                    } else {
                        c = '(';
                        str3 = "...";
                    }
                    str2 = str3;
                    c2 = ' ';
                } else {
                    c = '(';
                    sb.append("return");
                    if (85 != getNext(str, length, iPrintSourceBigInt)) {
                        c3 = ' ';
                        sb.append(c3);
                        z2 = z2;
                        c2 = c3;
                    } else {
                        z2 = z2;
                        c2 = ' ';
                    }
                }
                iPrintSourceBigInt++;
                z2 = z2;
                c5 = 4;
            } else {
                z2 = z2;
                c = '(';
                c2 = ' ';
                str2 = ".(";
            }
            sb.append(str2);
            iPrintSourceBigInt++;
            z2 = z2;
            c5 = 4;
        }
        if (z4) {
            if (bCharAt == 2) {
                sb.append(')');
            }
        } else if (!z3) {
            sb.append('\n');
        }
        return sb.toString();
    }

    private static int getNext(String str, int i, int i2) {
        int i3 = i2 + 1;
        if (i3 < i) {
            return str.charAt(i3);
        }
        return 0;
    }

    private static int getSourceStringEnd(String str, int i) {
        return printSourceString(str, i, false, null);
    }

    private void increaseSourceCapacity(int i) {
        if (i <= this.sourceBuffer.length) {
            Kit.codeBug();
        }
        char[] cArr = this.sourceBuffer;
        int length = cArr.length * 2;
        if (length >= i) {
            i = length;
        }
        char[] cArr2 = new char[i];
        System.arraycopy(cArr, 0, cArr2, 0, this.sourceTop);
        this.sourceBuffer = cArr2;
    }

    private static int printSourceBigInt(String str, int i, StringBuilder sb) {
        int iCharAt = str.charAt(i);
        int i2 = i + 1;
        if ((32768 & iCharAt) != 0) {
            iCharAt = ((iCharAt & 32767) << 16) | str.charAt(i2);
            i2 = i + 2;
        }
        if (sb != null) {
            sb.append(str.substring(i2, i2 + iCharAt));
            sb.append('n');
        }
        return i2 + iCharAt;
    }

    private static int printSourceNumber(String str, int i, StringBuilder sb) {
        int i2;
        char cCharAt = str.charAt(i);
        int i3 = i + 1;
        double dLongBitsToDouble = 0.0d;
        if (cCharAt == 'S') {
            dLongBitsToDouble = sb != null ? str.charAt(i3) : 0.0d;
            i2 = i + 2;
        } else {
            if (cCharAt != 'J' && cCharAt != 'D') {
                throw new RuntimeException();
            }
            if (sb != null) {
                long jCharAt = (((long) str.charAt(i3)) << 48) | (((long) str.charAt(i + 2)) << 32) | (((long) str.charAt(i + 3)) << 16) | ((long) str.charAt(i + 4));
                dLongBitsToDouble = cCharAt == 'J' ? jCharAt : Double.longBitsToDouble(jCharAt);
            }
            i2 = i + 5;
        }
        if (sb != null) {
            sb.append(ScriptRuntime.numberToString(dLongBitsToDouble, 10));
        }
        return i2;
    }

    private static int printSourceString(String str, int i, boolean z, StringBuilder sb) {
        int iCharAt = str.charAt(i);
        int i2 = i + 1;
        if ((32768 & iCharAt) != 0) {
            iCharAt = ((iCharAt & 32767) << 16) | str.charAt(i2);
            i2 = i + 2;
        }
        if (sb != null) {
            String strSubstring = str.substring(i2, i2 + iCharAt);
            if (z) {
                sb.append('\"');
                sb.append(ScriptRuntime.escapeString(strSubstring));
                sb.append('\"');
            } else {
                sb.append(strSubstring);
            }
        }
        return i2 + iCharAt;
    }

    private String sourceToString(int i) {
        if (i < 0 || this.sourceTop < i) {
            Kit.codeBug();
        }
        return new String(this.sourceBuffer, i, this.sourceTop - i);
    }

    void addBigInt(BigInteger bigInteger) {
        addToken(83);
        appendString(bigInteger.toString());
    }

    void addEOL(int i) {
        if (i < 0 || i > 174) {
            throw new IllegalArgumentException();
        }
        append((char) i);
        append((char) 1);
    }

    void addName(String str) {
        addToken(39);
        appendString(str);
    }

    void addNumber(double d) {
        char c;
        int i;
        addToken(40);
        long j = (long) d;
        if (j != d) {
            long jDoubleToLongBits = Double.doubleToLongBits(d);
            append('D');
            append((char) (jDoubleToLongBits >> 48));
            append((char) (jDoubleToLongBits >> 32));
            append((char) (jDoubleToLongBits >> 16));
            i = (int) jDoubleToLongBits;
        } else {
            if (j < 0) {
                Kit.codeBug();
            }
            if (j <= WebSocketProtocol.PAYLOAD_SHORT_MAX) {
                c = 'S';
            } else {
                append('J');
                append((char) (j >> 48));
                append((char) (j >> 32));
                c = (char) (j >> 16);
            }
            append(c);
            i = (int) j;
        }
        append((char) i);
    }

    void addRegexp(String str, String str2) {
        addToken(48);
        appendString("/" + str + FileSystemKt.UnixPathSeparator + str2);
    }

    void addString(String str) {
        addToken(41);
        appendString(str);
    }

    void addTemplateLiteral(String str) {
        addToken(Token.TEMPLATE_CHARS);
        appendString(str);
    }

    void addToken(int i) {
        if (i < 0 || i > 174) {
            throw new IllegalArgumentException();
        }
        append((char) i);
    }

    int getCurrentOffset() {
        return this.sourceTop;
    }

    String getEncodedSource() {
        return sourceToString(0);
    }

    int markFunctionEnd(int i) {
        int currentOffset = getCurrentOffset();
        append((char) 175);
        return currentOffset;
    }

    @Deprecated
    int markFunctionStart(int i) {
        return markFunctionStart(i, false);
    }

    int markFunctionStart(int i, boolean z) {
        int currentOffset = getCurrentOffset();
        if (i != 4) {
            addToken(113);
            if (z) {
                addToken(23);
            }
            append((char) i);
        }
        return currentOffset;
    }
}
