package com.cccis.cccone.views.navigationHub.navigation_items;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.views.kpi.IKPIPermissionsHelper;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.logs.ITraceWatcher;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class NavigationItemsViewController_MembersInjector implements MembersInjector<NavigationItemsViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IKPIPermissionsHelper> kpiPermissionsHelperProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<ITraceWatcher> traceWatcherProvider;
    private final Provider<NavigationItemsViewModel> viewModelProvider;

    private NavigationItemsViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<NavigationItemsViewModel> provider8, Provider<IKPIPermissionsHelper> provider9, Provider<ITraceWatcher> provider10) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.viewModelProvider = provider8;
        this.kpiPermissionsHelperProvider = provider9;
        this.traceWatcherProvider = provider10;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(NavigationItemsViewController navigationItemsViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(navigationItemsViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(navigationItemsViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(navigationItemsViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(navigationItemsViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(navigationItemsViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(navigationItemsViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(navigationItemsViewController, this.contextProvider.get());
        injectViewModel(navigationItemsViewController, this.viewModelProvider.get());
        injectKpiPermissionsHelper(navigationItemsViewController, this.kpiPermissionsHelperProvider.get());
        injectTraceWatcher(navigationItemsViewController, this.traceWatcherProvider.get());
    }

    public static MembersInjector<NavigationItemsViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<NavigationItemsViewModel> provider8, Provider<IKPIPermissionsHelper> provider9, Provider<ITraceWatcher> provider10) {
        return new NavigationItemsViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static void injectViewModel(NavigationItemsViewController navigationItemsViewController, NavigationItemsViewModel navigationItemsViewModel) {
        navigationItemsViewController.viewModel = navigationItemsViewModel;
    }

    public static void injectKpiPermissionsHelper(NavigationItemsViewController navigationItemsViewController, IKPIPermissionsHelper iKPIPermissionsHelper) {
        navigationItemsViewController.kpiPermissionsHelper = iKPIPermissionsHelper;
    }

    public static void injectTraceWatcher(NavigationItemsViewController navigationItemsViewController, ITraceWatcher iTraceWatcher) {
        navigationItemsViewController.traceWatcher = iTraceWatcher;
    }
}
