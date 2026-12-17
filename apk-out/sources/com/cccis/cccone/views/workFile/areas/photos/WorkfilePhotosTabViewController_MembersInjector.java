package com.cccis.cccone.views.workFile.areas.photos;

import android.content.Context;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.services.authorization.AuthorizationService;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.tools.Launcher;
import com.cccis.cccone.views.workFile.photoCapture.IPhotoCaptureControllerFactory;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.android.async.Dispatcher;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfilePhotosTabViewController_MembersInjector implements MembersInjector<WorkfilePhotosTabViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<AttachmentResourceResolver> attachmentResolverProvider;
    private final Provider<AuthorizationService> authorizationServiceProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<IClientFeatureService> clientFeatureServiceProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Dispatcher> dispatcherProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<Launcher> launcherProvider;
    private final Provider<ImageLoader> loaderProvider;
    private final Provider<NetworkConnectivityService> networkServiceProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<IPhotoCaptureControllerFactory> photoCaptureControllerFactoryProvider;
    private final Provider<IRFSharedPreferences> sharedPrefProvider;
    private final Provider<WorkfileViewModel> workfileViewModelProvider;

    private WorkfilePhotosTabViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<Launcher> provider8, Provider<ImageLoader> provider9, Provider<AuthorizationService> provider10, Provider<Dispatcher> provider11, Provider<IPhotoCaptureControllerFactory> provider12, Provider<WorkfileViewModel> provider13, Provider<AppViewModel> provider14, Provider<AttachmentResourceResolver> provider15, Provider<IRFSharedPreferences> provider16, Provider<NetworkConnectivityService> provider17, Provider<IClientFeatureService> provider18) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.launcherProvider = provider8;
        this.loaderProvider = provider9;
        this.authorizationServiceProvider = provider10;
        this.dispatcherProvider = provider11;
        this.photoCaptureControllerFactoryProvider = provider12;
        this.workfileViewModelProvider = provider13;
        this.appViewModelProvider = provider14;
        this.attachmentResolverProvider = provider15;
        this.sharedPrefProvider = provider16;
        this.networkServiceProvider = provider17;
        this.clientFeatureServiceProvider = provider18;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(WorkfilePhotosTabViewController workfilePhotosTabViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(workfilePhotosTabViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(workfilePhotosTabViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(workfilePhotosTabViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(workfilePhotosTabViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(workfilePhotosTabViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(workfilePhotosTabViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(workfilePhotosTabViewController, this.contextProvider.get());
        injectLauncher(workfilePhotosTabViewController, this.launcherProvider.get());
        injectLoader(workfilePhotosTabViewController, this.loaderProvider.get());
        injectAuthorizationService(workfilePhotosTabViewController, this.authorizationServiceProvider.get());
        injectDispatcher(workfilePhotosTabViewController, this.dispatcherProvider.get());
        injectPhotoCaptureControllerFactory(workfilePhotosTabViewController, this.photoCaptureControllerFactoryProvider.get());
        injectWorkfileViewModel(workfilePhotosTabViewController, this.workfileViewModelProvider.get());
        injectAppViewModel(workfilePhotosTabViewController, this.appViewModelProvider.get());
        injectAttachmentResolver(workfilePhotosTabViewController, this.attachmentResolverProvider.get());
        injectSharedPref(workfilePhotosTabViewController, this.sharedPrefProvider.get());
        injectNetworkService(workfilePhotosTabViewController, this.networkServiceProvider.get());
        injectClientFeatureService(workfilePhotosTabViewController, this.clientFeatureServiceProvider.get());
    }

    public static MembersInjector<WorkfilePhotosTabViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<Launcher> provider8, Provider<ImageLoader> provider9, Provider<AuthorizationService> provider10, Provider<Dispatcher> provider11, Provider<IPhotoCaptureControllerFactory> provider12, Provider<WorkfileViewModel> provider13, Provider<AppViewModel> provider14, Provider<AttachmentResourceResolver> provider15, Provider<IRFSharedPreferences> provider16, Provider<NetworkConnectivityService> provider17, Provider<IClientFeatureService> provider18) {
        return new WorkfilePhotosTabViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18);
    }

    public static void injectLauncher(WorkfilePhotosTabViewController workfilePhotosTabViewController, Launcher launcher) {
        workfilePhotosTabViewController.launcher = launcher;
    }

    public static void injectLoader(WorkfilePhotosTabViewController workfilePhotosTabViewController, ImageLoader imageLoader) {
        workfilePhotosTabViewController.loader = imageLoader;
    }

    public static void injectAuthorizationService(WorkfilePhotosTabViewController workfilePhotosTabViewController, AuthorizationService authorizationService) {
        workfilePhotosTabViewController.authorizationService = authorizationService;
    }

    public static void injectDispatcher(WorkfilePhotosTabViewController workfilePhotosTabViewController, Dispatcher dispatcher) {
        workfilePhotosTabViewController.dispatcher = dispatcher;
    }

    public static void injectPhotoCaptureControllerFactory(WorkfilePhotosTabViewController workfilePhotosTabViewController, IPhotoCaptureControllerFactory iPhotoCaptureControllerFactory) {
        workfilePhotosTabViewController.photoCaptureControllerFactory = iPhotoCaptureControllerFactory;
    }

    public static void injectWorkfileViewModel(WorkfilePhotosTabViewController workfilePhotosTabViewController, WorkfileViewModel workfileViewModel) {
        workfilePhotosTabViewController.workfileViewModel = workfileViewModel;
    }

    public static void injectAppViewModel(WorkfilePhotosTabViewController workfilePhotosTabViewController, AppViewModel appViewModel) {
        workfilePhotosTabViewController.appViewModel = appViewModel;
    }

    public static void injectAttachmentResolver(WorkfilePhotosTabViewController workfilePhotosTabViewController, AttachmentResourceResolver attachmentResourceResolver) {
        workfilePhotosTabViewController.attachmentResolver = attachmentResourceResolver;
    }

    public static void injectSharedPref(WorkfilePhotosTabViewController workfilePhotosTabViewController, IRFSharedPreferences iRFSharedPreferences) {
        workfilePhotosTabViewController.sharedPref = iRFSharedPreferences;
    }

    public static void injectNetworkService(WorkfilePhotosTabViewController workfilePhotosTabViewController, NetworkConnectivityService networkConnectivityService) {
        workfilePhotosTabViewController.networkService = networkConnectivityService;
    }

    public static void injectClientFeatureService(WorkfilePhotosTabViewController workfilePhotosTabViewController, IClientFeatureService iClientFeatureService) {
        workfilePhotosTabViewController.clientFeatureService = iClientFeatureService;
    }
}
