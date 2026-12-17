package com.cccis.cccone.views.home.home_main.whatsNew;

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
public final class WhatsNewViewController_MembersInjector implements MembersInjector<WhatsNewViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<WhatsNewViewModel> viewModelProvider;

    private WhatsNewViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<WhatsNewViewModel> provider8) {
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
    public void injectMembers(WhatsNewViewController whatsNewViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(whatsNewViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(whatsNewViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(whatsNewViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(whatsNewViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(whatsNewViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(whatsNewViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(whatsNewViewController, this.contextProvider.get());
        injectViewModel(whatsNewViewController, this.viewModelProvider.get());
    }

    public static MembersInjector<WhatsNewViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<WhatsNewViewModel> provider8) {
        return new WhatsNewViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static void injectViewModel(WhatsNewViewController whatsNewViewController, WhatsNewViewModel whatsNewViewModel) {
        whatsNewViewController.viewModel = whatsNewViewModel;
    }
}
