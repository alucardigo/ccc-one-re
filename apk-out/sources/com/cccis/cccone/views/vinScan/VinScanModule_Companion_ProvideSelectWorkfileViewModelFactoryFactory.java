package com.cccis.cccone.views.vinScan;

import com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class VinScanModule_Companion_ProvideSelectWorkfileViewModelFactoryFactory implements Factory<SelectWorkfileViewModel.Factory> {
    private final Provider<VinScanProcessor.Factory> vinScanProcessorFactoryProvider;

    private VinScanModule_Companion_ProvideSelectWorkfileViewModelFactoryFactory(Provider<VinScanProcessor.Factory> provider) {
        this.vinScanProcessorFactoryProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SelectWorkfileViewModel.Factory get() {
        return provideSelectWorkfileViewModelFactory(this.vinScanProcessorFactoryProvider.get());
    }

    public static VinScanModule_Companion_ProvideSelectWorkfileViewModelFactoryFactory create(Provider<VinScanProcessor.Factory> provider) {
        return new VinScanModule_Companion_ProvideSelectWorkfileViewModelFactoryFactory(provider);
    }

    public static SelectWorkfileViewModel.Factory provideSelectWorkfileViewModelFactory(VinScanProcessor.Factory factory) {
        return (SelectWorkfileViewModel.Factory) Preconditions.checkNotNullFromProvides(VinScanModule.INSTANCE.provideSelectWorkfileViewModelFactory(factory));
    }
}
