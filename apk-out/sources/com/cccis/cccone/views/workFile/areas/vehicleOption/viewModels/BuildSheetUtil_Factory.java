package com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class BuildSheetUtil_Factory implements Factory<BuildSheetUtil> {
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<ReferenceDataService> referenceDataServiceProvider;

    private BuildSheetUtil_Factory(Provider<AppViewModel> provider, Provider<ReferenceDataService> provider2) {
        this.appViewModelProvider = provider;
        this.referenceDataServiceProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public BuildSheetUtil get() {
        return newInstance(this.appViewModelProvider.get(), this.referenceDataServiceProvider.get());
    }

    public static BuildSheetUtil_Factory create(Provider<AppViewModel> provider, Provider<ReferenceDataService> provider2) {
        return new BuildSheetUtil_Factory(provider, provider2);
    }

    public static BuildSheetUtil newInstance(AppViewModel appViewModel, ReferenceDataService referenceDataService) {
        return new BuildSheetUtil(appViewModel, referenceDataService);
    }
}
