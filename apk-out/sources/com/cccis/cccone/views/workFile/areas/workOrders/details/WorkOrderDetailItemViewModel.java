package com.cccis.cccone.views.workFile.areas.workOrders.details;

import com.cccis.cccone.p002domainobjects.EstimateLineItem;
import com.cccis.cccone.p002domainobjects.LaborType;
import com.cccis.cccone.p002domainobjects.WorkOrderDetailsLineItem;
import com.cccis.cccone.p002domainobjects.WorkOrdersKt;
import com.cccis.cccone.views.workFile.areas.common.estimate.EstimateStyleLineViewModel;
import com.cccis.cccone.views.workFile.areas.estimate.lines.EstimateLineValueFormatter;
import com.cccis.cccone.views.workFile.areas.estimate.lines.IEstimateLineValueFormatter;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.core.android.objectModel.Resource;
import com.cccis.framework.ui.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrderDetailItemViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0012\u0010(\u001a\u0004\u0018\u00010\f2\b\u0010&\u001a\u0004\u0018\u00010'R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\"\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\"\u0010\u0012\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailItemViewModel;", "Lcom/cccis/cccone/views/workFile/areas/common/estimate/EstimateStyleLineViewModel;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailItem;", "item", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItem;", "formatter", "Lcom/cccis/cccone/views/workFile/areas/estimate/lines/IEstimateLineValueFormatter;", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItem;Lcom/cccis/cccone/views/workFile/areas/estimate/lines/IEstimateLineValueFormatter;)V", "getItem", "()Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItem;", "value", "", "partNumber", "getPartNumber", "()Ljava/lang/String;", "assignedHours", "getAssignedHours", "laborTypeDisplayName", "getLaborTypeDisplayName", "isHeader", "", "()Z", "originalDescription", "getOriginalDescription", "clickableBackgroundResource", "Lcom/cccis/framework/core/android/objectModel/Resource$Platform$Id;", "getClickableBackgroundResource", "()Lcom/cccis/framework/core/android/objectModel/Resource$Platform$Id;", "clickableBackgroundImageOptions", "Lcom/cccis/framework/core/android/imaging/Options;", "getClickableBackgroundImageOptions", "()Lcom/cccis/framework/core/android/imaging/Options;", "detailItem", "Lcom/cccis/cccone/domainobjects/WorkOrderDetailsLineItem;", "shouldShowAssignedHours", "initializeDetailItem", "", "lineItem", "Lcom/cccis/cccone/domainobjects/EstimateLineItem;", "buildLineDescription", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class WorkOrderDetailItemViewModel extends EstimateStyleLineViewModel implements WorkOrderDetailItem {
    public static final int $stable = 8;
    private String assignedHours;
    private final Options clickableBackgroundImageOptions;
    private final Resource.Platform.Id clickableBackgroundResource;
    private final WorkOrderDetailsLineItem detailItem;
    private final boolean isHeader;
    private final WorkOrderDetailsFinalItem item;
    private String laborTypeDisplayName;
    private final String originalDescription;
    private String partNumber;
    private final boolean shouldShowAssignedHours;

    /* JADX INFO: compiled from: WorkOrderDetailItemViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LaborType.values().length];
            try {
                iArr[LaborType.UserDefined.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LaborType.UserDefined1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LaborType.UserDefined2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LaborType.UserDefined3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LaborType.UserDefined4.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final WorkOrderDetailsFinalItem getItem() {
        return this.item;
    }

    public /* synthetic */ WorkOrderDetailItemViewModel(WorkOrderDetailsFinalItem workOrderDetailsFinalItem, EstimateLineValueFormatter estimateLineValueFormatter, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(workOrderDetailsFinalItem, (i & 2) != 0 ? EstimateLineValueFormatter.INSTANCE.create() : estimateLineValueFormatter);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOrderDetailItemViewModel(WorkOrderDetailsFinalItem item, IEstimateLineValueFormatter formatter) {
        super(item.getEstimateLineItem(), formatter);
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(formatter, "formatter");
        this.item = item;
        this.isHeader = item.getIsHeader();
        EstimateLineItem estimateLineItem = item.getEstimateLineItem();
        this.originalDescription = estimateLineItem != null ? estimateLineItem.getDescription() : null;
        this.clickableBackgroundResource = new Resource.Platform.Id(R.drawable.workorder_detail_line_background);
        this.clickableBackgroundImageOptions = new Options(null, null, null, 7, null);
        this.detailItem = item.getWorkOrderLineItem();
        this.shouldShowAssignedHours = item.getShouldShowAssignedHours();
        initializeDetailItem(item.getEstimateLineItem(), formatter);
    }

    public final String getPartNumber() {
        return this.partNumber;
    }

    public final String getAssignedHours() {
        return this.assignedHours;
    }

    public final String getLaborTypeDisplayName() {
        return this.laborTypeDisplayName;
    }

    /* JADX INFO: renamed from: isHeader, reason: from getter */
    public final boolean getIsHeader() {
        return this.isHeader;
    }

    public final String getOriginalDescription() {
        return this.originalDescription;
    }

    public final Resource.Platform.Id getClickableBackgroundResource() {
        return this.clickableBackgroundResource;
    }

    public final Options getClickableBackgroundImageOptions() {
        return this.clickableBackgroundImageOptions;
    }

    private final void initializeDetailItem(EstimateLineItem lineItem, IEstimateLineValueFormatter formatter) {
        String accountName;
        int i;
        String linePartNumber;
        String partNumber;
        String altPartNumber;
        super.initializeNonGroupHeaderItem(lineItem, formatter);
        if (getQuantity() != null) {
            if (lineItem == null || (altPartNumber = lineItem.getAltPartNumber()) == null || altPartNumber.length() <= 0) {
                linePartNumber = (lineItem == null || (partNumber = lineItem.getPartNumber()) == null || partNumber.length() <= 0) ? this.detailItem.getLinePartNumber() : lineItem.getPartNumber();
            } else {
                linePartNumber = lineItem.getAltPartNumber();
            }
            this.partNumber = linePartNumber;
        }
        this.assignedHours = (!this.shouldShowAssignedHours || this.isHeader) ? null : formatter.decimalString(Double.valueOf(this.detailItem.getAssignedHours()), false);
        Integer laborType = this.detailItem.getLaborType();
        LaborType laborTypeAsLaborType = laborType != null ? WorkOrdersKt.asLaborType(laborType.intValue()) : null;
        if (laborTypeAsLaborType == null || (i = WhenMappings.$EnumSwitchMapping$0[laborTypeAsLaborType.ordinal()]) == 1 || i == 2 || i == 3 || i == 4 || i == 5) {
            accountName = this.detailItem.getAccountName();
        } else {
            accountName = laborTypeAsLaborType.getDescription();
        }
        this.laborTypeDisplayName = accountName;
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.estimate.EstimateStyleLineViewModel
    public final String buildLineDescription(EstimateLineItem lineItem) {
        if (lineItem != null) {
            return super.buildLineDescription(lineItem);
        }
        WorkOrderDetailsLineItem workOrderDetailsLineItem = this.detailItem;
        if (workOrderDetailsLineItem != null) {
            return workOrderDetailsLineItem.getPartDescription();
        }
        return null;
    }
}
