package com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.UserSessionScope;
import com.cccis.cccone.p002domainobjects.ReferenceDataType;
import com.cccis.cccone.p002domainobjects.RepairFacilityReferenceData;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.estimating.vehicle.EstimatingVehicle;
import com.cccis.cccone.p002domainobjects.estimating.vehicle.TryApplyBuildSheetResult;
import com.cccis.cccone.p002domainobjects.estimating.vehicle.VehicleOptions;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuildSheetUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@UserSessionScope
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/services/referenceData/ReferenceDataService;)V", "isBuildSheetsEnabled", "", "()Z", "shouldDisplayInstalledOptions", "workfile", "Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "mergeBuildSheet", "", "result", "Lcom/cccis/cccone/domainobjects/estimating/vehicle/TryApplyBuildSheetResult;", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BuildSheetUtil {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private final ReferenceDataService referenceDataService;

    @Inject
    public BuildSheetUtil(AppViewModel appViewModel, ReferenceDataService referenceDataService) {
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        this.appViewModel = appViewModel;
        this.referenceDataService = referenceDataService;
    }

    public final boolean isBuildSheetsEnabled() {
        for (RepairFacilityReferenceData repairFacilityReferenceData : this.referenceDataService.mo10966getItemList(ReferenceDataType.REFERENCE_DATA_TYPE_REPAIR_FACILITIES, true)) {
            if (repairFacilityReferenceData.repairFacilityID == this.appViewModel.requireSelectedRepairFacility().id) {
                return this.appViewModel.hasBuildSheetsFeature() && repairFacilityReferenceData.isBuildSheetEnabled;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final boolean shouldDisplayInstalledOptions(WorkFileModel workfile) {
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        return Intrinsics.areEqual((Object) workfile.getBuildSheetApplied(), (Object) true) && isBuildSheetsEnabled();
    }

    public final void mergeBuildSheet(TryApplyBuildSheetResult result, Vehicle vehicle) {
        List<String> selectedPackages;
        String productionDate;
        Number year;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        VehicleOptions options = result.getOptions();
        Date dateConvertToDateUnsafe = null;
        vehicle.cccRefID = options != null ? options.getStandardVehicleId() : null;
        EstimatingVehicle vehicle2 = result.getVehicle();
        vehicle.typeCode = vehicle2 != null ? vehicle2.getTypeCode() : null;
        EstimatingVehicle vehicle3 = result.getVehicle();
        vehicle.year = (vehicle3 == null || (year = vehicle3.getYear()) == null) ? null : Integer.valueOf(year.intValue());
        EstimatingVehicle vehicle4 = result.getVehicle();
        vehicle.makeName = vehicle4 != null ? vehicle4.getMakeName() : null;
        EstimatingVehicle vehicle5 = result.getVehicle();
        vehicle.modelName = vehicle5 != null ? vehicle5.getModelName() : null;
        EstimatingVehicle vehicle6 = result.getVehicle();
        vehicle.bodyStyleName = vehicle6 != null ? vehicle6.getBodyStyleName() : null;
        EstimatingVehicle vehicle7 = result.getVehicle();
        vehicle.engineName = vehicle7 != null ? vehicle7.getEngineName() : null;
        EstimatingVehicle vehicle8 = result.getVehicle();
        vehicle.interiorColor = vehicle8 != null ? vehicle8.getInteriorColor() : null;
        EstimatingVehicle vehicle9 = result.getVehicle();
        vehicle.exteriorColor = vehicle9 != null ? vehicle9.getExteriorColor() : null;
        EstimatingVehicle vehicle10 = result.getVehicle();
        vehicle.trimCode = vehicle10 != null ? vehicle10.getTrimCode() : null;
        EstimatingVehicle vehicle11 = result.getVehicle();
        vehicle.paintCode = vehicle11 != null ? vehicle11.getPaintCode() : null;
        VehicleOptions options2 = result.getOptions();
        vehicle.setSelectedOptionCodes(options2 != null ? options2.getSelectedOptions() : null);
        VehicleOptions options3 = result.getOptions();
        vehicle.optionSetCode = options3 != null ? options3.getOptionSetCode() : null;
        VehicleOptions options4 = result.getOptions();
        vehicle.installedOptions = options4 != null ? options4.getInstalledOptions() : null;
        VehicleOptions options5 = result.getOptions();
        vehicle.installedPackages = options5 != null ? options5.getInstalledPackages() : null;
        EstimatingVehicle vehicle12 = result.getVehicle();
        if (vehicle12 != null && (productionDate = vehicle12.getProductionDate()) != null) {
            try {
                dateConvertToDateUnsafe = DateTimeUtil.convertToDateUnsafe(productionDate, "yyyy-MM-dd'T'HH:mm:ss");
            } catch (Throwable th) {
                Tracer.traceError(th, "error parsing vehicle production-date: [" + productionDate + "]", new Object[0]);
            }
            vehicle.productionDate = dateConvertToDateUnsafe;
        }
        VehicleOptions options6 = result.getOptions();
        if (options6 == null || (selectedPackages = options6.getSelectedPackages()) == null) {
            return;
        }
        vehicle.selectedPackages = selectedPackages;
    }
}
