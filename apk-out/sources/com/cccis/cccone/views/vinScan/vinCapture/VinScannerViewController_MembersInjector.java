package com.cccis.cccone.views.vinScan.vinCapture;

import android.content.Context;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.views.vinScan.VinScanProcessor;
import com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController_MembersInjector;
import com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewModel;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.framework.core.android.device.IDeviceOrientationService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.IVibrateBeepManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class VinScannerViewController_MembersInjector implements MembersInjector<VinScannerViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<BuildSheetUtil> buildSheetUtilProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<IDeviceOrientationService> deviceOrientationServiceProvider;
    private final Provider<EstimatingSessionManager> estimateSessionManagerProvider;
    private final Provider<EstimatingApiProvider> estimatingApiProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<IVibrateBeepManager> hapticFeedbackProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<SelectWorkfileViewModel.Factory> selectWorkfileViewModelFactoryProvider;
    private final Provider<VinScanProcessor.Factory> vinScanProcessorFactoryProvider;
    private final Provider<WorkfileLockPromptProvider> workfileLockPromptProvider;

    private VinScannerViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<SelectWorkfileViewModel.Factory> provider8, Provider<VinScanProcessor.Factory> provider9, Provider<AppViewModel> provider10, Provider<EstimatingSessionManager> provider11, Provider<EstimatingApiProvider> provider12, Provider<WorkfileLockPromptProvider> provider13, Provider<BuildSheetUtil> provider14, Provider<IVibrateBeepManager> provider15, Provider<IDeviceOrientationService> provider16) {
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
        this.hapticFeedbackProvider = provider15;
        this.deviceOrientationServiceProvider = provider16;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(VinScannerViewController vinScannerViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(vinScannerViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(vinScannerViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(vinScannerViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(vinScannerViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(vinScannerViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(vinScannerViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(vinScannerViewController, this.contextProvider.get());
        BaseVinScanStepViewController_MembersInjector.injectSelectWorkfileViewModelFactory(vinScannerViewController, this.selectWorkfileViewModelFactoryProvider.get());
        BaseVinScanStepViewController_MembersInjector.injectVinScanProcessorFactory(vinScannerViewController, this.vinScanProcessorFactoryProvider.get());
        BaseVinScanStepViewController_MembersInjector.injectAppViewModel(vinScannerViewController, this.appViewModelProvider.get());
        BaseVinScanStepViewController_MembersInjector.injectEstimateSessionManager(vinScannerViewController, this.estimateSessionManagerProvider.get());
        BaseVinScanStepViewController_MembersInjector.injectEstimatingApiProvider(vinScannerViewController, this.estimatingApiProvider.get());
        BaseVinScanStepViewController_MembersInjector.injectWorkfileLockPromptProvider(vinScannerViewController, this.workfileLockPromptProvider.get());
        BaseVinScanStepViewController_MembersInjector.injectBuildSheetUtil(vinScannerViewController, this.buildSheetUtilProvider.get());
        injectHapticFeedback(vinScannerViewController, this.hapticFeedbackProvider.get());
        injectDeviceOrientationService(vinScannerViewController, this.deviceOrientationServiceProvider.get());
    }

    public static MembersInjector<VinScannerViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<SelectWorkfileViewModel.Factory> provider8, Provider<VinScanProcessor.Factory> provider9, Provider<AppViewModel> provider10, Provider<EstimatingSessionManager> provider11, Provider<EstimatingApiProvider> provider12, Provider<WorkfileLockPromptProvider> provider13, Provider<BuildSheetUtil> provider14, Provider<IVibrateBeepManager> provider15, Provider<IDeviceOrientationService> provider16) {
        return new VinScannerViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16);
    }

    public static void injectHapticFeedback(VinScannerViewController vinScannerViewController, IVibrateBeepManager iVibrateBeepManager) {
        vinScannerViewController.hapticFeedback = iVibrateBeepManager;
    }

    public static void injectDeviceOrientationService(VinScannerViewController vinScannerViewController, IDeviceOrientationService iDeviceOrientationService) {
        vinScannerViewController.deviceOrientationService = iDeviceOrientationService;
    }
}
