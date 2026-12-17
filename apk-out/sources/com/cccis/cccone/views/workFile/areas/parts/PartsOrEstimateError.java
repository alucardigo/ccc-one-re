package com.cccis.cccone.views.workFile.areas.parts;

import com.cccis.cccone.services.workfile.EstimateError;
import com.cccis.cccone.services.workfile.PartsError;
import com.cccis.cccone.services.workfile.PartsErrorType;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\nJ\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\u0006\u0010\u0012\u001a\u00020\u0010J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/PartsOrEstimateError;", "", "partsError", "Lcom/cccis/cccone/services/workfile/PartsError;", "estimateError", "Lcom/cccis/cccone/services/workfile/EstimateError;", "<init>", "(Lcom/cccis/cccone/services/workfile/PartsError;Lcom/cccis/cccone/services/workfile/EstimateError;)V", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "(Lcom/cccis/cccone/services/workfile/PartsError;)V", "(Lcom/cccis/cccone/services/workfile/EstimateError;)V", "getPartsError", "()Lcom/cccis/cccone/services/workfile/PartsError;", "getEstimateError", "()Lcom/cccis/cccone/services/workfile/EstimateError;", "isNoEstimateOrTotalLossError", "", "isNoPartsError", "isFatalError", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PartsOrEstimateError {
    public static final int $stable = 8;
    private final EstimateError estimateError;
    private final PartsError partsError;

    public static /* synthetic */ PartsOrEstimateError copy$default(PartsOrEstimateError partsOrEstimateError, PartsError partsError, EstimateError estimateError, int i, Object obj) {
        if ((i & 1) != 0) {
            partsError = partsOrEstimateError.partsError;
        }
        if ((i & 2) != 0) {
            estimateError = partsOrEstimateError.estimateError;
        }
        return partsOrEstimateError.copy(partsError, estimateError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PartsError getPartsError() {
        return this.partsError;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EstimateError getEstimateError() {
        return this.estimateError;
    }

    public final PartsOrEstimateError copy(PartsError partsError, EstimateError estimateError) {
        return new PartsOrEstimateError(partsError, estimateError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartsOrEstimateError)) {
            return false;
        }
        PartsOrEstimateError partsOrEstimateError = (PartsOrEstimateError) other;
        return Intrinsics.areEqual(this.partsError, partsOrEstimateError.partsError) && Intrinsics.areEqual(this.estimateError, partsOrEstimateError.estimateError);
    }

    public int hashCode() {
        PartsError partsError = this.partsError;
        int iHashCode = (partsError == null ? 0 : partsError.hashCode()) * 31;
        EstimateError estimateError = this.estimateError;
        return iHashCode + (estimateError != null ? estimateError.hashCode() : 0);
    }

    public String toString() {
        return "PartsOrEstimateError(partsError=" + this.partsError + ", estimateError=" + this.estimateError + ")";
    }

    private PartsOrEstimateError(PartsError partsError, EstimateError estimateError) {
        this.partsError = partsError;
        this.estimateError = estimateError;
    }

    /* synthetic */ PartsOrEstimateError(PartsError partsError, EstimateError estimateError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : partsError, (i & 2) != 0 ? null : estimateError);
    }

    public final PartsError getPartsError() {
        return this.partsError;
    }

    public final EstimateError getEstimateError() {
        return this.estimateError;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PartsOrEstimateError(PartsError error) {
        this(error, null);
        Intrinsics.checkNotNullParameter(error, "error");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PartsOrEstimateError(EstimateError error) {
        this(null, error);
        Intrinsics.checkNotNullParameter(error, "error");
    }

    private final boolean isNoEstimateOrTotalLossError() {
        EstimateError estimateError = this.estimateError;
        return estimateError != null && estimateError.isNoEstimateOrTotalLoss();
    }

    private final boolean isNoPartsError() {
        PartsError partsError = this.partsError;
        return (partsError != null ? partsError.getType() : null) == PartsErrorType.NoParts;
    }

    public final boolean isFatalError() {
        return (isNoEstimateOrTotalLossError() || isNoPartsError()) ? false : true;
    }
}
