package com.cccis.cccone.app.ui.views.alerts.session;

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
public final class EaaSSessionAlertViewController_MembersInjector implements MembersInjector<EaaSSessionAlertViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;

    private EaaSSessionAlertViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(EaaSSessionAlertViewController eaaSSessionAlertViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(eaaSSessionAlertViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(eaaSSessionAlertViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(eaaSSessionAlertViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(eaaSSessionAlertViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(eaaSSessionAlertViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(eaaSSessionAlertViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(eaaSSessionAlertViewController, this.contextProvider.get());
    }

    public static MembersInjector<EaaSSessionAlertViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7) {
        return new EaaSSessionAlertViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }
}
