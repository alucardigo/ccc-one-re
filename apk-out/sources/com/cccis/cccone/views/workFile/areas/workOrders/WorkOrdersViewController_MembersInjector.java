package com.cccis.cccone.views.workFile.areas.workOrders;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkOrdersViewController_MembersInjector implements MembersInjector<WorkOrdersViewController> {
    private final Provider<IAnalyticsService> analyticsProvider;
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<IWorkOrdersViewModel> viewModelProvider;

    private WorkOrdersViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<IWorkOrdersViewModel> provider8, Provider<IAnalyticsService> provider9) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.viewModelProvider = provider8;
        this.analyticsProvider = provider9;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(WorkOrdersViewController workOrdersViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(workOrdersViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(workOrdersViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(workOrdersViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(workOrdersViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(workOrdersViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(workOrdersViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(workOrdersViewController, this.contextProvider.get());
        injectViewModel(workOrdersViewController, this.viewModelProvider.get());
        injectAnalytics(workOrdersViewController, this.analyticsProvider.get());
    }

    public static MembersInjector<WorkOrdersViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<IWorkOrdersViewModel> provider8, Provider<IAnalyticsService> provider9) {
        return new WorkOrdersViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectViewModel(WorkOrdersViewController workOrdersViewController, IWorkOrdersViewModel iWorkOrdersViewModel) {
        workOrdersViewController.viewModel = iWorkOrdersViewModel;
    }

    public static void injectAnalytics(WorkOrdersViewController workOrdersViewController, IAnalyticsService iAnalyticsService) {
        workOrdersViewController.analytics = iAnalyticsService;
    }
}
