package com.cccis.cccone.views.parts.invoicing.invoiceDetail;

import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkfileSearchResult;
import com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails;
import com.cccis.cccone.xrfmobile.services.WorkfileSearchServiceWrapperKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvoiceRoSearchUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toRepairOrderDetails", "Lcom/cccis/cccone/xrfmobile/common/repairOrder/RepairOrderDetails;", "Lcom/cccis/cccone/domainobjects/WorkfileSearchResult;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class InvoiceRoSearchUtilKt {
    public static final RepairOrderDetails toRepairOrderDetails(WorkfileSearchResult workfileSearchResult) {
        Intrinsics.checkNotNullParameter(workfileSearchResult, "<this>");
        long id = workfileSearchResult.getId();
        String repairOrderNumber = workfileSearchResult.getRepairOrderNumber();
        if (repairOrderNumber == null) {
            repairOrderNumber = "";
        }
        String str = repairOrderNumber;
        String primaryPhotoGuid = workfileSearchResult.getPrimaryPhotoGuid();
        Vehicle vehicleInfo = workfileSearchResult.getVehicleInfo();
        com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle sharedVehicle = vehicleInfo != null ? WorkfileSearchServiceWrapperKt.toSharedVehicle(vehicleInfo) : null;
        Vehicle vehicleInfo2 = workfileSearchResult.getVehicleInfo();
        return new RepairOrderDetails(id, str, primaryPhotoGuid, sharedVehicle, vehicleInfo2 != null ? vehicleInfo2.vin : null);
    }
}
