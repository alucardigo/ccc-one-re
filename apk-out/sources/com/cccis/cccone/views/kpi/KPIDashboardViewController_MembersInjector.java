package com.cccis.cccone.views.kpi;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.services.authentication.AuthenticationService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class KPIDashboardViewController_MembersInjector implements MembersInjector<KPIDashboardViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AuthenticationService> authenticationServiceProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<Bus> eventBusProvider2;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<NetworkConnectivityService> networkConnectivityServiceProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<KPIDashboardViewModel> viewModelProvider;

    private KPIDashboardViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<KPIDashboardViewModel> provider8, Provider<NetworkConnectivityService> provider9, Provider<AuthenticationService> provider10, Provider<Bus> provider11) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.viewModelProvider = provider8;
        this.networkConnectivityServiceProvider = provider9;
        this.authenticationServiceProvider = provider10;
        this.eventBusProvider2 = provider11;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(KPIDashboardViewController kPIDashboardViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(kPIDashboardViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(kPIDashboardViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(kPIDashboardViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(kPIDashboardViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(kPIDashboardViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(kPIDashboardViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(kPIDashboardViewController, this.contextProvider.get());
        injectViewModel(kPIDashboardViewController, this.viewModelProvider.get());
        injectNetworkConnectivityService(kPIDashboardViewController, this.networkConnectivityServiceProvider.get());
        injectAuthenticationService(kPIDashboardViewController, this.authenticationServiceProvider.get());
        injectEventBus(kPIDashboardViewController, this.eventBusProvider2.get());
    }

    public static MembersInjector<KPIDashboardViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<KPIDashboardViewModel> provider8, Provider<NetworkConnectivityService> provider9, Provider<AuthenticationService> provider10, Provider<Bus> provider11) {
        return new KPIDashboardViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static void injectViewModel(KPIDashboardViewController kPIDashboardViewController, KPIDashboardViewModel kPIDashboardViewModel) {
        kPIDashboardViewController.viewModel = kPIDashboardViewModel;
    }

    public static void injectNetworkConnectivityService(KPIDashboardViewController kPIDashboardViewController, NetworkConnectivityService networkConnectivityService) {
        kPIDashboardViewController.networkConnectivityService = networkConnectivityService;
    }

    public static void injectAuthenticationService(KPIDashboardViewController kPIDashboardViewController, AuthenticationService authenticationService) {
        kPIDashboardViewController.authenticationService = authenticationService;
    }

    public static void injectEventBus(KPIDashboardViewController kPIDashboardViewController, Bus bus) {
        kPIDashboardViewController.eventBus = bus;
    }
}
