package com.cccis.cccone.views.workFile.areas.vehicleOption;

import android.content.Context;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.cccis.framework.ui.android.UINavigator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfileVehicleOptionViewController_MembersInjector implements MembersInjector<WorkfileVehicleOptionViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<BuildSheetUtil> buildSheetUtilProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<UINavigator> uiNavigatorProvider;

    private WorkfileVehicleOptionViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<UINavigator> provider8, Provider<AppViewModel> provider9, Provider<BuildSheetUtil> provider10) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.uiNavigatorProvider = provider8;
        this.appViewModelProvider = provider9;
        this.buildSheetUtilProvider = provider10;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(WorkfileVehicleOptionViewController workfileVehicleOptionViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(workfileVehicleOptionViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(workfileVehicleOptionViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(workfileVehicleOptionViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(workfileVehicleOptionViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(workfileVehicleOptionViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(workfileVehicleOptionViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(workfileVehicleOptionViewController, this.contextProvider.get());
        injectUiNavigator(workfileVehicleOptionViewController, this.uiNavigatorProvider.get());
        injectAppViewModel(workfileVehicleOptionViewController, this.appViewModelProvider.get());
        injectBuildSheetUtil(workfileVehicleOptionViewController, this.buildSheetUtilProvider.get());
    }

    public static MembersInjector<WorkfileVehicleOptionViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<UINavigator> provider8, Provider<AppViewModel> provider9, Provider<BuildSheetUtil> provider10) {
        return new WorkfileVehicleOptionViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static void injectUiNavigator(WorkfileVehicleOptionViewController workfileVehicleOptionViewController, UINavigator uINavigator) {
        workfileVehicleOptionViewController.uiNavigator = uINavigator;
    }

    public static void injectAppViewModel(WorkfileVehicleOptionViewController workfileVehicleOptionViewController, AppViewModel appViewModel) {
        workfileVehicleOptionViewController.appViewModel = appViewModel;
    }

    public static void injectBuildSheetUtil(WorkfileVehicleOptionViewController workfileVehicleOptionViewController, BuildSheetUtil buildSheetUtil) {
        workfileVehicleOptionViewController.buildSheetUtil = buildSheetUtil;
    }
}
