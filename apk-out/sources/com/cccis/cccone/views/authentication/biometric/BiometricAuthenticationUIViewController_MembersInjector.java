package com.cccis.cccone.views.authentication.biometric;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.views.authentication.base.AuthenticationViewControllerBase_MembersInjector;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class BiometricAuthenticationUIViewController_MembersInjector implements MembersInjector<BiometricAuthenticationUIViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IOktaService> oktaServiceProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<BiometricAuthenticationViewModel> viewModelProvider;

    private BiometricAuthenticationUIViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<IOktaService> provider8, Provider<BiometricAuthenticationViewModel> provider9) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.oktaServiceProvider = provider8;
        this.viewModelProvider = provider9;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(BiometricAuthenticationUIViewController biometricAuthenticationUIViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(biometricAuthenticationUIViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(biometricAuthenticationUIViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(biometricAuthenticationUIViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(biometricAuthenticationUIViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(biometricAuthenticationUIViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(biometricAuthenticationUIViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(biometricAuthenticationUIViewController, this.contextProvider.get());
        AuthenticationViewControllerBase_MembersInjector.injectOktaService(biometricAuthenticationUIViewController, this.oktaServiceProvider.get());
        injectViewModel(biometricAuthenticationUIViewController, this.viewModelProvider.get());
    }

    public static MembersInjector<BiometricAuthenticationUIViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<IOktaService> provider8, Provider<BiometricAuthenticationViewModel> provider9) {
        return new BiometricAuthenticationUIViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectViewModel(BiometricAuthenticationUIViewController biometricAuthenticationUIViewController, BiometricAuthenticationViewModel biometricAuthenticationViewModel) {
        biometricAuthenticationUIViewController.viewModel = biometricAuthenticationViewModel;
    }
}
