package com.cccis.cccone.views.workFile.areas.notes;

import android.content.Context;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.cccis.framework.ui.android.UINavigator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfileNotesTabViewController_MembersInjector implements MembersInjector<WorkfileNotesTabViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<UINavigator> navigatorProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<ResourceResolver> resolverProvider;
    private final Provider<WorkfileNotesViewModel> viewModelProvider;

    private WorkfileNotesTabViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<WorkfileNotesViewModel> provider8, Provider<AppViewModel> provider9, Provider<UINavigator> provider10, Provider<ResourceResolver> provider11) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.viewModelProvider = provider8;
        this.appViewModelProvider = provider9;
        this.navigatorProvider = provider10;
        this.resolverProvider = provider11;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(WorkfileNotesTabViewController workfileNotesTabViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(workfileNotesTabViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(workfileNotesTabViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(workfileNotesTabViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(workfileNotesTabViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(workfileNotesTabViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(workfileNotesTabViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(workfileNotesTabViewController, this.contextProvider.get());
        injectViewModel(workfileNotesTabViewController, this.viewModelProvider.get());
        injectAppViewModel(workfileNotesTabViewController, this.appViewModelProvider.get());
        injectNavigator(workfileNotesTabViewController, this.navigatorProvider.get());
        injectResolver(workfileNotesTabViewController, this.resolverProvider.get());
    }

    public static MembersInjector<WorkfileNotesTabViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<WorkfileNotesViewModel> provider8, Provider<AppViewModel> provider9, Provider<UINavigator> provider10, Provider<ResourceResolver> provider11) {
        return new WorkfileNotesTabViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static void injectViewModel(WorkfileNotesTabViewController workfileNotesTabViewController, WorkfileNotesViewModel workfileNotesViewModel) {
        workfileNotesTabViewController.viewModel = workfileNotesViewModel;
    }

    public static void injectAppViewModel(WorkfileNotesTabViewController workfileNotesTabViewController, AppViewModel appViewModel) {
        workfileNotesTabViewController.appViewModel = appViewModel;
    }

    public static void injectNavigator(WorkfileNotesTabViewController workfileNotesTabViewController, UINavigator uINavigator) {
        workfileNotesTabViewController.navigator = uINavigator;
    }

    public static void injectResolver(WorkfileNotesTabViewController workfileNotesTabViewController, ResourceResolver resourceResolver) {
        workfileNotesTabViewController.resolver = resourceResolver;
    }
}
