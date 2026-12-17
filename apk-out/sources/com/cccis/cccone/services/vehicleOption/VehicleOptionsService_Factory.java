package com.cccis.cccone.services.vehicleOption;

import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.services.estimating.IEstimatingService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class VehicleOptionsService_Factory implements Factory<VehicleOptionsService> {
    private final Provider<EstimatingApiProvider> estimatingApiProvider;
    private final Provider<IEstimatingService> estimatingServiceProvider;

    private VehicleOptionsService_Factory(Provider<IEstimatingService> provider, Provider<EstimatingApiProvider> provider2) {
        this.estimatingServiceProvider = provider;
        this.estimatingApiProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public VehicleOptionsService get() {
        return newInstance(this.estimatingServiceProvider.get(), this.estimatingApiProvider.get());
    }

    public static VehicleOptionsService_Factory create(Provider<IEstimatingService> provider, Provider<EstimatingApiProvider> provider2) {
        return new VehicleOptionsService_Factory(provider, provider2);
    }

    public static VehicleOptionsService newInstance(IEstimatingService iEstimatingService, EstimatingApiProvider estimatingApiProvider) {
        return new VehicleOptionsService(iEstimatingService, estimatingApiProvider);
    }
}
