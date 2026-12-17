package com.cccis.cccone.p002domainobjects.payroll.payChange;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubmittedOtherPayRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0011\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/payChange/SubmittedOtherPayRequest;", "", "otherPayRequestId", "", "payRequestType", "", "requestActionType", "modifiedDateTime", "Ljava/util/Date;", "hours", "", "amount", "comment", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "getOtherPayRequestId", "()J", "getPayRequestType", "()Ljava/lang/String;", "getRequestActionType", "getModifiedDateTime", "()Ljava/util/Date;", "getHours", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getAmount", "getComment", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SubmittedOtherPayRequest {
    private final Double amount;
    private final String comment;
    private final Double hours;
    private final Date modifiedDateTime;
    private final long otherPayRequestId;
    private final String payRequestType;
    private final String requestActionType;

    public SubmittedOtherPayRequest(long j, String payRequestType, String requestActionType, Date modifiedDateTime, Double d, Double d2, String comment) {
        Intrinsics.checkNotNullParameter(payRequestType, "payRequestType");
        Intrinsics.checkNotNullParameter(requestActionType, "requestActionType");
        Intrinsics.checkNotNullParameter(modifiedDateTime, "modifiedDateTime");
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.otherPayRequestId = j;
        this.payRequestType = payRequestType;
        this.requestActionType = requestActionType;
        this.modifiedDateTime = modifiedDateTime;
        this.hours = d;
        this.amount = d2;
        this.comment = comment;
    }

    public final long getOtherPayRequestId() {
        return this.otherPayRequestId;
    }

    public final String getPayRequestType() {
        return this.payRequestType;
    }

    public final String getRequestActionType() {
        return this.requestActionType;
    }

    public final Date getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    public final Double getHours() {
        return this.hours;
    }

    public final Double getAmount() {
        return this.amount;
    }

    public final String getComment() {
        return this.comment;
    }
}
