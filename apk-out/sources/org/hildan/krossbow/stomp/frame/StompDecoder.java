package org.hildan.krossbow.stomp.frame;

import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okio.Buffer;
import okio.BufferedSource;
import org.hildan.krossbow.stomp.headers.HeaderEscaper;
import org.hildan.krossbow.stomp.headers.StompHeaders;
import org.hildan.krossbow.stomp.headers.StompHeadersKt;

/* JADX INFO: compiled from: StompDecoder.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u00020\u0007*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\f\u0010\u0010\u001a\u00020\u0011*\u00020\rH\u0002J\u0014\u0010\u0012\u001a\u00020\u0013*\u00020\r2\u0006\u0010\u0014\u001a\u00020\u000fH\u0002J\u001a\u0010\u0015\u001a\u00020\u0013*\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0014\u001a\u00020\u000fH\u0002J\u001d\u0010\u0018\u001a\u0004\u0018\u00010\t*\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u001d*\u00020\t2\u0006\u0010\u001e\u001a\u00020\u000fH\u0002J\f\u0010\u001f\u001a\u00020 *\u00020\rH\u0002J\f\u0010!\u001a\u00020 *\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompDecoder;", "", "<init>", "()V", "NULL_BYTE", "", "decode", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "frameBytes", "", "frameText", "", "readStompFrame", "Lokio/BufferedSource;", "isBinary", "", "readStompCommand", "Lorg/hildan/krossbow/stomp/frame/StompCommand;", "readStompHeaders", "Lorg/hildan/krossbow/stomp/headers/StompHeaders;", "shouldUnescapeHeaders", "parseLinesAsStompHeaders", "Lkotlin/sequences/Sequence;", "", "readBodyBytes", "contentLength", "", "(Lokio/BufferedSource;Ljava/lang/Integer;)[B", "toFrameBody", "Lorg/hildan/krossbow/stomp/frame/FrameBody;", "binary", "expectNullOctet", "", "expectOnlyEOLs", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StompDecoder {
    public static final StompDecoder INSTANCE = new StompDecoder();
    private static final byte NULL_BYTE = 0;

    private StompDecoder() {
    }

    public final StompFrame decode(byte[] frameBytes) throws Throwable {
        StompFrame stompFrame;
        Intrinsics.checkNotNullParameter(frameBytes, "frameBytes");
        Buffer buffer = new Buffer();
        Throwable th = null;
        try {
            Buffer buffer2 = buffer;
            buffer2.write(frameBytes);
            stompFrame = INSTANCE.readStompFrame(buffer2, true);
        } catch (Throwable th2) {
            th = th2;
            stompFrame = null;
        }
        try {
            buffer.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            } else {
                ExceptionsKt.addSuppressed(th, th3);
            }
        }
        if (th != null) {
            throw th;
        }
        Intrinsics.checkNotNull(stompFrame);
        return stompFrame;
    }

    public final StompFrame decode(CharSequence frameText) throws Throwable {
        StompFrame stompFrame;
        Intrinsics.checkNotNullParameter(frameText, "frameText");
        Buffer buffer = new Buffer();
        Throwable th = null;
        try {
            Buffer buffer2 = buffer;
            buffer2.writeUtf8(frameText.toString());
            stompFrame = INSTANCE.readStompFrame(buffer2, false);
        } catch (Throwable th2) {
            th = th2;
            stompFrame = null;
        }
        try {
            buffer.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            } else {
                ExceptionsKt.addSuppressed(th, th3);
            }
        }
        if (th != null) {
            throw th;
        }
        Intrinsics.checkNotNull(stompFrame);
        return stompFrame;
    }

    private final StompFrame readStompFrame(BufferedSource bufferedSource, boolean z) throws InvalidStompFrameException {
        try {
            StompCommand stompCommand = readStompCommand(bufferedSource);
            StompHeaders stompHeaders = readStompHeaders(bufferedSource, stompCommand.getSupportsHeaderEscapes());
            byte[] bodyBytes = readBodyBytes(bufferedSource, stompHeaders.getContentLength());
            FrameBody frameBody = bodyBytes != null ? toFrameBody(bodyBytes, z) : null;
            expectNullOctet(bufferedSource);
            expectOnlyEOLs(bufferedSource);
            return StompFrame.INSTANCE.create$FrameworkStompClient(stompCommand, stompHeaders, frameBody);
        } catch (Exception e) {
            throw new InvalidStompFrameException(e);
        }
    }

    private final StompCommand readStompCommand(BufferedSource bufferedSource) throws IOException {
        String utf8Line = bufferedSource.readUtf8Line();
        if (utf8Line == null) {
            throw new IllegalStateException("Missing command in STOMP frame".toString());
        }
        return StompCommand.INSTANCE.parse$FrameworkStompClient(utf8Line);
    }

    private final StompHeaders readStompHeaders(final BufferedSource bufferedSource, boolean z) {
        return parseLinesAsStompHeaders(SequencesKt.takeWhile(SequencesKt.generateSequence(new Function0() { // from class: org.hildan.krossbow.stomp.frame.StompDecoder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return bufferedSource.readUtf8LineStrict();
            }
        }), new Function1() { // from class: org.hildan.krossbow.stomp.frame.StompDecoder$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(StompDecoder.readStompHeaders$lambda$1((String) obj));
            }
        }), z);
    }

    static final boolean readStompHeaders$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.length() > 0;
    }

    private final StompHeaders parseLinesAsStompHeaders(Sequence<String> sequence, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> it = sequence.iterator();
        while (it.hasNext()) {
            List<String> listSplit = StringsKt.split((CharSequence) it.next(), new char[]{AbstractJsonLexerKt.COLON}, false, 2);
            String strUnescape = listSplit.get(0);
            String strUnescape2 = listSplit.get(1);
            if (z) {
                strUnescape = HeaderEscaper.INSTANCE.unescape(strUnescape);
            }
            if (z) {
                strUnescape2 = HeaderEscaper.INSTANCE.unescape(strUnescape2);
            }
            if (!linkedHashMap.containsKey(strUnescape)) {
                linkedHashMap.put(strUnescape, strUnescape2);
            }
        }
        return StompHeadersKt.asStompHeaders(linkedHashMap);
    }

    private final byte[] readBodyBytes(BufferedSource bufferedSource, Integer num) {
        if (num != null && num.intValue() == 0) {
            return null;
        }
        return bufferedSource.readByteArray(num != null ? num.intValue() : bufferedSource.indexOf((byte) 0));
    }

    private final FrameBody toFrameBody(byte[] bArr, boolean z) {
        if (bArr.length == 0) {
            return null;
        }
        if (z) {
            return new FrameBody.Binary(bArr);
        }
        return new FrameBody.Text(bArr);
    }

    private final void expectNullOctet(BufferedSource bufferedSource) {
        if (bufferedSource.readByte() != 0) {
            throw new IllegalStateException("Expected NULL byte at end of frame".toString());
        }
    }

    private final void expectOnlyEOLs(BufferedSource bufferedSource) throws IOException {
        if (bufferedSource.exhausted()) {
            return;
        }
        String utf8 = bufferedSource.readUtf8();
        String str = utf8;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\n' && cCharAt != '\r') {
                throw new IllegalStateException(("Unexpected non-EOL characters after end-of-frame NULL character: " + utf8).toString());
            }
        }
    }
}
