package com.cccis.cccone.views.authentication.base;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticationViewControllerBase_MembersInjector<T extends AuthenticationViewModelBase> implements MembersInjector<AuthenticationViewControllerBase<T>> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IOktaService> oktaServiceProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;

    private AuthenticationViewControllerBase_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<IOktaService> provider8) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.oktaServiceProvider = provider8;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(AuthenticationViewControllerBase<T> authenticationViewControllerBase) {
        ActivityViewController_MembersInjector.injectPermissionManager(authenticationViewControllerBase, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(authenticationViewControllerBase, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(authenticationViewControllerBase, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(authenticationViewControllerBase, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(authenticationViewControllerBase, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(authenticationViewControllerBase, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(authenticationViewControllerBase, this.contextProvider.get());
        injectOktaService(authenticationViewControllerBase, this.oktaServiceProvider.get());
    }

    public static <T extends AuthenticationViewModelBase> MembersInjector<AuthenticationViewControllerBase<T>> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<IOktaService> provider8) {
        return new AuthenticationViewControllerBase_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static <T extends AuthenticationViewModelBase> void injectOktaService(AuthenticationViewControllerBase<T> authenticationViewControllerBase, IOktaService iOktaService) {
        authenticationViewControllerBase.oktaService = iOktaService;
    }
}
