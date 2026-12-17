package com.cccis.cccone.views.navigationHub;

import com.cccis.cccone.views.navigationHub.navigation_items.NavigationItemModelFactory;
import com.cccis.cccone.views.navigationHub.navigation_items.NavigationItemsViewModel;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class NavigationHubModule_Companion_ProvideNavigationItemsViewModelFactory implements Factory<NavigationItemsViewModel> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<NavigationItemModelFactory> itemsFactoryProvider;

    private NavigationHubModule_Companion_ProvideNavigationItemsViewModelFactory(Provider<IAnalyticsService> provider, Provider<NavigationItemModelFactory> provider2) {
        this.analyticsServiceProvider = provider;
        this.itemsFactoryProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public NavigationItemsViewModel get() {
        return provideNavigationItemsViewModel(this.analyticsServiceProvider.get(), this.itemsFactoryProvider.get());
    }

    public static NavigationHubModule_Companion_ProvideNavigationItemsViewModelFactory create(Provider<IAnalyticsService> provider, Provider<NavigationItemModelFactory> provider2) {
        return new NavigationHubModule_Companion_ProvideNavigationItemsViewModelFactory(provider, provider2);
    }

    public static NavigationItemsViewModel provideNavigationItemsViewModel(IAnalyticsService iAnalyticsService, NavigationItemModelFactory navigationItemModelFactory) {
        return (NavigationItemsViewModel) Preconditions.checkNotNullFromProvides(NavigationHubModule.INSTANCE.provideNavigationItemsViewModel(iAnalyticsService, navigationItemModelFactory));
    }
}
