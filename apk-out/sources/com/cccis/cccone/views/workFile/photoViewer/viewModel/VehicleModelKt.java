package com.cccis.cccone.views.workFile.photoViewer.viewModel;

import com.cccis.cccone.p002domainobjects.Vehicle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toVehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/VehicleModel;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VehicleModelKt {
    public static final Vehicle toVehicle(VehicleModel vehicleModel) {
        Intrinsics.checkNotNullParameter(vehicleModel, "<this>");
        Vehicle vehicle = new Vehicle();
        vehicle.cccRefID = vehicleModel.getCccRefID();
        vehicle.typeCode = vehicleModel.getTypeCode();
        vehicle.vin = vehicleModel.getVinNumber();
        vehicle.year = vehicleModel.getYear();
        vehicle.primaryPOI = vehicleModel.getPrimaryPOI();
        vehicle.secondaryPOI = vehicleModel.getSecondaryPOI();
        vehicle.productionDate = vehicleModel.getProductionDate();
        vehicle.isDrivable = vehicleModel.getIsDrivable();
        vehicle.condition = vehicleModel.getCondition();
        vehicle.fuelLevel = vehicleModel.getFuelLevel();
        vehicle.interiorColor = vehicleModel.getInteriorColor();
        vehicle.exteriorColor = vehicleModel.getExteriorColor();
        vehicle.trimCode = vehicleModel.getTrimCode();
        vehicle.paintCode = vehicleModel.getPaintCode();
        vehicle.licensePlateStateCode = vehicleModel.getLicensePlateStateCode();
        vehicle.licensePlateNumber = vehicleModel.getLicensePlateNumber();
        vehicle.mileageIn = vehicleModel.getMileageIn();
        vehicle.licensePlateExpirationDate = vehicleModel.getLicensePlateExpirationDate();
        return vehicle;
    }
}
