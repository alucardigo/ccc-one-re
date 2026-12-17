package com.cccis.cccone.views.fastId;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.cccis.framework.ui.android.UINavigator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class FastIdViewController_MembersInjector implements MembersInjector<FastIdViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;
    private final Provider<UINavigator> uiNavigatorProvider;
    private final Provider<UserSettingsService> userSettingsServiceProvider;

    private FastIdViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<UINavigator> provider8, Provider<UserSettingsService> provider9, Provider<SharedStateManager> provider10) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.uiNavigatorProvider = provider8;
        this.userSettingsServiceProvider = provider9;
        this.sharedStateManagerProvider = provider10;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(FastIdViewController fastIdViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(fastIdViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(fastIdViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(fastIdViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(fastIdViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(fastIdViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(fastIdViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(fastIdViewController, this.contextProvider.get());
        injectUiNavigator(fastIdViewController, this.uiNavigatorProvider.get());
        injectUserSettingsService(fastIdViewController, this.userSettingsServiceProvider.get());
        injectSharedStateManager(fastIdViewController, this.sharedStateManagerProvider.get());
    }

    public static MembersInjector<FastIdViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<UINavigator> provider8, Provider<UserSettingsService> provider9, Provider<SharedStateManager> provider10) {
        return new FastIdViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static void injectUiNavigator(FastIdViewController fastIdViewController, UINavigator uINavigator) {
        fastIdViewController.uiNavigator = uINavigator;
    }

    public static void injectUserSettingsService(FastIdViewController fastIdViewController, UserSettingsService userSettingsService) {
        fastIdViewController.userSettingsService = userSettingsService;
    }

    public static void injectSharedStateManager(FastIdViewController fastIdViewController, SharedStateManager sharedStateManager) {
        fastIdViewController.sharedStateManager = sharedStateManager;
    }
}
