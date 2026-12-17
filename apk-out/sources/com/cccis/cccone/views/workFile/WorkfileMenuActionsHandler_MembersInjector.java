package com.cccis.cccone.views.workFile;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.UINavigator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfileMenuActionsHandler_MembersInjector implements MembersInjector<WorkfileMenuActionsHandler> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<IClientFeatureService> clientFeatureServiceProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<ReferenceDataService> referenceDataServiceProvider;
    private final Provider<UINavigator> uiNavigatorProvider;
    private final Provider<IWorkfileBusinessLogic> workfileBusinessLogicProvider;
    private final Provider<WorkfileViewModel> workfileViewModelProvider;

    private WorkfileMenuActionsHandler_MembersInjector(Provider<IAnalyticsService> provider, Provider<Bus> provider2, Provider<UINavigator> provider3, Provider<IClientFeatureService> provider4, Provider<ReferenceDataService> provider5, Provider<WorkfileViewModel> provider6, Provider<AppViewModel> provider7, Provider<IWorkfileBusinessLogic> provider8) {
        this.analyticsServiceProvider = provider;
        this.eventBusProvider = provider2;
        this.uiNavigatorProvider = provider3;
        this.clientFeatureServiceProvider = provider4;
        this.referenceDataServiceProvider = provider5;
        this.workfileViewModelProvider = provider6;
        this.appViewModelProvider = provider7;
        this.workfileBusinessLogicProvider = provider8;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(WorkfileMenuActionsHandler workfileMenuActionsHandler) {
        injectAnalyticsService(workfileMenuActionsHandler, this.analyticsServiceProvider.get());
        injectEventBus(workfileMenuActionsHandler, this.eventBusProvider.get());
        injectUiNavigator(workfileMenuActionsHandler, this.uiNavigatorProvider.get());
        injectClientFeatureService(workfileMenuActionsHandler, this.clientFeatureServiceProvider.get());
        injectReferenceDataService(workfileMenuActionsHandler, this.referenceDataServiceProvider.get());
        injectWorkfileViewModel(workfileMenuActionsHandler, this.workfileViewModelProvider.get());
        injectAppViewModel(workfileMenuActionsHandler, this.appViewModelProvider.get());
        injectWorkfileBusinessLogic(workfileMenuActionsHandler, this.workfileBusinessLogicProvider.get());
    }

    public static MembersInjector<WorkfileMenuActionsHandler> create(Provider<IAnalyticsService> provider, Provider<Bus> provider2, Provider<UINavigator> provider3, Provider<IClientFeatureService> provider4, Provider<ReferenceDataService> provider5, Provider<WorkfileViewModel> provider6, Provider<AppViewModel> provider7, Provider<IWorkfileBusinessLogic> provider8) {
        return new WorkfileMenuActionsHandler_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static void injectAnalyticsService(WorkfileMenuActionsHandler workfileMenuActionsHandler, IAnalyticsService iAnalyticsService) {
        workfileMenuActionsHandler.analyticsService = iAnalyticsService;
    }

    public static void injectEventBus(WorkfileMenuActionsHandler workfileMenuActionsHandler, Bus bus) {
        workfileMenuActionsHandler.eventBus = bus;
    }

    public static void injectUiNavigator(WorkfileMenuActionsHandler workfileMenuActionsHandler, UINavigator uINavigator) {
        workfileMenuActionsHandler.uiNavigator = uINavigator;
    }

    public static void injectClientFeatureService(WorkfileMenuActionsHandler workfileMenuActionsHandler, IClientFeatureService iClientFeatureService) {
        workfileMenuActionsHandler.clientFeatureService = iClientFeatureService;
    }

    public static void injectReferenceDataService(WorkfileMenuActionsHandler workfileMenuActionsHandler, ReferenceDataService referenceDataService) {
        workfileMenuActionsHandler.referenceDataService = referenceDataService;
    }

    public static void injectWorkfileViewModel(WorkfileMenuActionsHandler workfileMenuActionsHandler, WorkfileViewModel workfileViewModel) {
        workfileMenuActionsHandler.workfileViewModel = workfileViewModel;
    }

    public static void injectAppViewModel(WorkfileMenuActionsHandler workfileMenuActionsHandler, AppViewModel appViewModel) {
        workfileMenuActionsHandler.appViewModel = appViewModel;
    }

    public static void injectWorkfileBusinessLogic(WorkfileMenuActionsHandler workfileMenuActionsHandler, IWorkfileBusinessLogic iWorkfileBusinessLogic) {
        workfileMenuActionsHandler.workfileBusinessLogic = iWorkfileBusinessLogic;
    }
}
