package com.cccis.cccone.views.workFile;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersSettings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfileModule_Companion_ProvideWorkOrdersSettingsFactory implements Factory<WorkOrdersSettings> {
    private final Provider<AppViewModel> appViewModelProvider;

    private WorkfileModule_Companion_ProvideWorkOrdersSettingsFactory(Provider<AppViewModel> provider) {
        this.appViewModelProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public WorkOrdersSettings get() {
        return provideWorkOrdersSettings(this.appViewModelProvider.get());
    }

    public static WorkfileModule_Companion_ProvideWorkOrdersSettingsFactory create(Provider<AppViewModel> provider) {
        return new WorkfileModule_Companion_ProvideWorkOrdersSettingsFactory(provider);
    }

    public static WorkOrdersSettings provideWorkOrdersSettings(AppViewModel appViewModel) {
        return (WorkOrdersSettings) Preconditions.checkNotNullFromProvides(WorkfileModule.INSTANCE.provideWorkOrdersSettings(appViewModel));
    }
}
