package com.cccis.cccone.views.workFile.areas.checklistTab.filter;

import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ChecklistFilterModel_Factory implements Factory<ChecklistFilterModel> {
    private final Provider<Bus> eventBusProvider;

    private ChecklistFilterModel_Factory(Provider<Bus> provider) {
        this.eventBusProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ChecklistFilterModel get() {
        ChecklistFilterModel checklistFilterModelNewInstance = newInstance();
        ChecklistFilterModel_MembersInjector.injectEventBus(checklistFilterModelNewInstance, this.eventBusProvider.get());
        return checklistFilterModelNewInstance;
    }

    public static ChecklistFilterModel_Factory create(Provider<Bus> provider) {
        return new ChecklistFilterModel_Factory(provider);
    }

    public static ChecklistFilterModel newInstance() {
        return new ChecklistFilterModel();
    }
}
