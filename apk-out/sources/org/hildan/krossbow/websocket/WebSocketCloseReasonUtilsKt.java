package org.hildan.krossbow.websocket;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.Utf8;

/* JADX INFO: compiled from: WebSocketCloseReasonUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0003\u001a\u0012\u0010\u0004\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"CLOSE_REASON_MAX_LENGTH_BYTES", "", "truncateToCloseFrameReasonLength", "", "truncateUtf8BytesLengthTo", "maxLength", "FrameworkStompClient"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WebSocketCloseReasonUtilsKt {
    public static final int CLOSE_REASON_MAX_LENGTH_BYTES = 123;

    public static final String truncateToCloseFrameReasonLength(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return truncateUtf8BytesLengthTo(str, 123);
    }

    public static final String truncateUtf8BytesLengthTo(String str, int i) {
        String strSubSequence;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (Utf8.size$default(str, 0, 0, 3, null) <= i) {
            return str;
        }
        byte[] bArrCopyOf = Arrays.copyOf(StringsKt.encodeToByteArray(str), i);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        String strDecodeToString = StringsKt.decodeToString(bArrCopyOf);
        int length = strDecodeToString.length() - 1;
        if (length < 0) {
            break;
        }
        while (true) {
            int i2 = length - 1;
            if (strDecodeToString.charAt(length) != 65533) {
                strSubSequence = strDecodeToString.subSequence(0, length + 1);
                break;
            }
            if (i2 < 0) {
                break;
            }
            length = i2;
        }
        return strSubSequence.toString();
    }
}
