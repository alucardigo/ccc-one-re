package com.cccis.cccone.p002domainobjects;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrderDetails.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/domainobjects/WorkOrderTotals;", "", "<init>", "()V", "totalAssignedHours", "", "getTotalAssignedHours", "()D", "setTotalAssignedHours", "(D)V", "hoursBreakdown", "", "Lcom/cccis/cccone/domainobjects/LaborHours;", "getHoursBreakdown", "()Ljava/util/List;", "setHoursBreakdown", "(Ljava/util/List;)V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkOrderTotals {
    private List<LaborHours> hoursBreakdown = CollectionsKt.emptyList();
    private double totalAssignedHours;

    public final double getTotalAssignedHours() {
        return this.totalAssignedHours;
    }

    public final void setTotalAssignedHours(double d) {
        this.totalAssignedHours = d;
    }

    public final List<LaborHours> getHoursBreakdown() {
        return this.hoursBreakdown;
    }

    public final void setHoursBreakdown(List<LaborHours> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.hoursBreakdown = list;
    }
}
