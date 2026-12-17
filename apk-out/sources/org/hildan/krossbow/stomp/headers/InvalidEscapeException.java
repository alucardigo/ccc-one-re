package org.hildan.krossbow.stomp.headers;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HeaderEscaper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lorg/hildan/krossbow/stomp/headers/InvalidEscapeException;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "invalidSequence", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getInvalidSequence", "()Ljava/lang/String;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvalidEscapeException extends IllegalArgumentException {
    private final String invalidSequence;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidEscapeException(String invalidSequence, String message) {
        super(message);
        Intrinsics.checkNotNullParameter(invalidSequence, "invalidSequence");
        Intrinsics.checkNotNullParameter(message, "message");
        this.invalidSequence = invalidSequence;
    }

    public final String getInvalidSequence() {
        return this.invalidSequence;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InvalidEscapeException(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            str2 = "Invalid header escape sequence '" + str + "'";
        }
        this(str, str2);
    }
}
