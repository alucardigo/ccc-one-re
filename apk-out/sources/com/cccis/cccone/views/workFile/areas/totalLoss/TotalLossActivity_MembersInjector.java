package com.cccis.cccone.views.workFile.areas.totalLoss;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.services.clientFeature.ClientFeatureService;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficeImpactPointRepository;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBase_MembersInjector;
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
public final class TotalLossActivity_MembersInjector implements MembersInjector<TotalLossActivity> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<ClaimOfficeImpactPointRepository> claimOfficeImpactPointsProvider;
    private final Provider<ClientFeatureService> clientFeatureServiceProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<NetworkConnectivityService> networkConnectivityServiceProvider;
    private final Provider<IRFSharedPreferences> sharedPreferencesProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;
    private final Provider<UserSettingsService> userSettingsServiceProvider;
    private final Provider<IWorkfileRepository> workfileRepositoryProvider;

    private TotalLossActivity_MembersInjector(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<IWorkfileRepository> provider5, Provider<AppViewModel> provider6, Provider<Bus> provider7, Provider<NetworkConnectivityService> provider8, Provider<UserSettingsService> provider9, Provider<IRFSharedPreferences> provider10, Provider<ClientFeatureService> provider11, Provider<ClaimOfficeImpactPointRepository> provider12) {
        this.appDialogProvider = provider;
        this.keyboardManagerProvider = provider2;
        this.sharedStateManagerProvider = provider3;
        this.analyticsServiceProvider = provider4;
        this.workfileRepositoryProvider = provider5;
        this.appViewModelProvider = provider6;
        this.eventBusProvider = provider7;
        this.networkConnectivityServiceProvider = provider8;
        this.userSettingsServiceProvider = provider9;
        this.sharedPreferencesProvider = provider10;
        this.clientFeatureServiceProvider = provider11;
        this.claimOfficeImpactPointsProvider = provider12;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(TotalLossActivity totalLossActivity) {
        BaseActivity_MembersInjector.injectAppDialog(totalLossActivity, this.appDialogProvider.get());
        BaseActivity_MembersInjector.injectKeyboardManager(totalLossActivity, this.keyboardManagerProvider.get());
        BaseActivity_MembersInjector.injectSharedStateManager(totalLossActivity, this.sharedStateManagerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsService(totalLossActivity, this.analyticsServiceProvider.get());
        WorkfileActivityBase_MembersInjector.injectWorkfileRepository(totalLossActivity, this.workfileRepositoryProvider.get());
        injectAppViewModel(totalLossActivity, this.appViewModelProvider.get());
        injectEventBus(totalLossActivity, this.eventBusProvider.get());
        injectNetworkConnectivityService(totalLossActivity, this.networkConnectivityServiceProvider.get());
        injectUserSettingsService(totalLossActivity, this.userSettingsServiceProvider.get());
        injectSharedPreferences(totalLossActivity, this.sharedPreferencesProvider.get());
        injectClientFeatureService(totalLossActivity, this.clientFeatureServiceProvider.get());
        injectClaimOfficeImpactPoints(totalLossActivity, this.claimOfficeImpactPointsProvider.get());
    }

    public static MembersInjector<TotalLossActivity> create(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<IWorkfileRepository> provider5, Provider<AppViewModel> provider6, Provider<Bus> provider7, Provider<NetworkConnectivityService> provider8, Provider<UserSettingsService> provider9, Provider<IRFSharedPreferences> provider10, Provider<ClientFeatureService> provider11, Provider<ClaimOfficeImpactPointRepository> provider12) {
        return new TotalLossActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static void injectAppViewModel(TotalLossActivity totalLossActivity, AppViewModel appViewModel) {
        totalLossActivity.appViewModel = appViewModel;
    }

    public static void injectEventBus(TotalLossActivity totalLossActivity, Bus bus) {
        totalLossActivity.eventBus = bus;
    }

    public static void injectNetworkConnectivityService(TotalLossActivity totalLossActivity, NetworkConnectivityService networkConnectivityService) {
        totalLossActivity.networkConnectivityService = networkConnectivityService;
    }

    public static void injectUserSettingsService(TotalLossActivity totalLossActivity, UserSettingsService userSettingsService) {
        totalLossActivity.userSettingsService = userSettingsService;
    }

    public static void injectSharedPreferences(TotalLossActivity totalLossActivity, IRFSharedPreferences iRFSharedPreferences) {
        totalLossActivity.sharedPreferences = iRFSharedPreferences;
    }

    public static void injectClientFeatureService(TotalLossActivity totalLossActivity, ClientFeatureService clientFeatureService) {
        totalLossActivity.clientFeatureService = clientFeatureService;
    }

    public static void injectClaimOfficeImpactPoints(TotalLossActivity totalLossActivity, ClaimOfficeImpactPointRepository claimOfficeImpactPointRepository) {
        totalLossActivity.claimOfficeImpactPoints = claimOfficeImpactPointRepository;
    }
}
