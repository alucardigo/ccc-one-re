package com.cccis.cccone.views.workFile.areas.tasks.viewModels;

import com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterModel_MembersInjector;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class TaskFilterViewModel_MembersInjector implements MembersInjector<TaskFilterViewModel> {
    private final Provider<Bus> eventBusProvider;

    private TaskFilterViewModel_MembersInjector(Provider<Bus> provider) {
        this.eventBusProvider = provider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(TaskFilterViewModel taskFilterViewModel) {
        ChecklistFilterModel_MembersInjector.injectEventBus(taskFilterViewModel, this.eventBusProvider.get());
    }

    public static MembersInjector<TaskFilterViewModel> create(Provider<Bus> provider) {
        return new TaskFilterViewModel_MembersInjector(provider);
    }
}
