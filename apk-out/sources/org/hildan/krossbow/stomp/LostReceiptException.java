package org.hildan.krossbow.stomp;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.hildan.krossbow.stomp.frame.StompFrame;

/* JADX INFO: compiled from: StompExceptions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lorg/hildan/krossbow/stomp/LostReceiptException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "receiptId", "", "configuredTimeoutMillis", "", TypedValues.AttributesType.S_FRAME, "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "<init>", "(Ljava/lang/String;JLorg/hildan/krossbow/stomp/frame/StompFrame;)V", "getReceiptId", "()Ljava/lang/String;", "getConfiguredTimeoutMillis", "()J", "getFrame", "()Lorg/hildan/krossbow/stomp/frame/StompFrame;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LostReceiptException extends Exception {
    private final long configuredTimeoutMillis;
    private final StompFrame frame;
    private final String receiptId;

    public final String getReceiptId() {
        return this.receiptId;
    }

    public final long getConfiguredTimeoutMillis() {
        return this.configuredTimeoutMillis;
    }

    public final StompFrame getFrame() {
        return this.frame;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LostReceiptException(String receiptId, long j, StompFrame frame) {
        super("No RECEIPT frame received for receiptId '" + receiptId + "' (in " + frame.getCommand() + " frame) within " + j + "ms");
        Intrinsics.checkNotNullParameter(receiptId, "receiptId");
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.receiptId = receiptId;
        this.configuredTimeoutMillis = j;
        this.frame = frame;
    }
}
