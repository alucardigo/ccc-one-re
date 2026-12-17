package com.cccis.cccone.views.myPay.dashboard;

import android.content.Context;
import android.content.res.AssetManager;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.HRPayrollManagementApiProvider;
import com.cccis.cccone.app.net.OneCoreApiProvider;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.services.workfile.IWorkfileService;
import com.cccis.cccone.views.myPay.paySheet.PaysheetCache;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.cccis.framework.ui.android.UINavigator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class MyPayDashboardViewController_MembersInjector implements MembersInjector<MyPayDashboardViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<AssetManager> assetManagerProvider;
    private final Provider<AuthenticationResponseProvider> authenticationResponseProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<NetworkConnectivityService> connectivityServiceProvider;
    private final Provider<Context> contextProvider;
    private final Provider<OneCoreApiProvider> corePayrollMgmtApiProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<SecureFileSystemCache<?>> fsCacheProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<HRPayrollManagementApiProvider> payrollApiProvider;
    private final Provider<PaysheetCache> paysheetCacheProvider;
    private final Provider<IAndroidPendoService> pendoServiceProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<PermissionUtil> permissionUtilProvider;
    private final Provider<UserSettingsService> settingsServiceProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;
    private final Provider<UINavigator> uiNavigatorProvider;
    private final Provider<IWorkfileService> workfileServiceProvider;

    private MyPayDashboardViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<NetworkConnectivityService> provider8, Provider<AuthenticationResponseProvider> provider9, Provider<SharedStateManager> provider10, Provider<UINavigator> provider11, Provider<HRPayrollManagementApiProvider> provider12, Provider<SecureFileSystemCache<?>> provider13, Provider<AppViewModel> provider14, Provider<PermissionUtil> provider15, Provider<OneCoreApiProvider> provider16, Provider<IWorkfileService> provider17, Provider<PaysheetCache> provider18, Provider<UserSettingsService> provider19, Provider<AssetManager> provider20, Provider<IAndroidPendoService> provider21) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.connectivityServiceProvider = provider8;
        this.authenticationResponseProvider = provider9;
        this.sharedStateManagerProvider = provider10;
        this.uiNavigatorProvider = provider11;
        this.payrollApiProvider = provider12;
        this.fsCacheProvider = provider13;
        this.appViewModelProvider = provider14;
        this.permissionUtilProvider = provider15;
        this.corePayrollMgmtApiProvider = provider16;
        this.workfileServiceProvider = provider17;
        this.paysheetCacheProvider = provider18;
        this.settingsServiceProvider = provider19;
        this.assetManagerProvider = provider20;
        this.pendoServiceProvider = provider21;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(MyPayDashboardViewController myPayDashboardViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(myPayDashboardViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(myPayDashboardViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(myPayDashboardViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(myPayDashboardViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(myPayDashboardViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(myPayDashboardViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(myPayDashboardViewController, this.contextProvider.get());
        injectConnectivityService(myPayDashboardViewController, this.connectivityServiceProvider.get());
        injectAuthenticationResponseProvider(myPayDashboardViewController, this.authenticationResponseProvider.get());
        injectSharedStateManager(myPayDashboardViewController, this.sharedStateManagerProvider.get());
        injectUiNavigator(myPayDashboardViewController, this.uiNavigatorProvider.get());
        injectPayrollApiProvider(myPayDashboardViewController, this.payrollApiProvider.get());
        injectFsCache(myPayDashboardViewController, this.fsCacheProvider.get());
        injectAppViewModel(myPayDashboardViewController, this.appViewModelProvider.get());
        injectPermissionUtil(myPayDashboardViewController, this.permissionUtilProvider.get());
        injectCorePayrollMgmtApiProvider(myPayDashboardViewController, this.corePayrollMgmtApiProvider.get());
        injectWorkfileService(myPayDashboardViewController, this.workfileServiceProvider.get());
        injectPaysheetCache(myPayDashboardViewController, this.paysheetCacheProvider.get());
        injectSettingsService(myPayDashboardViewController, this.settingsServiceProvider.get());
        injectAssetManager(myPayDashboardViewController, this.assetManagerProvider.get());
        injectPendoService(myPayDashboardViewController, this.pendoServiceProvider.get());
    }

    public static MembersInjector<MyPayDashboardViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<NetworkConnectivityService> provider8, Provider<AuthenticationResponseProvider> provider9, Provider<SharedStateManager> provider10, Provider<UINavigator> provider11, Provider<HRPayrollManagementApiProvider> provider12, Provider<SecureFileSystemCache<?>> provider13, Provider<AppViewModel> provider14, Provider<PermissionUtil> provider15, Provider<OneCoreApiProvider> provider16, Provider<IWorkfileService> provider17, Provider<PaysheetCache> provider18, Provider<UserSettingsService> provider19, Provider<AssetManager> provider20, Provider<IAndroidPendoService> provider21) {
        return new MyPayDashboardViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19, provider20, provider21);
    }

    public static void injectConnectivityService(MyPayDashboardViewController myPayDashboardViewController, NetworkConnectivityService networkConnectivityService) {
        myPayDashboardViewController.connectivityService = networkConnectivityService;
    }

    public static void injectAuthenticationResponseProvider(MyPayDashboardViewController myPayDashboardViewController, AuthenticationResponseProvider authenticationResponseProvider) {
        myPayDashboardViewController.authenticationResponseProvider = authenticationResponseProvider;
    }

    public static void injectSharedStateManager(MyPayDashboardViewController myPayDashboardViewController, SharedStateManager sharedStateManager) {
        myPayDashboardViewController.sharedStateManager = sharedStateManager;
    }

    public static void injectUiNavigator(MyPayDashboardViewController myPayDashboardViewController, UINavigator uINavigator) {
        myPayDashboardViewController.uiNavigator = uINavigator;
    }

    public static void injectPayrollApiProvider(MyPayDashboardViewController myPayDashboardViewController, HRPayrollManagementApiProvider hRPayrollManagementApiProvider) {
        myPayDashboardViewController.payrollApiProvider = hRPayrollManagementApiProvider;
    }

    public static void injectFsCache(MyPayDashboardViewController myPayDashboardViewController, SecureFileSystemCache<?> secureFileSystemCache) {
        myPayDashboardViewController.fsCache = secureFileSystemCache;
    }

    public static void injectAppViewModel(MyPayDashboardViewController myPayDashboardViewController, AppViewModel appViewModel) {
        myPayDashboardViewController.appViewModel = appViewModel;
    }

    public static void injectPermissionUtil(MyPayDashboardViewController myPayDashboardViewController, PermissionUtil permissionUtil) {
        myPayDashboardViewController.permissionUtil = permissionUtil;
    }

    public static void injectCorePayrollMgmtApiProvider(MyPayDashboardViewController myPayDashboardViewController, OneCoreApiProvider oneCoreApiProvider) {
        myPayDashboardViewController.corePayrollMgmtApiProvider = oneCoreApiProvider;
    }

    public static void injectWorkfileService(MyPayDashboardViewController myPayDashboardViewController, IWorkfileService iWorkfileService) {
        myPayDashboardViewController.workfileService = iWorkfileService;
    }

    public static void injectPaysheetCache(MyPayDashboardViewController myPayDashboardViewController, PaysheetCache paysheetCache) {
        myPayDashboardViewController.paysheetCache = paysheetCache;
    }

    public static void injectSettingsService(MyPayDashboardViewController myPayDashboardViewController, UserSettingsService userSettingsService) {
        myPayDashboardViewController.settingsService = userSettingsService;
    }

    public static void injectAssetManager(MyPayDashboardViewController myPayDashboardViewController, AssetManager assetManager) {
        myPayDashboardViewController.assetManager = assetManager;
    }

    public static void injectPendoService(MyPayDashboardViewController myPayDashboardViewController, IAndroidPendoService iAndroidPendoService) {
        myPayDashboardViewController.pendoService = iAndroidPendoService;
    }
}
