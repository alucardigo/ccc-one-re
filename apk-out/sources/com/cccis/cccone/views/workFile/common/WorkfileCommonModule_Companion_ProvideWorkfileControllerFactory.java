package com.cccis.cccone.views.workFile.common;

import android.content.Context;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.views.workFile.WorkfileController;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfileCommonModule_Companion_ProvideWorkfileControllerFactory implements Factory<WorkfileController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<WorkfileViewModel> viewModelProvider;
    private final Provider<IWorkfileBusinessLogic> workfileBusinessLogicProvider;
    private final Provider<WorkfileLockPromptProvider> workfileLockPromptProvider;

    private WorkfileCommonModule_Companion_ProvideWorkfileControllerFactory(Provider<Bus> provider, Provider<Context> provider2, Provider<WorkfileViewModel> provider3, Provider<IWorkfileBusinessLogic> provider4, Provider<ApplicationDialog> provider5, Provider<IAnalyticsService> provider6, Provider<WorkfileLockPromptProvider> provider7) {
        this.eventBusProvider = provider;
        this.contextProvider = provider2;
        this.viewModelProvider = provider3;
        this.workfileBusinessLogicProvider = provider4;
        this.appDialogProvider = provider5;
        this.analyticsServiceProvider = provider6;
        this.workfileLockPromptProvider = provider7;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public WorkfileController get() {
        return provideWorkfileController(this.eventBusProvider.get(), this.contextProvider.get(), this.viewModelProvider.get(), this.workfileBusinessLogicProvider.get(), this.appDialogProvider.get(), this.analyticsServiceProvider.get(), this.workfileLockPromptProvider.get());
    }

    public static WorkfileCommonModule_Companion_ProvideWorkfileControllerFactory create(Provider<Bus> provider, Provider<Context> provider2, Provider<WorkfileViewModel> provider3, Provider<IWorkfileBusinessLogic> provider4, Provider<ApplicationDialog> provider5, Provider<IAnalyticsService> provider6, Provider<WorkfileLockPromptProvider> provider7) {
        return new WorkfileCommonModule_Companion_ProvideWorkfileControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static WorkfileController provideWorkfileController(Bus bus, Context context, WorkfileViewModel workfileViewModel, IWorkfileBusinessLogic iWorkfileBusinessLogic, ApplicationDialog applicationDialog, IAnalyticsService iAnalyticsService, WorkfileLockPromptProvider workfileLockPromptProvider) {
        return (WorkfileController) Preconditions.checkNotNullFromProvides(WorkfileCommonModule.INSTANCE.provideWorkfileController(bus, context, workfileViewModel, iWorkfileBusinessLogic, applicationDialog, iAnalyticsService, workfileLockPromptProvider));
    }
}
