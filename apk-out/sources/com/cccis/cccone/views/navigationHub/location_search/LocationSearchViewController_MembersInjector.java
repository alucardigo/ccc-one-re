package com.cccis.cccone.views.navigationHub.location_search;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class LocationSearchViewController_MembersInjector implements MembersInjector<LocationSearchViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<UserSettingsService> userSettingsServiceProvider;
    private final Provider<LocationSearchViewModel> viewModelProvider;

    private LocationSearchViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<LocationSearchViewModel> provider8, Provider<UserSettingsService> provider9) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.viewModelProvider = provider8;
        this.userSettingsServiceProvider = provider9;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(LocationSearchViewController locationSearchViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(locationSearchViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(locationSearchViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(locationSearchViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(locationSearchViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(locationSearchViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(locationSearchViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(locationSearchViewController, this.contextProvider.get());
        injectViewModel(locationSearchViewController, this.viewModelProvider.get());
        injectUserSettingsService(locationSearchViewController, this.userSettingsServiceProvider.get());
    }

    public static MembersInjector<LocationSearchViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<LocationSearchViewModel> provider8, Provider<UserSettingsService> provider9) {
        return new LocationSearchViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectViewModel(LocationSearchViewController locationSearchViewController, LocationSearchViewModel locationSearchViewModel) {
        locationSearchViewController.viewModel = locationSearchViewModel;
    }

    public static void injectUserSettingsService(LocationSearchViewController locationSearchViewController, UserSettingsService userSettingsService) {
        locationSearchViewController.userSettingsService = userSettingsService;
    }
}
