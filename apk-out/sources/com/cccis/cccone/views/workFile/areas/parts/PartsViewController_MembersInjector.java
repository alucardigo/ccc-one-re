package com.cccis.cccone.views.workFile.areas.parts;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class PartsViewController_MembersInjector implements MembersInjector<PartsViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<ImageLoader> imageLoaderProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;

    private PartsViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<ImageLoader> provider8) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.imageLoaderProvider = provider8;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(PartsViewController partsViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(partsViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(partsViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(partsViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(partsViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(partsViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(partsViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(partsViewController, this.contextProvider.get());
        injectImageLoader(partsViewController, this.imageLoaderProvider.get());
    }

    public static MembersInjector<PartsViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<ImageLoader> provider8) {
        return new PartsViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static void injectImageLoader(PartsViewController partsViewController, ImageLoader imageLoader) {
        partsViewController.imageLoader = imageLoader;
    }
}
