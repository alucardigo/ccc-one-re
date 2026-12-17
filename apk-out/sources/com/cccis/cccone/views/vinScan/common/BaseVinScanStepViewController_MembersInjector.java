package com.cccis.cccone.views.vinScan.common;

import android.content.Context;
import android.view.View;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.views.vinScan.VinScanProcessor;
import com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewModel;
import com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewModel;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class BaseVinScanStepViewController_MembersInjector<TView extends View, TModel extends BaseVinScanStepViewModel> implements MembersInjector<BaseVinScanStepViewController<TView, TModel>> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<BuildSheetUtil> buildSheetUtilProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<EstimatingSessionManager> estimateSessionManagerProvider;
    private final Provider<EstimatingApiProvider> estimatingApiProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<SelectWorkfileViewModel.Factory> selectWorkfileViewModelFactoryProvider;
    private final Provider<VinScanProcessor.Factory> vinScanProcessorFactoryProvider;
    private final Provider<WorkfileLockPromptProvider> workfileLockPromptProvider;

    private BaseVinScanStepViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<SelectWorkfileViewModel.Factory> provider8, Provider<VinScanProcessor.Factory> provider9, Provider<AppViewModel> provider10, Provider<EstimatingSessionManager> provider11, Provider<EstimatingApiProvider> provider12, Provider<WorkfileLockPromptProvider> provider13, Provider<BuildSheetUtil> provider14) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.selectWorkfileViewModelFactoryProvider = provider8;
        this.vinScanProcessorFactoryProvider = provider9;
        this.appViewModelProvider = provider10;
        this.estimateSessionManagerProvider = provider11;
        this.estimatingApiProvider = provider12;
        this.workfileLockPromptProvider = provider13;
        this.buildSheetUtilProvider = provider14;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(BaseVinScanStepViewController<TView, TModel> baseVinScanStepViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(baseVinScanStepViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(baseVinScanStepViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(baseVinScanStepViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(baseVinScanStepViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(baseVinScanStepViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(baseVinScanStepViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(baseVinScanStepViewController, this.contextProvider.get());
        injectSelectWorkfileViewModelFactory(baseVinScanStepViewController, this.selectWorkfileViewModelFactoryProvider.get());
        injectVinScanProcessorFactory(baseVinScanStepViewController, this.vinScanProcessorFactoryProvider.get());
        injectAppViewModel(baseVinScanStepViewController, this.appViewModelProvider.get());
        injectEstimateSessionManager(baseVinScanStepViewController, this.estimateSessionManagerProvider.get());
        injectEstimatingApiProvider(baseVinScanStepViewController, this.estimatingApiProvider.get());
        injectWorkfileLockPromptProvider(baseVinScanStepViewController, this.workfileLockPromptProvider.get());
        injectBuildSheetUtil(baseVinScanStepViewController, this.buildSheetUtilProvider.get());
    }

    public static <TView extends View, TModel extends BaseVinScanStepViewModel> MembersInjector<BaseVinScanStepViewController<TView, TModel>> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<SelectWorkfileViewModel.Factory> provider8, Provider<VinScanProcessor.Factory> provider9, Provider<AppViewModel> provider10, Provider<EstimatingSessionManager> provider11, Provider<EstimatingApiProvider> provider12, Provider<WorkfileLockPromptProvider> provider13, Provider<BuildSheetUtil> provider14) {
        return new BaseVinScanStepViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14);
    }

    public static <TView extends View, TModel extends BaseVinScanStepViewModel> void injectSelectWorkfileViewModelFactory(BaseVinScanStepViewController<TView, TModel> baseVinScanStepViewController, SelectWorkfileViewModel.Factory factory) {
        baseVinScanStepViewController.selectWorkfileViewModelFactory = factory;
    }

    public static <TView extends View, TModel extends BaseVinScanStepViewModel> void injectVinScanProcessorFactory(BaseVinScanStepViewController<TView, TModel> baseVinScanStepViewController, VinScanProcessor.Factory factory) {
        baseVinScanStepViewController.vinScanProcessorFactory = factory;
    }

    public static <TView extends View, TModel extends BaseVinScanStepViewModel> void injectAppViewModel(BaseVinScanStepViewController<TView, TModel> baseVinScanStepViewController, AppViewModel appViewModel) {
        baseVinScanStepViewController.appViewModel = appViewModel;
    }

    public static <TView extends View, TModel extends BaseVinScanStepViewModel> void injectEstimateSessionManager(BaseVinScanStepViewController<TView, TModel> baseVinScanStepViewController, EstimatingSessionManager estimatingSessionManager) {
        baseVinScanStepViewController.estimateSessionManager = estimatingSessionManager;
    }

    public static <TView extends View, TModel extends BaseVinScanStepViewModel> void injectEstimatingApiProvider(BaseVinScanStepViewController<TView, TModel> baseVinScanStepViewController, EstimatingApiProvider estimatingApiProvider) {
        baseVinScanStepViewController.estimatingApiProvider = estimatingApiProvider;
    }

    public static <TView extends View, TModel extends BaseVinScanStepViewModel> void injectWorkfileLockPromptProvider(BaseVinScanStepViewController<TView, TModel> baseVinScanStepViewController, WorkfileLockPromptProvider workfileLockPromptProvider) {
        baseVinScanStepViewController.workfileLockPromptProvider = workfileLockPromptProvider;
    }

    public static <TView extends View, TModel extends BaseVinScanStepViewModel> void injectBuildSheetUtil(BaseVinScanStepViewController<TView, TModel> baseVinScanStepViewController, BuildSheetUtil buildSheetUtil) {
        baseVinScanStepViewController.buildSheetUtil = buildSheetUtil;
    }
}
