package com.cccis.cccone.p002domainobjects.payroll.payChange;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreateLaborPayRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003JG\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006$"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/payChange/CreateLaborPayRequest;", "", "workerId", "", "payRequestType", "", "repairOrderId", "", "laborAccountId", "hours", "", "comment", "<init>", "(ILjava/lang/String;JIDLjava/lang/String;)V", "getWorkerId", "()I", "getPayRequestType", "()Ljava/lang/String;", "getRepairOrderId", "()J", "getLaborAccountId", "getHours", "()D", "getComment", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CreateLaborPayRequest {
    private final String comment;
    private final double hours;
    private final int laborAccountId;
    private final String payRequestType;
    private final long repairOrderId;
    private final int workerId;

    public static /* synthetic */ CreateLaborPayRequest copy$default(CreateLaborPayRequest createLaborPayRequest, int i, String str, long j, int i2, double d, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = createLaborPayRequest.workerId;
        }
        if ((i3 & 2) != 0) {
            str = createLaborPayRequest.payRequestType;
        }
        if ((i3 & 4) != 0) {
            j = createLaborPayRequest.repairOrderId;
        }
        if ((i3 & 8) != 0) {
            i2 = createLaborPayRequest.laborAccountId;
        }
        if ((i3 & 16) != 0) {
            d = createLaborPayRequest.hours;
        }
        if ((i3 & 32) != 0) {
            str2 = createLaborPayRequest.comment;
        }
        int i4 = i2;
        long j2 = j;
        return createLaborPayRequest.copy(i, str, j2, i4, d, str2);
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
    public final long getRepairOrderId() {
        return this.repairOrderId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getLaborAccountId() {
        return this.laborAccountId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getHours() {
        return this.hours;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    public final CreateLaborPayRequest copy(int workerId, String payRequestType, long repairOrderId, int laborAccountId, double hours, String comment) {
        Intrinsics.checkNotNullParameter(payRequestType, "payRequestType");
        return new CreateLaborPayRequest(workerId, payRequestType, repairOrderId, laborAccountId, hours, comment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateLaborPayRequest)) {
            return false;
        }
        CreateLaborPayRequest createLaborPayRequest = (CreateLaborPayRequest) other;
        return this.workerId == createLaborPayRequest.workerId && Intrinsics.areEqual(this.payRequestType, createLaborPayRequest.payRequestType) && this.repairOrderId == createLaborPayRequest.repairOrderId && this.laborAccountId == createLaborPayRequest.laborAccountId && Double.compare(this.hours, createLaborPayRequest.hours) == 0 && Intrinsics.areEqual(this.comment, createLaborPayRequest.comment);
    }

    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.workerId) * 31) + this.payRequestType.hashCode()) * 31) + Long.hashCode(this.repairOrderId)) * 31) + Integer.hashCode(this.laborAccountId)) * 31) + Double.hashCode(this.hours)) * 31;
        String str = this.comment;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "CreateLaborPayRequest(workerId=" + this.workerId + ", payRequestType=" + this.payRequestType + ", repairOrderId=" + this.repairOrderId + ", laborAccountId=" + this.laborAccountId + ", hours=" + this.hours + ", comment=" + this.comment + ")";
    }

    public CreateLaborPayRequest(int i, String payRequestType, long j, int i2, double d, String str) {
        Intrinsics.checkNotNullParameter(payRequestType, "payRequestType");
        this.workerId = i;
        this.payRequestType = payRequestType;
        this.repairOrderId = j;
        this.laborAccountId = i2;
        this.hours = d;
        this.comment = str;
    }

    public final int getWorkerId() {
        return this.workerId;
    }

    public final String getPayRequestType() {
        return this.payRequestType;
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

    public final String getComment() {
        return this.comment;
    }
}
