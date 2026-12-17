package com.cccis.cccone.views.main;

import android.content.Context;
import android.content.res.AssetManager;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.HRPayrollManagementApiProvider;
import com.cccis.cccone.app.net.OneCoreApiProvider;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.services.authentication.AuthenticationService;
import com.cccis.cccone.services.passcode.PasscodeService;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.views.kpi.IKPIPermissionsHelper;
import com.cccis.cccone.views.navigationHub.NavigationHubViewModel;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.cccis.framework.ui.android.UINavigator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class MainLayoutViewController_MembersInjector implements MembersInjector<MainLayoutViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<AssetManager> assetManagerProvider;
    private final Provider<AuthenticationService> authenticationServiceProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<OneCoreApiProvider> corePayrollApiProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IKPIPermissionsHelper> kpiPermissionsHelperProvider;
    private final Provider<NavigationHubViewModel> navigationHubViewModelProvider;
    private final Provider<NetworkConnectivityService> networkConnectivityServiceProvider;
    private final Provider<IOktaService> oktaServiceProvider;
    private final Provider<PasscodeService> passcodeServiceProvider;
    private final Provider<HRPayrollManagementApiProvider> payrollApiProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<PermissionUtil> permissionUtilProvider;
    private final Provider<UINavigator> uiNavigatorProvider;
    private final Provider<UserSettingsService> userSettingsServiceProvider;

    private MainLayoutViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<UINavigator> provider8, Provider<PasscodeService> provider9, Provider<AuthenticationService> provider10, Provider<NavigationHubViewModel> provider11, Provider<UserSettingsService> provider12, Provider<AppViewModel> provider13, Provider<IOktaService> provider14, Provider<NetworkConnectivityService> provider15, Provider<HRPayrollManagementApiProvider> provider16, Provider<OneCoreApiProvider> provider17, Provider<PermissionUtil> provider18, Provider<IKPIPermissionsHelper> provider19, Provider<AssetManager> provider20) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.uiNavigatorProvider = provider8;
        this.passcodeServiceProvider = provider9;
        this.authenticationServiceProvider = provider10;
        this.navigationHubViewModelProvider = provider11;
        this.userSettingsServiceProvider = provider12;
        this.appViewModelProvider = provider13;
        this.oktaServiceProvider = provider14;
        this.networkConnectivityServiceProvider = provider15;
        this.payrollApiProvider = provider16;
        this.corePayrollApiProvider = provider17;
        this.permissionUtilProvider = provider18;
        this.kpiPermissionsHelperProvider = provider19;
        this.assetManagerProvider = provider20;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(MainLayoutViewController mainLayoutViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(mainLayoutViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(mainLayoutViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(mainLayoutViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(mainLayoutViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(mainLayoutViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(mainLayoutViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(mainLayoutViewController, this.contextProvider.get());
        injectUiNavigator(mainLayoutViewController, this.uiNavigatorProvider.get());
        injectPasscodeService(mainLayoutViewController, this.passcodeServiceProvider.get());
        injectAuthenticationService(mainLayoutViewController, this.authenticationServiceProvider.get());
        injectNavigationHubViewModel(mainLayoutViewController, this.navigationHubViewModelProvider.get());
        injectUserSettingsService(mainLayoutViewController, this.userSettingsServiceProvider.get());
        injectAppViewModel(mainLayoutViewController, this.appViewModelProvider.get());
        injectOktaService(mainLayoutViewController, this.oktaServiceProvider.get());
        injectNetworkConnectivityService(mainLayoutViewController, this.networkConnectivityServiceProvider.get());
        injectPayrollApiProvider(mainLayoutViewController, this.payrollApiProvider.get());
        injectCorePayrollApiProvider(mainLayoutViewController, this.corePayrollApiProvider.get());
        injectPermissionUtil(mainLayoutViewController, this.permissionUtilProvider.get());
        injectKpiPermissionsHelper(mainLayoutViewController, this.kpiPermissionsHelperProvider.get());
        injectAssetManager(mainLayoutViewController, this.assetManagerProvider.get());
    }

    public static MembersInjector<MainLayoutViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<UINavigator> provider8, Provider<PasscodeService> provider9, Provider<AuthenticationService> provider10, Provider<NavigationHubViewModel> provider11, Provider<UserSettingsService> provider12, Provider<AppViewModel> provider13, Provider<IOktaService> provider14, Provider<NetworkConnectivityService> provider15, Provider<HRPayrollManagementApiProvider> provider16, Provider<OneCoreApiProvider> provider17, Provider<PermissionUtil> provider18, Provider<IKPIPermissionsHelper> provider19, Provider<AssetManager> provider20) {
        return new MainLayoutViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19, provider20);
    }

    public static void injectUiNavigator(MainLayoutViewController mainLayoutViewController, UINavigator uINavigator) {
        mainLayoutViewController.uiNavigator = uINavigator;
    }

    public static void injectPasscodeService(MainLayoutViewController mainLayoutViewController, PasscodeService passcodeService) {
        mainLayoutViewController.passcodeService = passcodeService;
    }

    public static void injectAuthenticationService(MainLayoutViewController mainLayoutViewController, AuthenticationService authenticationService) {
        mainLayoutViewController.authenticationService = authenticationService;
    }

    public static void injectNavigationHubViewModel(MainLayoutViewController mainLayoutViewController, NavigationHubViewModel navigationHubViewModel) {
        mainLayoutViewController.navigationHubViewModel = navigationHubViewModel;
    }

    public static void injectUserSettingsService(MainLayoutViewController mainLayoutViewController, UserSettingsService userSettingsService) {
        mainLayoutViewController.userSettingsService = userSettingsService;
    }

    public static void injectAppViewModel(MainLayoutViewController mainLayoutViewController, AppViewModel appViewModel) {
        mainLayoutViewController.appViewModel = appViewModel;
    }

    public static void injectOktaService(MainLayoutViewController mainLayoutViewController, IOktaService iOktaService) {
        mainLayoutViewController.oktaService = iOktaService;
    }

    public static void injectNetworkConnectivityService(MainLayoutViewController mainLayoutViewController, NetworkConnectivityService networkConnectivityService) {
        mainLayoutViewController.networkConnectivityService = networkConnectivityService;
    }

    public static void injectPayrollApiProvider(MainLayoutViewController mainLayoutViewController, HRPayrollManagementApiProvider hRPayrollManagementApiProvider) {
        mainLayoutViewController.payrollApiProvider = hRPayrollManagementApiProvider;
    }

    public static void injectCorePayrollApiProvider(MainLayoutViewController mainLayoutViewController, OneCoreApiProvider oneCoreApiProvider) {
        mainLayoutViewController.corePayrollApiProvider = oneCoreApiProvider;
    }

    public static void injectPermissionUtil(MainLayoutViewController mainLayoutViewController, PermissionUtil permissionUtil) {
        mainLayoutViewController.permissionUtil = permissionUtil;
    }

    public static void injectKpiPermissionsHelper(MainLayoutViewController mainLayoutViewController, IKPIPermissionsHelper iKPIPermissionsHelper) {
        mainLayoutViewController.kpiPermissionsHelper = iKPIPermissionsHelper;
    }

    public static void injectAssetManager(MainLayoutViewController mainLayoutViewController, AssetManager assetManager) {
        mainLayoutViewController.assetManager = assetManager;
    }
}
