package com.cccis.cccone.views.home.workfileSearch.viewModels;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes6.dex */
public final class CreateWorkfileViewModel_Factory implements Factory<CreateWorkfileViewModel> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CreateWorkfileViewModel get() {
        return newInstance();
    }

    public static CreateWorkfileViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CreateWorkfileViewModel newInstance() {
        return new CreateWorkfileViewModel();
    }

    private static final class InstanceHolder {
        static final CreateWorkfileViewModel_Factory INSTANCE = new CreateWorkfileViewModel_Factory();

        private InstanceHolder() {
        }
    }
}
