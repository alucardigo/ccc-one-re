package com.cccis.cccone.p002domainobjects.estimating.vehicle;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TryApplyBuildSheetResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/domainobjects/estimating/vehicle/TryApplyBuildSheetResult;", "", "wasBuildSheetUsed", "", "errors", "", "", "vehicle", "Lcom/cccis/cccone/domainobjects/estimating/vehicle/EstimatingVehicle;", "options", "Lcom/cccis/cccone/domainobjects/estimating/vehicle/VehicleOptions;", "wasVehicleEquipmentReportGenerated", "<init>", "(ZLjava/util/List;Lcom/cccis/cccone/domainobjects/estimating/vehicle/EstimatingVehicle;Lcom/cccis/cccone/domainobjects/estimating/vehicle/VehicleOptions;Z)V", "getWasBuildSheetUsed", "()Z", "getErrors", "()Ljava/util/List;", "getVehicle", "()Lcom/cccis/cccone/domainobjects/estimating/vehicle/EstimatingVehicle;", "getOptions", "()Lcom/cccis/cccone/domainobjects/estimating/vehicle/VehicleOptions;", "getWasVehicleEquipmentReportGenerated", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TryApplyBuildSheetResult {
    private final List<String> errors;
    private final VehicleOptions options;
    private final EstimatingVehicle vehicle;
    private final boolean wasBuildSheetUsed;
    private final boolean wasVehicleEquipmentReportGenerated;

    public TryApplyBuildSheetResult(boolean z, List<String> list, EstimatingVehicle estimatingVehicle, VehicleOptions vehicleOptions, boolean z2) {
        this.wasBuildSheetUsed = z;
        this.errors = list;
        this.vehicle = estimatingVehicle;
        this.options = vehicleOptions;
        this.wasVehicleEquipmentReportGenerated = z2;
    }

    public /* synthetic */ TryApplyBuildSheetResult(boolean z, List list, EstimatingVehicle estimatingVehicle, VehicleOptions vehicleOptions, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : estimatingVehicle, (i & 8) != 0 ? null : vehicleOptions, z2);
    }

    public final boolean getWasBuildSheetUsed() {
        return this.wasBuildSheetUsed;
    }

    public final List<String> getErrors() {
        return this.errors;
    }

    public final EstimatingVehicle getVehicle() {
        return this.vehicle;
    }

    public final VehicleOptions getOptions() {
        return this.options;
    }

    public final boolean getWasVehicleEquipmentReportGenerated() {
        return this.wasVehicleEquipmentReportGenerated;
    }
}
