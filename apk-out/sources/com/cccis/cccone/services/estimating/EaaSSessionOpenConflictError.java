package com.cccis.cccone.services.estimating;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EaaSErrorFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/services/estimating/EaaSSessionOpenConflictError;", "Lcom/cccis/cccone/services/estimating/EaaSError;", "conflictMessage", "", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "getConflictMessage", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EaaSSessionOpenConflictError extends EaaSError {
    public static final int $stable = 8;
    private final String conflictMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EaaSSessionOpenConflictError(String conflictMessage, Exception ex) {
        super(conflictMessage, ex, null, 4, null);
        Intrinsics.checkNotNullParameter(conflictMessage, "conflictMessage");
        Intrinsics.checkNotNullParameter(ex, "ex");
        this.conflictMessage = conflictMessage;
    }

    public final String getConflictMessage() {
        return this.conflictMessage;
    }
}
