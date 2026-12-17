package com.cccis.cccone.views.vinScan;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.services.workfile.IWorkfileService;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class VinScanModule_Companion_ProvideVinScanProcessorFactoryFactory implements Factory<VinScanProcessor.Factory> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<AttachmentService> attachmentServiceProvider;
    private final Provider<IClientFeatureService> clientFeatureServiceProvider;
    private final Provider<EstimatingApiProvider> estimatingApiProvider;
    private final Provider<EstimatingSessionManager> estimatingSessionManagerProvider;
    private final Provider<IWorkfileService> workFileServiceProvider;
    private final Provider<WorkfileLockPromptProvider> workfileLockPromptProvider;

    private VinScanModule_Companion_ProvideVinScanProcessorFactoryFactory(Provider<IWorkfileService> provider, Provider<AttachmentService> provider2, Provider<AppViewModel> provider3, Provider<IAnalyticsService> provider4, Provider<IClientFeatureService> provider5, Provider<EstimatingApiProvider> provider6, Provider<EstimatingSessionManager> provider7, Provider<WorkfileLockPromptProvider> provider8) {
        this.workFileServiceProvider = provider;
        this.attachmentServiceProvider = provider2;
        this.appViewModelProvider = provider3;
        this.analyticsServiceProvider = provider4;
        this.clientFeatureServiceProvider = provider5;
        this.estimatingApiProvider = provider6;
        this.estimatingSessionManagerProvider = provider7;
        this.workfileLockPromptProvider = provider8;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public VinScanProcessor.Factory get() {
        return provideVinScanProcessorFactory(this.workFileServiceProvider.get(), this.attachmentServiceProvider.get(), this.appViewModelProvider.get(), this.analyticsServiceProvider.get(), this.clientFeatureServiceProvider.get(), this.estimatingApiProvider.get(), this.estimatingSessionManagerProvider.get(), this.workfileLockPromptProvider.get());
    }

    public static VinScanModule_Companion_ProvideVinScanProcessorFactoryFactory create(Provider<IWorkfileService> provider, Provider<AttachmentService> provider2, Provider<AppViewModel> provider3, Provider<IAnalyticsService> provider4, Provider<IClientFeatureService> provider5, Provider<EstimatingApiProvider> provider6, Provider<EstimatingSessionManager> provider7, Provider<WorkfileLockPromptProvider> provider8) {
        return new VinScanModule_Companion_ProvideVinScanProcessorFactoryFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static VinScanProcessor.Factory provideVinScanProcessorFactory(IWorkfileService iWorkfileService, AttachmentService attachmentService, AppViewModel appViewModel, IAnalyticsService iAnalyticsService, IClientFeatureService iClientFeatureService, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimatingSessionManager, WorkfileLockPromptProvider workfileLockPromptProvider) {
        return (VinScanProcessor.Factory) Preconditions.checkNotNullFromProvides(VinScanModule.INSTANCE.provideVinScanProcessorFactory(iWorkfileService, attachmentService, appViewModel, iAnalyticsService, iClientFeatureService, estimatingApiProvider, estimatingSessionManager, workfileLockPromptProvider));
    }
}
