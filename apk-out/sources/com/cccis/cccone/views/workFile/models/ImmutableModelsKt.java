package com.cccis.cccone.views.workFile.models;

import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.VehicleCondition;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.framework.core.common.tools.DateExtensionsKt;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.OffsetDateTime;

/* JADX INFO: compiled from: ImmutableModels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0000\u001a\u00020\u0003*\u00020\u0004\u001a\f\u0010\u0005\u001a\u00020\u0006*\u00020\u0004H\u0002\u001a\u0012\u0010\u0007\u001a\u00020\b*\u00020\u00042\u0006\u0010\u0000\u001a\u00020\u0003\u001a\u001a\u0010\t\u001a\u00020\b*\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f\u001a1\u0010\r\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u0001H\u000e2\b\u0010\u0010\u001a\u0004\u0018\u0001H\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"immutable", "Lcom/cccis/cccone/views/workFile/models/ImmutableWorkfile;", "Lcom/cccis/cccone/domainobjects/WorkFile;", "Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "Lcom/cccis/cccone/domainobjects/Vehicle;", "immutableLicensePlate", "Lcom/cccis/cccone/views/workFile/models/ImmutableLicensePlate;", "updateWith", "", "mergeForAddVin", "vehicle", "vin", "", "getValue", "T", "sourceValue", "targetValue", "overwrite", "", "(Ljava/lang/Object;Ljava/lang/Object;Z)Ljava/lang/Object;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ImmutableModelsKt {
    private static final <T> T getValue(T t, T t2, boolean z) {
        return ((z || t == null || t2 == null) && t2 != null) ? t2 : t;
    }

    public static final ImmutableWorkfile immutable(WorkFile workFile) {
        Intrinsics.checkNotNullParameter(workFile, "<this>");
        Vehicle vehicleInfo = workFile.vehicleInfo;
        Intrinsics.checkNotNullExpressionValue(vehicleInfo, "vehicleInfo");
        return new ImmutableWorkfile(immutable(vehicleInfo), workFile.attachments);
    }

    public static final ImmutableVehicle immutable(Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(vehicle, "<this>");
        Date date = vehicle.productionDate;
        OffsetDateTime utcOffsetDateTime = date != null ? DateExtensionsKt.toUtcOffsetDateTime(date) : null;
        ImmutableLicensePlate immutableLicensePlate = immutableLicensePlate(vehicle);
        Long l = vehicle.mileageIn;
        Integer num = vehicle.year;
        PointOfImpact pointOfImpact = vehicle.primaryPOI;
        if (pointOfImpact == null) {
            pointOfImpact = PointOfImpact.POI0;
        }
        PointOfImpact pointOfImpact2 = pointOfImpact;
        PointOfImpact pointOfImpact3 = vehicle.secondaryPOI;
        if (pointOfImpact3 == null) {
            pointOfImpact3 = PointOfImpact.POI0;
        }
        return new ImmutableVehicle(utcOffsetDateTime, immutableLicensePlate, l, num, pointOfImpact2, pointOfImpact3, vehicle.isDrivable, vehicle.exteriorColor, vehicle.interiorColor, vehicle.paintCode, vehicle.trimCode, vehicle.fuelLevel, vehicle.condition, vehicle.makeName, vehicle.makeCode, vehicle.modelName, vehicle.bodyStyleName, vehicle.vin, vehicle.isValid(), vehicle.cccRefID, vehicle.typeCode);
    }

    private static final ImmutableLicensePlate immutableLicensePlate(Vehicle vehicle) {
        String str = vehicle.licensePlateNumber;
        Date date = vehicle.licensePlateExpirationDate;
        return new ImmutableLicensePlate(str, date != null ? DateExtensionsKt.toUtcOffsetDateTime(date) : null, vehicle.licensePlateStateCode);
    }

    public static final void updateWith(Vehicle vehicle, ImmutableVehicle immutable) {
        OffsetDateTime expirationDate;
        Intrinsics.checkNotNullParameter(vehicle, "<this>");
        Intrinsics.checkNotNullParameter(immutable, "immutable");
        vehicle.isDrivable = immutable.isDrivable();
        OffsetDateTime productionDate = immutable.getProductionDate();
        Date date = null;
        vehicle.productionDate = productionDate != null ? DateExtensionsKt.toDate(productionDate) : null;
        vehicle.interiorColor = immutable.getInteriorColor();
        vehicle.exteriorColor = immutable.getExteriorColor();
        vehicle.paintCode = immutable.getPaintCode();
        vehicle.trimCode = immutable.getTrimCode();
        vehicle.fuelLevel = immutable.getFuelLevel();
        vehicle.condition = immutable.getCondition();
        ImmutableLicensePlate licensePlate = immutable.getLicensePlate();
        vehicle.licensePlateNumber = licensePlate != null ? licensePlate.getNumber() : null;
        ImmutableLicensePlate licensePlate2 = immutable.getLicensePlate();
        vehicle.licensePlateStateCode = licensePlate2 != null ? licensePlate2.getStateCode() : null;
        ImmutableLicensePlate licensePlate3 = immutable.getLicensePlate();
        if (licensePlate3 != null && (expirationDate = licensePlate3.getExpirationDate()) != null) {
            date = DateExtensionsKt.toDate(expirationDate);
        }
        vehicle.licensePlateExpirationDate = date;
        vehicle.mileageIn = immutable.getMileage();
        vehicle.primaryPOI = immutable.getPrimaryPointOfImpact();
        vehicle.secondaryPOI = immutable.getSecondaryPointOfImpact();
    }

    public static final void mergeForAddVin(Vehicle vehicle, Vehicle vehicle2, String vin) {
        Intrinsics.checkNotNullParameter(vehicle, "<this>");
        Intrinsics.checkNotNullParameter(vehicle2, "vehicle");
        Intrinsics.checkNotNullParameter(vin, "vin");
        vehicle.year = (Integer) getValue(vehicle.year, vehicle2.year, true);
        vehicle.cccRefID = (String) getValue(vehicle.cccRefID, vehicle2.cccRefID, true);
        vehicle.makeName = (String) getValue(vehicle.makeName, vehicle2.makeName, true);
        vehicle.makeCode = (String) getValue(vehicle.makeCode, vehicle2.makeCode, true);
        vehicle.modelName = (String) getValue(vehicle.modelName, vehicle2.modelName, true);
        vehicle.modelCode = (String) getValue(vehicle.modelCode, vehicle2.modelCode, true);
        vehicle.modelNumber = (String) getValue(vehicle.modelNumber, vehicle2.modelNumber, true);
        vehicle.bodyStyleName = (String) getValue(vehicle.bodyStyleName, vehicle2.bodyStyleName, true);
        vehicle.bodyStyleCode = (String) getValue(vehicle.bodyStyleCode, vehicle2.bodyStyleCode, true);
        vehicle.engineName = (String) getValue(vehicle.engineName, vehicle2.engineName, true);
        vehicle.engineCode = (String) getValue(vehicle.engineCode, vehicle2.engineCode, true);
        vehicle.motorChapterID = (String) getValue(vehicle.motorChapterID, vehicle2.motorChapterID, true);
        vehicle.motorSubID = (String) getValue(vehicle.motorSubID, vehicle2.motorSubID, true);
        vehicle.vin = (String) getValue(vehicle.vin, vin, true);
        vehicle.productionDate = (Date) getValue(vehicle.productionDate, vehicle2.productionDate, false);
        vehicle.interiorColor = (String) getValue(vehicle.interiorColor, vehicle2.interiorColor, false);
        vehicle.exteriorColor = (String) getValue(vehicle.exteriorColor, vehicle2.exteriorColor, false);
        vehicle.paintCode = (String) getValue(vehicle.paintCode, vehicle2.paintCode, false);
        vehicle.trimCode = (String) getValue(vehicle.trimCode, vehicle2.trimCode, false);
        vehicle.primaryPOI = (PointOfImpact) getValue(vehicle.primaryPOI, vehicle2.primaryPOI, false);
        vehicle.secondaryPOI = (PointOfImpact) getValue(vehicle.secondaryPOI, vehicle2.secondaryPOI, false);
        vehicle.isDrivable = (Boolean) getValue(vehicle.isDrivable, vehicle2.isDrivable, false);
        vehicle.condition = (VehicleCondition) getValue(vehicle.condition, vehicle2.condition, false);
        vehicle.fuelLevel = (Integer) getValue(vehicle.fuelLevel, vehicle2.fuelLevel, false);
        vehicle.licensePlateNumber = (String) getValue(vehicle.licensePlateNumber, vehicle2.licensePlateNumber, false);
        vehicle.licensePlateStateCode = (String) getValue(vehicle.licensePlateStateCode, vehicle2.licensePlateStateCode, false);
        vehicle.licensePlateExpirationDate = (Date) getValue(vehicle.licensePlateExpirationDate, vehicle2.licensePlateExpirationDate, false);
        vehicle.mileageIn = (Long) getValue(vehicle.mileageIn, vehicle2.mileageIn, false);
        vehicle.options = vehicle2.options;
        vehicle.optionSetCode = vehicle2.optionSetCode;
        vehicle.setSelectedOptionCodes(vehicle2.getSelectedOptionCodes());
        vehicle.package1 = vehicle2.package1;
        vehicle.package2 = vehicle2.package2;
        vehicle.selectedPackages = vehicle2.selectedPackages;
        vehicle.installedOptions = vehicle2.installedOptions;
        vehicle.installedPackages = vehicle2.installedPackages;
    }
}
