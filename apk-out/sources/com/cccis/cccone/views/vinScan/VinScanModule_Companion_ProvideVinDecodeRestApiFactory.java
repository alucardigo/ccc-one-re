package com.cccis.cccone.views.vinScan;

import com.cccis.cccone.services.vinDecode.VinDecodeRestApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class VinScanModule_Companion_ProvideVinDecodeRestApiFactory implements Factory<VinDecodeRestApi> {
    private final Provider<Retrofit> retrofitProvider;

    private VinScanModule_Companion_ProvideVinDecodeRestApiFactory(Provider<Retrofit> provider) {
        this.retrofitProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public VinDecodeRestApi get() {
        return provideVinDecodeRestApi(this.retrofitProvider.get());
    }

    public static VinScanModule_Companion_ProvideVinDecodeRestApiFactory create(Provider<Retrofit> provider) {
        return new VinScanModule_Companion_ProvideVinDecodeRestApiFactory(provider);
    }

    public static VinDecodeRestApi provideVinDecodeRestApi(Retrofit retrofit) {
        return (VinDecodeRestApi) Preconditions.checkNotNullFromProvides(VinScanModule.INSTANCE.provideVinDecodeRestApi(retrofit));
    }
}
