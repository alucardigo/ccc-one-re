package com.cccis.cccone.views.home.workfileSearch.viewModels;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class NoSearchResultsFoundViewModel_Factory implements Factory<NoSearchResultsFoundViewModel> {
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<IWorkfileSearchService> workfileSearchServiceProvider;

    private NoSearchResultsFoundViewModel_Factory(Provider<AppViewModel> provider, Provider<IWorkfileSearchService> provider2) {
        this.appViewModelProvider = provider;
        this.workfileSearchServiceProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public NoSearchResultsFoundViewModel get() {
        return newInstance(this.appViewModelProvider.get(), this.workfileSearchServiceProvider.get());
    }

    public static NoSearchResultsFoundViewModel_Factory create(Provider<AppViewModel> provider, Provider<IWorkfileSearchService> provider2) {
        return new NoSearchResultsFoundViewModel_Factory(provider, provider2);
    }

    public static NoSearchResultsFoundViewModel newInstance(AppViewModel appViewModel, IWorkfileSearchService iWorkfileSearchService) {
        return new NoSearchResultsFoundViewModel(appViewModel, iWorkfileSearchService);
    }
}
