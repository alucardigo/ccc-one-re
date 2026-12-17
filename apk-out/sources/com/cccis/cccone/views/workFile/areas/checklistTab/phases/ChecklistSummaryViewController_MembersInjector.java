package com.cccis.cccone.views.workFile.areas.checklistTab.phases;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.views.workFile.areas.checklistTab.WorkfileChecklistTabViewModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ChecklistSummaryViewController_MembersInjector implements MembersInjector<ChecklistSummaryViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<WorkfileChecklistTabViewModel> checklistViewModelProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<Bus> eventBusProvider2;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<NetworkConnectivityService> networkServiceProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<ISopItemsService> sopItemsServiceProvider;

    private ChecklistSummaryViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<WorkfileChecklistTabViewModel> provider8, Provider<ISopItemsService> provider9, Provider<NetworkConnectivityService> provider10, Provider<Bus> provider11) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.checklistViewModelProvider = provider8;
        this.sopItemsServiceProvider = provider9;
        this.networkServiceProvider = provider10;
        this.eventBusProvider2 = provider11;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(ChecklistSummaryViewController checklistSummaryViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(checklistSummaryViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(checklistSummaryViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(checklistSummaryViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(checklistSummaryViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(checklistSummaryViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(checklistSummaryViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(checklistSummaryViewController, this.contextProvider.get());
        injectChecklistViewModel(checklistSummaryViewController, this.checklistViewModelProvider.get());
        injectSopItemsService(checklistSummaryViewController, this.sopItemsServiceProvider.get());
        injectNetworkService(checklistSummaryViewController, this.networkServiceProvider.get());
        injectEventBus(checklistSummaryViewController, this.eventBusProvider2.get());
    }

    public static MembersInjector<ChecklistSummaryViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<WorkfileChecklistTabViewModel> provider8, Provider<ISopItemsService> provider9, Provider<NetworkConnectivityService> provider10, Provider<Bus> provider11) {
        return new ChecklistSummaryViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static void injectChecklistViewModel(ChecklistSummaryViewController checklistSummaryViewController, WorkfileChecklistTabViewModel workfileChecklistTabViewModel) {
        checklistSummaryViewController.checklistViewModel = workfileChecklistTabViewModel;
    }

    public static void injectSopItemsService(ChecklistSummaryViewController checklistSummaryViewController, ISopItemsService iSopItemsService) {
        checklistSummaryViewController.sopItemsService = iSopItemsService;
    }

    public static void injectNetworkService(ChecklistSummaryViewController checklistSummaryViewController, NetworkConnectivityService networkConnectivityService) {
        checklistSummaryViewController.networkService = networkConnectivityService;
    }

    public static void injectEventBus(ChecklistSummaryViewController checklistSummaryViewController, Bus bus) {
        checklistSummaryViewController.eventBus = bus;
    }
}
