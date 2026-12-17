package com.cccis.cccone.views.legal;

import android.content.Context;
import android.content.res.AssetManager;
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
public final class LicenseViewController_MembersInjector implements MembersInjector<LicenseViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AssetManager> assetManagerProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;

    private LicenseViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<AssetManager> provider8) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.assetManagerProvider = provider8;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(LicenseViewController licenseViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(licenseViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(licenseViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(licenseViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(licenseViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(licenseViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(licenseViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(licenseViewController, this.contextProvider.get());
        injectAssetManager(licenseViewController, this.assetManagerProvider.get());
    }

    public static MembersInjector<LicenseViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<AssetManager> provider8) {
        return new LicenseViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static void injectAssetManager(LicenseViewController licenseViewController, AssetManager assetManager) {
        licenseViewController.assetManager = assetManager;
    }
}
