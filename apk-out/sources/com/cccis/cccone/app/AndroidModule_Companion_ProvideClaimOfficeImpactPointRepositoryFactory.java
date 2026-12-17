package com.cccis.cccone.app;

import android.content.res.AssetManager;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficeImpactPointRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AndroidModule_Companion_ProvideClaimOfficeImpactPointRepositoryFactory implements Factory<ClaimOfficeImpactPointRepository> {
    private final Provider<AssetManager> assetManagerProvider;

    private AndroidModule_Companion_ProvideClaimOfficeImpactPointRepositoryFactory(Provider<AssetManager> provider) {
        this.assetManagerProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ClaimOfficeImpactPointRepository get() {
        return provideClaimOfficeImpactPointRepository(this.assetManagerProvider.get());
    }

    public static AndroidModule_Companion_ProvideClaimOfficeImpactPointRepositoryFactory create(Provider<AssetManager> provider) {
        return new AndroidModule_Companion_ProvideClaimOfficeImpactPointRepositoryFactory(provider);
    }

    public static ClaimOfficeImpactPointRepository provideClaimOfficeImpactPointRepository(AssetManager assetManager) {
        return (ClaimOfficeImpactPointRepository) Preconditions.checkNotNullFromProvides(AndroidModule.INSTANCE.provideClaimOfficeImpactPointRepository(assetManager));
    }
}
