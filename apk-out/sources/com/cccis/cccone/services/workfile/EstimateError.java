package com.cccis.cccone.services.workfile;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileError.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000b¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/services/workfile/EstimateError;", "Lcom/cccis/cccone/services/workfile/WorkfileError;", "type", "Lcom/cccis/cccone/services/workfile/WorkfileErrorType;", "throwable", "", "info", "", "<init>", "(Lcom/cccis/cccone/services/workfile/WorkfileErrorType;Ljava/lang/Throwable;Ljava/lang/String;)V", "isNoEstimateOrTotalLoss", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EstimateError extends WorkfileError {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EstimateError(WorkfileErrorType type, Throwable th, String str) {
        super(type, th, str);
        Intrinsics.checkNotNullParameter(type, "type");
    }

    public /* synthetic */ EstimateError(WorkfileErrorType workfileErrorType, Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(workfileErrorType, (i & 2) != 0 ? null : th, (i & 4) != 0 ? null : str);
    }

    /* JADX INFO: compiled from: WorkfileError.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/workfile/EstimateError$Companion;", "", "<init>", "()V", "processError", "Lcom/cccis/cccone/services/workfile/EstimateError;", "ex", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EstimateError processError(Throwable ex) {
            Intrinsics.checkNotNullParameter(ex, "ex");
            return new EstimateError(WorkfileError.INSTANCE.getErrorType(ex, EstimateErrorType.Generic), ex, ex.getMessage());
        }
    }

    public final boolean isNoEstimateOrTotalLoss() {
        return getType() == EstimateErrorType.NoEstimate || getType() == EstimateErrorType.TotalLoss;
    }
}
