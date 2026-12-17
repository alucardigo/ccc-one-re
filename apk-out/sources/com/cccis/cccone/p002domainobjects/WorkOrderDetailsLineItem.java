package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrderDetails.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0018\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015¨\u0006 "}, d2 = {"Lcom/cccis/cccone/domainobjects/WorkOrderDetailsLineItem;", "", "estimateLineKey", "", "accountName", "", "laborType", "assignedHours", "", "partDescription", "linePartNumber", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;DLjava/lang/String;Ljava/lang/String;)V", "getEstimateLineKey", "()Ljava/lang/Integer;", "setEstimateLineKey", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getAccountName", "()Ljava/lang/String;", "setAccountName", "(Ljava/lang/String;)V", "getLaborType", "setLaborType", "getAssignedHours", "()D", "setAssignedHours", "(D)V", "getPartDescription", "setPartDescription", "getLinePartNumber", "setLinePartNumber", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkOrderDetailsLineItem {
    private String accountName;
    private double assignedHours;
    private Integer estimateLineKey;
    private Integer laborType;
    private String linePartNumber;
    private String partDescription;

    public WorkOrderDetailsLineItem() {
        this(null, null, null, 0.0d, null, null, 63, null);
    }

    public WorkOrderDetailsLineItem(Integer num, String accountName, Integer num2, double d, String partDescription, String linePartNumber) {
        Intrinsics.checkNotNullParameter(accountName, "accountName");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        Intrinsics.checkNotNullParameter(linePartNumber, "linePartNumber");
        this.estimateLineKey = num;
        this.accountName = accountName;
        this.laborType = num2;
        this.assignedHours = d;
        this.partDescription = partDescription;
        this.linePartNumber = linePartNumber;
    }

    public /* synthetic */ WorkOrderDetailsLineItem(Integer num, String str, Integer num2, double d, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? 0.0d : d, (i & 16) != 0 ? "" : str2, (i & 32) != 0 ? "" : str3);
    }

    public final Integer getEstimateLineKey() {
        return this.estimateLineKey;
    }

    public final void setEstimateLineKey(Integer num) {
        this.estimateLineKey = num;
    }

    public final String getAccountName() {
        return this.accountName;
    }

    public final void setAccountName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accountName = str;
    }

    public final Integer getLaborType() {
        return this.laborType;
    }

    public final void setLaborType(Integer num) {
        this.laborType = num;
    }

    public final double getAssignedHours() {
        return this.assignedHours;
    }

    public final void setAssignedHours(double d) {
        this.assignedHours = d;
    }

    public final String getPartDescription() {
        return this.partDescription;
    }

    public final void setPartDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.partDescription = str;
    }

    public final String getLinePartNumber() {
        return this.linePartNumber;
    }

    public final void setLinePartNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.linePartNumber = str;
    }
}
