package com.cccis.cccone.views.authentication.pinCode;

import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity_MembersInjector;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PinLoginActivity_MembersInjector implements MembersInjector<PinLoginActivity> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<IRFSharedPreferences> preferencesProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;

    private PinLoginActivity_MembersInjector(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<Bus> provider5, Provider<IRFSharedPreferences> provider6, Provider<IPermissionManager> provider7) {
        this.appDialogProvider = provider;
        this.keyboardManagerProvider = provider2;
        this.sharedStateManagerProvider = provider3;
        this.analyticsServiceProvider = provider4;
        this.eventBusProvider = provider5;
        this.preferencesProvider = provider6;
        this.permissionManagerProvider = provider7;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(PinLoginActivity pinLoginActivity) {
        BaseActivity_MembersInjector.injectAppDialog(pinLoginActivity, this.appDialogProvider.get());
        BaseActivity_MembersInjector.injectKeyboardManager(pinLoginActivity, this.keyboardManagerProvider.get());
        BaseActivity_MembersInjector.injectSharedStateManager(pinLoginActivity, this.sharedStateManagerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsService(pinLoginActivity, this.analyticsServiceProvider.get());
        injectEventBus(pinLoginActivity, this.eventBusProvider.get());
        injectPreferences(pinLoginActivity, this.preferencesProvider.get());
        injectPermissionManager(pinLoginActivity, this.permissionManagerProvider.get());
    }

    public static MembersInjector<PinLoginActivity> create(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<Bus> provider5, Provider<IRFSharedPreferences> provider6, Provider<IPermissionManager> provider7) {
        return new PinLoginActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static void injectEventBus(PinLoginActivity pinLoginActivity, Bus bus) {
        pinLoginActivity.eventBus = bus;
    }

    public static void injectPreferences(PinLoginActivity pinLoginActivity, IRFSharedPreferences iRFSharedPreferences) {
        pinLoginActivity.preferences = iRFSharedPreferences;
    }

    public static void injectPermissionManager(PinLoginActivity pinLoginActivity, IPermissionManager iPermissionManager) {
        pinLoginActivity.permissionManager = iPermissionManager;
    }
}
