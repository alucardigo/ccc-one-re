package com.cccis.cccone.views.workFile.areas.workOrders.details;

import com.cccis.cccone.p002domainobjects.EstimateLineItem;
import com.cccis.cccone.p002domainobjects.WorkOrderDetailsLineItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrderDetailsFinalItemDto.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItem;", "", "workOrderLineItem", "Lcom/cccis/cccone/domainobjects/WorkOrderDetailsLineItem;", "estimateLineItem", "Lcom/cccis/cccone/domainobjects/EstimateLineItem;", "shouldShowAssignedHours", "", "isHeader", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkOrderDetailsLineItem;Lcom/cccis/cccone/domainobjects/EstimateLineItem;ZZ)V", "getWorkOrderLineItem", "()Lcom/cccis/cccone/domainobjects/WorkOrderDetailsLineItem;", "getEstimateLineItem", "()Lcom/cccis/cccone/domainobjects/EstimateLineItem;", "getShouldShowAssignedHours", "()Z", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkOrderDetailsFinalItem {
    private final EstimateLineItem estimateLineItem;
    private final boolean isHeader;
    private final boolean shouldShowAssignedHours;
    private final WorkOrderDetailsLineItem workOrderLineItem;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public WorkOrderDetailsFinalItem(WorkOrderDetailsLineItem workOrderLineItem, EstimateLineItem estimateLineItem, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(workOrderLineItem, "workOrderLineItem");
        this.workOrderLineItem = workOrderLineItem;
        this.estimateLineItem = estimateLineItem;
        this.shouldShowAssignedHours = z;
        this.isHeader = z2;
    }

    public final WorkOrderDetailsLineItem getWorkOrderLineItem() {
        return this.workOrderLineItem;
    }

    public final EstimateLineItem getEstimateLineItem() {
        return this.estimateLineItem;
    }

    public final boolean getShouldShowAssignedHours() {
        return this.shouldShowAssignedHours;
    }

    /* JADX INFO: renamed from: isHeader, reason: from getter */
    public final boolean getIsHeader() {
        return this.isHeader;
    }

    /* JADX INFO: compiled from: WorkOrderDetailsFinalItemDto.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItem$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItem;", "dto", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItemDto;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WorkOrderDetailsFinalItem create(WorkOrderDetailsFinalItemDto dto) {
            Intrinsics.checkNotNullParameter(dto, "dto");
            WorkOrderDetailsLineItem workOrderDetailsLineItem = WorkOrderDetailsFinalItemDtoKt.toWorkOrderDetailsLineItem(dto.getWorkOrderDetailItem());
            EstimateLineItemDto estimateItem = dto.getEstimateItem();
            return new WorkOrderDetailsFinalItem(workOrderDetailsLineItem, estimateItem != null ? WorkOrderDetailsFinalItemDtoKt.toEstimateLine(estimateItem) : null, dto.getShouldShowAssignedHours(), dto.isHeader());
        }
    }
}
