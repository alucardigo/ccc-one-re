package com.cccis.cccone.p002domainobjects;

import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.OverloadMarker;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt;

/* JADX INFO: compiled from: Vehicle+Ext.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u001a\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010\u0007\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010\n\u001a\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f*\u0004\u0018\u00010\rH\u0002\u001a\u0010\u0010\u000e\u001a\u0004\u0018\u00010\f*\u0004\u0018\u00010\rH\u0002¨\u0006\u000f"}, d2 = {"fromSharedVehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "value", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "toPointOfImpact", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "", "(Ljava/lang/Integer;)Lcom/cccis/cccone/domainobjects/PointOfImpact;", "toVehicleCondition", "Lcom/cccis/cccone/domainobjects/VehicleCondition;", "(Ljava/lang/Integer;)Lcom/cccis/cccone/domainobjects/VehicleCondition;", "toJavaDateUtc", "Ljava/util/Date;", "Lkotlinx/datetime/LocalDateTime;", "toJavaDateLocal", "libCCCDomainObjects"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class Vehicle_ExtKt {

    /* JADX INFO: compiled from: Vehicle+Ext.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class EntriesMappings {
        public static final /* synthetic */ EnumEntries<VehicleCondition> entries$0 = EnumEntriesKt.enumEntries(VehicleCondition.values());
    }

    public static final Vehicle fromSharedVehicle(Vehicle vehicle, Vehicle vehicle2) {
        if (vehicle2 == null) {
            return null;
        }
        Vehicle vehicle3 = new Vehicle();
        vehicle3.typeCode = vehicle2.getTypeCode();
        vehicle3.vin = vehicle2.getVin();
        vehicle3.cccRefID = vehicle2.getCccRefID();
        vehicle3.year = vehicle2.getYear();
        vehicle3.makeName = vehicle2.getMakeName();
        vehicle3.makeCode = vehicle2.getMakeCode();
        vehicle3.modelName = vehicle2.getModelName();
        vehicle3.modelCode = vehicle2.getModelCode();
        vehicle3.modelNumber = vehicle2.getModelNumber();
        vehicle3.bodyStyleName = vehicle2.getBodyStyleName();
        vehicle3.bodyStyleCode = vehicle2.getBodyStyleCode();
        vehicle3.engineName = vehicle2.getEngineName();
        vehicle3.engineCode = vehicle2.getEngineCode();
        vehicle3.isVehicleDecodedFromVin = vehicle2.isVehicleDecodedFromVin();
        vehicle3.isDrivable = vehicle2.isDrivable();
        vehicle3.primaryPOI = toPointOfImpact(vehicle2.getPrimaryPOI());
        vehicle3.secondaryPOI = toPointOfImpact(vehicle2.getSecondaryPOI());
        vehicle3.condition = toVehicleCondition(vehicle2.getCondition());
        vehicle3.fuelLevel = vehicle2.getFuelLevel();
        vehicle3.interiorColor = vehicle2.getInteriorColor();
        vehicle3.exteriorColor = vehicle2.getExteriorColor();
        vehicle3.trimCode = vehicle2.getTrimCode();
        vehicle3.paintCode = vehicle2.getPaintCode();
        vehicle3.licensePlateStateCode = vehicle2.getLicensePlateStateCode();
        vehicle3.licensePlateNumber = vehicle2.getLicensePlateNumber();
        vehicle3.mileageIn = vehicle2.getMileageIn();
        vehicle3.licensePlateExpirationDate = toJavaDateLocal(vehicle2.getLicensePlateExpirationDate());
        vehicle3.productionDate = toJavaDateUtc(vehicle2.getProductionDate());
        vehicle3.motorChapterID = vehicle2.getMotorChapterID();
        vehicle3.motorSubID = vehicle2.getMotorSubID();
        vehicle3.options = vehicle2.getOptions();
        vehicle3.optionSetCode = vehicle2.getOptionSetCode();
        String package1 = vehicle2.getPackage1();
        if (package1 == null) {
            package1 = "";
        }
        vehicle3.package1 = package1;
        String package2 = vehicle2.getPackage2();
        vehicle3.package2 = package2 != null ? package2 : "";
        List<String> selectedPackages = vehicle2.getSelectedPackages();
        vehicle3.selectedPackages = selectedPackages != null ? CollectionsKt.toMutableList((Collection) selectedPackages) : null;
        vehicle3.setSelectedOptionCodes(vehicle2.getSelectedOptionCodes());
        List<String> installedOptions = vehicle2.getInstalledOptions();
        vehicle3.installedOptions = installedOptions != null ? CollectionsKt.toMutableList((Collection) installedOptions) : null;
        List<String> installedPackages = vehicle2.getInstalledPackages();
        vehicle3.installedPackages = installedPackages != null ? CollectionsKt.toMutableList((Collection) installedPackages) : null;
        vehicle3.impactNote = vehicle2.getImpactNote();
        vehicle3.unrelatedPriorDamageNote = vehicle2.getUnrelatedPriorDamageNote();
        return vehicle3;
    }

    private static final PointOfImpact toPointOfImpact(Integer num) {
        Object obj = null;
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        List<PointOfImpact> list = PointOfImpact.getList();
        Intrinsics.checkNotNullExpressionValue(list, "getList(...)");
        for (Object obj2 : list) {
            Integer value = ((PointOfImpact) obj2).getValue();
            if (value != null && value.intValue() == iIntValue) {
                obj = obj2;
                break;
            }
        }
        return (PointOfImpact) obj;
    }

    private static final VehicleCondition toVehicleCondition(Integer num) {
        VehicleCondition vehicleCondition = null;
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        for (VehicleCondition vehicleCondition2 : EntriesMappings.entries$0) {
            Integer value = vehicleCondition2.getValue();
            if (value != null && value.intValue() == iIntValue) {
                vehicleCondition = vehicleCondition2;
                break;
            }
        }
        return vehicleCondition;
    }

    private static final Date toJavaDateUtc(LocalDateTime localDateTime) {
        if (localDateTime != null) {
            return new Date(TimeZoneKt__TimeZoneJvmKt.toInstant$default(localDateTime, TimeZone.INSTANCE.getUTC(), (OverloadMarker) null, 2, (Object) null).toEpochMilliseconds());
        }
        return null;
    }

    private static final Date toJavaDateLocal(LocalDateTime localDateTime) {
        if (localDateTime != null) {
            return new Date(TimeZoneKt__TimeZoneJvmKt.toInstant$default(localDateTime, TimeZone.INSTANCE.currentSystemDefault(), (OverloadMarker) null, 2, (Object) null).toEpochMilliseconds());
        }
        return null;
    }
}
