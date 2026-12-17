package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrders.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/domainobjects/LaborHours;", "", "<init>", "()V", "assignedHours", "", "getAssignedHours", "()Ljava/lang/Double;", "setAssignedHours", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "clockedHours", "getClockedHours", "setClockedHours", "accountName", "", "getAccountName", "()Ljava/lang/String;", "setAccountName", "(Ljava/lang/String;)V", "laborType", "", "getLaborType", "()Ljava/lang/Integer;", "setLaborType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LaborHours {
    public String accountName;
    private Double assignedHours;
    private Double clockedHours;
    private Integer laborType;

    public final Double getAssignedHours() {
        return this.assignedHours;
    }

    public final void setAssignedHours(Double d) {
        this.assignedHours = d;
    }

    public final Double getClockedHours() {
        return this.clockedHours;
    }

    public final void setClockedHours(Double d) {
        this.clockedHours = d;
    }

    public final String getAccountName() {
        String str = this.accountName;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accountName");
        return null;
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
}
