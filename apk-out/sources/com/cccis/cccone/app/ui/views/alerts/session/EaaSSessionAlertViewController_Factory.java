package com.cccis.cccone.app.ui.views.alerts.session;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.services.estimating.IEstimatingService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class EaaSSessionAlertViewController_Factory implements Factory<EaaSSessionAlertViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<ApplicationDialog> appDialogProvider2;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Context> contextProvider2;
    private final Provider<IEstimatingService> estimatingServiceProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;

    private EaaSSessionAlertViewController_Factory(Provider<Context> provider, Provider<ApplicationDialog> provider2, Provider<IEstimatingService> provider3, Provider<IPermissionManager> provider4, Provider<IAnalyticsService> provider5, Provider<KeyboardManager> provider6, Provider<ApplicationDialog> provider7, Provider<BusyIndicator> provider8, Provider<Bus> provider9, Provider<Context> provider10) {
        this.contextProvider = provider;
        this.appDialogProvider = provider2;
        this.estimatingServiceProvider = provider3;
        this.permissionManagerProvider = provider4;
        this.analyticsServiceProvider = provider5;
        this.keyboardManagerProvider = provider6;
        this.appDialogProvider2 = provider7;
        this.busyIndicatorProvider = provider8;
        this.eventBusProvider = provider9;
        this.contextProvider2 = provider10;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public EaaSSessionAlertViewController get() {
        EaaSSessionAlertViewController eaaSSessionAlertViewControllerNewInstance = newInstance(this.contextProvider.get(), this.appDialogProvider.get(), this.estimatingServiceProvider.get());
        ActivityViewController_MembersInjector.injectPermissionManager(eaaSSessionAlertViewControllerNewInstance, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(eaaSSessionAlertViewControllerNewInstance, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(eaaSSessionAlertViewControllerNewInstance, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(eaaSSessionAlertViewControllerNewInstance, this.appDialogProvider2.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(eaaSSessionAlertViewControllerNewInstance, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(eaaSSessionAlertViewControllerNewInstance, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(eaaSSessionAlertViewControllerNewInstance, this.contextProvider2.get());
        return eaaSSessionAlertViewControllerNewInstance;
    }

    public static EaaSSessionAlertViewController_Factory create(Provider<Context> provider, Provider<ApplicationDialog> provider2, Provider<IEstimatingService> provider3, Provider<IPermissionManager> provider4, Provider<IAnalyticsService> provider5, Provider<KeyboardManager> provider6, Provider<ApplicationDialog> provider7, Provider<BusyIndicator> provider8, Provider<Bus> provider9, Provider<Context> provider10) {
        return new EaaSSessionAlertViewController_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static EaaSSessionAlertViewController newInstance(Context context, ApplicationDialog applicationDialog, IEstimatingService iEstimatingService) {
        return new EaaSSessionAlertViewController(context, applicationDialog, iEstimatingService);
    }
}
