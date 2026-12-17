package org.hildan.krossbow.stomp.frame;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StompCommand.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/InvalidStompCommandException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "invalidText", "", "<init>", "(Ljava/lang/String;)V", "getInvalidText", "()Ljava/lang/String;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvalidStompCommandException extends Exception {
    private final String invalidText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidStompCommandException(String invalidText) {
        super("Unknown STOMP command '" + invalidText + "'");
        Intrinsics.checkNotNullParameter(invalidText, "invalidText");
        this.invalidText = invalidText;
    }

    public final String getInvalidText() {
        return this.invalidText;
    }
}
