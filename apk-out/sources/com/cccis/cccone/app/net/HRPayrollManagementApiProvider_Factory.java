package com.cccis.cccone.app.net;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.google.gson.Gson;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class HRPayrollManagementApiProvider_Factory implements Factory<HRPayrollManagementApiProvider> {
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<IEnvironmentSettingsService> environmentSettingsServiceProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<Gson> gsonProvider;
    private final Provider<NetworkConnectivityService> networkConnectivityServiceProvider;
    private final Provider<IRFSharedPreferences> rfSharedPreferencesProvider;
    private final Provider<UserSettingsService> settingsServiceProvider;

    private HRPayrollManagementApiProvider_Factory(Provider<AppViewModel> provider, Provider<Bus> provider2, Provider<IEnvironmentSettingsService> provider3, Provider<NetworkConnectivityService> provider4, Provider<UserSettingsService> provider5, Provider<IRFSharedPreferences> provider6, Provider<Gson> provider7) {
        this.appViewModelProvider = provider;
        this.eventBusProvider = provider2;
        this.environmentSettingsServiceProvider = provider3;
        this.networkConnectivityServiceProvider = provider4;
        this.settingsServiceProvider = provider5;
        this.rfSharedPreferencesProvider = provider6;
        this.gsonProvider = provider7;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public HRPayrollManagementApiProvider get() {
        return newInstance(this.appViewModelProvider.get(), this.eventBusProvider.get(), this.environmentSettingsServiceProvider.get(), this.networkConnectivityServiceProvider.get(), this.settingsServiceProvider.get(), this.rfSharedPreferencesProvider.get(), this.gsonProvider.get());
    }

    public static HRPayrollManagementApiProvider_Factory create(Provider<AppViewModel> provider, Provider<Bus> provider2, Provider<IEnvironmentSettingsService> provider3, Provider<NetworkConnectivityService> provider4, Provider<UserSettingsService> provider5, Provider<IRFSharedPreferences> provider6, Provider<Gson> provider7) {
        return new HRPayrollManagementApiProvider_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static HRPayrollManagementApiProvider newInstance(AppViewModel appViewModel, Bus bus, IEnvironmentSettingsService iEnvironmentSettingsService, NetworkConnectivityService networkConnectivityService, UserSettingsService userSettingsService, IRFSharedPreferences iRFSharedPreferences, Gson gson) {
        return new HRPayrollManagementApiProvider(appViewModel, bus, iEnvironmentSettingsService, networkConnectivityService, userSettingsService, iRFSharedPreferences, gson);
    }
}
