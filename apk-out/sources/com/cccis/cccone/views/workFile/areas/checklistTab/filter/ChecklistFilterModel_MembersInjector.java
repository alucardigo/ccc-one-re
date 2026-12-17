package com.cccis.cccone.views.workFile.areas.checklistTab.filter;

import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ChecklistFilterModel_MembersInjector implements MembersInjector<ChecklistFilterModel> {
    private final Provider<Bus> eventBusProvider;

    private ChecklistFilterModel_MembersInjector(Provider<Bus> provider) {
        this.eventBusProvider = provider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(ChecklistFilterModel checklistFilterModel) {
        injectEventBus(checklistFilterModel, this.eventBusProvider.get());
    }

    public static MembersInjector<ChecklistFilterModel> create(Provider<Bus> provider) {
        return new ChecklistFilterModel_MembersInjector(provider);
    }

    public static void injectEventBus(ChecklistFilterModel checklistFilterModel, Bus bus) {
        checklistFilterModel.eventBus = bus;
    }
}
