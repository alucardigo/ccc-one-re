package com.cccis.cccone.p002domainobjects;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrderDetails.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/domainobjects/WorkOrderDetails;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/domainobjects/WorkOrderDetailsLineItem;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "totals", "Lcom/cccis/cccone/domainobjects/WorkOrderTotals;", "getTotals", "()Lcom/cccis/cccone/domainobjects/WorkOrderTotals;", "setTotals", "(Lcom/cccis/cccone/domainobjects/WorkOrderTotals;)V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkOrderDetails {
    private Long id;
    private List<WorkOrderDetailsLineItem> items = CollectionsKt.emptyList();
    public WorkOrderTotals totals;

    public final Long getId() {
        return this.id;
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final List<WorkOrderDetailsLineItem> getItems() {
        return this.items;
    }

    public final void setItems(List<WorkOrderDetailsLineItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    public final WorkOrderTotals getTotals() {
        WorkOrderTotals workOrderTotals = this.totals;
        if (workOrderTotals != null) {
            return workOrderTotals;
        }
        Intrinsics.throwUninitializedPropertyAccessException("totals");
        return null;
    }

    public final void setTotals(WorkOrderTotals workOrderTotals) {
        Intrinsics.checkNotNullParameter(workOrderTotals, "<set-?>");
        this.totals = workOrderTotals;
    }
}
