package org.hildan.krossbow.stomp.frame;

import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.hildan.krossbow.stomp.charsets.CharsetsKt;

/* JADX INFO: compiled from: StompFrame.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0002\u001a\u0016\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0002¨\u0006\b"}, d2 = {"asText", "", "Lorg/hildan/krossbow/stomp/frame/FrameBody;", "contentType", "inferCharset", "Ljava/nio/charset/Charset;", "Lorg/hildan/krossbow/stomp/charsets/Charset;", "contentTypeHeader", "FrameworkStompClient"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class StompFrameKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String asText(FrameBody frameBody, String str) {
        if (frameBody instanceof FrameBody.Text) {
            return ((FrameBody.Text) frameBody).getText();
        }
        if (frameBody instanceof FrameBody.Binary) {
            return ((FrameBody.Binary) frameBody).decodeAsText$FrameworkStompClient(inferCharset(str));
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final Charset inferCharset(String str) {
        if (str == null) {
            throw new UnsupportedOperationException("Binary frame without content-type header cannot be converted to text");
        }
        Charset charsetExtractCharset = CharsetsKt.extractCharset(str);
        if (charsetExtractCharset != null) {
            return charsetExtractCharset;
        }
        if (StringsKt.startsWith$default(str, "text/", false, 2, (Object) null)) {
            return Charsets.UTF_8;
        }
        throw new UnsupportedOperationException("Binary frame with content-type '" + str + "' cannot be converted to text");
    }
}
