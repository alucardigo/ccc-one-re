package com.cccis.cccone.p002domainobjects.payroll.payChange;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubmittedLaborPayRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001fJ\t\u0010*\u001a\u00020\u0003HÆ\u0003Jj\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010,J\u0014\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00100\u001a\u00020\u000bHÖ\u0081\u0004J\n\u00101\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0013¨\u00062"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/payChange/SubmittedLaborPayRequest;", "", "payRequestType", "", "laborPayRequestId", "", "requestActionType", "modifiedDatetime", "Ljava/util/Date;", "repairOrderId", "laborAccountId", "", "hours", "", "amount", "comment", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/util/Date;JIDLjava/lang/Double;Ljava/lang/String;)V", "getPayRequestType", "()Ljava/lang/String;", "getLaborPayRequestId", "()J", "getRequestActionType", "getModifiedDatetime", "()Ljava/util/Date;", "getRepairOrderId", "getLaborAccountId", "()I", "getHours", "()D", "getAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getComment", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;JLjava/lang/String;Ljava/util/Date;JIDLjava/lang/Double;Ljava/lang/String;)Lcom/cccis/cccone/domainobjects/payroll/payChange/SubmittedLaborPayRequest;", "equals", "", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubmittedLaborPayRequest {
    private final Double amount;
    private final String comment;
    private final double hours;
    private final int laborAccountId;
    private final long laborPayRequestId;
    private final Date modifiedDatetime;
    private final String payRequestType;
    private final long repairOrderId;
    private final String requestActionType;

    public static /* synthetic */ SubmittedLaborPayRequest copy$default(SubmittedLaborPayRequest submittedLaborPayRequest, String str, long j, String str2, Date date, long j2, int i, double d, Double d2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = submittedLaborPayRequest.payRequestType;
        }
        if ((i2 & 2) != 0) {
            j = submittedLaborPayRequest.laborPayRequestId;
        }
        if ((i2 & 4) != 0) {
            str2 = submittedLaborPayRequest.requestActionType;
        }
        if ((i2 & 8) != 0) {
            date = submittedLaborPayRequest.modifiedDatetime;
        }
        if ((i2 & 16) != 0) {
            j2 = submittedLaborPayRequest.repairOrderId;
        }
        if ((i2 & 32) != 0) {
            i = submittedLaborPayRequest.laborAccountId;
        }
        if ((i2 & 64) != 0) {
            d = submittedLaborPayRequest.hours;
        }
        if ((i2 & 128) != 0) {
            d2 = submittedLaborPayRequest.amount;
        }
        if ((i2 & 256) != 0) {
            str3 = submittedLaborPayRequest.comment;
        }
        int i3 = i;
        long j3 = j2;
        String str4 = str2;
        return submittedLaborPayRequest.copy(str, j, str4, date, j3, i3, d, d2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPayRequestType() {
        return this.payRequestType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getLaborPayRequestId() {
        return this.laborPayRequestId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRequestActionType() {
        return this.requestActionType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getModifiedDatetime() {
        return this.modifiedDatetime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getRepairOrderId() {
        return this.repairOrderId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getLaborAccountId() {
        return this.laborAccountId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getHours() {
        return this.hours;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    public final SubmittedLaborPayRequest copy(String payRequestType, long laborPayRequestId, String requestActionType, Date modifiedDatetime, long repairOrderId, int laborAccountId, double hours, Double amount, String comment) {
        Intrinsics.checkNotNullParameter(payRequestType, "payRequestType");
        Intrinsics.checkNotNullParameter(requestActionType, "requestActionType");
        Intrinsics.checkNotNullParameter(modifiedDatetime, "modifiedDatetime");
        Intrinsics.checkNotNullParameter(comment, "comment");
        return new SubmittedLaborPayRequest(payRequestType, laborPayRequestId, requestActionType, modifiedDatetime, repairOrderId, laborAccountId, hours, amount, comment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubmittedLaborPayRequest)) {
            return false;
        }
        SubmittedLaborPayRequest submittedLaborPayRequest = (SubmittedLaborPayRequest) other;
        return Intrinsics.areEqual(this.payRequestType, submittedLaborPayRequest.payRequestType) && this.laborPayRequestId == submittedLaborPayRequest.laborPayRequestId && Intrinsics.areEqual(this.requestActionType, submittedLaborPayRequest.requestActionType) && Intrinsics.areEqual(this.modifiedDatetime, submittedLaborPayRequest.modifiedDatetime) && this.repairOrderId == submittedLaborPayRequest.repairOrderId && this.laborAccountId == submittedLaborPayRequest.laborAccountId && Double.compare(this.hours, submittedLaborPayRequest.hours) == 0 && Intrinsics.areEqual((Object) this.amount, (Object) submittedLaborPayRequest.amount) && Intrinsics.areEqual(this.comment, submittedLaborPayRequest.comment);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.payRequestType.hashCode() * 31) + Long.hashCode(this.laborPayRequestId)) * 31) + this.requestActionType.hashCode()) * 31) + this.modifiedDatetime.hashCode()) * 31) + Long.hashCode(this.repairOrderId)) * 31) + Integer.hashCode(this.laborAccountId)) * 31) + Double.hashCode(this.hours)) * 31;
        Double d = this.amount;
        return ((iHashCode + (d == null ? 0 : d.hashCode())) * 31) + this.comment.hashCode();
    }

    public String toString() {
        return "SubmittedLaborPayRequest(payRequestType=" + this.payRequestType + ", laborPayRequestId=" + this.laborPayRequestId + ", requestActionType=" + this.requestActionType + ", modifiedDatetime=" + this.modifiedDatetime + ", repairOrderId=" + this.repairOrderId + ", laborAccountId=" + this.laborAccountId + ", hours=" + this.hours + ", amount=" + this.amount + ", comment=" + this.comment + ")";
    }

    public SubmittedLaborPayRequest(String payRequestType, long j, String requestActionType, Date modifiedDatetime, long j2, int i, double d, Double d2, String comment) {
        Intrinsics.checkNotNullParameter(payRequestType, "payRequestType");
        Intrinsics.checkNotNullParameter(requestActionType, "requestActionType");
        Intrinsics.checkNotNullParameter(modifiedDatetime, "modifiedDatetime");
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.payRequestType = payRequestType;
        this.laborPayRequestId = j;
        this.requestActionType = requestActionType;
        this.modifiedDatetime = modifiedDatetime;
        this.repairOrderId = j2;
        this.laborAccountId = i;
        this.hours = d;
        this.amount = d2;
        this.comment = comment;
    }

    public final String getPayRequestType() {
        return this.payRequestType;
    }

    public final long getLaborPayRequestId() {
        return this.laborPayRequestId;
    }

    public final String getRequestActionType() {
        return this.requestActionType;
    }

    public final Date getModifiedDatetime() {
        return this.modifiedDatetime;
    }

    public final long getRepairOrderId() {
        return this.repairOrderId;
    }

    public final int getLaborAccountId() {
        return this.laborAccountId;
    }

    public final double getHours() {
        return this.hours;
    }

    public final Double getAmount() {
        return this.amount;
    }

    public final String getComment() {
        return this.comment;
    }
}
