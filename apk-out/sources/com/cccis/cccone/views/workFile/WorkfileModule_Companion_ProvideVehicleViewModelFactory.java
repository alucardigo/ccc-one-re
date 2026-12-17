package com.cccis.cccone.views.workFile;

import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.WorkfileVehicleTabViewModel;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfileModule_Companion_ProvideVehicleViewModelFactory implements Factory<WorkfileVehicleTabViewModel> {
    private final Provider<WorkfileViewModel> workFileViewModelProvider;

    private WorkfileModule_Companion_ProvideVehicleViewModelFactory(Provider<WorkfileViewModel> provider) {
        this.workFileViewModelProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public WorkfileVehicleTabViewModel get() {
        return provideVehicleViewModel(this.workFileViewModelProvider.get());
    }

    public static WorkfileModule_Companion_ProvideVehicleViewModelFactory create(Provider<WorkfileViewModel> provider) {
        return new WorkfileModule_Companion_ProvideVehicleViewModelFactory(provider);
    }

    public static WorkfileVehicleTabViewModel provideVehicleViewModel(WorkfileViewModel workfileViewModel) {
        return (WorkfileVehicleTabViewModel) Preconditions.checkNotNullFromProvides(WorkfileModule.INSTANCE.provideVehicleViewModel(workfileViewModel));
    }
}
