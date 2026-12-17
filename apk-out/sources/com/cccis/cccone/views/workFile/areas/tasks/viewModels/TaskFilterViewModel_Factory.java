package com.cccis.cccone.views.workFile.areas.tasks.viewModels;

import com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterModel_MembersInjector;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class TaskFilterViewModel_Factory implements Factory<TaskFilterViewModel> {
    private final Provider<Bus> eventBusProvider;

    private TaskFilterViewModel_Factory(Provider<Bus> provider) {
        this.eventBusProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public TaskFilterViewModel get() {
        TaskFilterViewModel taskFilterViewModelNewInstance = newInstance();
        ChecklistFilterModel_MembersInjector.injectEventBus(taskFilterViewModelNewInstance, this.eventBusProvider.get());
        return taskFilterViewModelNewInstance;
    }

    public static TaskFilterViewModel_Factory create(Provider<Bus> provider) {
        return new TaskFilterViewModel_Factory(provider);
    }

    public static TaskFilterViewModel newInstance() {
        return new TaskFilterViewModel();
    }
}
