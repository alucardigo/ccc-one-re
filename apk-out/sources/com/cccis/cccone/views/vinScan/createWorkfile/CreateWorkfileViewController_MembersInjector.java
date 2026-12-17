package com.cccis.cccone.views.vinScan.createWorkfile;

import android.content.Context;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.views.vinScan.VinScanProcessor;
import com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController_MembersInjector;
import com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewModel;
import com.cccis.cccone.views.workFile.IWorkfileLauncher;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.EditTextRequestFocusController;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class CreateWorkfileViewController_MembersInjector implements MembersInjector<CreateWorkfileViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<BuildSheetUtil> buildSheetUtilProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<EditTextRequestFocusController> editTextRequestFocusControllerProvider;
    private final Provider<EstimatingSessionManager> estimateSessionManagerProvider;
    private final Provider<EstimatingApiProvider> estimatingApiProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<SelectWorkfileViewModel.Factory> selectWorkfileViewModelFactoryProvider;
    private final Provider<IRFSharedPreferences> sharedPrefProvider;
    private final Provider<VinScanProcessor.Factory> vinScanProcessorFactoryProvider;
    private final Provider<IWorkfileLauncher> workfileLauncherProvider;
    private final Provider<WorkfileLockPromptProvider> workfileLockPromptProvider;

    private CreateWorkfileViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<SelectWorkfileViewModel.Factory> provider8, Provider<VinScanProcessor.Factory> provider9, Provider<AppViewModel> provider10, Provider<EstimatingSessionManager> provider11, Provider<EstimatingApiProvider> provider12, Provider<WorkfileLockPromptProvider> provider13, Provider<BuildSheetUtil> provider14, Provider<IWorkfileLauncher> provider15, Provider<EditTextRequestFocusController> provider16, Provider<IRFSharedPreferences> provider17) {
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
        this.workfileLauncherProvider = provider15;
        this.editTextRequestFocusControllerProvider = provider16;
        this.sharedPrefProvider = provider17;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(CreateWorkfileViewController createWorkfileViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(createWorkfileViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(createWorkfileViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(createWorkfileViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(createWorkfileViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(createWorkfileViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(createWorkfileViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(createWorkfileViewController, this.contextProvider.get());
        BaseVinScanStepViewController_MembersInjector.injectSelectWorkfileViewModelFactory(createWorkfileViewController, this.selectWorkfileViewModelFactoryProvider.get());
        BaseVinScanStepViewController_MembersInjector.injectVinScanProcessorFactory(createWorkfileViewController, this.vinScanProcessorFactoryProvider.get());
        BaseVinScanStepViewController_MembersInjector.injectAppViewModel(createWorkfileViewController, this.appViewModelProvider.get());
        BaseVinScanStepViewController_MembersInjector.injectEstimateSessionManager(createWorkfileViewController, this.estimateSessionManagerProvider.get());
        BaseVinScanStepViewController_MembersInjector.injectEstimatingApiProvider(createWorkfileViewController, this.estimatingApiProvider.get());
        BaseVinScanStepViewController_MembersInjector.injectWorkfileLockPromptProvider(createWorkfileViewController, this.workfileLockPromptProvider.get());
        BaseVinScanStepViewController_MembersInjector.injectBuildSheetUtil(createWorkfileViewController, this.buildSheetUtilProvider.get());
        injectWorkfileLauncher(createWorkfileViewController, this.workfileLauncherProvider.get());
        injectEditTextRequestFocusController(createWorkfileViewController, this.editTextRequestFocusControllerProvider.get());
        injectSharedPref(createWorkfileViewController, this.sharedPrefProvider.get());
    }

    public static MembersInjector<CreateWorkfileViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<SelectWorkfileViewModel.Factory> provider8, Provider<VinScanProcessor.Factory> provider9, Provider<AppViewModel> provider10, Provider<EstimatingSessionManager> provider11, Provider<EstimatingApiProvider> provider12, Provider<WorkfileLockPromptProvider> provider13, Provider<BuildSheetUtil> provider14, Provider<IWorkfileLauncher> provider15, Provider<EditTextRequestFocusController> provider16, Provider<IRFSharedPreferences> provider17) {
        return new CreateWorkfileViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17);
    }

    public static void injectWorkfileLauncher(CreateWorkfileViewController createWorkfileViewController, IWorkfileLauncher iWorkfileLauncher) {
        createWorkfileViewController.workfileLauncher = iWorkfileLauncher;
    }

    public static void injectEditTextRequestFocusController(CreateWorkfileViewController createWorkfileViewController, EditTextRequestFocusController editTextRequestFocusController) {
        createWorkfileViewController.editTextRequestFocusController = editTextRequestFocusController;
    }

    public static void injectSharedPref(CreateWorkfileViewController createWorkfileViewController, IRFSharedPreferences iRFSharedPreferences) {
        createWorkfileViewController.sharedPref = iRFSharedPreferences;
    }
}
