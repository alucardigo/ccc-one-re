package com.cccis.cccone.views.home.workfileSearch;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.views.home.viewModels.HomeViewModel;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkfileSearchViewController_MembersInjector implements MembersInjector<WorkfileSearchViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BitmapProviderFactory> bitmapProviderFactoryProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<HomeViewModel> homeViewModelProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;

    private WorkfileSearchViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<BitmapProviderFactory> provider8, Provider<HomeViewModel> provider9) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.bitmapProviderFactoryProvider = provider8;
        this.homeViewModelProvider = provider9;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(WorkfileSearchViewController workfileSearchViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(workfileSearchViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(workfileSearchViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(workfileSearchViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(workfileSearchViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(workfileSearchViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(workfileSearchViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(workfileSearchViewController, this.contextProvider.get());
        injectBitmapProviderFactory(workfileSearchViewController, this.bitmapProviderFactoryProvider.get());
        injectHomeViewModel(workfileSearchViewController, this.homeViewModelProvider.get());
    }

    public static MembersInjector<WorkfileSearchViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<BitmapProviderFactory> provider8, Provider<HomeViewModel> provider9) {
        return new WorkfileSearchViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectBitmapProviderFactory(WorkfileSearchViewController workfileSearchViewController, BitmapProviderFactory bitmapProviderFactory) {
        workfileSearchViewController.bitmapProviderFactory = bitmapProviderFactory;
    }

    public static void injectHomeViewModel(WorkfileSearchViewController workfileSearchViewController, HomeViewModel homeViewModel) {
        workfileSearchViewController.homeViewModel = homeViewModel;
    }
}
