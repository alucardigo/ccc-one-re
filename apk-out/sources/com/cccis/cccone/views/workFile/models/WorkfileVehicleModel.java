package com.cccis.cccone.views.workFile.models;

import com.cccis.cccone.p002domainobjects.InsuranceCompany;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.WorkfileVehicleCardViewModel;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficeImpactPointRepository;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficePoiLabels;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleConditionViewModel;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleDriveStatusViewModel;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleExteriorViewModel;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleExteriorViewModelKt;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleFuelLevelViewModel;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleInteriorViewModel;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleLicenseViewModel;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleOdometerViewModel;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleOdometerViewModelKt;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehiclePointOfImpactViewModel;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.domainObjects.USState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileVehicleModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\u000f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010I\u001a\u00020\nHÆ\u0003J\t\u0010J\u001a\u00020\fHÆ\u0003J\t\u0010K\u001a\u00020\u000eHÆ\u0003JM\u0010L\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0014\u0010M\u001a\u00020\n2\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010O\u001a\u00020PHÖ\u0081\u0004J\n\u0010Q\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\"\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020'¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010*\u001a\u00020+¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010.\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u00102\u001a\u000203¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u00106\u001a\u000207¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010:\u001a\u00020;¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0011\u0010>\u001a\u00020?¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0011\u0010B\u001a\u00020C¢\u0006\b\n\u0000\u001a\u0004\bD\u0010E¨\u0006R"}, d2 = {"Lcom/cccis/cccone/views/workFile/models/WorkfileVehicleModel;", "", "workfileModel", "Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "states", "", "Lcom/cccis/framework/core/common/domainObjects/USState;", "defaultStateCode", "", "isEditable", "", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "claimOfficeImpactPoints", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;", "<init>", "(Lcom/cccis/cccone/views/workFile/models/WorkFileModel;Ljava/util/List;Ljava/lang/String;ZLcom/cccis/framework/core/android/tools/ResourceResolver;Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;)V", "getWorkfileModel", "()Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "getStates", "()Ljava/util/List;", "getDefaultStateCode", "()Ljava/lang/String;", "()Z", "getResources", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "getClaimOfficeImpactPoints", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;", "vehicle", "Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "attachments", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "poiLabels", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficePoiLabels;", "vehiclePrimary", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/WorkfileVehicleCardViewModel;", "getVehiclePrimary", "()Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/WorkfileVehicleCardViewModel;", "pointOfImpact", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehiclePointOfImpactViewModel;", "getPointOfImpact", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehiclePointOfImpactViewModel;", "driveStatus", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleDriveStatusViewModel;", "getDriveStatus", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleDriveStatusViewModel;", "vehicleCondition", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleConditionViewModel;", "getVehicleCondition", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleConditionViewModel;", "fuelLevel", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleFuelLevelViewModel;", "getFuelLevel", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleFuelLevelViewModel;", "exterior", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleExteriorViewModel;", "getExterior", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleExteriorViewModel;", "interior", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleInteriorViewModel;", "getInterior", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleInteriorViewModel;", "odometer", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleOdometerViewModel;", "getOdometer", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleOdometerViewModel;", "license", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleLicenseViewModel;", "getLicense", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleLicenseViewModel;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkfileVehicleModel {
    public static final int $stable = 8;
    private final List<WorkFileAttachment> attachments;
    private final ClaimOfficeImpactPointRepository claimOfficeImpactPoints;
    private final String defaultStateCode;
    private final VehicleDriveStatusViewModel driveStatus;
    private final VehicleExteriorViewModel exterior;
    private final VehicleFuelLevelViewModel fuelLevel;
    private final VehicleInteriorViewModel interior;
    private final boolean isEditable;
    private final VehicleLicenseViewModel license;
    private final VehicleOdometerViewModel odometer;
    private final ClaimOfficePoiLabels poiLabels;
    private final VehiclePointOfImpactViewModel pointOfImpact;
    private final ResourceResolver resources;
    private final List<USState> states;
    private final ImmutableVehicle vehicle;
    private final VehicleConditionViewModel vehicleCondition;
    private final WorkfileVehicleCardViewModel vehiclePrimary;
    private final WorkFileModel workfileModel;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WorkfileVehicleModel copy$default(WorkfileVehicleModel workfileVehicleModel, WorkFileModel workFileModel, List list, String str, boolean z, ResourceResolver resourceResolver, ClaimOfficeImpactPointRepository claimOfficeImpactPointRepository, int i, Object obj) {
        if ((i & 1) != 0) {
            workFileModel = workfileVehicleModel.workfileModel;
        }
        if ((i & 2) != 0) {
            list = workfileVehicleModel.states;
        }
        if ((i & 4) != 0) {
            str = workfileVehicleModel.defaultStateCode;
        }
        if ((i & 8) != 0) {
            z = workfileVehicleModel.isEditable;
        }
        if ((i & 16) != 0) {
            resourceResolver = workfileVehicleModel.resources;
        }
        if ((i & 32) != 0) {
            claimOfficeImpactPointRepository = workfileVehicleModel.claimOfficeImpactPoints;
        }
        ResourceResolver resourceResolver2 = resourceResolver;
        ClaimOfficeImpactPointRepository claimOfficeImpactPointRepository2 = claimOfficeImpactPointRepository;
        return workfileVehicleModel.copy(workFileModel, list, str, z, resourceResolver2, claimOfficeImpactPointRepository2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WorkFileModel getWorkfileModel() {
        return this.workfileModel;
    }

    public final List<USState> component2() {
        return this.states;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDefaultStateCode() {
        return this.defaultStateCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsEditable() {
        return this.isEditable;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ResourceResolver getResources() {
        return this.resources;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ClaimOfficeImpactPointRepository getClaimOfficeImpactPoints() {
        return this.claimOfficeImpactPoints;
    }

    public final WorkfileVehicleModel copy(WorkFileModel workfileModel, List<USState> states, String defaultStateCode, boolean isEditable, ResourceResolver resources, ClaimOfficeImpactPointRepository claimOfficeImpactPoints) {
        Intrinsics.checkNotNullParameter(workfileModel, "workfileModel");
        Intrinsics.checkNotNullParameter(states, "states");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(claimOfficeImpactPoints, "claimOfficeImpactPoints");
        return new WorkfileVehicleModel(workfileModel, states, defaultStateCode, isEditable, resources, claimOfficeImpactPoints);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileVehicleModel)) {
            return false;
        }
        WorkfileVehicleModel workfileVehicleModel = (WorkfileVehicleModel) other;
        return Intrinsics.areEqual(this.workfileModel, workfileVehicleModel.workfileModel) && Intrinsics.areEqual(this.states, workfileVehicleModel.states) && Intrinsics.areEqual(this.defaultStateCode, workfileVehicleModel.defaultStateCode) && this.isEditable == workfileVehicleModel.isEditable && Intrinsics.areEqual(this.resources, workfileVehicleModel.resources) && Intrinsics.areEqual(this.claimOfficeImpactPoints, workfileVehicleModel.claimOfficeImpactPoints);
    }

    public int hashCode() {
        int iHashCode = ((this.workfileModel.hashCode() * 31) + this.states.hashCode()) * 31;
        String str = this.defaultStateCode;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isEditable)) * 31) + this.resources.hashCode()) * 31) + this.claimOfficeImpactPoints.hashCode();
    }

    public String toString() {
        return "WorkfileVehicleModel(workfileModel=" + this.workfileModel + ", states=" + this.states + ", defaultStateCode=" + this.defaultStateCode + ", isEditable=" + this.isEditable + ", resources=" + this.resources + ", claimOfficeImpactPoints=" + this.claimOfficeImpactPoints + ")";
    }

    public WorkfileVehicleModel(WorkFileModel workfileModel, List<USState> states, String str, boolean z, ResourceResolver resources, ClaimOfficeImpactPointRepository claimOfficeImpactPoints) {
        Intrinsics.checkNotNullParameter(workfileModel, "workfileModel");
        Intrinsics.checkNotNullParameter(states, "states");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(claimOfficeImpactPoints, "claimOfficeImpactPoints");
        this.workfileModel = workfileModel;
        this.states = states;
        this.defaultStateCode = str;
        this.isEditable = z;
        this.resources = resources;
        this.claimOfficeImpactPoints = claimOfficeImpactPoints;
        Vehicle vehicleInfo = workfileModel.getVehicleInfo();
        Intrinsics.checkNotNull(vehicleInfo);
        ImmutableVehicle immutableVehicleImmutable = ImmutableModelsKt.immutable(vehicleInfo);
        this.vehicle = immutableVehicleImmutable;
        List<WorkFileAttachment> attachments = workfileModel.getAttachments();
        this.attachments = attachments;
        InsuranceCompany insuranceCompany = workfileModel.getClaimInfo().getInsuranceCompany();
        ClaimOfficePoiLabels claimOfficePoiLabelsLabelsFor = claimOfficeImpactPoints.labelsFor(insuranceCompany != null ? insuranceCompany.carrierCode : null);
        this.poiLabels = claimOfficePoiLabelsLabelsFor;
        this.vehiclePrimary = new WorkfileVehicleCardViewModel(resources, immutableVehicleImmutable, workfileModel.getAttachments(), z);
        this.pointOfImpact = new VehiclePointOfImpactViewModel(immutableVehicleImmutable, z, resources, claimOfficePoiLabelsLabelsFor);
        this.driveStatus = new VehicleDriveStatusViewModel(immutableVehicleImmutable, z, resources);
        this.vehicleCondition = new VehicleConditionViewModel(immutableVehicleImmutable, resources, z);
        this.fuelLevel = new VehicleFuelLevelViewModel(immutableVehicleImmutable, resources, z);
        this.exterior = VehicleExteriorViewModelKt.create(VehicleExteriorViewModel.INSTANCE, immutableVehicleImmutable, attachments, resources, z);
        this.interior = VehicleInteriorViewModel.INSTANCE.create(immutableVehicleImmutable, attachments, resources, z);
        this.odometer = VehicleOdometerViewModelKt.create(VehicleOdometerViewModel.INSTANCE, immutableVehicleImmutable, attachments, resources, z);
        this.license = new VehicleLicenseViewModel(immutableVehicleImmutable.getLicensePlate(), resources, attachments, states, str, z);
    }

    public final WorkFileModel getWorkfileModel() {
        return this.workfileModel;
    }

    public final List<USState> getStates() {
        return this.states;
    }

    public final String getDefaultStateCode() {
        return this.defaultStateCode;
    }

    public final boolean isEditable() {
        return this.isEditable;
    }

    public final ResourceResolver getResources() {
        return this.resources;
    }

    public final ClaimOfficeImpactPointRepository getClaimOfficeImpactPoints() {
        return this.claimOfficeImpactPoints;
    }

    public final WorkfileVehicleCardViewModel getVehiclePrimary() {
        return this.vehiclePrimary;
    }

    public final VehiclePointOfImpactViewModel getPointOfImpact() {
        return this.pointOfImpact;
    }

    public final VehicleDriveStatusViewModel getDriveStatus() {
        return this.driveStatus;
    }

    public final VehicleConditionViewModel getVehicleCondition() {
        return this.vehicleCondition;
    }

    public final VehicleFuelLevelViewModel getFuelLevel() {
        return this.fuelLevel;
    }

    public final VehicleExteriorViewModel getExterior() {
        return this.exterior;
    }

    public final VehicleInteriorViewModel getInterior() {
        return this.interior;
    }

    public final VehicleOdometerViewModel getOdometer() {
        return this.odometer;
    }

    public final VehicleLicenseViewModel getLicense() {
        return this.license;
    }
}
