package com.cccis.cccone.xrfmobile.core.encoding;

import io.ktor.util.date.GMTDateParser;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.io.files.FileSystemKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import sdk.pendo.io.models.SessionDataKt;

/* JADX INFO: compiled from: Base64.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006J\n\u0010\u0007\u001a\u00020\u0006*\u00020\u0005R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/encoding/Base64;", "", "<init>", "()V", "encodeToBase64", "", "", "decodeFromBase64", "encoder", "Lcom/cccis/cccone/xrfmobile/core/encoding/Base64$Encoder;", "decoder", "Lcom/cccis/cccone/xrfmobile/core/encoding/Base64$Decoder;", "Encoder", "Decoder", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Base64 {
    public static final Base64 INSTANCE = new Base64();
    private static final Encoder encoder = new Encoder(null, -1, true);
    private static final Decoder decoder = new Decoder();

    private Base64() {
    }

    public final String encodeToBase64(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return StringsKt.decodeToString(encoder.encode(bArr));
    }

    public final byte[] decodeFromBase64(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return decoder.decode(StringsKt.encodeToByteArray(str));
    }

    /* JADX INFO: compiled from: Base64.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B#\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J\u000e\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003J0\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J(\u0010\u0014\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0003H\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/encoding/Base64$Encoder;", "", "newline", "", "linemax", "", "doPadding", "", "<init>", "([BIZ)V", "outLength", "srclen", "encode", "src", "encodeBlock", "", "sp", "sl", "dst", "dp", "encode0", DebugKt.DEBUG_PROPERTY_VALUE_OFF, "end", "Companion", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Encoder {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final char[] toBase64 = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', GMTDateParser.MONTH, 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', GMTDateParser.YEAR, 'Z', 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f', 'g', GMTDateParser.HOURS, 'i', 'j', 'k', 'l', GMTDateParser.MINUTES, 'n', 'o', 'p', 'q', 'r', GMTDateParser.SECONDS, 't', AbstractJsonLexerKt.UNICODE_ESC, 'v', 'w', 'x', 'y', GMTDateParser.ZONE, '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', FileSystemKt.UnixPathSeparator};
        private static final char[] toBase64URL = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', GMTDateParser.MONTH, 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', GMTDateParser.YEAR, 'Z', 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f', 'g', GMTDateParser.HOURS, 'i', 'j', 'k', 'l', GMTDateParser.MINUTES, 'n', 'o', 'p', 'q', 'r', GMTDateParser.SECONDS, 't', AbstractJsonLexerKt.UNICODE_ESC, 'v', 'w', 'x', 'y', GMTDateParser.ZONE, '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '-', SessionDataKt.UNDERSCORE};
        private final boolean doPadding;
        private final int linemax;
        private final byte[] newline;

        public Encoder(byte[] bArr, int i, boolean z) {
            this.newline = bArr;
            this.linemax = i;
            this.doPadding = z;
        }

        private final int outLength(int srclen) {
            int i;
            if (this.doPadding) {
                i = ((srclen + 2) / 3) * 4;
            } else {
                int i2 = srclen % 3;
                i = ((srclen / 3) * 4) + (i2 == 0 ? 0 : i2 + 1);
            }
            int i3 = this.linemax;
            if (i3 <= 0) {
                return i;
            }
            byte[] bArr = this.newline;
            Intrinsics.checkNotNull(bArr);
            return i + (((i - 1) / i3) * bArr.length);
        }

        public final byte[] encode(byte[] src) {
            Intrinsics.checkNotNullParameter(src, "src");
            int iOutLength = outLength(src.length);
            byte[] bArr = new byte[iOutLength];
            int iEncode0 = encode0(src, 0, src.length, bArr);
            if (iEncode0 == iOutLength) {
                return bArr;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, iEncode0);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            return bArrCopyOf;
        }

        private final void encodeBlock(byte[] src, int sp, int sl, byte[] dst, int dp) {
            while (sp < sl) {
                int i = sp + 2;
                int i2 = ((src[sp + 1] & 255) << 8) | ((src[sp] & 255) << 16);
                sp += 3;
                int i3 = i2 | (src[i] & 255);
                char[] cArr = toBase64;
                dst[dp] = (byte) cArr[(i3 >>> 18) & 63];
                dst[dp + 1] = (byte) cArr[(i3 >>> 12) & 63];
                int i4 = dp + 3;
                dst[dp + 2] = (byte) cArr[(i3 >>> 6) & 63];
                dp += 4;
                dst[i4] = (byte) cArr[i3 & 63];
            }
        }

        private final int encode0(byte[] src, int off, int end, byte[] dst) {
            char[] cArr = toBase64;
            int i = ((end - off) / 3) * 3;
            int i2 = off + i;
            int i3 = this.linemax;
            if (i3 > 0 && i > (i3 / 4) * 3) {
                i = (i3 / 4) * 3;
            }
            int i4 = off;
            int i5 = 0;
            while (i4 < i2) {
                int iMin = Math.min(i4 + i, i2);
                Encoder encoder = this;
                byte[] bArr = src;
                byte[] bArr2 = dst;
                encoder.encodeBlock(bArr, i4, iMin, bArr2, i5);
                int i6 = ((iMin - i4) / 3) * 4;
                i5 += i6;
                if (i6 == encoder.linemax && iMin < end) {
                    byte[] bArr3 = encoder.newline;
                    Intrinsics.checkNotNull(bArr3);
                    int length = bArr3.length;
                    int i7 = 0;
                    while (i7 < length) {
                        bArr2[i5] = bArr3[i7];
                        i7++;
                        i5++;
                    }
                }
                this = encoder;
                src = bArr;
                i4 = iMin;
                dst = bArr2;
            }
            Encoder encoder2 = this;
            byte[] bArr4 = src;
            byte[] bArr5 = dst;
            if (i4 >= end) {
                return i5;
            }
            int i8 = i4 + 1;
            int i9 = bArr4[i4] & 255;
            int i10 = i5 + 1;
            bArr5[i5] = (byte) cArr[i9 >> 2];
            if (i8 == end) {
                int i11 = i5 + 2;
                bArr5[i10] = (byte) cArr[(i9 << 4) & 63];
                if (!encoder2.doPadding) {
                    return i11;
                }
                int i12 = i5 + 3;
                bArr5[i11] = 61;
                int i13 = i5 + 4;
                bArr5[i12] = 61;
                return i13;
            }
            int i14 = bArr4[i8] & 255;
            bArr5[i10] = (byte) cArr[((i9 << 4) & 63) | (i14 >> 4)];
            int i15 = i5 + 3;
            bArr5[i5 + 2] = (byte) cArr[(i14 << 2) & 63];
            if (!encoder2.doPadding) {
                return i15;
            }
            int i16 = i5 + 4;
            bArr5[i15] = 61;
            return i16;
        }

        /* JADX INFO: compiled from: Base64.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/encoding/Base64$Encoder$Companion;", "", "<init>", "()V", "toBase64", "", "getToBase64", "()[C", "toBase64URL", "getToBase64URL$core", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final char[] getToBase64() {
                return Encoder.toBase64;
            }

            public final char[] getToBase64URL$core() {
                return Encoder.toBase64URL;
            }
        }
    }

    /* JADX INFO: compiled from: Base64.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J \u0010\u0007\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0005H\u0002¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/encoding/Base64$Decoder;", "", "<init>", "()V", "decode", "", "src", "outLength", "", "sp", "sl", "decode0", "dst", "Companion", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Decoder {
        private static final int[] fromBase64;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final int[] fromBase64URL = new int[256];

        /* JADX INFO: compiled from: Base64.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/encoding/Base64$Decoder$Companion;", "", "<init>", "()V", "fromBase64", "", "getFromBase64$core", "()[I", "fromBase64URL", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final int[] getFromBase64$core() {
                return Decoder.fromBase64;
            }
        }

        static {
            int[] iArr = new int[256];
            fromBase64 = iArr;
            ArraysKt.fill$default(iArr, -1, 0, 0, 6, (Object) null);
            int length = Encoder.INSTANCE.getToBase64().length;
            for (int i = 0; i < length; i++) {
                fromBase64[Encoder.INSTANCE.getToBase64()[i]] = i;
            }
            fromBase64[61] = -2;
            ArraysKt.fill$default(fromBase64URL, -1, 0, 0, 6, (Object) null);
            int length2 = Encoder.INSTANCE.getToBase64URL$core().length;
            for (int i2 = 0; i2 < length2; i2++) {
                fromBase64URL[Encoder.INSTANCE.getToBase64URL$core()[i2]] = i2;
            }
            fromBase64URL[61] = -2;
        }

        public final byte[] decode(byte[] src) {
            Intrinsics.checkNotNullParameter(src, "src");
            int iOutLength = outLength(src, 0, src.length);
            byte[] bArr = new byte[iOutLength];
            int iDecode0 = decode0(src, 0, src.length, bArr);
            if (iDecode0 == iOutLength) {
                return bArr;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, iDecode0);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            return bArrCopyOf;
        }

        private final int outLength(byte[] src, int sp, int sl) {
            int i;
            int i2 = sl - sp;
            int i3 = 0;
            if (i2 == 0) {
                return 0;
            }
            if (i2 < 2) {
                throw new IllegalArgumentException("Input byte[] should at least have 2 bytes for base64 bytes");
            }
            if (((char) src[sl - 1]) == '=') {
                i3 = ((char) src[sl - 2]) == '=' ? 2 : 1;
            }
            if (i3 == 0 && (i = i2 & 3) != 0) {
                i3 = 4 - i;
            }
            return (((i2 + 3) / 4) * 3) - i3;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0067 A[PHI: r4 r6
  0x0067: PHI (r4v3 int) = (r4v1 int), (r4v1 int), (r4v10 int) binds: [B:5:0x0011, B:7:0x0015, B:14:0x0065] A[DONT_GENERATE, DONT_INLINE]
  0x0067: PHI (r6v6 int) = (r6v1 int), (r6v1 int), (r6v9 int) binds: [B:5:0x0011, B:7:0x0015, B:14:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:19:0x0074  */
        /* JADX WARN: Code duplicated, block: B:20:0x0076 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:21:0x0078  */
        /* JADX WARN: Code duplicated, block: B:23:0x0081  */
        /* JADX WARN: Code duplicated, block: B:24:0x0083  */
        /* JADX WARN: Code duplicated, block: B:25:0x0085 A[DONT_INVERT, PHI: r10
  0x0085: PHI (r10v1 int) = (r10v0 int), (r10v5 int) binds: [B:19:0x0074, B:23:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:26:0x0087  */
        /* JADX WARN: Code duplicated, block: B:30:0x008c  */
        /* JADX WARN: Code duplicated, block: B:32:0x0098  */
        /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:36:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:53:0x0071 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:55:0x00d7 A[SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:32:0x0098, please report this as an issue */
        private final int decode0(byte[] src, int sp, int sl, byte[] dst) {
            int i;
            int i2;
            int i3;
            int[] iArr = fromBase64;
            boolean z = false;
            int i4 = sp;
            int i5 = 0;
            int i6 = 0;
            int i7 = 18;
            while (i4 < sl) {
                if (i7 == 18 && i4 + 4 < sl) {
                    int i8 = ((sl - i4) & (-4)) + i4;
                    while (i4 < i8) {
                        int i9 = iArr[src[i4] & 255];
                        int i10 = iArr[src[i4 + 1] & 255];
                        int i11 = iArr[src[i4 + 2] & 255];
                        int i12 = i4 + 4;
                        int i13 = iArr[src[i4 + 3] & 255];
                        if ((i9 | i10 | i11 | i13) < 0) {
                            break;
                        }
                        int i14 = (i9 << 18) | (i10 << 12) | (i11 << 6) | i13;
                        dst[i5] = (byte) (i14 >> 16);
                        int i15 = i5 + 2;
                        dst[i5 + 1] = (byte) (i14 >> 8);
                        i5 += 3;
                        dst[i15] = (byte) i14;
                        i4 = i12;
                    }
                    if (i4 >= sl) {
                        break;
                    }
                    i = i4 + 1;
                    i2 = iArr[src[i4] & 255];
                    if (i2 < 0) {
                        if (i2 == -2) {
                            String string = Integer.toString(src[i4], CharsKt.checkRadix(16));
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            throw new IllegalArgumentException("Illegal base64 character " + string);
                        }
                        if (i7 != 6) {
                            if (i7 != 18) {
                                z = true;
                            }
                        } else if (i != sl) {
                            i3 = i4 + 2;
                            if (((char) src[i]) == '=') {
                                i = i3;
                                if (i7 != 18) {
                                    z = true;
                                }
                            } else {
                                i = i3;
                            }
                        }
                        i4 = i;
                        if (!z) {
                            break;
                        }
                        throw new IllegalArgumentException("Input byte array has wrong 4-byte ending unit".toString());
                    }
                    i6 |= i2 << i7;
                    i7 -= 6;
                    if (i7 < 0) {
                        dst[i5] = (byte) (i6 >> 16);
                        int i16 = i5 + 2;
                        dst[i5 + 1] = (byte) (i6 >> 8);
                        i5 += 3;
                        dst[i16] = (byte) i6;
                        i6 = 0;
                        i7 = 18;
                    }
                    i4 = i;
                } else {
                    i = i4 + 1;
                    i2 = iArr[src[i4] & 255];
                    if (i2 < 0) {
                        if (i2 == -2) {
                            String string2 = Integer.toString(src[i4], CharsKt.checkRadix(16));
                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                            throw new IllegalArgumentException("Illegal base64 character " + string2);
                        }
                        if (i7 != 6) {
                            if (i7 != 18) {
                                z = true;
                            }
                        } else if (i != sl) {
                            i3 = i4 + 2;
                            if (((char) src[i]) == '=') {
                                i = i3;
                                if (i7 != 18) {
                                    z = true;
                                }
                            } else {
                                i = i3;
                            }
                        }
                        i4 = i;
                        if (!z) {
                            break;
                        }
                        throw new IllegalArgumentException("Input byte array has wrong 4-byte ending unit".toString());
                    }
                    i6 |= i2 << i7;
                    i7 -= 6;
                    if (i7 < 0) {
                        dst[i5] = (byte) (i6 >> 16);
                        int i17 = i5 + 2;
                        dst[i5 + 1] = (byte) (i6 >> 8);
                        i5 += 3;
                        dst[i17] = (byte) i6;
                        i6 = 0;
                        i7 = 18;
                    }
                    i4 = i;
                }
            }
            if (i7 == 0) {
                int i18 = i5 + 1;
                dst[i5] = (byte) (i6 >> 16);
                i5 += 2;
                dst[i18] = (byte) (i6 >> 8);
            } else if (i7 == 6) {
                dst[i5] = (byte) (i6 >> 16);
                i5++;
            } else if (i7 == 12) {
                throw new IllegalArgumentException("Last unit does not have enough valid bits".toString());
            }
            if (i4 >= sl) {
                return i5;
            }
            throw new IllegalArgumentException("Input byte array has incorrect ending byte at " + i4);
        }
    }
}
