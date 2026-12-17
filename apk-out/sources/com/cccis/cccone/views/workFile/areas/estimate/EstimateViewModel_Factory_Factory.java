package com.cccis.cccone.views.workFile.areas.estimate;

import com.cccis.cccone.services.workfile.IEstimateController;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class EstimateViewModel_Factory_Factory implements Factory<EstimateViewModel.Factory> {
    private final Provider<IEstimateController> estimateControllerProvider;
    private final Provider<WorkfileViewModel> workFileVMProvider;

    private EstimateViewModel_Factory_Factory(Provider<IEstimateController> provider, Provider<WorkfileViewModel> provider2) {
        this.estimateControllerProvider = provider;
        this.workFileVMProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public EstimateViewModel.Factory get() {
        return newInstance(this.estimateControllerProvider.get(), this.workFileVMProvider.get());
    }

    public static EstimateViewModel_Factory_Factory create(Provider<IEstimateController> provider, Provider<WorkfileViewModel> provider2) {
        return new EstimateViewModel_Factory_Factory(provider, provider2);
    }

    public static EstimateViewModel.Factory newInstance(IEstimateController iEstimateController, WorkfileViewModel workfileViewModel) {
        return new EstimateViewModel.Factory(iEstimateController, workfileViewModel);
    }
}
