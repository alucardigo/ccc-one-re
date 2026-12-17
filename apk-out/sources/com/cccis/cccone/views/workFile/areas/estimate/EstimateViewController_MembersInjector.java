package com.cccis.cccone.views.workFile.areas.estimate;

import android.content.Context;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.services.clientFeature.ClientFeatureService;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficeImpactPointRepository;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.android.async.Dispatcher;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.analytics.IPerfTrace;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;
import javax.inject.Named;

/* JADX INFO: loaded from: classes7.dex */
public final class EstimateViewController_MembersInjector implements MembersInjector<EstimateViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<ClaimOfficeImpactPointRepository> claimOfficeImpactPointsProvider;
    private final Provider<ClientFeatureService> clientFeatureServiceProvider;
    private final Provider<NetworkConnectivityService> connectivityServiceProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Dispatcher> dispatcherProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<ImageLoader> imageLoaderProvider;
    private final Provider<IPerfTrace> jsPerfTracerProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IAndroidPendoService> pendoServiceProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<IWorkfileBusinessLogic> workfileBusinessLogicProvider;
    private final Provider<WorkfileViewModel> workfileViewModelProvider;

    private EstimateViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<WorkfileViewModel> provider8, Provider<Dispatcher> provider9, Provider<ImageLoader> provider10, Provider<AppViewModel> provider11, Provider<ClientFeatureService> provider12, Provider<IWorkfileBusinessLogic> provider13, Provider<NetworkConnectivityService> provider14, Provider<IAndroidPendoService> provider15, Provider<IPerfTrace> provider16, Provider<ClaimOfficeImpactPointRepository> provider17) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.workfileViewModelProvider = provider8;
        this.dispatcherProvider = provider9;
        this.imageLoaderProvider = provider10;
        this.appViewModelProvider = provider11;
        this.clientFeatureServiceProvider = provider12;
        this.workfileBusinessLogicProvider = provider13;
        this.connectivityServiceProvider = provider14;
        this.pendoServiceProvider = provider15;
        this.jsPerfTracerProvider = provider16;
        this.claimOfficeImpactPointsProvider = provider17;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(EstimateViewController estimateViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(estimateViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(estimateViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(estimateViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(estimateViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(estimateViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(estimateViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(estimateViewController, this.contextProvider.get());
        injectWorkfileViewModel(estimateViewController, this.workfileViewModelProvider.get());
        injectDispatcher(estimateViewController, this.dispatcherProvider.get());
        injectImageLoader(estimateViewController, this.imageLoaderProvider.get());
        injectAppViewModel(estimateViewController, this.appViewModelProvider.get());
        injectClientFeatureService(estimateViewController, this.clientFeatureServiceProvider.get());
        injectWorkfileBusinessLogic(estimateViewController, this.workfileBusinessLogicProvider.get());
        injectConnectivityService(estimateViewController, this.connectivityServiceProvider.get());
        injectPendoService(estimateViewController, this.pendoServiceProvider.get());
        injectJsPerfTracer(estimateViewController, this.jsPerfTracerProvider.get());
        injectClaimOfficeImpactPoints(estimateViewController, this.claimOfficeImpactPointsProvider.get());
    }

    public static MembersInjector<EstimateViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<WorkfileViewModel> provider8, Provider<Dispatcher> provider9, Provider<ImageLoader> provider10, Provider<AppViewModel> provider11, Provider<ClientFeatureService> provider12, Provider<IWorkfileBusinessLogic> provider13, Provider<NetworkConnectivityService> provider14, Provider<IAndroidPendoService> provider15, Provider<IPerfTrace> provider16, Provider<ClaimOfficeImpactPointRepository> provider17) {
        return new EstimateViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17);
    }

    public static void injectWorkfileViewModel(EstimateViewController estimateViewController, WorkfileViewModel workfileViewModel) {
        estimateViewController.workfileViewModel = workfileViewModel;
    }

    public static void injectDispatcher(EstimateViewController estimateViewController, Dispatcher dispatcher) {
        estimateViewController.dispatcher = dispatcher;
    }

    public static void injectImageLoader(EstimateViewController estimateViewController, ImageLoader imageLoader) {
        estimateViewController.imageLoader = imageLoader;
    }

    public static void injectAppViewModel(EstimateViewController estimateViewController, AppViewModel appViewModel) {
        estimateViewController.appViewModel = appViewModel;
    }

    public static void injectClientFeatureService(EstimateViewController estimateViewController, ClientFeatureService clientFeatureService) {
        estimateViewController.clientFeatureService = clientFeatureService;
    }

    public static void injectWorkfileBusinessLogic(EstimateViewController estimateViewController, IWorkfileBusinessLogic iWorkfileBusinessLogic) {
        estimateViewController.workfileBusinessLogic = iWorkfileBusinessLogic;
    }

    public static void injectConnectivityService(EstimateViewController estimateViewController, NetworkConnectivityService networkConnectivityService) {
        estimateViewController.connectivityService = networkConnectivityService;
    }

    public static void injectPendoService(EstimateViewController estimateViewController, IAndroidPendoService iAndroidPendoService) {
        estimateViewController.pendoService = iAndroidPendoService;
    }

    @Named("jumpstart")
    public static void injectJsPerfTracer(EstimateViewController estimateViewController, IPerfTrace iPerfTrace) {
        estimateViewController.jsPerfTracer = iPerfTrace;
    }

    public static void injectClaimOfficeImpactPoints(EstimateViewController estimateViewController, ClaimOfficeImpactPointRepository claimOfficeImpactPointRepository) {
        estimateViewController.claimOfficeImpactPoints = claimOfficeImpactPointRepository;
    }
}
