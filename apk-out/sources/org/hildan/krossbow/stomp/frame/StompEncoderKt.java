package org.hildan.krossbow.stomp.frame;

import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okio.Buffer;
import okio.BufferedSink;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.hildan.krossbow.stomp.headers.HeaderEscaper;

/* JADX INFO: compiled from: StompEncoder.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H\u0002\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\u0002H\u0000\u001a\u000e\u0010\u0007\u001a\u00020\b*\u0004\u0018\u00010\tH\u0002\u001a\u0014\u0010\r\u001a\u00020\b*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\bH\u0002\"\u0018\u0010\n\u001a\u00020\b*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"encodeToBytes", "", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "writeStompFrame", "", "Lokio/BufferedSink;", "stompFrame", "encodeToText", "", "Lorg/hildan/krossbow/stomp/frame/FrameBody;", "preambleText", "getPreambleText", "(Lorg/hildan/krossbow/stomp/frame/StompFrame;)Ljava/lang/String;", "maybeEscape", "s", "FrameworkStompClient"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class StompEncoderKt {
    public static final byte[] encodeToBytes(StompFrame stompFrame) throws IOException {
        Intrinsics.checkNotNullParameter(stompFrame, "<this>");
        Buffer buffer = new Buffer();
        writeStompFrame(buffer, stompFrame);
        byte[] byteArray = buffer.readByteArray();
        buffer.close();
        return byteArray;
    }

    private static final void writeStompFrame(BufferedSink bufferedSink, StompFrame stompFrame) throws IOException {
        byte[] bytes;
        bufferedSink.writeUtf8(getPreambleText(stompFrame));
        FrameBody body = stompFrame.getBody();
        if (body != null && (bytes = body.getBytes()) != null) {
            bufferedSink.write(bytes);
        }
        bufferedSink.writeByte(0);
    }

    public static final String encodeToText(StompFrame stompFrame) {
        Intrinsics.checkNotNullParameter(stompFrame, "<this>");
        return getPreambleText(stompFrame) + encodeToText(stompFrame.getBody()) + WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR;
    }

    private static final String encodeToText(FrameBody frameBody) {
        if (frameBody == null) {
            return "";
        }
        if (frameBody instanceof FrameBody.Binary) {
            throw new IllegalArgumentException("Cannot encode text frame with binary body");
        }
        if (frameBody instanceof FrameBody.Text) {
            return ((FrameBody.Text) frameBody).getText();
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final String getPreambleText(StompFrame stompFrame) {
        StringBuilder sb = new StringBuilder();
        sb.append(stompFrame.getCommand().getText());
        sb.append('\n');
        for (Map.Entry<String, String> entry : stompFrame.getHeaders().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            sb.append(maybeEscape(stompFrame, key));
            sb.append(AbstractJsonLexerKt.COLON);
            sb.append(maybeEscape(stompFrame, value));
            sb.append('\n');
        }
        sb.append('\n');
        return sb.toString();
    }

    private static final String maybeEscape(StompFrame stompFrame, String str) {
        return stompFrame.getCommand().getSupportsHeaderEscapes() ? HeaderEscaper.INSTANCE.escape(str) : str;
    }
}
