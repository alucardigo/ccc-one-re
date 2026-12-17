package com.cccis.cccone.views.home.home_main.quickNav;

import android.content.Context;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class QuickNavNewViewController_MembersInjector implements MembersInjector<QuickNavNewViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<QuickNavNewViewModel> viewModelProvider;

    private QuickNavNewViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<QuickNavNewViewModel> provider8, Provider<AppViewModel> provider9) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.viewModelProvider = provider8;
        this.appViewModelProvider = provider9;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(QuickNavNewViewController quickNavNewViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(quickNavNewViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(quickNavNewViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(quickNavNewViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(quickNavNewViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(quickNavNewViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(quickNavNewViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(quickNavNewViewController, this.contextProvider.get());
        injectViewModel(quickNavNewViewController, this.viewModelProvider.get());
        injectAppViewModel(quickNavNewViewController, this.appViewModelProvider.get());
    }

    public static MembersInjector<QuickNavNewViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<QuickNavNewViewModel> provider8, Provider<AppViewModel> provider9) {
        return new QuickNavNewViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectViewModel(QuickNavNewViewController quickNavNewViewController, QuickNavNewViewModel quickNavNewViewModel) {
        quickNavNewViewController.viewModel = quickNavNewViewModel;
    }

    public static void injectAppViewModel(QuickNavNewViewController quickNavNewViewController, AppViewModel appViewModel) {
        quickNavNewViewController.appViewModel = appViewModel;
    }
}
