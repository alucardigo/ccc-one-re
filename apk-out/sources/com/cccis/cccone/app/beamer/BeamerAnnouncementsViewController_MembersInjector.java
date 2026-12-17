package com.cccis.cccone.app.beamer;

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
public final class BeamerAnnouncementsViewController_MembersInjector implements MembersInjector<BeamerAnnouncementsViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AssetManager> assetManagerProvider;
    private final Provider<BeamerFeedViewModel> beamerFeedVMProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;

    private BeamerAnnouncementsViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<BeamerFeedViewModel> provider8, Provider<AssetManager> provider9) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.beamerFeedVMProvider = provider8;
        this.assetManagerProvider = provider9;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(BeamerAnnouncementsViewController beamerAnnouncementsViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(beamerAnnouncementsViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(beamerAnnouncementsViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(beamerAnnouncementsViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(beamerAnnouncementsViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(beamerAnnouncementsViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(beamerAnnouncementsViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(beamerAnnouncementsViewController, this.contextProvider.get());
        injectBeamerFeedVM(beamerAnnouncementsViewController, this.beamerFeedVMProvider.get());
        injectAssetManager(beamerAnnouncementsViewController, this.assetManagerProvider.get());
    }

    public static MembersInjector<BeamerAnnouncementsViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<BeamerFeedViewModel> provider8, Provider<AssetManager> provider9) {
        return new BeamerAnnouncementsViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectBeamerFeedVM(BeamerAnnouncementsViewController beamerAnnouncementsViewController, BeamerFeedViewModel beamerFeedViewModel) {
        beamerAnnouncementsViewController.beamerFeedVM = beamerFeedViewModel;
    }

    public static void injectAssetManager(BeamerAnnouncementsViewController beamerAnnouncementsViewController, AssetManager assetManager) {
        beamerAnnouncementsViewController.assetManager = assetManager;
    }
}
