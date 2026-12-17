package com.cccis.cccone.views.workFile.areas.jumpstart;

import android.content.res.AssetManager;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.SVGRestApi;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGCache;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficeImpactPointRepository;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBase_MembersInjector;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity_MembersInjector;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class JumpstartActivity_MembersInjector implements MembersInjector<JumpstartActivity> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<AssetManager> assetManagerProvider;
    private final Provider<ClaimOfficeImpactPointRepository> claimOfficeImpactPointsProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<NetworkConnectivityService> networkConnectivityServiceProvider;
    private final Provider<IOktaService> oktaServiceProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;
    private final Provider<SVGCache> svgCacheProvider;
    private final Provider<SVGRestApi> svgRestApiProvider;
    private final Provider<UserSettingsService> userSettingsServiceProvider;
    private final Provider<WorkfileLockPromptProvider> workfileLockPromptProvider;
    private final Provider<IWorkfileRepository> workfileRepositoryProvider;

    private JumpstartActivity_MembersInjector(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<IWorkfileRepository> provider5, Provider<AppViewModel> provider6, Provider<Bus> provider7, Provider<UserSettingsService> provider8, Provider<IOktaService> provider9, Provider<NetworkConnectivityService> provider10, Provider<AssetManager> provider11, Provider<ClaimOfficeImpactPointRepository> provider12, Provider<SVGCache> provider13, Provider<SVGRestApi> provider14, Provider<WorkfileLockPromptProvider> provider15) {
        this.appDialogProvider = provider;
        this.keyboardManagerProvider = provider2;
        this.sharedStateManagerProvider = provider3;
        this.analyticsServiceProvider = provider4;
        this.workfileRepositoryProvider = provider5;
        this.appViewModelProvider = provider6;
        this.eventBusProvider = provider7;
        this.userSettingsServiceProvider = provider8;
        this.oktaServiceProvider = provider9;
        this.networkConnectivityServiceProvider = provider10;
        this.assetManagerProvider = provider11;
        this.claimOfficeImpactPointsProvider = provider12;
        this.svgCacheProvider = provider13;
        this.svgRestApiProvider = provider14;
        this.workfileLockPromptProvider = provider15;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(JumpstartActivity jumpstartActivity) {
        BaseActivity_MembersInjector.injectAppDialog(jumpstartActivity, this.appDialogProvider.get());
        BaseActivity_MembersInjector.injectKeyboardManager(jumpstartActivity, this.keyboardManagerProvider.get());
        BaseActivity_MembersInjector.injectSharedStateManager(jumpstartActivity, this.sharedStateManagerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsService(jumpstartActivity, this.analyticsServiceProvider.get());
        WorkfileActivityBase_MembersInjector.injectWorkfileRepository(jumpstartActivity, this.workfileRepositoryProvider.get());
        injectAppViewModel(jumpstartActivity, this.appViewModelProvider.get());
        injectEventBus(jumpstartActivity, this.eventBusProvider.get());
        injectUserSettingsService(jumpstartActivity, this.userSettingsServiceProvider.get());
        injectOktaService(jumpstartActivity, this.oktaServiceProvider.get());
        injectNetworkConnectivityService(jumpstartActivity, this.networkConnectivityServiceProvider.get());
        injectAssetManager(jumpstartActivity, this.assetManagerProvider.get());
        injectClaimOfficeImpactPoints(jumpstartActivity, this.claimOfficeImpactPointsProvider.get());
        injectSvgCache(jumpstartActivity, this.svgCacheProvider.get());
        injectSvgRestApi(jumpstartActivity, this.svgRestApiProvider.get());
        injectWorkfileLockPromptProvider(jumpstartActivity, this.workfileLockPromptProvider.get());
    }

    public static MembersInjector<JumpstartActivity> create(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<IWorkfileRepository> provider5, Provider<AppViewModel> provider6, Provider<Bus> provider7, Provider<UserSettingsService> provider8, Provider<IOktaService> provider9, Provider<NetworkConnectivityService> provider10, Provider<AssetManager> provider11, Provider<ClaimOfficeImpactPointRepository> provider12, Provider<SVGCache> provider13, Provider<SVGRestApi> provider14, Provider<WorkfileLockPromptProvider> provider15) {
        return new JumpstartActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15);
    }

    public static void injectAppViewModel(JumpstartActivity jumpstartActivity, AppViewModel appViewModel) {
        jumpstartActivity.appViewModel = appViewModel;
    }

    public static void injectEventBus(JumpstartActivity jumpstartActivity, Bus bus) {
        jumpstartActivity.eventBus = bus;
    }

    public static void injectUserSettingsService(JumpstartActivity jumpstartActivity, UserSettingsService userSettingsService) {
        jumpstartActivity.userSettingsService = userSettingsService;
    }

    public static void injectOktaService(JumpstartActivity jumpstartActivity, IOktaService iOktaService) {
        jumpstartActivity.oktaService = iOktaService;
    }

    public static void injectNetworkConnectivityService(JumpstartActivity jumpstartActivity, NetworkConnectivityService networkConnectivityService) {
        jumpstartActivity.networkConnectivityService = networkConnectivityService;
    }

    public static void injectAssetManager(JumpstartActivity jumpstartActivity, AssetManager assetManager) {
        jumpstartActivity.assetManager = assetManager;
    }

    public static void injectClaimOfficeImpactPoints(JumpstartActivity jumpstartActivity, ClaimOfficeImpactPointRepository claimOfficeImpactPointRepository) {
        jumpstartActivity.claimOfficeImpactPoints = claimOfficeImpactPointRepository;
    }

    public static void injectSvgCache(JumpstartActivity jumpstartActivity, SVGCache sVGCache) {
        jumpstartActivity.svgCache = sVGCache;
    }

    public static void injectSvgRestApi(JumpstartActivity jumpstartActivity, SVGRestApi sVGRestApi) {
        jumpstartActivity.svgRestApi = sVGRestApi;
    }

    public static void injectWorkfileLockPromptProvider(JumpstartActivity jumpstartActivity, WorkfileLockPromptProvider workfileLockPromptProvider) {
        jumpstartActivity.workfileLockPromptProvider = workfileLockPromptProvider;
    }
}
