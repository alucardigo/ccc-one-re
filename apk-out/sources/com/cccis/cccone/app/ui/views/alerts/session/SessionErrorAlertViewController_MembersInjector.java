package com.cccis.cccone.app.ui.views.alerts.session;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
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
public final class SessionErrorAlertViewController_MembersInjector implements MembersInjector<SessionErrorAlertViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<UINavigator> navigatorProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<SessionErrorAlertViewModel> viewModelProvider;

    private SessionErrorAlertViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<SessionErrorAlertViewModel> provider8, Provider<UINavigator> provider9) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.viewModelProvider = provider8;
        this.navigatorProvider = provider9;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(SessionErrorAlertViewController sessionErrorAlertViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(sessionErrorAlertViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(sessionErrorAlertViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(sessionErrorAlertViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(sessionErrorAlertViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(sessionErrorAlertViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(sessionErrorAlertViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(sessionErrorAlertViewController, this.contextProvider.get());
        injectViewModel(sessionErrorAlertViewController, this.viewModelProvider.get());
        injectNavigator(sessionErrorAlertViewController, this.navigatorProvider.get());
    }

    public static MembersInjector<SessionErrorAlertViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<SessionErrorAlertViewModel> provider8, Provider<UINavigator> provider9) {
        return new SessionErrorAlertViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectViewModel(SessionErrorAlertViewController sessionErrorAlertViewController, SessionErrorAlertViewModel sessionErrorAlertViewModel) {
        sessionErrorAlertViewController.viewModel = sessionErrorAlertViewModel;
    }

    public static void injectNavigator(SessionErrorAlertViewController sessionErrorAlertViewController, UINavigator uINavigator) {
        sessionErrorAlertViewController.navigator = uINavigator;
    }
}
