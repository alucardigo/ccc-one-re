package com.cccis.cccone.views.navigationHub;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class NavigationHubViewController_MembersInjector implements MembersInjector<NavigationHubViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AuthenticationResponseProvider> authenticationResponseProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<IClientFeatureService> clientFeatureServiceProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<NavigationHubViewModel> viewModelProvider;

    private NavigationHubViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<NavigationHubViewModel> provider8, Provider<AuthenticationResponseProvider> provider9, Provider<IClientFeatureService> provider10) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.viewModelProvider = provider8;
        this.authenticationResponseProvider = provider9;
        this.clientFeatureServiceProvider = provider10;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(NavigationHubViewController navigationHubViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(navigationHubViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(navigationHubViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(navigationHubViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(navigationHubViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(navigationHubViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(navigationHubViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(navigationHubViewController, this.contextProvider.get());
        injectViewModel(navigationHubViewController, this.viewModelProvider.get());
        injectAuthenticationResponseProvider(navigationHubViewController, this.authenticationResponseProvider.get());
        injectClientFeatureService(navigationHubViewController, this.clientFeatureServiceProvider.get());
    }

    public static MembersInjector<NavigationHubViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<NavigationHubViewModel> provider8, Provider<AuthenticationResponseProvider> provider9, Provider<IClientFeatureService> provider10) {
        return new NavigationHubViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static void injectViewModel(NavigationHubViewController navigationHubViewController, NavigationHubViewModel navigationHubViewModel) {
        navigationHubViewController.viewModel = navigationHubViewModel;
    }

    public static void injectAuthenticationResponseProvider(NavigationHubViewController navigationHubViewController, AuthenticationResponseProvider authenticationResponseProvider) {
        navigationHubViewController.authenticationResponseProvider = authenticationResponseProvider;
    }

    public static void injectClientFeatureService(NavigationHubViewController navigationHubViewController, IClientFeatureService iClientFeatureService) {
        navigationHubViewController.clientFeatureService = iClientFeatureService;
    }
}
