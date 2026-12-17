package com.cccis.cccone.views.workFile.photoViewer.controller;

import android.content.Context;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class PhotoViewerLauncher_MembersInjector implements MembersInjector<PhotoViewerLauncher> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<IClientFeatureService> clientFeatureServiceProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<IWorkfileBusinessLogic> workfileBusinessLogicProvider;
    private final Provider<IWorkfileRepository> workfileRepositoryProvider;
    private final Provider<WorkfileViewModel> workfileViewModelProvider;

    private PhotoViewerLauncher_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<IWorkfileBusinessLogic> provider8, Provider<IWorkfileRepository> provider9, Provider<WorkfileViewModel> provider10, Provider<AppViewModel> provider11, Provider<IClientFeatureService> provider12) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.workfileBusinessLogicProvider = provider8;
        this.workfileRepositoryProvider = provider9;
        this.workfileViewModelProvider = provider10;
        this.appViewModelProvider = provider11;
        this.clientFeatureServiceProvider = provider12;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(PhotoViewerLauncher photoViewerLauncher) {
        ActivityViewController_MembersInjector.injectPermissionManager(photoViewerLauncher, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(photoViewerLauncher, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(photoViewerLauncher, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(photoViewerLauncher, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(photoViewerLauncher, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(photoViewerLauncher, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(photoViewerLauncher, this.contextProvider.get());
        injectWorkfileBusinessLogic(photoViewerLauncher, this.workfileBusinessLogicProvider.get());
        injectWorkfileRepository(photoViewerLauncher, this.workfileRepositoryProvider.get());
        injectWorkfileViewModel(photoViewerLauncher, this.workfileViewModelProvider.get());
        injectAppViewModel(photoViewerLauncher, this.appViewModelProvider.get());
        injectClientFeatureService(photoViewerLauncher, this.clientFeatureServiceProvider.get());
    }

    public static MembersInjector<PhotoViewerLauncher> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<IWorkfileBusinessLogic> provider8, Provider<IWorkfileRepository> provider9, Provider<WorkfileViewModel> provider10, Provider<AppViewModel> provider11, Provider<IClientFeatureService> provider12) {
        return new PhotoViewerLauncher_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static void injectWorkfileBusinessLogic(PhotoViewerLauncher photoViewerLauncher, IWorkfileBusinessLogic iWorkfileBusinessLogic) {
        photoViewerLauncher.workfileBusinessLogic = iWorkfileBusinessLogic;
    }

    public static void injectWorkfileRepository(PhotoViewerLauncher photoViewerLauncher, IWorkfileRepository iWorkfileRepository) {
        photoViewerLauncher.workfileRepository = iWorkfileRepository;
    }

    public static void injectWorkfileViewModel(PhotoViewerLauncher photoViewerLauncher, WorkfileViewModel workfileViewModel) {
        photoViewerLauncher.workfileViewModel = workfileViewModel;
    }

    public static void injectAppViewModel(PhotoViewerLauncher photoViewerLauncher, AppViewModel appViewModel) {
        photoViewerLauncher.appViewModel = appViewModel;
    }

    public static void injectClientFeatureService(PhotoViewerLauncher photoViewerLauncher, IClientFeatureService iClientFeatureService) {
        photoViewerLauncher.clientFeatureService = iClientFeatureService;
    }
}
