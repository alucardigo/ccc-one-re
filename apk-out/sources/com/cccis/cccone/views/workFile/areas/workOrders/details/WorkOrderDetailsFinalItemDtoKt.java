package com.cccis.cccone.views.workFile.areas.workOrders.details;

import com.cccis.cccone.p002domainobjects.EstimateLineItem;
import com.cccis.cccone.p002domainobjects.WorkOrderDetailsLineItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrderDetailsFinalItemDto.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005\u001a\n\u0010\u0006\u001a\u00020\u0002*\u00020\u0001\u001a\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b*\b\u0012\u0004\u0012\u00020\u000b0\n\u001a\n\u0010\f\u001a\u00020\u0005*\u00020\u0004¨\u0006\r"}, d2 = {"toWorkOrderDetailsLineItemDto", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsLineItemDto;", "Lcom/cccis/cccone/domainobjects/WorkOrderDetailsLineItem;", "toEstimateLine", "Lcom/cccis/cccone/domainobjects/EstimateLineItem;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/EstimateLineItemDto;", "toWorkOrderDetailsLineItem", "toDomainList", "", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItem;", "", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItemDto;", "toEstimateLineItemDto", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkOrderDetailsFinalItemDtoKt {
    public static final WorkOrderDetailsLineItemDto toWorkOrderDetailsLineItemDto(WorkOrderDetailsLineItem workOrderDetailsLineItem) {
        Intrinsics.checkNotNullParameter(workOrderDetailsLineItem, "<this>");
        return new WorkOrderDetailsLineItemDto(workOrderDetailsLineItem.getEstimateLineKey(), workOrderDetailsLineItem.getAccountName(), workOrderDetailsLineItem.getLaborType(), workOrderDetailsLineItem.getAssignedHours(), workOrderDetailsLineItem.getPartDescription(), workOrderDetailsLineItem.getLinePartNumber());
    }

    public static final EstimateLineItem toEstimateLine(EstimateLineItemDto estimateLineItemDto) {
        Intrinsics.checkNotNullParameter(estimateLineItemDto, "<this>");
        EstimateLineItem estimateLineItem = new EstimateLineItem();
        estimateLineItem.setDescription(estimateLineItemDto.getDescription());
        estimateLineItem.setQuantity(estimateLineItemDto.getQuantity());
        estimateLineItem.setEstimateLineItemID(estimateLineItemDto.getEstimateLineItemID());
        estimateLineItem.setModifiedSupplementNumber(estimateLineItemDto.getModifiedSupplementNumber());
        estimateLineItem.setLineItemType(estimateLineItemDto.getLineItemType());
        estimateLineItem.setDescriptionModified(estimateLineItemDto.isDescriptionModified());
        estimateLineItem.setPaintHours(estimateLineItemDto.getPaintHours());
        estimateLineItem.setExtPrice(estimateLineItemDto.getExtPrice());
        estimateLineItem.setExtPriceModified(estimateLineItemDto.isExtPriceModified());
        estimateLineItem.setPriceIncluded(estimateLineItemDto.isPriceIncluded());
        estimateLineItem.setLineNumber(estimateLineItemDto.getLineNumber());
        estimateLineItem.setLaborModified(estimateLineItemDto.isLaborModified());
        estimateLineItem.setLaborIncluded(estimateLineItemDto.isLaborIncluded());
        estimateLineItem.setPaintModified(estimateLineItemDto.isPaintModified());
        estimateLineItem.setPaintIncluded(estimateLineItemDto.isPaintIncluded());
        estimateLineItem.setLineNotes(estimateLineItemDto.getLineNotes());
        estimateLineItem.setLaborHours(estimateLineItemDto.getLaborHours());
        estimateLineItem.setEstimateLineNumber(estimateLineItemDto.getEstimateLineNumber());
        estimateLineItem.setEstimateLineGroup(estimateLineItemDto.getEstimateLineGroup());
        estimateLineItem.setEstimateLineKey(estimateLineItemDto.getEstimateLineKey());
        estimateLineItem.setPartCodeLine(estimateLineItemDto.isPartCodeLine());
        estimateLineItem.setLineType(estimateLineItemDto.getLineType());
        estimateLineItem.setOperation(estimateLineItemDto.getOperation());
        estimateLineItem.setPartType(estimateLineItemDto.getPartType());
        estimateLineItem.setPartNumber(estimateLineItemDto.getPartNumber());
        estimateLineItem.setAltPartNumber(estimateLineItemDto.getAltPartNumber());
        return estimateLineItem;
    }

    public static final WorkOrderDetailsLineItem toWorkOrderDetailsLineItem(WorkOrderDetailsLineItemDto workOrderDetailsLineItemDto) {
        Intrinsics.checkNotNullParameter(workOrderDetailsLineItemDto, "<this>");
        WorkOrderDetailsLineItem workOrderDetailsLineItem = new WorkOrderDetailsLineItem(null, null, null, 0.0d, null, null, 63, null);
        workOrderDetailsLineItem.setEstimateLineKey(workOrderDetailsLineItemDto.getEstimateLineKey());
        workOrderDetailsLineItem.setAccountName(workOrderDetailsLineItemDto.getAccountName());
        workOrderDetailsLineItem.setLaborType(workOrderDetailsLineItemDto.getLaborType());
        workOrderDetailsLineItem.setAssignedHours(workOrderDetailsLineItemDto.getAssignedHours());
        workOrderDetailsLineItem.setPartDescription(workOrderDetailsLineItemDto.getPartDescription());
        workOrderDetailsLineItem.setLinePartNumber(workOrderDetailsLineItemDto.getLinePartNumber());
        return workOrderDetailsLineItem;
    }

    public static final List<WorkOrderDetailsFinalItem> toDomainList(List<WorkOrderDetailsFinalItemDto> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<WorkOrderDetailsFinalItemDto> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(WorkOrderDetailsFinalItem.INSTANCE.create((WorkOrderDetailsFinalItemDto) it.next()));
        }
        return arrayList;
    }

    public static final EstimateLineItemDto toEstimateLineItemDto(EstimateLineItem estimateLineItem) {
        Intrinsics.checkNotNullParameter(estimateLineItem, "<this>");
        return new EstimateLineItemDto(estimateLineItem.getDescription(), estimateLineItem.getQuantity(), estimateLineItem.getEstimateLineItemID(), estimateLineItem.getModifiedSupplementNumber(), estimateLineItem.getLineItemType(), estimateLineItem.getIsDescriptionModified(), estimateLineItem.getPaintHours(), estimateLineItem.getExtPrice(), estimateLineItem.getIsExtPriceModified(), estimateLineItem.getIsPriceIncluded(), estimateLineItem.getLineNumber(), estimateLineItem.getIsLaborModified(), estimateLineItem.getIsLaborIncluded(), estimateLineItem.getIsPaintModified(), estimateLineItem.getIsPaintIncluded(), estimateLineItem.getLineNotes(), estimateLineItem.getLaborHours(), estimateLineItem.getEstimateLineNumber(), estimateLineItem.getEstimateLineGroup(), estimateLineItem.getEstimateLineKey(), estimateLineItem.getIsPartCodeLine(), estimateLineItem.getLineType(), estimateLineItem.getOperation(), estimateLineItem.getPartType(), estimateLineItem.getPartNumber(), estimateLineItem.getAltPartNumber());
    }
}
