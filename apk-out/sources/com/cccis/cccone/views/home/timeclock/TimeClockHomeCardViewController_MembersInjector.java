package com.cccis.cccone.views.home.timeclock;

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

/* JADX INFO: loaded from: classes6.dex */
public final class TimeClockHomeCardViewController_MembersInjector implements MembersInjector<TimeClockHomeCardViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<TimeClockHomeCardTileViewModel> viewModelProvider;

    private TimeClockHomeCardViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<TimeClockHomeCardTileViewModel> provider8) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.viewModelProvider = provider8;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(TimeClockHomeCardViewController timeClockHomeCardViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(timeClockHomeCardViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(timeClockHomeCardViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(timeClockHomeCardViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(timeClockHomeCardViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(timeClockHomeCardViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(timeClockHomeCardViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(timeClockHomeCardViewController, this.contextProvider.get());
        injectViewModel(timeClockHomeCardViewController, this.viewModelProvider.get());
    }

    public static MembersInjector<TimeClockHomeCardViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<TimeClockHomeCardTileViewModel> provider8) {
        return new TimeClockHomeCardViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static void injectViewModel(TimeClockHomeCardViewController timeClockHomeCardViewController, TimeClockHomeCardTileViewModel timeClockHomeCardTileViewModel) {
        timeClockHomeCardViewController.viewModel = timeClockHomeCardTileViewModel;
    }
}
