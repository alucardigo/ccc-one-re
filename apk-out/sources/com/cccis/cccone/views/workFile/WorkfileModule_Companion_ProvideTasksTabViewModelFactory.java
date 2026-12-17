package com.cccis.cccone.views.workFile;

import com.cccis.cccone.views.workFile.areas.tasksTab.viewModels.WorkfileTasksTabViewModel;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfileModule_Companion_ProvideTasksTabViewModelFactory implements Factory<WorkfileTasksTabViewModel> {
    private final Provider<WorkfileViewModel> workFileViewModelProvider;

    private WorkfileModule_Companion_ProvideTasksTabViewModelFactory(Provider<WorkfileViewModel> provider) {
        this.workFileViewModelProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public WorkfileTasksTabViewModel get() {
        return provideTasksTabViewModel(this.workFileViewModelProvider.get());
    }

    public static WorkfileModule_Companion_ProvideTasksTabViewModelFactory create(Provider<WorkfileViewModel> provider) {
        return new WorkfileModule_Companion_ProvideTasksTabViewModelFactory(provider);
    }

    public static WorkfileTasksTabViewModel provideTasksTabViewModel(WorkfileViewModel workfileViewModel) {
        return (WorkfileTasksTabViewModel) Preconditions.checkNotNullFromProvides(WorkfileModule.INSTANCE.provideTasksTabViewModel(workfileViewModel));
    }
}
