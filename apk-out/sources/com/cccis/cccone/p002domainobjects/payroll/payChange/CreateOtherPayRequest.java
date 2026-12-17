package com.cccis.cccone.p002domainobjects.payroll.payChange;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreateOtherPayRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003JP\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011¨\u0006&"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/payChange/CreateOtherPayRequest;", "", "workerId", "", "payRequestType", "", "hours", "", "amount", "paysheetId", "", "comment", "<init>", "(ILjava/lang/String;Ljava/lang/Double;Ljava/lang/Double;JLjava/lang/String;)V", "getWorkerId", "()I", "getPayRequestType", "()Ljava/lang/String;", "getHours", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getAmount", "getPaysheetId", "()J", "getComment", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ILjava/lang/String;Ljava/lang/Double;Ljava/lang/Double;JLjava/lang/String;)Lcom/cccis/cccone/domainobjects/payroll/payChange/CreateOtherPayRequest;", "equals", "", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CreateOtherPayRequest {
    private final Double amount;
    private final String comment;
    private final Double hours;
    private final String payRequestType;
    private final long paysheetId;
    private final int workerId;

    public static /* synthetic */ CreateOtherPayRequest copy$default(CreateOtherPayRequest createOtherPayRequest, int i, String str, Double d, Double d2, long j, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = createOtherPayRequest.workerId;
        }
        if ((i2 & 2) != 0) {
            str = createOtherPayRequest.payRequestType;
        }
        if ((i2 & 4) != 0) {
            d = createOtherPayRequest.hours;
        }
        if ((i2 & 8) != 0) {
            d2 = createOtherPayRequest.amount;
        }
        if ((i2 & 16) != 0) {
            j = createOtherPayRequest.paysheetId;
        }
        if ((i2 & 32) != 0) {
            str2 = createOtherPayRequest.comment;
        }
        String str3 = str2;
        long j2 = j;
        return createOtherPayRequest.copy(i, str, d, d2, j2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWorkerId() {
        return this.workerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPayRequestType() {
        return this.payRequestType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getHours() {
        return this.hours;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getPaysheetId() {
        return this.paysheetId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    public final CreateOtherPayRequest copy(int workerId, String payRequestType, Double hours, Double amount, long paysheetId, String comment) {
        Intrinsics.checkNotNullParameter(payRequestType, "payRequestType");
        return new CreateOtherPayRequest(workerId, payRequestType, hours, amount, paysheetId, comment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateOtherPayRequest)) {
            return false;
        }
        CreateOtherPayRequest createOtherPayRequest = (CreateOtherPayRequest) other;
        return this.workerId == createOtherPayRequest.workerId && Intrinsics.areEqual(this.payRequestType, createOtherPayRequest.payRequestType) && Intrinsics.areEqual((Object) this.hours, (Object) createOtherPayRequest.hours) && Intrinsics.areEqual((Object) this.amount, (Object) createOtherPayRequest.amount) && this.paysheetId == createOtherPayRequest.paysheetId && Intrinsics.areEqual(this.comment, createOtherPayRequest.comment);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.workerId) * 31) + this.payRequestType.hashCode()) * 31;
        Double d = this.hours;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.amount;
        int iHashCode3 = (((iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31) + Long.hashCode(this.paysheetId)) * 31;
        String str = this.comment;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "CreateOtherPayRequest(workerId=" + this.workerId + ", payRequestType=" + this.payRequestType + ", hours=" + this.hours + ", amount=" + this.amount + ", paysheetId=" + this.paysheetId + ", comment=" + this.comment + ")";
    }

    public CreateOtherPayRequest(int i, String payRequestType, Double d, Double d2, long j, String str) {
        Intrinsics.checkNotNullParameter(payRequestType, "payRequestType");
        this.workerId = i;
        this.payRequestType = payRequestType;
        this.hours = d;
        this.amount = d2;
        this.paysheetId = j;
        this.comment = str;
    }

    public final int getWorkerId() {
        return this.workerId;
    }

    public final String getPayRequestType() {
        return this.payRequestType;
    }

    public final Double getHours() {
        return this.hours;
    }

    public final Double getAmount() {
        return this.amount;
    }

    public final long getPaysheetId() {
        return this.paysheetId;
    }

    public final String getComment() {
        return this.comment;
    }
}
