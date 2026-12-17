package com.cccis.cccone.xrfmobile.services;

import com.cccis.cccone.domainObjects.rfcloud.workfileSearch.WorkfileSearchResult;
import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.VehicleCondition;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Instant;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt;

/* JADX INFO: compiled from: WorkfileSearchServiceWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005\u001a\n\u0010\u0006\u001a\u00020\u0007*\u00020\b\u001a\u0010\u0010\t\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0002H\u0002¨\u0006\n"}, d2 = {"toLocalDateTime", "Lkotlinx/datetime/LocalDateTime;", "Ljava/util/Date;", "toSharedWorkfileSearchResult", "Lcom/cccis/cccone/domainObjects/rfcloud/workfileSearch/WorkfileSearchResult;", "Lcom/cccis/cccone/domainobjects/WorkfileSearchResult;", "toSharedVehicle", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "Lcom/cccis/cccone/domainobjects/Vehicle;", "toVehicleUtcLocalDateTime", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileSearchServiceWrapperKt {
    public static final LocalDateTime toLocalDateTime(Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        return TimeZoneKt.toLocalDateTime(Instant.INSTANCE.fromEpochMilliseconds(date.getTime()), TimeZone.INSTANCE.currentSystemDefault());
    }

    public static final WorkfileSearchResult toSharedWorkfileSearchResult(com.cccis.cccone.p002domainobjects.WorkfileSearchResult workfileSearchResult) {
        Intrinsics.checkNotNullParameter(workfileSearchResult, "<this>");
        long id = workfileSearchResult.getId();
        String repairOrderNumber = workfileSearchResult.getRepairOrderNumber();
        String jobNumber = workfileSearchResult.getJobNumber();
        String firstName = workfileSearchResult.getFirstName();
        String lastName = workfileSearchResult.getLastName();
        String companyName = workfileSearchResult.getCompanyName();
        boolean isIndividual = workfileSearchResult.getIsIndividual();
        String primaryPhotoGuid = workfileSearchResult.getPrimaryPhotoGuid();
        Vehicle vehicleInfo = workfileSearchResult.getVehicleInfo();
        com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle sharedVehicle = vehicleInfo != null ? toSharedVehicle(vehicleInfo) : null;
        String insuranceCompanyName = workfileSearchResult.getInsuranceCompanyName();
        String insuranceClaimNumber = workfileSearchResult.getInsuranceClaimNumber();
        String serviceWriterDisplayName = workfileSearchResult.getServiceWriterDisplayName();
        Integer serviceWriterWorkerID = workfileSearchResult.getServiceWriterWorkerID();
        Date vehicleOutDateTime = workfileSearchResult.getVehicleOutDateTime();
        LocalDateTime localDateTime = vehicleOutDateTime != null ? toLocalDateTime(vehicleOutDateTime) : null;
        Date vehicleInDateTime = workfileSearchResult.getVehicleInDateTime();
        return new WorkfileSearchResult(id, repairOrderNumber, jobNumber, firstName, lastName, companyName, isIndividual, primaryPhotoGuid, sharedVehicle, insuranceCompanyName, insuranceClaimNumber, serviceWriterDisplayName, serviceWriterWorkerID, localDateTime, vehicleInDateTime != null ? toLocalDateTime(vehicleInDateTime) : null, workfileSearchResult.getIsVehicleIn(), workfileSearchResult.getIsVehicleOut(), workfileSearchResult.getPhoneNumber());
    }

    public static final com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle toSharedVehicle(Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(vehicle, "<this>");
        String str = vehicle.typeCode;
        String str2 = vehicle.vin;
        String str3 = vehicle.cccRefID;
        Integer num = vehicle.year;
        String str4 = vehicle.makeName;
        String str5 = vehicle.makeCode;
        String str6 = vehicle.modelName;
        String str7 = vehicle.modelCode;
        String str8 = vehicle.modelNumber;
        String str9 = vehicle.bodyStyleName;
        String str10 = vehicle.bodyStyleCode;
        String str11 = vehicle.engineName;
        String str12 = vehicle.engineCode;
        boolean z = vehicle.isVehicleDecodedFromVin;
        Boolean bool = vehicle.isDrivable;
        PointOfImpact pointOfImpact = vehicle.primaryPOI;
        Integer value = pointOfImpact != null ? pointOfImpact.getValue() : null;
        PointOfImpact pointOfImpact2 = vehicle.secondaryPOI;
        Integer value2 = pointOfImpact2 != null ? pointOfImpact2.getValue() : null;
        VehicleCondition vehicleCondition = vehicle.condition;
        Integer value3 = vehicleCondition != null ? vehicleCondition.getValue() : null;
        Integer num2 = vehicle.fuelLevel;
        String str13 = vehicle.interiorColor;
        String str14 = vehicle.exteriorColor;
        String str15 = vehicle.trimCode;
        String str16 = vehicle.paintCode;
        String str17 = vehicle.licensePlateStateCode;
        String str18 = vehicle.licensePlateNumber;
        Long l = vehicle.mileageIn;
        String str19 = vehicle.motorChapterID;
        String str20 = vehicle.motorSubID;
        String str21 = vehicle.options;
        String str22 = vehicle.optionSetCode;
        String str23 = vehicle.package1;
        String str24 = vehicle.package2;
        List<String> list = vehicle.selectedPackages;
        List list2 = list != null ? CollectionsKt.toList(list) : null;
        List<String> list3 = vehicle.installedOptions;
        List list4 = list3 != null ? CollectionsKt.toList(list3) : null;
        List<String> list5 = vehicle.installedPackages;
        return new com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle(str, str2, str3, num, str4, str5, str6, str7, str8, str9, str10, str11, str12, z, bool, value, value2, value3, num2, str13, str14, str15, str16, str17, str18, l, str19, str20, str21, str22, str23, str24, list2, (List) null, list4, list5 != null ? CollectionsKt.toList(list5) : null, vehicle.impactNote, toVehicleUtcLocalDateTime(vehicle.productionDate), toVehicleUtcLocalDateTime(vehicle.licensePlateExpirationDate), vehicle.unrelatedPriorDamageNote, 0, 2, (DefaultConstructorMarker) null);
    }

    private static final LocalDateTime toVehicleUtcLocalDateTime(Date date) {
        if (date != null) {
            return TimeZoneKt.toLocalDateTime(Instant.INSTANCE.fromEpochMilliseconds(date.getTime()), TimeZone.INSTANCE.getUTC());
        }
        return null;
    }
}
