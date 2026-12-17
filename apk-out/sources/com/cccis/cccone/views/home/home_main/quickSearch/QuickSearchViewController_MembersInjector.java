package com.cccis.cccone.views.home.home_main.quickSearch;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.views.home.viewModels.HomeViewModel;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class QuickSearchViewController_MembersInjector implements MembersInjector<QuickSearchViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<HomeViewModel> homeViewModelProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<QuickSearchViewModel> viewModelProvider;

    private QuickSearchViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<QuickSearchViewModel> provider8, Provider<HomeViewModel> provider9) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.viewModelProvider = provider8;
        this.homeViewModelProvider = provider9;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(QuickSearchViewController quickSearchViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(quickSearchViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(quickSearchViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(quickSearchViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(quickSearchViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(quickSearchViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(quickSearchViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(quickSearchViewController, this.contextProvider.get());
        injectViewModel(quickSearchViewController, this.viewModelProvider.get());
        injectHomeViewModel(quickSearchViewController, this.homeViewModelProvider.get());
    }

    public static MembersInjector<QuickSearchViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<QuickSearchViewModel> provider8, Provider<HomeViewModel> provider9) {
        return new QuickSearchViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectViewModel(QuickSearchViewController quickSearchViewController, QuickSearchViewModel quickSearchViewModel) {
        quickSearchViewController.viewModel = quickSearchViewModel;
    }

    public static void injectHomeViewModel(QuickSearchViewController quickSearchViewController, HomeViewModel homeViewModel) {
        quickSearchViewController.homeViewModel = homeViewModel;
    }
}
