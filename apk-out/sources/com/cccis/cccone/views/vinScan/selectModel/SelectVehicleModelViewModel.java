package com.cccis.cccone.views.vinScan.selectModel;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.vehicle.ITrimVehicle;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewModel;
import com.cccis.cccone.views.vinScan.common.BuildSheetInfo;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.framework.barcodeScanner.VinCaptureInfo;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectVehicleModelViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001Bc\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"¨\u0006%"}, d2 = {"Lcom/cccis/cccone/views/vinScan/selectModel/SelectVehicleModelViewModel;", "Lcom/cccis/cccone/views/vinScan/common/BaseVinScanStepViewModel;", "workFile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "vehicles", "", "Lcom/cccis/cccone/domainobjects/vehicle/ITrimVehicle;", "vinCaptureInfo", "Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "buildSheetInfo", "Lcom/cccis/cccone/views/vinScan/common/BuildSheetInfo;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "estimatingApiProvider", "Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "estimateSessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "workfileLockPromptProvider", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "buildSheetUtil", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFile;Ljava/util/List;Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;Lcom/cccis/cccone/views/vinScan/common/BuildSheetInfo;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/app/net/EstimatingApiProvider;Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;)V", "getWorkFile", "()Lcom/cccis/cccone/domainobjects/WorkFile;", "getVehicles", "()Ljava/util/List;", "getVinCaptureInfo", "()Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "vin", "", "getVin", "()Ljava/lang/String;", "primaryVehicleDescription", "getPrimaryVehicleDescription", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SelectVehicleModelViewModel extends BaseVinScanStepViewModel {
    public static final int $stable = 8;
    private final String primaryVehicleDescription;
    private final List<ITrimVehicle> vehicles;
    private final String vin;
    private final VinCaptureInfo vinCaptureInfo;
    private final WorkFile workFile;

    public /* synthetic */ SelectVehicleModelViewModel(WorkFile workFile, List list, VinCaptureInfo vinCaptureInfo, BuildSheetInfo buildSheetInfo, IAnalyticsService iAnalyticsService, AppViewModel appViewModel, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimatingSessionManager, WorkfileLockPromptProvider workfileLockPromptProvider, BuildSheetUtil buildSheetUtil, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(workFile, list, vinCaptureInfo, (i & 8) != 0 ? null : buildSheetInfo, iAnalyticsService, appViewModel, estimatingApiProvider, estimatingSessionManager, workfileLockPromptProvider, buildSheetUtil);
    }

    public final WorkFile getWorkFile() {
        return this.workFile;
    }

    public final List<ITrimVehicle> getVehicles() {
        return this.vehicles;
    }

    public final VinCaptureInfo getVinCaptureInfo() {
        return this.vinCaptureInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SelectVehicleModelViewModel(WorkFile workFile, List<? extends ITrimVehicle> vehicles, VinCaptureInfo vinCaptureInfo, BuildSheetInfo buildSheetInfo, IAnalyticsService analyticsService, AppViewModel appViewModel, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimateSessionManager, WorkfileLockPromptProvider workfileLockPromptProvider, BuildSheetUtil buildSheetUtil) {
        super(analyticsService, appViewModel, estimatingApiProvider, estimateSessionManager, workfileLockPromptProvider, buildSheetUtil);
        Intrinsics.checkNotNullParameter(vehicles, "vehicles");
        Intrinsics.checkNotNullParameter(vinCaptureInfo, "vinCaptureInfo");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(estimatingApiProvider, "estimatingApiProvider");
        Intrinsics.checkNotNullParameter(estimateSessionManager, "estimateSessionManager");
        Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "workfileLockPromptProvider");
        Intrinsics.checkNotNullParameter(buildSheetUtil, "buildSheetUtil");
        this.workFile = workFile;
        this.vehicles = vehicles;
        this.vinCaptureInfo = vinCaptureInfo;
        this.vin = vinCaptureInfo.getVin();
        this.primaryVehicleDescription = !vehicles.isEmpty() ? ((ITrimVehicle) vehicles.get(0)).vehicleDescription() : "";
        setBuildSheetInfo(buildSheetInfo);
    }

    public final String getVin() {
        return this.vin;
    }

    public final String getPrimaryVehicleDescription() {
        return this.primaryVehicleDescription;
    }
}
