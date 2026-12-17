package org.hildan.krossbow.stomp.headers;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: HeaderEscaper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0002J\f\u0010\u000e\u001a\u00020\u0005*\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lorg/hildan/krossbow/stomp/headers/HeaderEscaper;", "", "<init>", "()V", "ESCAPE_CHAR", "", "escape", "", "text", "buildEscapedString", "str", "unescape", "buildUnescapedString", "escapedStr", "whenEscaped", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HeaderEscaper {
    private static final char ESCAPE_CHAR = '\\';
    public static final HeaderEscaper INSTANCE = new HeaderEscaper();

    private HeaderEscaper() {
    }

    public final String escape(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return text.length() == 0 ? text : buildEscapedString(text);
    }

    private final String buildEscapedString(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == ':') {
                sb.append("\\c");
            } else if (cCharAt == '\\') {
                sb.append("\\\\");
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public final String unescape(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return text.length() == 0 ? text : buildUnescapedString(text);
    }

    private final String buildUnescapedString(String escapedStr) {
        StringBuilder sb = new StringBuilder(escapedStr.length());
        int length = escapedStr.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = escapedStr.charAt(i);
            if (z) {
                sb.append(INSTANCE.whenEscaped(cCharAt));
                z = false;
            } else if (cCharAt == '\\') {
                z = true;
            } else {
                sb.append(cCharAt);
            }
        }
        if (!z) {
            return sb.toString();
        }
        throw new InvalidEscapeException("\\", "Invalid dangling escape character at end of text");
    }

    private final char whenEscaped(char c) {
        if (c == '\\') {
            return '\\';
        }
        if (c == 'c') {
            return AbstractJsonLexerKt.COLON;
        }
        if (c == 'n') {
            return '\n';
        }
        if (c == 'r') {
            return '\r';
        }
        throw new InvalidEscapeException("\\" + c, null, 2, null);
    }
}
