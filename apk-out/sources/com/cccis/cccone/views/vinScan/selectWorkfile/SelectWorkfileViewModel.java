package com.cccis.cccone.views.vinScan.selectWorkfile;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.p002domainobjects.VinDecodeVehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.views.vinScan.VinScanProcessor;
import com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewModel;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.framework.barcodeScanner.VinCaptureInfo;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectWorkfileViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001.Bc\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\"\u0010)\u001a\u0004\u0018\u00010\u00042\u0006\u0010*\u001a\u00020\u00042\b\u0010+\u001a\u0004\u0018\u00010,H\u0086@¢\u0006\u0002\u0010-R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileViewModel;", "Lcom/cccis/cccone/views/vinScan/common/BaseVinScanStepViewModel;", "workFiles", "", "Lcom/cccis/cccone/domainobjects/WorkFile;", "vehicles", "Lcom/cccis/cccone/domainobjects/VinDecodeVehicle;", "vinCaptureInfo", "Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "vinScanProcessorFactory", "Lcom/cccis/cccone/views/vinScan/VinScanProcessor$Factory;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "estimatingApiProvider", "Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "estimateSessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "workfileLockPromptProvider", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "buildSheetUtil", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;Lcom/cccis/cccone/views/vinScan/VinScanProcessor$Factory;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/app/net/EstimatingApiProvider;Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;)V", "getVinCaptureInfo", "()Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "getVinScanProcessorFactory", "()Lcom/cccis/cccone/views/vinScan/VinScanProcessor$Factory;", "selectedWorkFile", "Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileCellViewModel;", "getSelectedWorkFile", "()Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileCellViewModel;", "setSelectedWorkFile", "(Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileCellViewModel;)V", "workFileViewModels", "", "getWorkFileViewModels", "()Ljava/util/List;", "processor", "Lcom/cccis/cccone/views/vinScan/VinScanProcessor;", "processWorkfile", "workFile", "standardVehicle", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SelectWorkfileViewModel extends BaseVinScanStepViewModel {
    public static final int $stable = 8;
    private final VinScanProcessor processor;
    private SelectWorkfileCellViewModel selectedWorkFile;
    private final VinCaptureInfo vinCaptureInfo;
    private final VinScanProcessor.Factory vinScanProcessorFactory;
    private final List<SelectWorkfileCellViewModel> workFileViewModels;

    public final VinCaptureInfo getVinCaptureInfo() {
        return this.vinCaptureInfo;
    }

    public final VinScanProcessor.Factory getVinScanProcessorFactory() {
        return this.vinScanProcessorFactory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectWorkfileViewModel(List<? extends WorkFile> workFiles, List<? extends VinDecodeVehicle> vehicles, VinCaptureInfo vinCaptureInfo, VinScanProcessor.Factory vinScanProcessorFactory, IAnalyticsService analyticsService, AppViewModel appViewModel, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimateSessionManager, WorkfileLockPromptProvider workfileLockPromptProvider, BuildSheetUtil buildSheetUtil) {
        super(analyticsService, appViewModel, estimatingApiProvider, estimateSessionManager, workfileLockPromptProvider, buildSheetUtil);
        Intrinsics.checkNotNullParameter(workFiles, "workFiles");
        Intrinsics.checkNotNullParameter(vehicles, "vehicles");
        Intrinsics.checkNotNullParameter(vinCaptureInfo, "vinCaptureInfo");
        Intrinsics.checkNotNullParameter(vinScanProcessorFactory, "vinScanProcessorFactory");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(estimatingApiProvider, "estimatingApiProvider");
        Intrinsics.checkNotNullParameter(estimateSessionManager, "estimateSessionManager");
        Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "workfileLockPromptProvider");
        Intrinsics.checkNotNullParameter(buildSheetUtil, "buildSheetUtil");
        this.vinCaptureInfo = vinCaptureInfo;
        this.vinScanProcessorFactory = vinScanProcessorFactory;
        this.workFileViewModels = new ArrayList();
        this.processor = VinScanProcessor.Factory.createInstance$default(vinScanProcessorFactory, vinCaptureInfo, null, 2, null);
        setVinDecodeVehicles(CollectionsKt.toMutableList((Collection) vehicles));
        Iterator<? extends WorkFile> it = workFiles.iterator();
        while (it.hasNext()) {
            this.workFileViewModels.add(new SelectWorkfileCellViewModel(it.next(), appViewModel));
        }
    }

    public final SelectWorkfileCellViewModel getSelectedWorkFile() {
        return this.selectedWorkFile;
    }

    public final void setSelectedWorkFile(SelectWorkfileCellViewModel selectWorkfileCellViewModel) {
        this.selectedWorkFile = selectWorkfileCellViewModel;
    }

    public final List<SelectWorkfileCellViewModel> getWorkFileViewModels() {
        return this.workFileViewModels;
    }

    public final Object processWorkfile(WorkFile workFile, StandardVehicle standardVehicle, Continuation<? super WorkFile> continuation) {
        this.processor.setWorkfile(workFile);
        this.processor.setStandardVehicle(standardVehicle);
        return this.processor.processAsync(continuation);
    }

    /* JADX INFO: compiled from: SelectWorkfileViewModel.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JZ\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileViewModel$Factory;", "", "vinScanProcessorFactory", "Lcom/cccis/cccone/views/vinScan/VinScanProcessor$Factory;", "<init>", "(Lcom/cccis/cccone/views/vinScan/VinScanProcessor$Factory;)V", "getVinScanProcessorFactory", "()Lcom/cccis/cccone/views/vinScan/VinScanProcessor$Factory;", "createInstance", "Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileViewModel;", "workFiles", "", "Lcom/cccis/cccone/domainobjects/WorkFile;", "vehicles", "Lcom/cccis/cccone/domainobjects/VinDecodeVehicle;", "vinCaptureInfo", "Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "estimatingApiProvider", "Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "estimateSessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "workfileLockPromptProvider", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "buildSheetUtil", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 8;
        private final VinScanProcessor.Factory vinScanProcessorFactory;

        public Factory(VinScanProcessor.Factory vinScanProcessorFactory) {
            Intrinsics.checkNotNullParameter(vinScanProcessorFactory, "vinScanProcessorFactory");
            this.vinScanProcessorFactory = vinScanProcessorFactory;
        }

        public final VinScanProcessor.Factory getVinScanProcessorFactory() {
            return this.vinScanProcessorFactory;
        }

        public final SelectWorkfileViewModel createInstance(List<? extends WorkFile> workFiles, List<? extends VinDecodeVehicle> vehicles, VinCaptureInfo vinCaptureInfo, AppViewModel appViewModel, IAnalyticsService analyticsService, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimateSessionManager, WorkfileLockPromptProvider workfileLockPromptProvider, BuildSheetUtil buildSheetUtil) {
            Intrinsics.checkNotNullParameter(workFiles, "workFiles");
            Intrinsics.checkNotNullParameter(vehicles, "vehicles");
            Intrinsics.checkNotNullParameter(vinCaptureInfo, "vinCaptureInfo");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            Intrinsics.checkNotNullParameter(estimatingApiProvider, "estimatingApiProvider");
            Intrinsics.checkNotNullParameter(estimateSessionManager, "estimateSessionManager");
            Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "workfileLockPromptProvider");
            Intrinsics.checkNotNullParameter(buildSheetUtil, "buildSheetUtil");
            return new SelectWorkfileViewModel(workFiles, vehicles, vinCaptureInfo, this.vinScanProcessorFactory, analyticsService, appViewModel, estimatingApiProvider, estimateSessionManager, workfileLockPromptProvider, buildSheetUtil);
        }
    }
}
