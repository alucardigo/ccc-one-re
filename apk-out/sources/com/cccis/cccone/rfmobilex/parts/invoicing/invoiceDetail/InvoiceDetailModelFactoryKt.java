package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail;

import com.cccis.cccone.domainObjects.rfcloud.invoice.InvoicePaymentType;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.domainObjects.rfcloud.workfileSearch.WorkfileSearchResult;
import com.cccis.cccone.server.infrastructure.domainObjects.workfile.WorkfileDetail;
import com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails;
import com.cccis.cccone.xrfmobile.common.vendor.VendorModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: InvoiceDetailModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0002H\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0003H\u0002\u001a\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0003H\u0002\u001a\u0010\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\b\u001a\u0010\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\t0\u0007*\u00020\t¨\u0006\n"}, d2 = {"toRepairOrderDetails", "Lcom/cccis/cccone/xrfmobile/common/repairOrder/RepairOrderDetails;", "Lcom/cccis/cccone/domainObjects/rfcloud/workfileSearch/WorkfileSearchResult;", "Lcom/cccis/cccone/server/infrastructure/domainObjects/workfile/WorkfileDetail;", "toVehicle", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "toPickerItem", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "Lcom/cccis/cccone/xrfmobile/common/vendor/VendorModel;", "Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;", "parts"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class InvoiceDetailModelFactoryKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final RepairOrderDetails toRepairOrderDetails(WorkfileSearchResult workfileSearchResult) {
        if (workfileSearchResult == null) {
            return null;
        }
        long id = workfileSearchResult.getId();
        String repairOrderNumber = workfileSearchResult.getRepairOrderNumber();
        if (repairOrderNumber == null) {
            repairOrderNumber = "";
        }
        String primaryPhotoGuid = workfileSearchResult.getPrimaryPhotoGuid();
        Vehicle vehicleInfo = workfileSearchResult.getVehicleInfo();
        Vehicle vehicleInfo2 = workfileSearchResult.getVehicleInfo();
        return new RepairOrderDetails(id, repairOrderNumber, primaryPhotoGuid, vehicleInfo, vehicleInfo2 != null ? vehicleInfo2.getVin() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RepairOrderDetails toRepairOrderDetails(WorkfileDetail workfileDetail) {
        long itemID = workfileDetail.getItemID();
        String repairOrderNumber = workfileDetail.getRepairOrderNumber();
        if (repairOrderNumber == null) {
            repairOrderNumber = "";
        }
        return new RepairOrderDetails(itemID, repairOrderNumber, workfileDetail.getPrimaryPhotoGuid(), toVehicle(workfileDetail), workfileDetail.getVehicleVinNumber());
    }

    private static final Vehicle toVehicle(WorkfileDetail workfileDetail) {
        String vehicleTypeCode = workfileDetail.getVehicleTypeCode();
        String vehicleVinNumber = workfileDetail.getVehicleVinNumber();
        Short vehicleYear = workfileDetail.getVehicleYear();
        return new Vehicle(vehicleTypeCode, vehicleVinNumber, (String) null, vehicleYear != null ? Integer.valueOf(vehicleYear.shortValue()) : null, workfileDetail.getVehicleMakeName(), (String) null, workfileDetail.getVehicleModelName(), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, workfileDetail.getTrimCode(), (String) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (List) null, (List) null, (List) null, (String) null, (LocalDateTime) null, (LocalDateTime) null, (String) null, -2097244, 255, (DefaultConstructorMarker) null);
    }

    public static final PickerItem<VendorModel> toPickerItem(VendorModel vendorModel) {
        Intrinsics.checkNotNullParameter(vendorModel, "<this>");
        return new PickerItem<>(String.valueOf(vendorModel.getId()), vendorModel.getName(), vendorModel, false);
    }

    public static final PickerItem<InvoicePaymentType> toPickerItem(InvoicePaymentType invoicePaymentType) {
        Intrinsics.checkNotNullParameter(invoicePaymentType, "<this>");
        return new PickerItem<>(invoicePaymentType.getDisplayName(), invoicePaymentType.getDisplayName(), invoicePaymentType, false);
    }
}
