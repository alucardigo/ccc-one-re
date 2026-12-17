package com.cccis.cccone.views.navigationHub;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class NavigationHubViewModel_Factory implements Factory<NavigationHubViewModel> {
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<ReferenceDataService> referenceDataServiceProvider;

    private NavigationHubViewModel_Factory(Provider<AppViewModel> provider, Provider<ReferenceDataService> provider2) {
        this.appViewModelProvider = provider;
        this.referenceDataServiceProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public NavigationHubViewModel get() {
        return newInstance(this.appViewModelProvider.get(), this.referenceDataServiceProvider.get());
    }

    public static NavigationHubViewModel_Factory create(Provider<AppViewModel> provider, Provider<ReferenceDataService> provider2) {
        return new NavigationHubViewModel_Factory(provider, provider2);
    }

    public static NavigationHubViewModel newInstance(AppViewModel appViewModel, ReferenceDataService referenceDataService) {
        return new NavigationHubViewModel(appViewModel, referenceDataService);
    }
}
