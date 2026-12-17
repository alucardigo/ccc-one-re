package org.hildan.krossbow.stomp.charsets;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CharsetsJvm.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\b\u001a\u00060\u0001j\u0002`\t*\u00020\nH\u0000\u001a\u0018\u0010\u000b\u001a\u00020\f*\u00060\u0003j\u0002`\r2\u0006\u0010\u000e\u001a\u00020\nH\u0000\u001a\u0018\u0010\u000f\u001a\u00020\n*\u00060\u0005j\u0002`\u00102\u0006\u0010\u0011\u001a\u00020\fH\u0000*\n\u0010\u0000\"\u00020\u00012\u00020\u0001*\n\u0010\u0002\"\u00020\u00032\u00020\u0003*\n\u0010\u0004\"\u00020\u00052\u00020\u0005*\n\u0010\u0006\"\u00020\u00072\u00020\u0007¨\u0006\u0012"}, d2 = {"Charset", "Ljava/nio/charset/Charset;", "CharsetEncoder", "Ljava/nio/charset/CharsetEncoder;", "CharsetDecoder", "Ljava/nio/charset/CharsetDecoder;", "Charsets", "Lkotlin/text/Charsets;", "toCharset", "Lorg/hildan/krossbow/stomp/charsets/Charset;", "", "encode", "", "Lorg/hildan/krossbow/stomp/charsets/CharsetEncoder;", "input", "decode", "Lorg/hildan/krossbow/stomp/charsets/CharsetDecoder;", "bytes", "FrameworkStompClient"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CharsetsJvmKt {
    public static final Charset toCharset(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Charset charsetForName = Charset.forName(str);
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        return charsetForName;
    }

    public static final byte[] encode(CharsetEncoder charsetEncoder, String input) {
        Intrinsics.checkNotNullParameter(charsetEncoder, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        byte[] bytes = input.getBytes(charsetEncoder.charset());
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    public static final String decode(CharsetDecoder charsetDecoder, byte[] bytes) throws CharacterCodingException {
        Intrinsics.checkNotNullParameter(charsetDecoder, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        charsetDecoder.decode(ByteBuffer.wrap(bytes));
        return "";
    }
}
