package com.cccis.cccone.views.authentication;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.services.authentication.AuthenticationService;
import com.cccis.cccone.services.passcode.PasscodeService;
import com.cccis.cccone.views.authentication.sso.SSOViewModel;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ActivityUINavigator;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.cccis.framework.ui.android.UINavigator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticationLayoutViewController_MembersInjector implements MembersInjector<AuthenticationLayoutViewController> {
    private final Provider<ActivityUINavigator> activityNavigatorProvider;
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AuthenticationResponseProvider> authenticationResponseProvider;
    private final Provider<AuthenticationService> authenticationServiceProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<UINavigator> navigatorProvider;
    private final Provider<PasscodeService> passcodeServiceProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<SSOViewModel> ssoViewModelProvider;

    private AuthenticationLayoutViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<SSOViewModel> provider8, Provider<PasscodeService> provider9, Provider<UINavigator> provider10, Provider<AuthenticationResponseProvider> provider11, Provider<AuthenticationService> provider12, Provider<ActivityUINavigator> provider13) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.ssoViewModelProvider = provider8;
        this.passcodeServiceProvider = provider9;
        this.navigatorProvider = provider10;
        this.authenticationResponseProvider = provider11;
        this.authenticationServiceProvider = provider12;
        this.activityNavigatorProvider = provider13;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(AuthenticationLayoutViewController authenticationLayoutViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(authenticationLayoutViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(authenticationLayoutViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(authenticationLayoutViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(authenticationLayoutViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(authenticationLayoutViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(authenticationLayoutViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(authenticationLayoutViewController, this.contextProvider.get());
        injectSsoViewModel(authenticationLayoutViewController, this.ssoViewModelProvider.get());
        injectPasscodeService(authenticationLayoutViewController, this.passcodeServiceProvider.get());
        injectNavigator(authenticationLayoutViewController, this.navigatorProvider.get());
        injectAuthenticationResponseProvider(authenticationLayoutViewController, this.authenticationResponseProvider.get());
        injectAuthenticationService(authenticationLayoutViewController, this.authenticationServiceProvider.get());
        injectActivityNavigator(authenticationLayoutViewController, this.activityNavigatorProvider.get());
    }

    public static MembersInjector<AuthenticationLayoutViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<SSOViewModel> provider8, Provider<PasscodeService> provider9, Provider<UINavigator> provider10, Provider<AuthenticationResponseProvider> provider11, Provider<AuthenticationService> provider12, Provider<ActivityUINavigator> provider13) {
        return new AuthenticationLayoutViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13);
    }

    public static void injectSsoViewModel(AuthenticationLayoutViewController authenticationLayoutViewController, SSOViewModel sSOViewModel) {
        authenticationLayoutViewController.ssoViewModel = sSOViewModel;
    }

    public static void injectPasscodeService(AuthenticationLayoutViewController authenticationLayoutViewController, PasscodeService passcodeService) {
        authenticationLayoutViewController.passcodeService = passcodeService;
    }

    public static void injectNavigator(AuthenticationLayoutViewController authenticationLayoutViewController, UINavigator uINavigator) {
        authenticationLayoutViewController.navigator = uINavigator;
    }

    public static void injectAuthenticationResponseProvider(AuthenticationLayoutViewController authenticationLayoutViewController, AuthenticationResponseProvider authenticationResponseProvider) {
        authenticationLayoutViewController.authenticationResponseProvider = authenticationResponseProvider;
    }

    public static void injectAuthenticationService(AuthenticationLayoutViewController authenticationLayoutViewController, AuthenticationService authenticationService) {
        authenticationLayoutViewController.authenticationService = authenticationService;
    }

    public static void injectActivityNavigator(AuthenticationLayoutViewController authenticationLayoutViewController, ActivityUINavigator activityUINavigator) {
        authenticationLayoutViewController.activityNavigator = activityUINavigator;
    }
}
