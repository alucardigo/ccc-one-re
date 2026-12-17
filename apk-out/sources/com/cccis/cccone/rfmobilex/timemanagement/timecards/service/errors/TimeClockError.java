package com.cccis.cccone.rfmobilex.timemanagement.timecards.service.errors;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeClockError.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/errors/TimeClockError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "reason", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/errors/PunchErrorReason;", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/errors/PunchErrorReason;)V", "getReason", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/errors/PunchErrorReason;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeClockError extends Exception {
    private final PunchErrorReason reason;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeClockError(String message, Throwable th, PunchErrorReason reason) {
        super(message, th);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reason = reason;
    }

    public /* synthetic */ TimeClockError(String str, Throwable th, PunchErrorReason punchErrorReason, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th, punchErrorReason);
    }

    public final PunchErrorReason getReason() {
        return this.reason;
    }
}
