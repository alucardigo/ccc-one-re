package com.cccis.cccone.views.workFile.areas.vehicle;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorsListFactory;
import com.cccis.cccone.views.workFile.photoCapture.IPhotoCaptureControllerFactory;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.android.async.Dispatcher;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.cccis.framework.ui.android.UINavigator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfileVehicleViewController_MembersInjector implements MembersInjector<WorkfileVehicleViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AttachmentResourceResolver> attachmentResolverProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<IClientFeatureService> clientFeatureServiceProvider;
    private final Provider<ColorsListFactory> colorsListFactoryProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Dispatcher> dispatcherProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<ImageLoader> loaderProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<IPhotoCaptureControllerFactory> photoCaptureControllerFactoryProvider;
    private final Provider<ResourceResolver> resolverProvider;
    private final Provider<UINavigator> uiNavigatorProvider;
    private final Provider<WorkfileViewModel> workfileViewModelProvider;

    private WorkfileVehicleViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<UINavigator> provider8, Provider<ImageLoader> provider9, Provider<ResourceResolver> provider10, Provider<AttachmentResourceResolver> provider11, Provider<ColorsListFactory> provider12, Provider<IClientFeatureService> provider13, Provider<Dispatcher> provider14, Provider<IPhotoCaptureControllerFactory> provider15, Provider<WorkfileViewModel> provider16) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.uiNavigatorProvider = provider8;
        this.loaderProvider = provider9;
        this.resolverProvider = provider10;
        this.attachmentResolverProvider = provider11;
        this.colorsListFactoryProvider = provider12;
        this.clientFeatureServiceProvider = provider13;
        this.dispatcherProvider = provider14;
        this.photoCaptureControllerFactoryProvider = provider15;
        this.workfileViewModelProvider = provider16;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(WorkfileVehicleViewController workfileVehicleViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(workfileVehicleViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(workfileVehicleViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(workfileVehicleViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(workfileVehicleViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(workfileVehicleViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(workfileVehicleViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(workfileVehicleViewController, this.contextProvider.get());
        injectUiNavigator(workfileVehicleViewController, this.uiNavigatorProvider.get());
        injectLoader(workfileVehicleViewController, this.loaderProvider.get());
        injectResolver(workfileVehicleViewController, this.resolverProvider.get());
        injectAttachmentResolver(workfileVehicleViewController, this.attachmentResolverProvider.get());
        injectColorsListFactory(workfileVehicleViewController, this.colorsListFactoryProvider.get());
        injectClientFeatureService(workfileVehicleViewController, this.clientFeatureServiceProvider.get());
        injectDispatcher(workfileVehicleViewController, this.dispatcherProvider.get());
        injectPhotoCaptureControllerFactory(workfileVehicleViewController, this.photoCaptureControllerFactoryProvider.get());
        injectWorkfileViewModel(workfileVehicleViewController, this.workfileViewModelProvider.get());
    }

    public static MembersInjector<WorkfileVehicleViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<UINavigator> provider8, Provider<ImageLoader> provider9, Provider<ResourceResolver> provider10, Provider<AttachmentResourceResolver> provider11, Provider<ColorsListFactory> provider12, Provider<IClientFeatureService> provider13, Provider<Dispatcher> provider14, Provider<IPhotoCaptureControllerFactory> provider15, Provider<WorkfileViewModel> provider16) {
        return new WorkfileVehicleViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16);
    }

    public static void injectUiNavigator(WorkfileVehicleViewController workfileVehicleViewController, UINavigator uINavigator) {
        workfileVehicleViewController.uiNavigator = uINavigator;
    }

    public static void injectLoader(WorkfileVehicleViewController workfileVehicleViewController, ImageLoader imageLoader) {
        workfileVehicleViewController.loader = imageLoader;
    }

    public static void injectResolver(WorkfileVehicleViewController workfileVehicleViewController, ResourceResolver resourceResolver) {
        workfileVehicleViewController.resolver = resourceResolver;
    }

    public static void injectAttachmentResolver(WorkfileVehicleViewController workfileVehicleViewController, AttachmentResourceResolver attachmentResourceResolver) {
        workfileVehicleViewController.attachmentResolver = attachmentResourceResolver;
    }

    public static void injectColorsListFactory(WorkfileVehicleViewController workfileVehicleViewController, ColorsListFactory colorsListFactory) {
        workfileVehicleViewController.colorsListFactory = colorsListFactory;
    }

    public static void injectClientFeatureService(WorkfileVehicleViewController workfileVehicleViewController, IClientFeatureService iClientFeatureService) {
        workfileVehicleViewController.clientFeatureService = iClientFeatureService;
    }

    public static void injectDispatcher(WorkfileVehicleViewController workfileVehicleViewController, Dispatcher dispatcher) {
        workfileVehicleViewController.dispatcher = dispatcher;
    }

    public static void injectPhotoCaptureControllerFactory(WorkfileVehicleViewController workfileVehicleViewController, IPhotoCaptureControllerFactory iPhotoCaptureControllerFactory) {
        workfileVehicleViewController.photoCaptureControllerFactory = iPhotoCaptureControllerFactory;
    }

    public static void injectWorkfileViewModel(WorkfileVehicleViewController workfileVehicleViewController, WorkfileViewModel workfileViewModel) {
        workfileVehicleViewController.workfileViewModel = workfileViewModel;
    }
}
