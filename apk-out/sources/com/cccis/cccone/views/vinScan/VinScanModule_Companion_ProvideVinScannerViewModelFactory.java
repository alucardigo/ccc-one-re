package com.cccis.cccone.views.vinScan;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.services.vinDecode.VinDecodeRestApi;
import com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class VinScanModule_Companion_ProvideVinScannerViewModelFactory implements Factory<VinScannerViewModel> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<BuildSheetUtil> buildSheetUtilProvider;
    private final Provider<EstimatingApiProvider> estimatingApiProvider;
    private final Provider<EstimatingSessionManager> estimatingSessionManagerProvider;
    private final Provider<VinDecodeRestApi> vinDecodeRestApiProvider;
    private final Provider<WorkfileLockPromptProvider> workfileLockPromptProvider;

    private VinScanModule_Companion_ProvideVinScannerViewModelFactory(Provider<VinDecodeRestApi> provider, Provider<AppViewModel> provider2, Provider<IAnalyticsService> provider3, Provider<EstimatingApiProvider> provider4, Provider<EstimatingSessionManager> provider5, Provider<WorkfileLockPromptProvider> provider6, Provider<BuildSheetUtil> provider7) {
        this.vinDecodeRestApiProvider = provider;
        this.appViewModelProvider = provider2;
        this.analyticsServiceProvider = provider3;
        this.estimatingApiProvider = provider4;
        this.estimatingSessionManagerProvider = provider5;
        this.workfileLockPromptProvider = provider6;
        this.buildSheetUtilProvider = provider7;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public VinScannerViewModel get() {
        return provideVinScannerViewModel(this.vinDecodeRestApiProvider.get(), this.appViewModelProvider.get(), this.analyticsServiceProvider.get(), this.estimatingApiProvider.get(), this.estimatingSessionManagerProvider.get(), this.workfileLockPromptProvider.get(), this.buildSheetUtilProvider.get());
    }

    public static VinScanModule_Companion_ProvideVinScannerViewModelFactory create(Provider<VinDecodeRestApi> provider, Provider<AppViewModel> provider2, Provider<IAnalyticsService> provider3, Provider<EstimatingApiProvider> provider4, Provider<EstimatingSessionManager> provider5, Provider<WorkfileLockPromptProvider> provider6, Provider<BuildSheetUtil> provider7) {
        return new VinScanModule_Companion_ProvideVinScannerViewModelFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static VinScannerViewModel provideVinScannerViewModel(VinDecodeRestApi vinDecodeRestApi, AppViewModel appViewModel, IAnalyticsService iAnalyticsService, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimatingSessionManager, WorkfileLockPromptProvider workfileLockPromptProvider, BuildSheetUtil buildSheetUtil) {
        return (VinScannerViewModel) Preconditions.checkNotNullFromProvides(VinScanModule.INSTANCE.provideVinScannerViewModel(vinDecodeRestApi, appViewModel, iAnalyticsService, estimatingApiProvider, estimatingSessionManager, workfileLockPromptProvider, buildSheetUtil));
    }
}
